// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

public class EndCentralDirRecord
{
    private long signature;
    private int noOfThisDisk;
    private int noOfThisDiskStartOfCentralDir;
    private int totNoOfEntriesInCentralDirOnThisDisk;
    private int totNoOfEntriesInCentralDir;
    private int sizeOfCentralDir;
    private long offsetOfStartOfCentralDir;
    private int commentLength;
    private String comment;
    private byte[] commentBytes;
    
    public long getSignature() {
        return this.signature;
    }
    
    public void setSignature(final long signature) {
        this.signature = signature;
    }
    
    public int getNoOfThisDisk() {
        return this.noOfThisDisk;
    }
    
    public void setNoOfThisDisk(final int noOfThisDisk) {
        this.noOfThisDisk = noOfThisDisk;
    }
    
    public int getNoOfThisDiskStartOfCentralDir() {
        return this.noOfThisDiskStartOfCentralDir;
    }
    
    public void setNoOfThisDiskStartOfCentralDir(final int noOfThisDiskStartOfCentralDir) {
        this.noOfThisDiskStartOfCentralDir = noOfThisDiskStartOfCentralDir;
    }
    
    public int getTotNoOfEntriesInCentralDirOnThisDisk() {
        return this.totNoOfEntriesInCentralDirOnThisDisk;
    }
    
    public void setTotNoOfEntriesInCentralDirOnThisDisk(final int totNoOfEntriesInCentralDirOnThisDisk) {
        this.totNoOfEntriesInCentralDirOnThisDisk = totNoOfEntriesInCentralDirOnThisDisk;
    }
    
    public int getTotNoOfEntriesInCentralDir() {
        return this.totNoOfEntriesInCentralDir;
    }
    
    public void setTotNoOfEntriesInCentralDir(final int totNoOfEntrisInCentralDir) {
        this.totNoOfEntriesInCentralDir = totNoOfEntrisInCentralDir;
    }
    
    public int getSizeOfCentralDir() {
        return this.sizeOfCentralDir;
    }
    
    public void setSizeOfCentralDir(final int sizeOfCentralDir) {
        this.sizeOfCentralDir = sizeOfCentralDir;
    }
    
    public long getOffsetOfStartOfCentralDir() {
        return this.offsetOfStartOfCentralDir;
    }
    
    public void setOffsetOfStartOfCentralDir(final long offSetOfStartOfCentralDir) {
        this.offsetOfStartOfCentralDir = offSetOfStartOfCentralDir;
    }
    
    public int getCommentLength() {
        return this.commentLength;
    }
    
    public void setCommentLength(final int commentLength) {
        this.commentLength = commentLength;
    }
    
    public String getComment() {
        return this.comment;
    }
    
    public void setComment(final String comment) {
        this.comment = comment;
    }
    
    public byte[] getCommentBytes() {
        return this.commentBytes;
    }
    
    public void setCommentBytes(final byte[] commentBytes) {
        this.commentBytes = commentBytes;
    }
}
