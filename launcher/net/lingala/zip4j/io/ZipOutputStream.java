// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.io;

import java.io.IOException;
import net.lingala.zip4j.model.ZipModel;
import java.io.OutputStream;

public class ZipOutputStream extends DeflaterOutputStream
{
    public ZipOutputStream(final OutputStream outputStream) {
        this(outputStream, null);
    }
    
    public ZipOutputStream(final OutputStream outputStream, final ZipModel zipModel) {
        super(outputStream, zipModel);
    }
    
    @Override
    public void write(final int bval) throws IOException {
        final byte[] b = { (byte)bval };
        this.write(b, 0, 1);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        this.crc.update(b, off, len);
        this.updateTotalBytesRead(len);
        super.write(b, off, len);
    }
}
