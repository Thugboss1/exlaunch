// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.core;

import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.model.Zip64ExtendedInfo;
import net.lingala.zip4j.model.Zip64EndCentralDirRecord;
import net.lingala.zip4j.model.Zip64EndCentralDirLocator;
import net.lingala.zip4j.model.ExtraDataRecord;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.DigitalSignature;
import net.lingala.zip4j.util.Zip4jUtil;
import net.lingala.zip4j.model.FileHeader;
import java.util.ArrayList;
import net.lingala.zip4j.model.CentralDirectory;
import java.io.IOException;
import java.io.DataInput;
import net.lingala.zip4j.util.Raw;
import net.lingala.zip4j.model.EndCentralDirRecord;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipModel;
import java.io.RandomAccessFile;

public class HeaderReader
{
    private RandomAccessFile zip4jRaf;
    private ZipModel zipModel;
    
    public HeaderReader(final RandomAccessFile zip4jRaf) {
        this.zip4jRaf = null;
        this.zip4jRaf = zip4jRaf;
    }
    
    public ZipModel readAllHeaders() throws ZipException {
        return this.readAllHeaders(null);
    }
    
    public ZipModel readAllHeaders(final String fileNameCharset) throws ZipException {
        (this.zipModel = new ZipModel()).setFileNameCharset(fileNameCharset);
        this.zipModel.setEndCentralDirRecord(this.readEndOfCentralDirectoryRecord());
        this.zipModel.setZip64EndCentralDirLocator(this.readZip64EndCentralDirLocator());
        if (this.zipModel.isZip64Format()) {
            this.zipModel.setZip64EndCentralDirRecord(this.readZip64EndCentralDirRec());
            if (this.zipModel.getZip64EndCentralDirRecord() != null && this.zipModel.getZip64EndCentralDirRecord().getNoOfThisDisk() > 0) {
                this.zipModel.setSplitArchive(true);
            }
            else {
                this.zipModel.setSplitArchive(false);
            }
        }
        this.zipModel.setCentralDirectory(this.readCentralDirectory());
        return this.zipModel;
    }
    
    private EndCentralDirRecord readEndOfCentralDirectoryRecord() throws ZipException {
        if (this.zip4jRaf == null) {
            throw new ZipException("random access file was null", 3);
        }
        try {
            final byte[] ebs = new byte[4];
            long pos = this.zip4jRaf.length() - 22L;
            final EndCentralDirRecord endCentralDirRecord = new EndCentralDirRecord();
            int counter = 0;
            do {
                this.zip4jRaf.seek(pos--);
                ++counter;
            } while (Raw.readLeInt(this.zip4jRaf, ebs) != 101010256L && counter <= 3000);
            if (Raw.readIntLittleEndian(ebs, 0) != 101010256L) {
                throw new ZipException("zip headers not found. probably not a zip file");
            }
            final byte[] intBuff = new byte[4];
            final byte[] shortBuff = new byte[2];
            endCentralDirRecord.setSignature(101010256L);
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            endCentralDirRecord.setNoOfThisDisk(Raw.readShortLittleEndian(shortBuff, 0));
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            endCentralDirRecord.setNoOfThisDiskStartOfCentralDir(Raw.readShortLittleEndian(shortBuff, 0));
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            endCentralDirRecord.setTotNoOfEntriesInCentralDirOnThisDisk(Raw.readShortLittleEndian(shortBuff, 0));
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            endCentralDirRecord.setTotNoOfEntriesInCentralDir(Raw.readShortLittleEndian(shortBuff, 0));
            this.readIntoBuff(this.zip4jRaf, intBuff);
            endCentralDirRecord.setSizeOfCentralDir(Raw.readIntLittleEndian(intBuff, 0));
            this.readIntoBuff(this.zip4jRaf, intBuff);
            final byte[] longBuff = this.getLongByteFromIntByte(intBuff);
            endCentralDirRecord.setOffsetOfStartOfCentralDir(Raw.readLongLittleEndian(longBuff, 0));
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            final int commentLength = Raw.readShortLittleEndian(shortBuff, 0);
            endCentralDirRecord.setCommentLength(commentLength);
            if (commentLength > 0) {
                final byte[] commentBuf = new byte[commentLength];
                this.readIntoBuff(this.zip4jRaf, commentBuf);
                endCentralDirRecord.setComment(new String(commentBuf));
                endCentralDirRecord.setCommentBytes(commentBuf);
            }
            else {
                endCentralDirRecord.setComment(null);
            }
            final int diskNumber = endCentralDirRecord.getNoOfThisDisk();
            if (diskNumber > 0) {
                this.zipModel.setSplitArchive(true);
            }
            else {
                this.zipModel.setSplitArchive(false);
            }
            return endCentralDirRecord;
        }
        catch (final IOException e) {
            throw new ZipException("Probably not a zip file or a corrupted zip file", e, 4);
        }
    }
    
