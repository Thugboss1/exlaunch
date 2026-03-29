// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

public class UnzipParameters
{
    private boolean ignoreReadOnlyFileAttribute;
    private boolean ignoreHiddenFileAttribute;
    private boolean ignoreArchiveFileAttribute;
    private boolean ignoreSystemFileAttribute;
    private boolean ignoreAllFileAttributes;
    private boolean ignoreDateTimeAttributes;
    
    public boolean isIgnoreReadOnlyFileAttribute() {
        return this.ignoreReadOnlyFileAttribute;
    }
    
    public void setIgnoreReadOnlyFileAttribute(final boolean ignoreReadOnlyFileAttribute) {
        this.ignoreReadOnlyFileAttribute = ignoreReadOnlyFileAttribute;
    }
    
    public boolean isIgnoreHiddenFileAttribute() {
        return this.ignoreHiddenFileAttribute;
    }
    
    public void setIgnoreHiddenFileAttribute(final boolean ignoreHiddenFileAttribute) {
        this.ignoreHiddenFileAttribute = ignoreHiddenFileAttribute;
    }
    
    public boolean isIgnoreArchiveFileAttribute() {
        return this.ignoreArchiveFileAttribute;
    }
    
    public void setIgnoreArchiveFileAttribute(final boolean ignoreArchiveFileAttribute) {
        this.ignoreArchiveFileAttribute = ignoreArchiveFileAttribute;
    }
    
    public boolean isIgnoreSystemFileAttribute() {
        return this.ignoreSystemFileAttribute;
    }
    
    public void setIgnoreSystemFileAttribute(final boolean ignoreSystemFileAttribute) {
        this.ignoreSystemFileAttribute = ignoreSystemFileAttribute;
    }
    
    public boolean isIgnoreAllFileAttributes() {
        return this.ignoreAllFileAttributes;
    }
    
    public void setIgnoreAllFileAttributes(final boolean ignoreAllFileAttributes) {
        this.ignoreAllFileAttributes = ignoreAllFileAttributes;
    }
    
    public boolean isIgnoreDateTimeAttributes() {
        return this.ignoreDateTimeAttributes;
    }
    
    public void setIgnoreDateTimeAttributes(final boolean ignoreDateTimeAttributes) {
        this.ignoreDateTimeAttributes = ignoreDateTimeAttributes;
    }
}
