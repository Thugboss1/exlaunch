// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.io;

import net.lingala.zip4j.exception.ZipException;
import java.io.IOException;
import java.io.InputStream;

public class ZipInputStream extends InputStream
{
    private BaseInputStream is;
    
    public ZipInputStream(final BaseInputStream is) {
        this.is = is;
    }
    
    @Override
    public int read() throws IOException {
        final int readByte = this.is.read();
        if (readByte != -1) {
            this.is.getUnzipEngine().updateCRC(readByte);
        }
        return readByte;
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        return this.read(b, 0, b.length);
    }
    
    @Override
    public int read(final byte[] b, final int off, final int len) throws IOException {
        final int readLen = this.is.read(b, off, len);
        if (readLen > 0 && this.is.getUnzipEngine() != null) {
            this.is.getUnzipEngine().updateCRC(b, off, readLen);
        }
        return readLen;
    }
    
    @Override
    public void close() throws IOException {
        this.close(false);
    }
    
    public void close(final boolean skipCRCCheck) throws IOException {
        try {
            this.is.close();
            if (!skipCRCCheck && this.is.getUnzipEngine() != null) {
                this.is.getUnzipEngine().checkCRC();
            }
        }
        catch (final ZipException e) {
            throw new IOException(e.getMessage());
        }
    }
    
    @Override
    public int available() throws IOException {
        return this.is.available();
    }
    
    @Override
    public long skip(final long n) throws IOException {
        return this.is.skip(n);
    }
}
