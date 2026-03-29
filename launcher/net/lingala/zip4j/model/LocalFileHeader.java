// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

import java.util.ArrayList;

public class LocalFileHeader
{
    private int signature;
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
    private String fileName;
    private byte[] extraField;
    private long offsetStartOfData;
    private boolean isEncrypted;
    private int encryptionMethod;
    private char[] password;
    private ArrayList extraDataRecords;
    private Zip64ExtendedInfo zip64ExtendedInfo;
    private AESExtraDataRecord aesExtraDataRecord;
    private boolean dataDescriptorExists;
    private boolean writeComprSizeInZip64ExtraRecord;
    private boolean fileNameUTF8Encoded;
    
    public LocalFileHeader() {
        this.encryptionMethod = -1;
        this.writeComprSizeInZip64ExtraRecord = false;
        this.crc32 = 0L;
        this.uncompressedSize = 0L;
    }
    
    public int getSignature() {
        return this.signature;
    }
    
    public void setSignature(final int signature) {
        this.signature = signature;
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
        return this.crc32;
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
    
    public String getFileName() {
        return this.fileName;
    }
    
    public void setFileName(final String fileName) {
        this.fileName = fileName;
    }
    
    public byte[] getExtraField() {
        return this.extraField;
    }
    
    public void setExtraField(final byte[] extraField) {
        this.extraField = extraField;
    }
    
    public long getOffsetStartOfData() {
        return this.offsetStartOfData;
    }
    
    public void setOffsetStartOfData(final long offsetStartOfData) {
        this.offsetStartOfData = offsetStartOfData;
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
    
    public byte[] getCrcBuff() {
        return this.crcBuff;
    }
    
    public void setCrcBuff(final byte[] crcBuff) {
        this.crcBuff = crcBuff;
    }
    
    public char[] getPassword() {
        return this.password;
    }
    
    public void setPassword(final char[] password) {
        this.password = password;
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
    
    public boolean isWriteComprSizeInZip64ExtraRecord() {
        return this.writeComprSizeInZip64ExtraRecord;
    }
    
    public void setWriteComprSizeInZip64ExtraRecord(final boolean writeComprSizeInZip64ExtraRecord) {
        this.writeComprSizeInZip64ExtraRecord = writeComprSizeInZip64ExtraRecord;
    }
    
    public boolean isFileNameUTF8Encoded() {
        return this.fileNameUTF8Encoded;
    }
    
    public void setFileNameUTF8Encoded(final boolean fileNameUTF8Encoded) {
        this.fileNameUTF8Encoded = fileNameUTF8Encoded;
    }
}
