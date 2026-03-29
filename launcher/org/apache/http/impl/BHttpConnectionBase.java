// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.http.impl;

import java.net.SocketAddress;
import org.apache.http.util.NetUtils;
import org.apache.http.HttpConnectionMetrics;
import java.net.SocketTimeoutException;
import java.net.SocketException;
import java.net.InetAddress;
import org.apache.http.Header;
import org.apache.http.entity.BasicHttpEntity;
import org.apache.http.HttpEntity;
import org.apache.http.impl.io.ContentLengthInputStream;
import org.apache.http.impl.io.IdentityInputStream;
import org.apache.http.impl.io.ChunkedInputStream;
import org.apache.http.HttpException;
import org.apache.http.HttpMessage;
import org.apache.http.impl.io.ContentLengthOutputStream;
import org.apache.http.impl.io.IdentityOutputStream;
import org.apache.http.impl.io.ChunkedOutputStream;
import org.apache.http.io.SessionOutputBuffer;
import org.apache.http.io.SessionInputBuffer;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import org.apache.http.util.Asserts;
import org.apache.http.impl.entity.StrictContentLengthStrategy;
import org.apache.http.impl.entity.LaxContentLengthStrategy;
import org.apache.http.io.HttpTransportMetrics;
import org.apache.http.impl.io.HttpTransportMetricsImpl;
import org.apache.http.util.Args;
import org.apache.http.config.MessageConstraints;
import java.nio.charset.CharsetEncoder;
import java.nio.charset.CharsetDecoder;
import java.net.Socket;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.http.entity.ContentLengthStrategy;
import org.apache.http.impl.io.SessionOutputBufferImpl;
import org.apache.http.impl.io.SessionInputBufferImpl;
import org.apache.http.annotation.NotThreadSafe;
import org.apache.http.HttpInetConnection;
import org.apache.http.HttpConnection;

@NotThreadSafe
public class BHttpConnectionBase implements HttpConnection, HttpInetConnection
{
    private final SessionInputBufferImpl inbuffer;
    private final SessionOutputBufferImpl outbuffer;
    private final HttpConnectionMetricsImpl connMetrics;
    private final ContentLengthStrategy incomingContentStrategy;
    private final ContentLengthStrategy outgoingContentStrategy;
    private final AtomicReference<Socket> socketHolder;
    
    protected BHttpConnectionBase(final int buffersize, final int fragmentSizeHint, final CharsetDecoder chardecoder, final CharsetEncoder charencoder, final MessageConstraints constraints, final ContentLengthStrategy incomingContentStrategy, final ContentLengthStrategy outgoingContentStrategy) {
        Args.positive(buffersize, "Buffer size");
        final HttpTransportMetricsImpl inTransportMetrics = new HttpTransportMetricsImpl();
        final HttpTransportMetricsImpl outTransportMetrics = new HttpTransportMetricsImpl();
        this.inbuffer = new SessionInputBufferImpl(inTransportMetrics, buffersize, -1, (constraints != null) ? constraints : MessageConstraints.DEFAULT, chardecoder);
        this.outbuffer = new SessionOutputBufferImpl(outTransportMetrics, buffersize, fragmentSizeHint, charencoder);
        this.connMetrics = new HttpConnectionMetricsImpl(inTransportMetrics, outTransportMetrics);
        this.incomingContentStrategy = ((incomingContentStrategy != null) ? incomingContentStrategy : LaxContentLengthStrategy.INSTANCE);
        this.outgoingContentStrategy = ((outgoingContentStrategy != null) ? outgoingContentStrategy : StrictContentLengthStrategy.INSTANCE);
        this.socketHolder = new AtomicReference<Socket>();
    }
    
    protected void ensureOpen() throws IOException {
        final Socket socket = this.socketHolder.get();
        Asserts.check(socket != null, "Connection is not open");
        if (!this.inbuffer.isBound()) {
            this.inbuffer.bind(this.getSocketInputStream(socket));
        }
        if (!this.outbuffer.isBound()) {
            this.outbuffer.bind(this.getSocketOutputStream(socket));
        }
    }
    
    protected InputStream getSocketInputStream(final Socket socket) throws IOException {
        return socket.getInputStream();
    }
    
    protected OutputStream getSocketOutputStream(final Socket socket) throws IOException {
        return socket.getOutputStream();
    }
    
    protected void bind(final Socket socket) throws IOException {
        Args.notNull(socket, "Socket");
        this.socketHolder.set(socket);
        this.inbuffer.bind(null);
        this.outbuffer.bind(null);
    }
    
    protected SessionInputBuffer getSessionInputBuffer() {
        return this.inbuffer;
    }
    
    protected SessionOutputBuffer getSessionOutputBuffer() {
        return this.outbuffer;
    }
    
    protected void doFlush() throws IOException {
        this.outbuffer.flush();
    }
    
    public boolean isOpen() {
        return this.socketHolder.get() != null;
    }
    
    protected Socket getSocket() {
        return this.socketHolder.get();
    }
    
    protected OutputStream createOutputStream(final long len, final SessionOutputBuffer outbuffer) {
        if (len == -2L) {
            return new ChunkedOutputStream(2048, outbuffer);
        }
        if (len == -1L) {
            return new IdentityOutputStream(outbuffer);
        }
        return new ContentLengthOutputStream(outbuffer, len);
    }
    
