// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

public class ArchiveExtraDataRecord
{
    private int signature;
    private int extraFieldLength;
    private String extraFieldData;
    
    public int getSignature() {
        return this.signature;
    }
    
    public void setSignature(final int signature) {
        this.signature = signature;
    }
    
    public int getExtraFieldLength() {
        return this.extraFieldLength;
    }
    
    public void setExtraFieldLength(final int extraFieldLength) {
        this.extraFieldLength = extraFieldLength;
    }
    
    public String getExtraFieldData() {
        return this.extraFieldData;
    }
    
    public void setExtraFieldData(final String extraFieldData) {
        this.extraFieldData = extraFieldData;
    }
}
