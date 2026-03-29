// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

import net.lingala.zip4j.unzip.Unzip;
import net.lingala.zip4j.util.Zip4jUtil;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;
import java.util.ArrayList;

public class FileHeader
{
    private int signature;
    private int versionMadeBy;
    private int versionNeededToExtract;
    private byte[] generalPurposeFlag;
    private int compressionMethod;
    private int lastModFileTime;
    private long crc32;
    private byte[] crcBuff;
    private long compressedSize;
    private long uncompressedSize;
    private int fileNameLength;
    private int extraFieldLength;
    private int fileCommentLength;
    private int diskNumberStart;
    private byte[] internalFileAttr;
    private byte[] externalFileAttr;
    private long offsetLocalHeader;
    private String fileName;
    private String fileComment;
    private boolean isDirectory;
    private boolean isEncrypted;
    private int encryptionMethod;
    private char[] password;
    private boolean dataDescriptorExists;
    private Zip64ExtendedInfo zip64ExtendedInfo;
    private AESExtraDataRecord aesExtraDataRecord;
    private ArrayList extraDataRecords;
    private boolean fileNameUTF8Encoded;
    
    public FileHeader() {
        this.encryptionMethod = -1;
        this.crc32 = 0L;
        this.uncompressedSize = 0L;
    }
    
    public int getSignature() {
        return this.signature;
    }
    
    public void setSignature(final int signature) {
        this.signature = signature;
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
    
    public byte[] getGeneralPurposeFlag() {
        return this.generalPurposeFlag;
    }
    
    public void setGeneralPurposeFlag(final byte[] generalPurposeFlag) {
        this.generalPurposeFlag = generalPurposeFlag;
    }
    
    public int getCompressionMethod() {
        return this.compressionMethod;
    }
    
    public void setCompressionMethod(final int compressionMethod) {
        this.compressionMethod = compressionMethod;
    }
    
    public int getLastModFileTime() {
        return this.lastModFileTime;
    }
    
    public void setLastModFileTime(final int lastModFileTime) {
        this.lastModFileTime = lastModFileTime;
    }
    
    public long getCrc32() {
        return this.crc32 & 0xFFFFFFFFL;
    }
    
    public void setCrc32(final long crc32) {
        this.crc32 = crc32;
    }
    
    public long getCompressedSize() {
        return this.compressedSize;
    }
    
    public void setCompressedSize(final long compressedSize) {
        this.compressedSize = compressedSize;
    }
    
    public long getUncompressedSize() {
        return this.uncompressedSize;
    }
    
    public void setUncompressedSize(final long uncompressedSize) {
        this.uncompressedSize = uncompressedSize;
    }
    
    public int getFileNameLength() {
        return this.fileNameLength;
    }
    
    public void setFileNameLength(final int fileNameLength) {
        this.fileNameLength = fileNameLength;
    }
    
    public int getExtraFieldLength() {
        return this.extraFieldLength;
    }
    
    public void setExtraFieldLength(final int extraFieldLength) {
        this.extraFieldLength = extraFieldLength;
    }
    
    public int getFileCommentLength() {
        return this.fileCommentLength;
    }
    
    public void setFileCommentLength(final int fileCommentLength) {
        this.fileCommentLength = fileCommentLength;
    }
    
    public int getDiskNumberStart() {
        return this.diskNumberStart;
    }
    
    public void setDiskNumberStart(final int diskNumberStart) {
        this.diskNumberStart = diskNumberStart;
    }
    
    public byte[] getInternalFileAttr() {
        return this.internalFileAttr;
    }
    
    public void setInternalFileAttr(final byte[] internalFileAttr) {
        this.internalFileAttr = internalFileAttr;
    }
    
    public byte[] getExternalFileAttr() {
        return this.externalFileAttr;
    }
    
    public void setExternalFileAttr(final byte[] externalFileAttr) {
        this.externalFileAttr = externalFileAttr;
    }
    
    public long getOffsetLocalHeader() {
        return this.offsetLocalHeader;
    }
    
    public void setOffsetLocalHeader(final long offsetLocalHeader) {
        this.offsetLocalHeader = offsetLocalHeader;
    }
    
    public String getFileName() {
        return this.fileName;
    }
    
    public void setFileName(final String fileName) {
        this.fileName = fileName;
    }
    
    public String getFileComment() {
        return this.fileComment;
    }
    
    public void setFileComment(final String fileComment) {
        this.fileComment = fileComment;
    }
    
    public boolean isDirectory() {
        return this.isDirectory;
    }
    
    public void setDirectory(final boolean isDirectory) {
        this.isDirectory = isDirectory;
    }
    
    public void extractFile(final ZipModel zipModel, final String outPath, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        this.extractFile(zipModel, outPath, null, progressMonitor, runInThread);
    }
    
    public void extractFile(final ZipModel zipModel, final String outPath, final UnzipParameters unzipParameters, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        this.extractFile(zipModel, outPath, unzipParameters, null, progressMonitor, runInThread);
    }
    
    public void extractFile(final ZipModel zipModel, final String outPath, final UnzipParameters unzipParameters, final String newFileName, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("input zipModel is null");
        }
        if (!Zip4jUtil.checkOutputFolder(outPath)) {
            throw new ZipException("Invalid output path");
        }
        if (this == null) {
            throw new ZipException("invalid file header");
        }
        final Unzip unzip = new Unzip(zipModel);
        unzip.extractFile(this, outPath, unzipParameters, newFileName, progressMonitor, runInThread);
    }
    
    public boolean isEncrypted() {
        return this.isEncrypted;
    }
    
    public void setEncrypted(final boolean isEncrypted) {
        this.isEncrypted = isEncrypted;
    }
    
    public int getEncryptionMethod() {
        return this.encryptionMethod;
    }
    
    public void setEncryptionMethod(final int encryptionMethod) {
        this.encryptionMethod = encryptionMethod;
    }
    
    public char[] getPassword() {
        return this.password;
    }
    
    public void setPassword(final char[] password) {
        this.password = password;
    }
    
    public byte[] getCrcBuff() {
        return this.crcBuff;
    }
    
    public void setCrcBuff(final byte[] crcBuff) {
        this.crcBuff = crcBuff;
    }
    
    public ArrayList getExtraDataRecords() {
        return this.extraDataRecords;
    }
    
    public void setExtraDataRecords(final ArrayList extraDataRecords) {
        this.extraDataRecords = extraDataRecords;
    }
    
    public boolean isDataDescriptorExists() {
        return this.dataDescriptorExists;
    }
    
    public void setDataDescriptorExists(final boolean dataDescriptorExists) {
        this.dataDescriptorExists = dataDescriptorExists;
    }
    
    public Zip64ExtendedInfo getZip64ExtendedInfo() {
        return this.zip64ExtendedInfo;
    }
    
    public void setZip64ExtendedInfo(final Zip64ExtendedInfo zip64ExtendedInfo) {
        this.zip64ExtendedInfo = zip64ExtendedInfo;
    }
    
    public AESExtraDataRecord getAesExtraDataRecord() {
        return this.aesExtraDataRecord;
    }
    
    public void setAesExtraDataRecord(final AESExtraDataRecord aesExtraDataRecord) {
        this.aesExtraDataRecord = aesExtraDataRecord;
    }
    
    public boolean isFileNameUTF8Encoded() {
        return this.fileNameUTF8Encoded;
    }
    
    public void setFileNameUTF8Encoded(final boolean fileNameUTF8Encoded) {
        this.fileNameUTF8Encoded = fileNameUTF8Encoded;
    }
}
