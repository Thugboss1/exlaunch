// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.io;

import net.lingala.zip4j.unzip.UnzipEngine;
import java.io.IOException;
import java.io.InputStream;

public abstract class BaseInputStream extends InputStream
{
    @Override
    public int read() throws IOException {
        return 0;
    }
    
    public void seek(final long pos) throws IOException {
    }
    
    @Override
    public int available() throws IOException {
        return 0;
    }
    
    public UnzipEngine getUnzipEngine() {
        return null;
    }
}
