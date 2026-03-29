// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

import java.util.ArrayList;

public class CentralDirectory
{
    private ArrayList fileHeaders;
    private DigitalSignature digitalSignature;
    
    public ArrayList getFileHeaders() {
        return this.fileHeaders;
    }
    
    public void setFileHeaders(final ArrayList fileHeaders) {
        this.fileHeaders = fileHeaders;
    }
    
    public DigitalSignature getDigitalSignature() {
        return this.digitalSignature;
    }
    
    public void setDigitalSignature(final DigitalSignature digitalSignature) {
        this.digitalSignature = digitalSignature;
    }
}
