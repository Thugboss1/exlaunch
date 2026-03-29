// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

public class Zip64EndCentralDirRecord
{
    private long signature;
    private long sizeOfZip64EndCentralDirRec;
    private int versionMadeBy;
    private int versionNeededToExtract;
    private int noOfThisDisk;
    private int noOfThisDiskStartOfCentralDir;
    private long totNoOfEntriesInCentralDirOnThisDisk;
    private long totNoOfEntriesInCentralDir;
    private long sizeOfCentralDir;
    private long offsetStartCenDirWRTStartDiskNo;
    private byte[] extensibleDataSector;
    
    public long getSignature() {
        return this.signature;
    }
    
    public void setSignature(final long signature) {
        this.signature = signature;
    }
    
    public long getSizeOfZip64EndCentralDirRec() {
        return this.sizeOfZip64EndCentralDirRec;
    }
    
    public void setSizeOfZip64EndCentralDirRec(final long sizeOfZip64EndCentralDirRec) {
        this.sizeOfZip64EndCentralDirRec = sizeOfZip64EndCentralDirRec;
    }
    
    public int getVersionMadeBy() {
        return this.versionMadeBy;
    }
    
    public void setVersionMadeBy(final int versionMadeBy) {
        this.versionMadeBy = versionMadeBy;
    }
    
    public int getVersionNeededToExtract() {
        return this.versionNeededToExtract;
    }
    
    public void setVersionNeededToExtract(final int versionNeededToExtract) {
        this.versionNeededToExtract = versionNeededToExtract;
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
    
    public long getTotNoOfEntriesInCentralDirOnThisDisk() {
        return this.totNoOfEntriesInCentralDirOnThisDisk;
    }
    
    public void setTotNoOfEntriesInCentralDirOnThisDisk(final long totNoOfEntriesInCentralDirOnThisDisk) {
        this.totNoOfEntriesInCentralDirOnThisDisk = totNoOfEntriesInCentralDirOnThisDisk;
    }
    
    public long getTotNoOfEntriesInCentralDir() {
        return this.totNoOfEntriesInCentralDir;
    }
    
    public void setTotNoOfEntriesInCentralDir(final long totNoOfEntriesInCentralDir) {
        this.totNoOfEntriesInCentralDir = totNoOfEntriesInCentralDir;
    }
    
    public long getSizeOfCentralDir() {
        return this.sizeOfCentralDir;
    }
    
    public void setSizeOfCentralDir(final long sizeOfCentralDir) {
        this.sizeOfCentralDir = sizeOfCentralDir;
    }
    
    public long getOffsetStartCenDirWRTStartDiskNo() {
        return this.offsetStartCenDirWRTStartDiskNo;
    }
    
    public void setOffsetStartCenDirWRTStartDiskNo(final long offsetStartCenDirWRTStartDiskNo) {
        this.offsetStartCenDirWRTStartDiskNo = offsetStartCenDirWRTStartDiskNo;
    }
    
    public byte[] getExtensibleDataSector() {
        return this.extensibleDataSector;
    }
    
    public void setExtensibleDataSector(final byte[] extensibleDataSector) {
        this.extensibleDataSector = extensibleDataSector;
    }
}