    protected OutputStream prepareOutput(final HttpMessage message) throws HttpException {
        final long len = this.outgoingContentStrategy.determineLength(message);
        return this.createOutputStream(len, this.outbuffer);
    }
    
    protected InputStream createInputStream(final long len, final SessionInputBuffer inbuffer) {
        if (len == -2L) {
            return new ChunkedInputStream(inbuffer);
        }
        if (len == -1L) {
            return new IdentityInputStream(inbuffer);
        }
        return new ContentLengthInputStream(inbuffer, len);
    }
    
    protected HttpEntity prepareInput(final HttpMessage message) throws HttpException {
        final BasicHttpEntity entity = new BasicHttpEntity();
        final long len = this.incomingContentStrategy.determineLength(message);
        final InputStream instream = this.createInputStream(len, this.inbuffer);
        if (len == -2L) {
            entity.setChunked(true);
            entity.setContentLength(-1L);
            entity.setContent(instream);
        }
        else if (len == -1L) {
            entity.setChunked(false);
            entity.setContentLength(-1L);
            entity.setContent(instream);
        }
        else {
            entity.setChunked(false);
            entity.setContentLength(len);
            entity.setContent(instream);
        }
        final Header contentTypeHeader = message.getFirstHeader("Content-Type");
        if (contentTypeHeader != null) {
            entity.setContentType(contentTypeHeader);
        }
        final Header contentEncodingHeader = message.getFirstHeader("Content-Encoding");
        if (contentEncodingHeader != null) {
            entity.setContentEncoding(contentEncodingHeader);
        }
        return entity;
    }
    
    public InetAddress getLocalAddress() {
        final Socket socket = this.socketHolder.get();
        return (socket != null) ? socket.getLocalAddress() : null;
    }
    
    public int getLocalPort() {
        final Socket socket = this.socketHolder.get();
        return (socket != null) ? socket.getLocalPort() : -1;
    }
    
    public InetAddress getRemoteAddress() {
        final Socket socket = this.socketHolder.get();
        return (socket != null) ? socket.getInetAddress() : null;
    }
    
    public int getRemotePort() {
        final Socket socket = this.socketHolder.get();
        return (socket != null) ? socket.getPort() : -1;
    }
    
    public void setSocketTimeout(final int timeout) {
        final Socket socket = this.socketHolder.get();
        if (socket != null) {
            try {
                socket.setSoTimeout(timeout);
            }
            catch (final SocketException ex) {}
        }
    }
    
    public int getSocketTimeout() {
        final Socket socket = this.socketHolder.get();
        if (socket != null) {
            try {
                return socket.getSoTimeout();
            }
            catch (final SocketException ignore) {
                return -1;
            }
        }
        return -1;
    }
    
    public void shutdown() throws IOException {
        final Socket socket = this.socketHolder.getAndSet(null);
        if (socket != null) {
            socket.close();
        }
    }
    
    public void close() throws IOException {
        final Socket socket = this.socketHolder.getAndSet(null);
        if (socket != null) {
            try {
                this.inbuffer.clear();
                this.outbuffer.flush();
                try {
                    try {
                        socket.shutdownOutput();
                    }
                    catch (final IOException ex) {}
                    try {
                        socket.shutdownInput();
                    }
                    catch (final IOException ex2) {}
                }
                catch (final UnsupportedOperationException ex3) {}
            }
            finally {
                socket.close();
            }
        }
    }
    
    private int fillInputBuffer(final int timeout) throws IOException {
        final Socket socket = this.socketHolder.get();
        final int oldtimeout = socket.getSoTimeout();
        try {
            socket.setSoTimeout(timeout);
            return this.inbuffer.fillBuffer();
        }
        finally {
            socket.setSoTimeout(oldtimeout);
        }
    }
    
    protected boolean awaitInput(final int timeout) throws IOException {
        if (this.inbuffer.hasBufferedData()) {
            return true;
        }
        this.fillInputBuffer(timeout);
        return this.inbuffer.hasBufferedData();
    }
    
    public boolean isStale() {
        if (!this.isOpen()) {
            return true;
        }
        try {
            final int bytesRead = this.fillInputBuffer(1);
            return bytesRead < 0;
        }
        catch (final SocketTimeoutException ex) {
            return false;
        }
        catch (final IOException ex2) {
            return true;
        }
    }
    
    protected void incrementRequestCount() {
        this.connMetrics.incrementRequestCount();
    }
    
    protected void incrementResponseCount() {
        this.connMetrics.incrementResponseCount();
    }
    
    public HttpConnectionMetrics getMetrics() {
        return this.connMetrics;
    }
    
    @Override
    public String toString() {
        final Socket socket = this.socketHolder.get();
        if (socket != null) {
            final StringBuilder buffer = new StringBuilder();
            final SocketAddress remoteAddress = socket.getRemoteSocketAddress();
            final SocketAddress localAddress = socket.getLocalSocketAddress();
            if (remoteAddress != null && localAddress != null) {
                NetUtils.formatAddress(buffer, localAddress);
                buffer.append("<->");
                NetUtils.formatAddress(buffer, remoteAddress);
            }
            return buffer.toString();
        }
        return "[Not bound]";
    }
}
