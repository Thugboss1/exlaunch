// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.io;

import java.io.IOException;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipParameters;
import java.io.File;
import net.lingala.zip4j.model.ZipModel;
import java.io.OutputStream;
import java.util.zip.Deflater;

public class DeflaterOutputStream extends CipherOutputStream
{
    private byte[] buff;
    protected Deflater deflater;
    private boolean firstBytesRead;
    
    public DeflaterOutputStream(final OutputStream outputStream, final ZipModel zipModel) {
        super(outputStream, zipModel);
        this.deflater = new Deflater();
        this.buff = new byte[4096];
        this.firstBytesRead = false;
    }
    
    @Override
    public void putNextEntry(final File file, final ZipParameters zipParameters) throws ZipException {
        super.putNextEntry(file, zipParameters);
        if (zipParameters.getCompressionMethod() == 8) {
            this.deflater.reset();
            if ((zipParameters.getCompressionLevel() < 0 || zipParameters.getCompressionLevel() > 9) && zipParameters.getCompressionLevel() != -1) {
                throw new ZipException("invalid compression level for deflater. compression level should be in the range of 0-9");
            }
            this.deflater.setLevel(zipParameters.getCompressionLevel());
        }
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    private void deflate() throws IOException {
        int len = this.deflater.deflate(this.buff, 0, this.buff.length);
        if (len > 0) {
            if (this.deflater.finished()) {
                if (len == 4) {
                    return;
                }
                if (len < 4) {
                    this.decrementCompressedFileSize(4 - len);
                    return;
                }
                len -= 4;
            }
            if (!this.firstBytesRead) {
                super.write(this.buff, 2, len - 2);
                this.firstBytesRead = true;
            }
            else {
                super.write(this.buff, 0, len);
            }
        }
    }
    
    @Override
    public void write(final int bval) throws IOException {
        final byte[] b = { (byte)bval };
        this.write(b, 0, 1);
    }
    
    @Override
    public void write(final byte[] buf, final int off, final int len) throws IOException {
        if (this.zipParameters.getCompressionMethod() != 8) {
            super.write(buf, off, len);
        }
        else {
            this.deflater.setInput(buf, off, len);
            while (!this.deflater.needsInput()) {
                this.deflate();
            }
        }
    }
    
    @Override
    public void closeEntry() throws IOException, ZipException {
        if (this.zipParameters.getCompressionMethod() == 8) {
            if (!this.deflater.finished()) {
                this.deflater.finish();
                while (!this.deflater.finished()) {
                    this.deflate();
                }
            }
            this.firstBytesRead = false;
        }
        super.closeEntry();
    }
    
    @Override
    public void finish() throws IOException, ZipException {
        super.finish();
    }
}
