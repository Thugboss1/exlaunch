// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

public class DigitalSignature
{
    private int headerSignature;
    private int sizeOfData;
    private String signatureData;
    
    public int getHeaderSignature() {
        return this.headerSignature;
    }
    
    public void setHeaderSignature(final int headerSignature) {
        this.headerSignature = headerSignature;
    }
    
    public int getSizeOfData() {
        return this.sizeOfData;
    }
    
    public void setSizeOfData(final int sizeOfData) {
        this.sizeOfData = sizeOfData;
    }
    
    public String getSignatureData() {
        return this.signatureData;
    }
    
    public void setSignatureData(final String signatureData) {
        this.signatureData = signatureData;
    }
}
