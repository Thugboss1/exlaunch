// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

public class Zip64ExtendedInfo
{
    private int header;
    private int size;
    private long compressedSize;
    private long unCompressedSize;
    private long offsetLocalHeader;
    private int diskNumberStart;
    
    public Zip64ExtendedInfo() {
        this.compressedSize = -1L;
        this.unCompressedSize = -1L;
        this.offsetLocalHeader = -1L;
        this.diskNumberStart = -1;
    }
    
    public int getHeader() {
        return this.header;
    }
    
    public void setHeader(final int header) {
        this.header = header;
    }
    
    public int getSize() {
        return this.size;
    }
    
    public void setSize(final int size) {
        this.size = size;
    }
    
    public long getCompressedSize() {
        return this.compressedSize;
    }
    
    public void setCompressedSize(final long compressedSize) {
        this.compressedSize = compressedSize;
    }
    
    public long getUnCompressedSize() {
        return this.unCompressedSize;
    }
    
    public void setUnCompressedSize(final long unCompressedSize) {
        this.unCompressedSize = unCompressedSize;
    }
    
    public long getOffsetLocalHeader() {
        return this.offsetLocalHeader;
    }
    
    public void setOffsetLocalHeader(final long offsetLocalHeader) {
        this.offsetLocalHeader = offsetLocalHeader;
    }
    
    public int getDiskNumberStart() {
        return this.diskNumberStart;
    }
    
    public void setDiskNumberStart(final int diskNumberStart) {
        this.diskNumberStart = diskNumberStart;
    }
}
