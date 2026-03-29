// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

public class AESExtraDataRecord
{
    private long signature;
    private int dataSize;
    private int versionNumber;
    private String vendorID;
    private int aesStrength;
    private int compressionMethod;
    
    public AESExtraDataRecord() {
        this.signature = -1L;
        this.dataSize = -1;
        this.versionNumber = -1;
        this.vendorID = null;
        this.aesStrength = -1;
        this.compressionMethod = -1;
    }
    
    public long getSignature() {
        return this.signature;
    }
    
    public void setSignature(final long signature) {
        this.signature = signature;
    }
    
    public int getDataSize() {
        return this.dataSize;
    }
    
    public void setDataSize(final int dataSize) {
        this.dataSize = dataSize;
    }
    
    public int getVersionNumber() {
        return this.versionNumber;
    }
    
    public void setVersionNumber(final int versionNumber) {
        this.versionNumber = versionNumber;
    }
    
    public String getVendorID() {
        return this.vendorID;
    }
    
    public void setVendorID(final String vendorID) {
        this.vendorID = vendorID;
    }
    
    public int getAesStrength() {
        return this.aesStrength;
    }
    
    public void setAesStrength(final int aesStrength) {
        this.aesStrength = aesStrength;
    }
    
    public int getCompressionMethod() {
        return this.compressionMethod;
    }
    
    public void setCompressionMethod(final int compressionMethod) {
        this.compressionMethod = compressionMethod;
    }
}
