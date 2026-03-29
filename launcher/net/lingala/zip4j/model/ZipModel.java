// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

import java.util.List;

public class ZipModel implements Cloneable
{
    private List localFileHeaderList;
    private List dataDescriptorList;
    private ArchiveExtraDataRecord archiveExtraDataRecord;
    private CentralDirectory centralDirectory;
    private EndCentralDirRecord endCentralDirRecord;
    private Zip64EndCentralDirLocator zip64EndCentralDirLocator;
    private Zip64EndCentralDirRecord zip64EndCentralDirRecord;
    private boolean splitArchive;
    private long splitLength;
    private String zipFile;
    private boolean isZip64Format;
    private boolean isNestedZipFile;
    private long start;
    private long end;
    private String fileNameCharset;
    
    public ZipModel() {
        this.splitLength = -1L;
    }
    
    public List getLocalFileHeaderList() {
        return this.localFileHeaderList;
    }
    
    public void setLocalFileHeaderList(final List localFileHeaderList) {
        this.localFileHeaderList = localFileHeaderList;
    }
    
    public List getDataDescriptorList() {
        return this.dataDescriptorList;
    }
    
    public void setDataDescriptorList(final List dataDescriptorList) {
        this.dataDescriptorList = dataDescriptorList;
    }
    
    public CentralDirectory getCentralDirectory() {
        return this.centralDirectory;
    }
    
    public void setCentralDirectory(final CentralDirectory centralDirectory) {
        this.centralDirectory = centralDirectory;
    }
    
    public EndCentralDirRecord getEndCentralDirRecord() {
        return this.endCentralDirRecord;
    }
    
    public void setEndCentralDirRecord(final EndCentralDirRecord endCentralDirRecord) {
        this.endCentralDirRecord = endCentralDirRecord;
    }
    
    public ArchiveExtraDataRecord getArchiveExtraDataRecord() {
        return this.archiveExtraDataRecord;
    }
    
    public void setArchiveExtraDataRecord(final ArchiveExtraDataRecord archiveExtraDataRecord) {
        this.archiveExtraDataRecord = archiveExtraDataRecord;
    }
    
    public boolean isSplitArchive() {
        return this.splitArchive;
    }
    
    public void setSplitArchive(final boolean splitArchive) {
        this.splitArchive = splitArchive;
    }
    
    public String getZipFile() {
        return this.zipFile;
    }
    
    public void setZipFile(final String zipFile) {
        this.zipFile = zipFile;
    }
    
    public Zip64EndCentralDirLocator getZip64EndCentralDirLocator() {
        return this.zip64EndCentralDirLocator;
    }
    
    public void setZip64EndCentralDirLocator(final Zip64EndCentralDirLocator zip64EndCentralDirLocator) {
        this.zip64EndCentralDirLocator = zip64EndCentralDirLocator;
    }
    
    public Zip64EndCentralDirRecord getZip64EndCentralDirRecord() {
        return this.zip64EndCentralDirRecord;
    }
    
    public void setZip64EndCentralDirRecord(final Zip64EndCentralDirRecord zip64EndCentralDirRecord) {
        this.zip64EndCentralDirRecord = zip64EndCentralDirRecord;
    }
    
    public boolean isZip64Format() {
        return this.isZip64Format;
    }
    
    public void setZip64Format(final boolean isZip64Format) {
        this.isZip64Format = isZip64Format;
    }
    
    public boolean isNestedZipFile() {
        return this.isNestedZipFile;
    }
    
    public void setNestedZipFile(final boolean isNestedZipFile) {
        this.isNestedZipFile = isNestedZipFile;
    }
    
    public long getStart() {
        return this.start;
    }
    
    public void setStart(final long start) {
        this.start = start;
    }
    
    public long getEnd() {
        return this.end;
    }
    
    public void setEnd(final long end) {
        this.end = end;
    }
    
    public long getSplitLength() {
        return this.splitLength;
    }
    
    public void setSplitLength(final long splitLength) {
        this.splitLength = splitLength;
    }
    
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    public String getFileNameCharset() {
        return this.fileNameCharset;
    }
    
    public void setFileNameCharset(final String fileNameCharset) {
        this.fileNameCharset = fileNameCharset;
    }
}
