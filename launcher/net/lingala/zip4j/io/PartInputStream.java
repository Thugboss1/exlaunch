// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.io;

import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.crypto.AESDecrypter;
import java.io.IOException;
import net.lingala.zip4j.crypto.IDecrypter;
import net.lingala.zip4j.unzip.UnzipEngine;
import java.io.RandomAccessFile;

public class PartInputStream extends BaseInputStream
{
    private RandomAccessFile raf;
    private long bytesRead;
    private long length;
    private UnzipEngine unzipEngine;
    private IDecrypter decrypter;
    private byte[] oneByteBuff;
    private byte[] aesBlockByte;
    private int aesBytesReturned;
    private boolean isAESEncryptedFile;
    private int count;
    
    public PartInputStream(final RandomAccessFile raf, final long start, final long len, final UnzipEngine unzipEngine) {
        this.oneByteBuff = new byte[1];
        this.aesBlockByte = new byte[16];
        this.aesBytesReturned = 0;
        this.isAESEncryptedFile = false;
        this.count = -1;
        this.raf = raf;
        this.unzipEngine = unzipEngine;
        this.decrypter = unzipEngine.getDecrypter();
        this.bytesRead = 0L;
        this.length = len;
        this.isAESEncryptedFile = (unzipEngine.getFileHeader().isEncrypted() && unzipEngine.getFileHeader().getEncryptionMethod() == 99);
    }
    
    @Override
    public int available() {
        final long amount = this.length - this.bytesRead;
        if (amount > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        return (int)amount;
    }
    
    @Override
    public int read() throws IOException {
        if (this.bytesRead >= this.length) {
            return -1;
        }
        if (this.isAESEncryptedFile) {
            if (this.aesBytesReturned == 0 || this.aesBytesReturned == 16) {
                if (this.read(this.aesBlockByte) == -1) {
                    return -1;
                }
                this.aesBytesReturned = 0;
            }
            return this.aesBlockByte[this.aesBytesReturned++] & 0xFF;
        }
        return (this.read(this.oneByteBuff, 0, 1) == -1) ? -1 : (this.oneByteBuff[0] & 0xFF);
    }
    
    @Override
    public int read(final byte[] b) throws IOException {
        return this.read(b, 0, b.length);
    }
    
    @Override
    public int read(final byte[] b, final int off, int len) throws IOException {
        if (len > this.length - this.bytesRead) {
            len = (int)(this.length - this.bytesRead);
            if (len == 0) {
                this.checkAndReadAESMacBytes();
                return -1;
            }
        }
        if (this.unzipEngine.getDecrypter() instanceof AESDecrypter && this.bytesRead + len < this.length && len % 16 != 0) {
            len -= len % 16;
        }
        synchronized (this.raf) {
            this.count = this.raf.read(b, off, len);
            if (this.count < len && this.unzipEngine.getZipModel().isSplitArchive()) {
                this.raf.close();
                this.raf = this.unzipEngine.startNextSplitFile();
                if (this.count < 0) {
                    this.count = 0;
                }
                final int newlyRead = this.raf.read(b, this.count, len - this.count);
                if (newlyRead > 0) {
                    this.count += newlyRead;
                }
            }
        }
        if (this.count > 0) {
            if (this.decrypter != null) {
                try {
                    this.decrypter.decryptData(b, off, this.count);
                }
                catch (final ZipException e) {
                    throw new IOException(e.getMessage());
                }
            }
            this.bytesRead += this.count;
        }
        if (this.bytesRead >= this.length) {
            this.checkAndReadAESMacBytes();
        }
        return this.count;
    }
    
    protected void checkAndReadAESMacBytes() throws IOException {
        if (this.isAESEncryptedFile && this.decrypter != null && this.decrypter instanceof AESDecrypter) {
            if (((AESDecrypter)this.decrypter).getStoredMac() != null) {
                return;
            }
            final byte[] macBytes = new byte[10];
            int readLen = -1;
            readLen = this.raf.read(macBytes);
            if (readLen != 10) {
                if (!this.unzipEngine.getZipModel().isSplitArchive()) {
                    throw new IOException("Error occured while reading stored AES authentication bytes");
                }
                this.raf.close();
                this.raf = this.unzipEngine.startNextSplitFile();
                final int newlyRead = this.raf.read(macBytes, readLen, 10 - readLen);
                readLen += newlyRead;
            }
            ((AESDecrypter)this.unzipEngine.getDecrypter()).setStoredMac(macBytes);
        }
    }
    
    @Override
    public long skip(long amount) throws IOException {
        if (amount < 0L) {
            throw new IllegalArgumentException();
        }
        if (amount > this.length - this.bytesRead) {
            amount = this.length - this.bytesRead;
        }
        this.bytesRead += amount;
        return amount;
    }
    
    @Override
    public void close() throws IOException {
        this.raf.close();
    }
    
    @Override
    public void seek(final long pos) throws IOException {
        this.raf.seek(pos);
    }
    
    @Override
    public UnzipEngine getUnzipEngine() {
        return this.unzipEngine;
    }
}