    private CentralDirectory readCentralDirectory() throws ZipException {
        if (this.zip4jRaf == null) {
            throw new ZipException("random access file was null", 3);
        }
        if (this.zipModel.getEndCentralDirRecord() == null) {
            throw new ZipException("EndCentralRecord was null, maybe a corrupt zip file");
        }
        try {
            final CentralDirectory centralDirectory = new CentralDirectory();
            final ArrayList fileHeaderList = new ArrayList();
            final EndCentralDirRecord endCentralDirRecord = this.zipModel.getEndCentralDirRecord();
            long offSetStartCentralDir = endCentralDirRecord.getOffsetOfStartOfCentralDir();
            int centralDirEntryCount = endCentralDirRecord.getTotNoOfEntriesInCentralDir();
            if (this.zipModel.isZip64Format()) {
                offSetStartCentralDir = this.zipModel.getZip64EndCentralDirRecord().getOffsetStartCenDirWRTStartDiskNo();
                centralDirEntryCount = (int)this.zipModel.getZip64EndCentralDirRecord().getTotNoOfEntriesInCentralDir();
            }
            this.zip4jRaf.seek(offSetStartCentralDir);
            final byte[] intBuff = new byte[4];
            final byte[] shortBuff = new byte[2];
            byte[] longBuff = new byte[8];
            for (int i = 0; i < centralDirEntryCount; ++i) {
                final FileHeader fileHeader = new FileHeader();
                this.readIntoBuff(this.zip4jRaf, intBuff);
                final int signature = Raw.readIntLittleEndian(intBuff, 0);
                if (signature != 33639248L) {
                    throw new ZipException("Expected central directory entry not found (#" + (i + 1) + ")");
                }
                fileHeader.setSignature(signature);
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                fileHeader.setVersionMadeBy(Raw.readShortLittleEndian(shortBuff, 0));
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                fileHeader.setVersionNeededToExtract(Raw.readShortLittleEndian(shortBuff, 0));
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                fileHeader.setFileNameUTF8Encoded((Raw.readShortLittleEndian(shortBuff, 0) & 0x800) != 0x0);
                final int firstByte = shortBuff[0];
                final int result = firstByte & 0x1;
                if (result != 0) {
                    fileHeader.setEncrypted(true);
                }
                fileHeader.setGeneralPurposeFlag(shortBuff.clone());
                fileHeader.setDataDescriptorExists(firstByte >> 3 == 1);
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                fileHeader.setCompressionMethod(Raw.readShortLittleEndian(shortBuff, 0));
                this.readIntoBuff(this.zip4jRaf, intBuff);
                fileHeader.setLastModFileTime(Raw.readIntLittleEndian(intBuff, 0));
                this.readIntoBuff(this.zip4jRaf, intBuff);
                fileHeader.setCrc32(Raw.readIntLittleEndian(intBuff, 0));
                fileHeader.setCrcBuff(intBuff.clone());
                this.readIntoBuff(this.zip4jRaf, intBuff);
                longBuff = this.getLongByteFromIntByte(intBuff);
                fileHeader.setCompressedSize(Raw.readLongLittleEndian(longBuff, 0));
                this.readIntoBuff(this.zip4jRaf, intBuff);
                longBuff = this.getLongByteFromIntByte(intBuff);
                fileHeader.setUncompressedSize(Raw.readLongLittleEndian(longBuff, 0));
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                final int fileNameLength = Raw.readShortLittleEndian(shortBuff, 0);
                fileHeader.setFileNameLength(fileNameLength);
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                final int extraFieldLength = Raw.readShortLittleEndian(shortBuff, 0);
                fileHeader.setExtraFieldLength(extraFieldLength);
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                final int fileCommentLength = Raw.readShortLittleEndian(shortBuff, 0);
                fileHeader.setFileComment(new String(shortBuff));
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                fileHeader.setDiskNumberStart(Raw.readShortLittleEndian(shortBuff, 0));
                this.readIntoBuff(this.zip4jRaf, shortBuff);
                fileHeader.setInternalFileAttr(shortBuff.clone());
                this.readIntoBuff(this.zip4jRaf, intBuff);
                fileHeader.setExternalFileAttr(intBuff.clone());
                this.readIntoBuff(this.zip4jRaf, intBuff);
                longBuff = this.getLongByteFromIntByte(intBuff);
                fileHeader.setOffsetLocalHeader(Raw.readLongLittleEndian(longBuff, 0) & 0xFFFFFFFFL);
                if (fileNameLength > 0) {
                    final byte[] fileNameBuf = new byte[fileNameLength];
                    this.readIntoBuff(this.zip4jRaf, fileNameBuf);
                    String fileName = null;
                    if (Zip4jUtil.isStringNotNullAndNotEmpty(this.zipModel.getFileNameCharset())) {
                        fileName = new String(fileNameBuf, this.zipModel.getFileNameCharset());
                    }
                    else {
                        fileName = Zip4jUtil.decodeFileName(fileNameBuf, fileHeader.isFileNameUTF8Encoded());
                    }
                    if (fileName == null) {
                        throw new ZipException("fileName is null when reading central directory");
                    }
                    if (fileName.indexOf(":" + System.getProperty("file.separator")) >= 0) {
                        fileName = fileName.substring(fileName.indexOf(":" + System.getProperty("file.separator")) + 2);
                    }
                    fileHeader.setFileName(fileName);
                    fileHeader.setDirectory(fileName.endsWith("/") || fileName.endsWith("\\"));
                }
                else {
                    fileHeader.setFileName(null);
                }
                this.readAndSaveExtraDataRecord(fileHeader);
                this.readAndSaveZip64ExtendedInfo(fileHeader);
                this.readAndSaveAESExtraDataRecord(fileHeader);
                if (fileCommentLength > 0) {
                    final byte[] fileCommentBuf = new byte[fileCommentLength];
                    this.readIntoBuff(this.zip4jRaf, fileCommentBuf);
                    fileHeader.setFileComment(new String(fileCommentBuf));
                }
                fileHeaderList.add(fileHeader);
            }
            centralDirectory.setFileHeaders(fileHeaderList);
            final DigitalSignature digitalSignature = new DigitalSignature();
            this.readIntoBuff(this.zip4jRaf, intBuff);
            final int signature2 = Raw.readIntLittleEndian(intBuff, 0);
            if (signature2 != 84233040L) {
                return centralDirectory;
            }
            digitalSignature.setHeaderSignature(signature2);
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            final int sizeOfData = Raw.readShortLittleEndian(shortBuff, 0);
            digitalSignature.setSizeOfData(sizeOfData);
            if (sizeOfData > 0) {
                final byte[] sigDataBuf = new byte[sizeOfData];
                this.readIntoBuff(this.zip4jRaf, sigDataBuf);
                digitalSignature.setSignatureData(new String(sigDataBuf));
            }
            return centralDirectory;
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private void readAndSaveExtraDataRecord(final FileHeader fileHeader) throws ZipException {
        if (this.zip4jRaf == null) {
            throw new ZipException("invalid file handler when trying to read extra data record");
        }
        if (fileHeader == null) {
            throw new ZipException("file header is null");
        }
        final int extraFieldLength = fileHeader.getExtraFieldLength();
        if (extraFieldLength <= 0) {
            return;
        }
        fileHeader.setExtraDataRecords(this.readExtraDataRecords(extraFieldLength));
    }
    
    private void readAndSaveExtraDataRecord(final LocalFileHeader localFileHeader) throws ZipException {
        if (this.zip4jRaf == null) {
            throw new ZipException("invalid file handler when trying to read extra data record");
        }
        if (localFileHeader == null) {
            throw new ZipException("file header is null");
        }
        final int extraFieldLength = localFileHeader.getExtraFieldLength();
        if (extraFieldLength <= 0) {
            return;
        }
        localFileHeader.setExtraDataRecords(this.readExtraDataRecords(extraFieldLength));
    }
    
    private ArrayList readExtraDataRecords(final int extraFieldLength) throws ZipException {
        if (extraFieldLength <= 0) {
            return null;
        }
        try {
            final byte[] extraFieldBuf = new byte[extraFieldLength];
            this.zip4jRaf.read(extraFieldBuf);
            int counter = 0;
            final ArrayList extraDataList = new ArrayList();
            while (counter < extraFieldLength) {
                final ExtraDataRecord extraDataRecord = new ExtraDataRecord();
                final int header = Raw.readShortLittleEndian(extraFieldBuf, counter);
                extraDataRecord.setHeader(header);
                counter += 2;
                int sizeOfRec = Raw.readShortLittleEndian(extraFieldBuf, counter);
                if (2 + sizeOfRec > extraFieldLength) {
                    sizeOfRec = Raw.readShortBigEndian(extraFieldBuf, counter);
                    if (2 + sizeOfRec > extraFieldLength) {
                        break;
                    }
                }
                extraDataRecord.setSizeOfData(sizeOfRec);
                counter += 2;
                if (sizeOfRec > 0) {
                    final byte[] data = new byte[sizeOfRec];
                    System.arraycopy(extraFieldBuf, counter, data, 0, sizeOfRec);
                    extraDataRecord.setData(data);
                }
                counter += sizeOfRec;
                extraDataList.add(extraDataRecord);
            }
            if (extraDataList.size() > 0) {
                return extraDataList;
            }
            return null;
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private Zip64EndCentralDirLocator readZip64EndCentralDirLocator() throws ZipException {
        if (this.zip4jRaf == null) {
            throw new ZipException("invalid file handler when trying to read Zip64EndCentralDirLocator");
        }
        try {
            final Zip64EndCentralDirLocator zip64EndCentralDirLocator = new Zip64EndCentralDirLocator();
            this.setFilePointerToReadZip64EndCentralDirLoc();
            final byte[] intBuff = new byte[4];
            final byte[] longBuff = new byte[8];
            this.readIntoBuff(this.zip4jRaf, intBuff);
            final int signature = Raw.readIntLittleEndian(intBuff, 0);
            if (signature == 117853008L) {
                this.zipModel.setZip64Format(true);
                zip64EndCentralDirLocator.setSignature(signature);
                this.readIntoBuff(this.zip4jRaf, intBuff);
                zip64EndCentralDirLocator.setNoOfDiskStartOfZip64EndOfCentralDirRec(Raw.readIntLittleEndian(intBuff, 0));
                this.readIntoBuff(this.zip4jRaf, longBuff);
                zip64EndCentralDirLocator.setOffsetZip64EndOfCentralDirRec(Raw.readLongLittleEndian(longBuff, 0));
                this.readIntoBuff(this.zip4jRaf, intBuff);
                zip64EndCentralDirLocator.setTotNumberOfDiscs(Raw.readIntLittleEndian(intBuff, 0));
                return zip64EndCentralDirLocator;
            }
            this.zipModel.setZip64Format(false);
            return null;
        }
        catch (final Exception e) {
            throw new ZipException(e);
        }
    }
    
    private Zip64EndCentralDirRecord readZip64EndCentralDirRec() throws ZipException {
        if (this.zipModel.getZip64EndCentralDirLocator() == null) {
            throw new ZipException("invalid zip64 end of central directory locator");
        }
        final long offSetStartOfZip64CentralDir = this.zipModel.getZip64EndCentralDirLocator().getOffsetZip64EndOfCentralDirRec();
        if (offSetStartOfZip64CentralDir < 0L) {
            throw new ZipException("invalid offset for start of end of central directory record");
        }
        try {
            this.zip4jRaf.seek(offSetStartOfZip64CentralDir);
            final Zip64EndCentralDirRecord zip64EndCentralDirRecord = new Zip64EndCentralDirRecord();
            final byte[] shortBuff = new byte[2];
            final byte[] intBuff = new byte[4];
            final byte[] longBuff = new byte[8];
            this.readIntoBuff(this.zip4jRaf, intBuff);
            final int signature = Raw.readIntLittleEndian(intBuff, 0);
            if (signature != 101075792L) {
                throw new ZipException("invalid signature for zip64 end of central directory record");
            }
            zip64EndCentralDirRecord.setSignature(signature);
            this.readIntoBuff(this.zip4jRaf, longBuff);
            zip64EndCentralDirRecord.setSizeOfZip64EndCentralDirRec(Raw.readLongLittleEndian(longBuff, 0));
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            zip64EndCentralDirRecord.setVersionMadeBy(Raw.readShortLittleEndian(shortBuff, 0));
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            zip64EndCentralDirRecord.setVersionNeededToExtract(Raw.readShortLittleEndian(shortBuff, 0));
            this.readIntoBuff(this.zip4jRaf, intBuff);
            zip64EndCentralDirRecord.setNoOfThisDisk(Raw.readIntLittleEndian(intBuff, 0));
            this.readIntoBuff(this.zip4jRaf, intBuff);
            zip64EndCentralDirRecord.setNoOfThisDiskStartOfCentralDir(Raw.readIntLittleEndian(intBuff, 0));
            this.readIntoBuff(this.zip4jRaf, longBuff);
            zip64EndCentralDirRecord.setTotNoOfEntriesInCentralDirOnThisDisk(Raw.readLongLittleEndian(longBuff, 0));
            this.readIntoBuff(this.zip4jRaf, longBuff);
            zip64EndCentralDirRecord.setTotNoOfEntriesInCentralDir(Raw.readLongLittleEndian(longBuff, 0));
            this.readIntoBuff(this.zip4jRaf, longBuff);
            zip64EndCentralDirRecord.setSizeOfCentralDir(Raw.readLongLittleEndian(longBuff, 0));
            this.readIntoBuff(this.zip4jRaf, longBuff);
            zip64EndCentralDirRecord.setOffsetStartCenDirWRTStartDiskNo(Raw.readLongLittleEndian(longBuff, 0));
            final long extDataSecSize = zip64EndCentralDirRecord.getSizeOfZip64EndCentralDirRec() - 44L;
            if (extDataSecSize > 0L) {
                final byte[] extDataSecRecBuf = new byte[(int)extDataSecSize];
                this.readIntoBuff(this.zip4jRaf, extDataSecRecBuf);
                zip64EndCentralDirRecord.setExtensibleDataSector(extDataSecRecBuf);
            }
            return zip64EndCentralDirRecord;
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private void readAndSaveZip64ExtendedInfo(final FileHeader fileHeader) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (fileHeader.getExtraDataRecords() == null || fileHeader.getExtraDataRecords().size() <= 0) {
            return;
        }
        final Zip64ExtendedInfo zip64ExtendedInfo = this.readZip64ExtendedInfo(fileHeader.getExtraDataRecords(), fileHeader.getUncompressedSize(), fileHeader.getCompressedSize(), fileHeader.getOffsetLocalHeader(), fileHeader.getDiskNumberStart());
        if (zip64ExtendedInfo != null) {
            fileHeader.setZip64ExtendedInfo(zip64ExtendedInfo);
            if (zip64ExtendedInfo.getUnCompressedSize() != -1L) {
                fileHeader.setUncompressedSize(zip64ExtendedInfo.getUnCompressedSize());
            }
            if (zip64ExtendedInfo.getCompressedSize() != -1L) {
                fileHeader.setCompressedSize(zip64ExtendedInfo.getCompressedSize());
            }
            if (zip64ExtendedInfo.getOffsetLocalHeader() != -1L) {
                fileHeader.setOffsetLocalHeader(zip64ExtendedInfo.getOffsetLocalHeader());
            }
            if (zip64ExtendedInfo.getDiskNumberStart() != -1) {
                fileHeader.setDiskNumberStart(zip64ExtendedInfo.getDiskNumberStart());
            }
        }
    }
    
    private void readAndSaveZip64ExtendedInfo(final LocalFileHeader localFileHeader) throws ZipException {
        if (localFileHeader == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (localFileHeader.getExtraDataRecords() == null || localFileHeader.getExtraDataRecords().size() <= 0) {
            return;
        }
        final Zip64ExtendedInfo zip64ExtendedInfo = this.readZip64ExtendedInfo(localFileHeader.getExtraDataRecords(), localFileHeader.getUncompressedSize(), localFileHeader.getCompressedSize(), -1L, -1);
        if (zip64ExtendedInfo != null) {
            localFileHeader.setZip64ExtendedInfo(zip64ExtendedInfo);
            if (zip64ExtendedInfo.getUnCompressedSize() != -1L) {
                localFileHeader.setUncompressedSize(zip64ExtendedInfo.getUnCompressedSize());
            }
            if (zip64ExtendedInfo.getCompressedSize() != -1L) {
                localFileHeader.setCompressedSize(zip64ExtendedInfo.getCompressedSize());
            }
        }
    }
    
    private Zip64ExtendedInfo readZip64ExtendedInfo(final ArrayList extraDataRecords, final long unCompressedSize, final long compressedSize, final long offsetLocalHeader, final int diskNumberStart) throws ZipException {
        for (int i = 0; i < extraDataRecords.size(); ++i) {
            final ExtraDataRecord extraDataRecord = extraDataRecords.get(i);
            if (extraDataRecord != null) {
                if (extraDataRecord.getHeader() == 1L) {
                    final Zip64ExtendedInfo zip64ExtendedInfo = new Zip64ExtendedInfo();
                    final byte[] byteBuff = extraDataRecord.getData();
                    if (extraDataRecord.getSizeOfData() <= 0) {
                        break;
                    }
                    final byte[] longByteBuff = new byte[8];
                    final byte[] intByteBuff = new byte[4];
                    int counter = 0;
                    boolean valueAdded = false;
                    if ((unCompressedSize & 0xFFFFL) == 0xFFFFL && counter < extraDataRecord.getSizeOfData()) {
                        System.arraycopy(byteBuff, counter, longByteBuff, 0, 8);
                        final long val = Raw.readLongLittleEndian(longByteBuff, 0);
                        zip64ExtendedInfo.setUnCompressedSize(val);
                        counter += 8;
                        valueAdded = true;
                    }
                    if ((compressedSize & 0xFFFFL) == 0xFFFFL && counter < extraDataRecord.getSizeOfData()) {
                        System.arraycopy(byteBuff, counter, longByteBuff, 0, 8);
                        final long val = Raw.readLongLittleEndian(longByteBuff, 0);
                        zip64ExtendedInfo.setCompressedSize(val);
                        counter += 8;
                        valueAdded = true;
                    }
                    if ((offsetLocalHeader & 0xFFFFL) == 0xFFFFL && counter < extraDataRecord.getSizeOfData()) {
                        System.arraycopy(byteBuff, counter, longByteBuff, 0, 8);
                        final long val = Raw.readLongLittleEndian(longByteBuff, 0);
                        zip64ExtendedInfo.setOffsetLocalHeader(val);
                        counter += 8;
                        valueAdded = true;
                    }
                    if ((diskNumberStart & 0xFFFF) == 0xFFFF && counter < extraDataRecord.getSizeOfData()) {
                        System.arraycopy(byteBuff, counter, intByteBuff, 0, 4);
                        final int val2 = Raw.readIntLittleEndian(intByteBuff, 0);
                        zip64ExtendedInfo.setDiskNumberStart(val2);
                        counter += 8;
                        valueAdded = true;
                    }
                    if (valueAdded) {
                        return zip64ExtendedInfo;
                    }
                    break;
                }
            }
        }
        return null;
    }
    
    private void setFilePointerToReadZip64EndCentralDirLoc() throws ZipException {
        try {
            final byte[] ebs = new byte[4];
            long pos = this.zip4jRaf.length() - 22L;
            do {
                this.zip4jRaf.seek(pos--);
            } while (Raw.readLeInt(this.zip4jRaf, ebs) != 101010256L);
            this.zip4jRaf.seek(this.zip4jRaf.getFilePointer() - 4L - 4L - 8L - 4L - 4L);
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    public LocalFileHeader readLocalFileHeader(final FileHeader fileHeader) throws ZipException {
        if (fileHeader == null || this.zip4jRaf == null) {
            throw new ZipException("invalid read parameters for local header");
        }
        long locHdrOffset = fileHeader.getOffsetLocalHeader();
        if (fileHeader.getZip64ExtendedInfo() != null) {
            final Zip64ExtendedInfo zip64ExtendedInfo = fileHeader.getZip64ExtendedInfo();
            if (zip64ExtendedInfo.getOffsetLocalHeader() > 0L) {
                locHdrOffset = fileHeader.getOffsetLocalHeader();
            }
        }
        if (locHdrOffset < 0L) {
            throw new ZipException("invalid local header offset");
        }
        try {
            this.zip4jRaf.seek(locHdrOffset);
            int length = 0;
            final LocalFileHeader localFileHeader = new LocalFileHeader();
            final byte[] shortBuff = new byte[2];
            final byte[] intBuff = new byte[4];
            byte[] longBuff = new byte[8];
            this.readIntoBuff(this.zip4jRaf, intBuff);
            final int sig = Raw.readIntLittleEndian(intBuff, 0);
            if (sig != 67324752L) {
                throw new ZipException("invalid local header signature for file: " + fileHeader.getFileName());
            }
            localFileHeader.setSignature(sig);
            length += 4;
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            localFileHeader.setVersionNeededToExtract(Raw.readShortLittleEndian(shortBuff, 0));
            length += 2;
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            localFileHeader.setFileNameUTF8Encoded((Raw.readShortLittleEndian(shortBuff, 0) & 0x800) != 0x0);
            final int firstByte = shortBuff[0];
            final int result = firstByte & 0x1;
            if (result != 0) {
                localFileHeader.setEncrypted(true);
            }
            localFileHeader.setGeneralPurposeFlag(shortBuff);
            length += 2;
            final String binary = Integer.toBinaryString(firstByte);
            if (binary.length() >= 4) {
                localFileHeader.setDataDescriptorExists(binary.charAt(3) == '1');
            }
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            localFileHeader.setCompressionMethod(Raw.readShortLittleEndian(shortBuff, 0));
            length += 2;
            this.readIntoBuff(this.zip4jRaf, intBuff);
            localFileHeader.setLastModFileTime(Raw.readIntLittleEndian(intBuff, 0));
            length += 4;
            this.readIntoBuff(this.zip4jRaf, intBuff);
            localFileHeader.setCrc32(Raw.readIntLittleEndian(intBuff, 0));
            localFileHeader.setCrcBuff(intBuff.clone());
            length += 4;
            this.readIntoBuff(this.zip4jRaf, intBuff);
            longBuff = this.getLongByteFromIntByte(intBuff);
            localFileHeader.setCompressedSize(Raw.readLongLittleEndian(longBuff, 0));
            length += 4;
            this.readIntoBuff(this.zip4jRaf, intBuff);
            longBuff = this.getLongByteFromIntByte(intBuff);
            localFileHeader.setUncompressedSize(Raw.readLongLittleEndian(longBuff, 0));
            length += 4;
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            final int fileNameLength = Raw.readShortLittleEndian(shortBuff, 0);
            localFileHeader.setFileNameLength(fileNameLength);
            length += 2;
            this.readIntoBuff(this.zip4jRaf, shortBuff);
            final int extraFieldLength = Raw.readShortLittleEndian(shortBuff, 0);
            localFileHeader.setExtraFieldLength(extraFieldLength);
            length += 2;
            if (fileNameLength > 0) {
                final byte[] fileNameBuf = new byte[fileNameLength];
                this.readIntoBuff(this.zip4jRaf, fileNameBuf);
                String fileName = Zip4jUtil.decodeFileName(fileNameBuf, localFileHeader.isFileNameUTF8Encoded());
                if (fileName == null) {
                    throw new ZipException("file name is null, cannot assign file name to local file header");
                }
                if (fileName.indexOf(":" + System.getProperty("file.separator")) >= 0) {
                    fileName = fileName.substring(fileName.indexOf(":" + System.getProperty("file.separator")) + 2);
                }
                localFileHeader.setFileName(fileName);
                length += fileNameLength;
            }
            else {
                localFileHeader.setFileName(null);
            }
            this.readAndSaveExtraDataRecord(localFileHeader);
            length += extraFieldLength;
            localFileHeader.setOffsetStartOfData(locHdrOffset + length);
            localFileHeader.setPassword(fileHeader.getPassword());
            this.readAndSaveZip64ExtendedInfo(localFileHeader);
            this.readAndSaveAESExtraDataRecord(localFileHeader);
            if (localFileHeader.isEncrypted()) {
                if (localFileHeader.getEncryptionMethod() != 99) {
                    if ((firstByte & 0x40) == 0x40) {
                        localFileHeader.setEncryptionMethod(1);
                    }
                    else {
                        localFileHeader.setEncryptionMethod(0);
                    }
                }
            }
            if (localFileHeader.getCrc32() <= 0L) {
                localFileHeader.setCrc32(fileHeader.getCrc32());
                localFileHeader.setCrcBuff(fileHeader.getCrcBuff());
            }
            if (localFileHeader.getCompressedSize() <= 0L) {
                localFileHeader.setCompressedSize(fileHeader.getCompressedSize());
            }
            if (localFileHeader.getUncompressedSize() <= 0L) {
                localFileHeader.setUncompressedSize(fileHeader.getUncompressedSize());
            }
            return localFileHeader;
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private void readAndSaveAESExtraDataRecord(final FileHeader fileHeader) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (fileHeader.getExtraDataRecords() == null || fileHeader.getExtraDataRecords().size() <= 0) {
            return;
        }
        final AESExtraDataRecord aesExtraDataRecord = this.readAESExtraDataRecord(fileHeader.getExtraDataRecords());
        if (aesExtraDataRecord != null) {
            fileHeader.setAesExtraDataRecord(aesExtraDataRecord);
            fileHeader.setEncryptionMethod(99);
        }
    }
    
    private void readAndSaveAESExtraDataRecord(final LocalFileHeader localFileHeader) throws ZipException {
        if (localFileHeader == null) {
            throw new ZipException("file header is null in reading Zip64 Extended Info");
        }
        if (localFileHeader.getExtraDataRecords() == null || localFileHeader.getExtraDataRecords().size() <= 0) {
            return;
        }
        final AESExtraDataRecord aesExtraDataRecord = this.readAESExtraDataRecord(localFileHeader.getExtraDataRecords());
        if (aesExtraDataRecord != null) {
            localFileHeader.setAesExtraDataRecord(aesExtraDataRecord);
            localFileHeader.setEncryptionMethod(99);
        }
    }
    
    private AESExtraDataRecord readAESExtraDataRecord(final ArrayList extraDataRecords) throws ZipException {
        if (extraDataRecords == null) {
            return null;
        }
        for (int i = 0; i < extraDataRecords.size(); ++i) {
            final ExtraDataRecord extraDataRecord = extraDataRecords.get(i);
            if (extraDataRecord != null) {
                if (extraDataRecord.getHeader() == 39169L) {
                    if (extraDataRecord.getData() == null) {
                        throw new ZipException("corrput AES extra data records");
                    }
                    final AESExtraDataRecord aesExtraDataRecord = new AESExtraDataRecord();
                    aesExtraDataRecord.setSignature(39169L);
                    aesExtraDataRecord.setDataSize(extraDataRecord.getSizeOfData());
                    final byte[] aesData = extraDataRecord.getData();
                    aesExtraDataRecord.setVersionNumber(Raw.readShortLittleEndian(aesData, 0));
                    final byte[] vendorIDBytes = new byte[2];
                    System.arraycopy(aesData, 2, vendorIDBytes, 0, 2);
                    aesExtraDataRecord.setVendorID(new String(vendorIDBytes));
                    aesExtraDataRecord.setAesStrength(aesData[4] & 0xFF);
                    aesExtraDataRecord.setCompressionMethod(Raw.readShortLittleEndian(aesData, 5));
                    return aesExtraDataRecord;
                }
            }
        }
        return null;
    }
    
    private byte[] readIntoBuff(final RandomAccessFile zip4jRaf, final byte[] buf) throws ZipException {
        try {
            if (zip4jRaf.read(buf, 0, buf.length) != -1) {
                return buf;
            }
            throw new ZipException("unexpected end of file when reading short buff");
        }
        catch (final IOException e) {
            throw new ZipException("IOException when reading short buff", e);
        }
    }
    
    private byte[] getLongByteFromIntByte(final byte[] intByte) throws ZipException {
        if (intByte == null) {
            throw new ZipException("input parameter is null, cannot expand to 8 bytes");
        }
        if (intByte.length != 4) {
            throw new ZipException("invalid byte length, cannot expand to 8 bytes");
        }
        final byte[] longBuff = { intByte[0], intByte[1], intByte[2], intByte[3], 0, 0, 0, 0 };
        return longBuff;
    }
}
