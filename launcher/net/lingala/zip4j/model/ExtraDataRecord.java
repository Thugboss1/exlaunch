// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

public class ExtraDataRecord
{
    private long header;
    private int sizeOfData;
    private byte[] data;
    
    public long getHeader() {
        return this.header;
    }
    
    public void setHeader(final long header) {
        this.header = header;
    }
    
    public int getSizeOfData() {
        return this.sizeOfData;
    }
    
    public void setSizeOfData(final int sizeOfData) {
        this.sizeOfData = sizeOfData;
    }
    
    public byte[] getData() {
        return this.data;
    }
    
    public void setData(final byte[] data) {
        this.data = data;
    }
}
