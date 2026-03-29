// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.core;

import java.io.File;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.io.SplitOutputStream;
import net.lingala.zip4j.model.Zip64EndCentralDirLocator;
import net.lingala.zip4j.model.Zip64EndCentralDirRecord;
import java.io.IOException;
import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.util.Zip4jUtil;
import java.util.List;
import net.lingala.zip4j.util.Raw;
import java.util.ArrayList;
import net.lingala.zip4j.exception.ZipException;
import java.io.OutputStream;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.ZipModel;

public class HeaderWriter
{
    private final int ZIP64_EXTRA_BUF = 50;
    
    public int writeLocalFileHeader(final ZipModel zipModel, final LocalFileHeader localFileHeader, final OutputStream outputStream) throws ZipException {
        if (localFileHeader == null) {
            throw new ZipException("input parameters are null, cannot write local file header");
        }
        try {
            final ArrayList byteArrayList = new ArrayList();
            final byte[] shortByte = new byte[2];
            final byte[] intByte = new byte[4];
            final byte[] longByte = new byte[8];
            final byte[] emptyLongByte = { 0, 0, 0, 0, 0, 0, 0, 0 };
            Raw.writeIntLittleEndian(intByte, 0, localFileHeader.getSignature());
            this.copyByteArrayToArrayList(intByte, byteArrayList);
            Raw.writeShortLittleEndian(shortByte, 0, (short)localFileHeader.getVersionNeededToExtract());
            this.copyByteArrayToArrayList(shortByte, byteArrayList);
            this.copyByteArrayToArrayList(localFileHeader.getGeneralPurposeFlag(), byteArrayList);
            Raw.writeShortLittleEndian(shortByte, 0, (short)localFileHeader.getCompressionMethod());
            this.copyByteArrayToArrayList(shortByte, byteArrayList);
            final int dateTime = localFileHeader.getLastModFileTime();
            Raw.writeIntLittleEndian(intByte, 0, dateTime);
            this.copyByteArrayToArrayList(intByte, byteArrayList);
            Raw.writeIntLittleEndian(intByte, 0, (int)localFileHeader.getCrc32());
            this.copyByteArrayToArrayList(intByte, byteArrayList);
            boolean writingZip64Rec = false;
            final long uncompressedSize = localFileHeader.getUncompressedSize();
            if (uncompressedSize + 50L >= 4294967295L) {
                Raw.writeLongLittleEndian(longByte, 0, 4294967295L);
                System.arraycopy(longByte, 0, intByte, 0, 4);
                this.copyByteArrayToArrayList(intByte, byteArrayList);
                this.copyByteArrayToArrayList(intByte, byteArrayList);
                zipModel.setZip64Format(true);
                writingZip64Rec = true;
                localFileHeader.setWriteComprSizeInZip64ExtraRecord(true);
            }
            else {
                Raw.writeLongLittleEndian(longByte, 0, localFileHeader.getCompressedSize());
                System.arraycopy(longByte, 0, intByte, 0, 4);
                this.copyByteArrayToArrayList(intByte, byteArrayList);
                Raw.writeLongLittleEndian(longByte, 0, localFileHeader.getUncompressedSize());
                System.arraycopy(longByte, 0, intByte, 0, 4);
                this.copyByteArrayToArrayList(intByte, byteArrayList);
                localFileHeader.setWriteComprSizeInZip64ExtraRecord(false);
            }
            Raw.writeShortLittleEndian(shortByte, 0, (short)localFileHeader.getFileNameLength());
            this.copyByteArrayToArrayList(shortByte, byteArrayList);
            int extraFieldLength = 0;
            if (writingZip64Rec) {
                extraFieldLength += 20;
            }
            if (localFileHeader.getAesExtraDataRecord() != null) {
                extraFieldLength += 11;
            }
            Raw.writeShortLittleEndian(shortByte, 0, (short)extraFieldLength);
            this.copyByteArrayToArrayList(shortByte, byteArrayList);
            if (Zip4jUtil.isStringNotNullAndNotEmpty(zipModel.getFileNameCharset())) {
                final byte[] fileNameBytes = localFileHeader.getFileName().getBytes(zipModel.getFileNameCharset());
                this.copyByteArrayToArrayList(fileNameBytes, byteArrayList);
            }
            else {
                this.copyByteArrayToArrayList(Zip4jUtil.convertCharset(localFileHeader.getFileName()), byteArrayList);
            }
            if (writingZip64Rec) {
                Raw.writeShortLittleEndian(shortByte, 0, (short)1);
                this.copyByteArrayToArrayList(shortByte, byteArrayList);
                Raw.writeShortLittleEndian(shortByte, 0, (short)16);
                this.copyByteArrayToArrayList(shortByte, byteArrayList);
                Raw.writeLongLittleEndian(longByte, 0, localFileHeader.getUncompressedSize());
                this.copyByteArrayToArrayList(longByte, byteArrayList);
                this.copyByteArrayToArrayList(emptyLongByte, byteArrayList);
            }
            if (localFileHeader.getAesExtraDataRecord() != null) {
                final AESExtraDataRecord aesExtraDataRecord = localFileHeader.getAesExtraDataRecord();
                Raw.writeShortLittleEndian(shortByte, 0, (short)aesExtraDataRecord.getSignature());
                this.copyByteArrayToArrayList(shortByte, byteArrayList);
                Raw.writeShortLittleEndian(shortByte, 0, (short)aesExtraDataRecord.getDataSize());
                this.copyByteArrayToArrayList(shortByte, byteArrayList);
                Raw.writeShortLittleEndian(shortByte, 0, (short)aesExtraDataRecord.getVersionNumber());
                this.copyByteArrayToArrayList(shortByte, byteArrayList);
                this.copyByteArrayToArrayList(aesExtraDataRecord.getVendorID().getBytes(), byteArrayList);
                final byte[] aesStrengthBytes = { (byte)aesExtraDataRecord.getAesStrength() };
                this.copyByteArrayToArrayList(aesStrengthBytes, byteArrayList);
                Raw.writeShortLittleEndian(shortByte, 0, (short)aesExtraDataRecord.getCompressionMethod());
                this.copyByteArrayToArrayList(shortByte, byteArrayList);
            }
            final byte[] lhBytes = this.byteArrayListToByteArray(byteArrayList);
            outputStream.write(lhBytes);
            return lhBytes.length;
        }
        catch (final ZipException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    public int writeExtendedLocalHeader(final LocalFileHeader localFileHeader, final OutputStream outputStream) throws ZipException, IOException {
        if (localFileHeader == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot write extended local header");
        }
        final ArrayList byteArrayList = new ArrayList();
        final byte[] intByte = new byte[4];
        Raw.writeIntLittleEndian(intByte, 0, 134695760);
        this.copyByteArrayToArrayList(intByte, byteArrayList);
        Raw.writeIntLittleEndian(intByte, 0, (int)localFileHeader.getCrc32());
        this.copyByteArrayToArrayList(intByte, byteArrayList);
        long compressedSize = localFileHeader.getCompressedSize();
        if (compressedSize >= 2147483647L) {
            compressedSize = 2147483647L;
        }
        Raw.writeIntLittleEndian(intByte, 0, (int)compressedSize);
        this.copyByteArrayToArrayList(intByte, byteArrayList);
        long uncompressedSize = localFileHeader.getUncompressedSize();
        if (uncompressedSize >= 2147483647L) {
            uncompressedSize = 2147483647L;
        }
        Raw.writeIntLittleEndian(intByte, 0, (int)uncompressedSize);
        this.copyByteArrayToArrayList(intByte, byteArrayList);
        final byte[] extLocHdrBytes = this.byteArrayListToByteArray(byteArrayList);
        outputStream.write(extLocHdrBytes);
        return extLocHdrBytes.length;
    }
    
    public void finalizeZipFile(final ZipModel zipModel, final OutputStream outputStream) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot finalize zip file");
        }
        try {
            this.processHeaderData(zipModel, outputStream);
            final long offsetCentralDir = zipModel.getEndCentralDirRecord().getOffsetOfStartOfCentralDir();
            final List headerBytesList = new ArrayList();
            final int sizeOfCentralDir = this.writeCentralDirectory(zipModel, outputStream, headerBytesList);
            if (zipModel.isZip64Format()) {
                if (zipModel.getZip64EndCentralDirRecord() == null) {
                    zipModel.setZip64EndCentralDirRecord(new Zip64EndCentralDirRecord());
                }
                if (zipModel.getZip64EndCentralDirLocator() == null) {
                    zipModel.setZip64EndCentralDirLocator(new Zip64EndCentralDirLocator());
                }
                zipModel.getZip64EndCentralDirLocator().setOffsetZip64EndOfCentralDirRec(offsetCentralDir + sizeOfCentralDir);
                if (outputStream instanceof SplitOutputStream) {
                    zipModel.getZip64EndCentralDirLocator().setNoOfDiskStartOfZip64EndOfCentralDirRec(((SplitOutputStream)outputStream).getCurrSplitFileCounter());
                    zipModel.getZip64EndCentralDirLocator().setTotNumberOfDiscs(((SplitOutputStream)outputStream).getCurrSplitFileCounter() + 1);
                }
                else {
                    zipModel.getZip64EndCentralDirLocator().setNoOfDiskStartOfZip64EndOfCentralDirRec(0);
                    zipModel.getZip64EndCentralDirLocator().setTotNumberOfDiscs(1);
                }
                this.writeZip64EndOfCentralDirectoryRecord(zipModel, outputStream, sizeOfCentralDir, offsetCentralDir, headerBytesList);
                this.writeZip64EndOfCentralDirectoryLocator(zipModel, outputStream, headerBytesList);
            }
            this.writeEndOfCentralDirectoryRecord(zipModel, outputStream, sizeOfCentralDir, offsetCentralDir, headerBytesList);
            this.writeZipHeaderBytes(zipModel, outputStream, this.byteArrayListToByteArray(headerBytesList));
        }
        catch (final ZipException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    public void finalizeZipFileWithoutValidations(final ZipModel zipModel, final OutputStream outputStream) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot finalize zip file without validations");
        }
        try {
            final List headerBytesList = new ArrayList();
            final long offsetCentralDir = zipModel.getEndCentralDirRecord().getOffsetOfStartOfCentralDir();
            final int sizeOfCentralDir = this.writeCentralDirectory(zipModel, outputStream, headerBytesList);
            if (zipModel.isZip64Format()) {
                if (zipModel.getZip64EndCentralDirRecord() == null) {
                    zipModel.setZip64EndCentralDirRecord(new Zip64EndCentralDirRecord());
                }
                if (zipModel.getZip64EndCentralDirLocator() == null) {
                    zipModel.setZip64EndCentralDirLocator(new Zip64EndCentralDirLocator());
                }
                zipModel.getZip64EndCentralDirLocator().setOffsetZip64EndOfCentralDirRec(offsetCentralDir + sizeOfCentralDir);
                this.writeZip64EndOfCentralDirectoryRecord(zipModel, outputStream, sizeOfCentralDir, offsetCentralDir, headerBytesList);
                this.writeZip64EndOfCentralDirectoryLocator(zipModel, outputStream, headerBytesList);
            }
            this.writeEndOfCentralDirectoryRecord(zipModel, outputStream, sizeOfCentralDir, offsetCentralDir, headerBytesList);
            this.writeZipHeaderBytes(zipModel, outputStream, this.byteArrayListToByteArray(headerBytesList));
        }
        catch (final ZipException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private void writeZipHeaderBytes(final ZipModel zipModel, final OutputStream outputStream, final byte[] buff) throws ZipException {
        if (buff == null) {
            throw new ZipException("invalid buff to write as zip headers");
        }
        try {
            if (outputStream instanceof SplitOutputStream && ((SplitOutputStream)outputStream).checkBuffSizeAndStartNextSplitFile(buff.length)) {
                this.finalizeZipFile(zipModel, outputStream);
                return;
            }
            outputStream.write(buff);
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private void processHeaderData(final ZipModel zipModel, final OutputStream outputStream) throws ZipException {
        try {
            int currSplitFileCounter = 0;
            if (outputStream instanceof SplitOutputStream) {
                zipModel.getEndCentralDirRecord().setOffsetOfStartOfCentralDir(((SplitOutputStream)outputStream).getFilePointer());
                currSplitFileCounter = ((SplitOutputStream)outputStream).getCurrSplitFileCounter();
            }
            if (zipModel.isZip64Format()) {
                if (zipModel.getZip64EndCentralDirRecord() == null) {
                    zipModel.setZip64EndCentralDirRecord(new Zip64EndCentralDirRecord());
                }
                if (zipModel.getZip64EndCentralDirLocator() == null) {
                    zipModel.setZip64EndCentralDirLocator(new Zip64EndCentralDirLocator());
                }
                zipModel.getZip64EndCentralDirLocator().setNoOfDiskStartOfZip64EndOfCentralDirRec(currSplitFileCounter);
                zipModel.getZip64EndCentralDirLocator().setTotNumberOfDiscs(currSplitFileCounter + 1);
            }
            zipModel.getEndCentralDirRecord().setNoOfThisDisk(currSplitFileCounter);
            zipModel.getEndCentralDirRecord().setNoOfThisDiskStartOfCentralDir(currSplitFileCounter);
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private int writeCentralDirectory(final ZipModel zipModel, final OutputStream outputStream, final List headerBytesList) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot write central directory");
        }
        if (zipModel.getCentralDirectory() == null || zipModel.getCentralDirectory().getFileHeaders() == null || zipModel.getCentralDirectory().getFileHeaders().size() <= 0) {
            return 0;
        }
        int sizeOfCentralDir = 0;
        for (int i = 0; i < zipModel.getCentralDirectory().getFileHeaders().size(); ++i) {
            final FileHeader fileHeader = zipModel.getCentralDirectory().getFileHeaders().get(i);
            final int sizeOfFileHeader = this.writeFileHeader(zipModel, fileHeader, outputStream, headerBytesList);
            sizeOfCentralDir += sizeOfFileHeader;
        }
        return sizeOfCentralDir;
    }
    
    private int writeFileHeader(final ZipModel zipModel, final FileHeader fileHeader, final OutputStream outputStream, final List headerBytesList) throws ZipException {
        if (fileHeader == null || outputStream == null) {
            throw new ZipException("input parameters is null, cannot write local file header");
        }
        try {
            int sizeOfFileHeader = 0;
            final byte[] shortByte = new byte[2];
            final byte[] intByte = new byte[4];
            final byte[] longByte = new byte[8];
            final byte[] emptyShortByte = { 0, 0 };
            final byte[] emptyIntByte = { 0, 0, 0, 0 };
            boolean writeZip64FileSize = false;
            boolean writeZip64OffsetLocalHeader = false;
            Raw.writeIntLittleEndian(intByte, 0, fileHeader.getSignature());
            this.copyByteArrayToArrayList(intByte, headerBytesList);
            sizeOfFileHeader += 4;
            Raw.writeShortLittleEndian(shortByte, 0, (short)fileHeader.getVersionMadeBy());
            this.copyByteArrayToArrayList(shortByte, headerBytesList);
            sizeOfFileHeader += 2;
            Raw.writeShortLittleEndian(shortByte, 0, (short)fileHeader.getVersionNeededToExtract());
            this.copyByteArrayToArrayList(shortByte, headerBytesList);
            sizeOfFileHeader += 2;
            this.copyByteArrayToArrayList(fileHeader.getGeneralPurposeFlag(), headerBytesList);
            sizeOfFileHeader += 2;
            Raw.writeShortLittleEndian(shortByte, 0, (short)fileHeader.getCompressionMethod());
            this.copyByteArrayToArrayList(shortByte, headerBytesList);
            sizeOfFileHeader += 2;
            final int dateTime = fileHeader.getLastModFileTime();
            Raw.writeIntLittleEndian(intByte, 0, dateTime);
            this.copyByteArrayToArrayList(intByte, headerBytesList);
            sizeOfFileHeader += 4;
            Raw.writeIntLittleEndian(intByte, 0, (int)fileHeader.getCrc32());
            this.copyByteArrayToArrayList(intByte, headerBytesList);
            sizeOfFileHeader += 4;
            if (fileHeader.getCompressedSize() >= 4294967295L || fileHeader.getUncompressedSize() + 50L >= 4294967295L) {
                Raw.writeLongLittleEndian(longByte, 0, 4294967295L);
                System.arraycopy(longByte, 0, intByte, 0, 4);
                this.copyByteArrayToArrayList(intByte, headerBytesList);
                sizeOfFileHeader += 4;
                this.copyByteArrayToArrayList(intByte, headerBytesList);
                sizeOfFileHeader += 4;
                writeZip64FileSize = true;
            }
            else {
                Raw.writeLongLittleEndian(longByte, 0, fileHeader.getCompressedSize());
                System.arraycopy(longByte, 0, intByte, 0, 4);
                this.copyByteArrayToArrayList(intByte, headerBytesList);
                sizeOfFileHeader += 4;
                Raw.writeLongLittleEndian(longByte, 0, fileHeader.getUncompressedSize());
                System.arraycopy(longByte, 0, intByte, 0, 4);
                this.copyByteArrayToArrayList(intByte, headerBytesList);
                sizeOfFileHeader += 4;
            }
            Raw.writeShortLittleEndian(shortByte, 0, (short)fileHeader.getFileNameLength());
            this.copyByteArrayToArrayList(shortByte, headerBytesList);
            sizeOfFileHeader += 2;
            final byte[] offsetLocalHeaderBytes = new byte[4];
            if (fileHeader.getOffsetLocalHeader() > 4294967295L) {
                Raw.writeLongLittleEndian(longByte, 0, 4294967295L);
                System.arraycopy(longByte, 0, offsetLocalHeaderBytes, 0, 4);
                writeZip64OffsetLocalHeader = true;
            }
            else {
                Raw.writeLongLittleEndian(longByte, 0, fileHeader.getOffsetLocalHeader());
                System.arraycopy(longByte, 0, offsetLocalHeaderBytes, 0, 4);
            }
            int extraFieldLength = 0;
            if (writeZip64FileSize || writeZip64OffsetLocalHeader) {
                extraFieldLength += 4;
                if (writeZip64FileSize) {
                    extraFieldLength += 16;
                }
                if (writeZip64OffsetLocalHeader) {
                    extraFieldLength += 8;
                }
            }
            if (fileHeader.getAesExtraDataRecord() != null) {
                extraFieldLength += 11;
            }
            Raw.writeShortLittleEndian(shortByte, 0, (short)extraFieldLength);
            this.copyByteArrayToArrayList(shortByte, headerBytesList);
            sizeOfFileHeader += 2;
            this.copyByteArrayToArrayList(emptyShortByte, headerBytesList);
            sizeOfFileHeader += 2;
            Raw.writeShortLittleEndian(shortByte, 0, (short)fileHeader.getDiskNumberStart());
            this.copyByteArrayToArrayList(shortByte, headerBytesList);
            sizeOfFileHeader += 2;
            this.copyByteArrayToArrayList(emptyShortByte, headerBytesList);
            sizeOfFileHeader += 2;
            if (fileHeader.getExternalFileAttr() != null) {
                this.copyByteArrayToArrayList(fileHeader.getExternalFileAttr(), headerBytesList);
            }
            else {
                this.copyByteArrayToArrayList(emptyIntByte, headerBytesList);
            }
            sizeOfFileHeader += 4;
            this.copyByteArrayToArrayList(offsetLocalHeaderBytes, headerBytesList);
            sizeOfFileHeader += 4;
            if (Zip4jUtil.isStringNotNullAndNotEmpty(zipModel.getFileNameCharset())) {
                final byte[] fileNameBytes = fileHeader.getFileName().getBytes(zipModel.getFileNameCharset());
                this.copyByteArrayToArrayList(fileNameBytes, headerBytesList);
                sizeOfFileHeader += fileNameBytes.length;
            }
            else {
                this.copyByteArrayToArrayList(Zip4jUtil.convertCharset(fileHeader.getFileName()), headerBytesList);
                sizeOfFileHeader += Zip4jUtil.getEncodedStringLength(fileHeader.getFileName());
            }
            if (writeZip64FileSize || writeZip64OffsetLocalHeader) {
                zipModel.setZip64Format(true);
                Raw.writeShortLittleEndian(shortByte, 0, (short)1);
                this.copyByteArrayToArrayList(shortByte, headerBytesList);
                sizeOfFileHeader += 2;
                int dataSize = 0;
                if (writeZip64FileSize) {
                    dataSize += 16;
                }
                if (writeZip64OffsetLocalHeader) {
                    dataSize += 8;
                }
                Raw.writeShortLittleEndian(shortByte, 0, (short)dataSize);
                this.copyByteArrayToArrayList(shortByte, headerBytesList);
                sizeOfFileHeader += 2;
                if (writeZip64FileSize) {
                    Raw.writeLongLittleEndian(longByte, 0, fileHeader.getUncompressedSize());
                    this.copyByteArrayToArrayList(longByte, headerBytesList);
                    sizeOfFileHeader += 8;
                    Raw.writeLongLittleEndian(longByte, 0, fileHeader.getCompressedSize());
                    this.copyByteArrayToArrayList(longByte, headerBytesList);
                    sizeOfFileHeader += 8;
                }
                if (writeZip64OffsetLocalHeader) {
                    Raw.writeLongLittleEndian(longByte, 0, fileHeader.getOffsetLocalHeader());
                    this.copyByteArrayToArrayList(longByte, headerBytesList);
                    sizeOfFileHeader += 8;
                }
            }
            if (fileHeader.getAesExtraDataRecord() != null) {
                final AESExtraDataRecord aesExtraDataRecord = fileHeader.getAesExtraDataRecord();
                Raw.writeShortLittleEndian(shortByte, 0, (short)aesExtraDataRecord.getSignature());
                this.copyByteArrayToArrayList(shortByte, headerBytesList);
                Raw.writeShortLittleEndian(shortByte, 0, (short)aesExtraDataRecord.getDataSize());
                this.copyByteArrayToArrayList(shortByte, headerBytesList);
                Raw.writeShortLittleEndian(shortByte, 0, (short)aesExtraDataRecord.getVersionNumber());
                this.copyByteArrayToArrayList(shortByte, headerBytesList);
                this.copyByteArrayToArrayList(aesExtraDataRecord.getVendorID().getBytes(), headerBytesList);
                final byte[] aesStrengthBytes = { (byte)aesExtraDataRecord.getAesStrength() };
                this.copyByteArrayToArrayList(aesStrengthBytes, headerBytesList);
                Raw.writeShortLittleEndian(shortByte, 0, (short)aesExtraDataRecord.getCompressionMethod());
                this.copyByteArrayToArrayList(shortByte, headerBytesList);
                sizeOfFileHeader += 11;
            }
            return sizeOfFileHeader;
        }
        catch (final Exception e) {
            throw new ZipException(e);
        }
    }
    
    private void writeZip64EndOfCentralDirectoryRecord(final ZipModel zipModel, final OutputStream outputStream, final int sizeOfCentralDir, final long offsetCentralDir, final List headerBytesList) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("zip model or output stream is null, cannot write zip64 end of central directory record");
        }
        try {
            final byte[] shortByte = new byte[2];
            final byte[] emptyShortByte = { 0, 0 };
            final byte[] intByte = new byte[4];
            final byte[] longByte = new byte[8];
            Raw.writeIntLittleEndian(intByte, 0, 101075792);
            this.copyByteArrayToArrayList(intByte, headerBytesList);
            Raw.writeLongLittleEndian(longByte, 0, 44L);
            this.copyByteArrayToArrayList(longByte, headerBytesList);
            if (zipModel.getCentralDirectory() != null && zipModel.getCentralDirectory().getFileHeaders() != null && zipModel.getCentralDirectory().getFileHeaders().size() > 0) {
                Raw.writeShortLittleEndian(shortByte, 0, (short)zipModel.getCentralDirectory().getFileHeaders().get(0).getVersionMadeBy());
                this.copyByteArrayToArrayList(shortByte, headerBytesList);
                Raw.writeShortLittleEndian(shortByte, 0, (short)zipModel.getCentralDirectory().getFileHeaders().get(0).getVersionNeededToExtract());
                this.copyByteArrayToArrayList(shortByte, headerBytesList);
            }
            else {
                this.copyByteArrayToArrayList(emptyShortByte, headerBytesList);
                this.copyByteArrayToArrayList(emptyShortByte, headerBytesList);
            }
            Raw.writeIntLittleEndian(intByte, 0, zipModel.getEndCentralDirRecord().getNoOfThisDisk());
            this.copyByteArrayToArrayList(intByte, headerBytesList);
            Raw.writeIntLittleEndian(intByte, 0, zipModel.getEndCentralDirRecord().getNoOfThisDiskStartOfCentralDir());
            this.copyByteArrayToArrayList(intByte, headerBytesList);
            int numEntries = 0;
            int numEntriesOnThisDisk = 0;
            if (zipModel.getCentralDirectory() == null || zipModel.getCentralDirectory().getFileHeaders() == null) {
                throw new ZipException("invalid central directory/file headers, cannot write end of central directory record");
            }
            numEntries = zipModel.getCentralDirectory().getFileHeaders().size();
            if (zipModel.isSplitArchive()) {
                this.countNumberOfFileHeaderEntriesOnDisk(zipModel.getCentralDirectory().getFileHeaders(), zipModel.getEndCentralDirRecord().getNoOfThisDisk());
            }
            else {
                numEntriesOnThisDisk = numEntries;
            }
            Raw.writeLongLittleEndian(longByte, 0, numEntriesOnThisDisk);
            this.copyByteArrayToArrayList(longByte, headerBytesList);
            Raw.writeLongLittleEndian(longByte, 0, numEntries);
            this.copyByteArrayToArrayList(longByte, headerBytesList);
            Raw.writeLongLittleEndian(longByte, 0, sizeOfCentralDir);
            this.copyByteArrayToArrayList(longByte, headerBytesList);
            Raw.writeLongLittleEndian(longByte, 0, offsetCentralDir);
            this.copyByteArrayToArrayList(longByte, headerBytesList);
        }
        catch (final ZipException zipException) {
            throw zipException;
        }
        catch (final Exception e) {
            throw new ZipException(e);
        }
    }
    
    private void writeZip64EndOfCentralDirectoryLocator(final ZipModel zipModel, final OutputStream outputStream, final List headerBytesList) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("zip model or output stream is null, cannot write zip64 end of central directory locator");
        }
        try {
            final byte[] intByte = new byte[4];
            final byte[] longByte = new byte[8];
            Raw.writeIntLittleEndian(intByte, 0, 117853008);
            this.copyByteArrayToArrayList(intByte, headerBytesList);
            Raw.writeIntLittleEndian(intByte, 0, zipModel.getZip64EndCentralDirLocator().getNoOfDiskStartOfZip64EndOfCentralDirRec());
            this.copyByteArrayToArrayList(intByte, headerBytesList);
            Raw.writeLongLittleEndian(longByte, 0, zipModel.getZip64EndCentralDirLocator().getOffsetZip64EndOfCentralDirRec());
            this.copyByteArrayToArrayList(longByte, headerBytesList);
            Raw.writeIntLittleEndian(intByte, 0, zipModel.getZip64EndCentralDirLocator().getTotNumberOfDiscs());
            this.copyByteArrayToArrayList(intByte, headerBytesList);
        }
        catch (final ZipException zipException) {
            throw zipException;
        }
        catch (final Exception e) {
            throw new ZipException(e);
        }
    }
    
    private void writeEndOfCentralDirectoryRecord(final ZipModel zipModel, final OutputStream outputStream, final int sizeOfCentralDir, final long offsetCentralDir, final List headrBytesList) throws ZipException {
        if (zipModel == null || outputStream == null) {
            throw new ZipException("zip model or output stream is null, cannot write end of central directory record");
        }
        try {
            final byte[] shortByte = new byte[2];
            final byte[] intByte = new byte[4];
            final byte[] longByte = new byte[8];
            Raw.writeIntLittleEndian(intByte, 0, (int)zipModel.getEndCentralDirRecord().getSignature());
            this.copyByteArrayToArrayList(intByte, headrBytesList);
            Raw.writeShortLittleEndian(shortByte, 0, (short)zipModel.getEndCentralDirRecord().getNoOfThisDisk());
            this.copyByteArrayToArrayList(shortByte, headrBytesList);
            Raw.writeShortLittleEndian(shortByte, 0, (short)zipModel.getEndCentralDirRecord().getNoOfThisDiskStartOfCentralDir());
            this.copyByteArrayToArrayList(shortByte, headrBytesList);
            int numEntries = 0;
            int numEntriesOnThisDisk = 0;
            if (zipModel.getCentralDirectory() == null || zipModel.getCentralDirectory().getFileHeaders() == null) {
                throw new ZipException("invalid central directory/file headers, cannot write end of central directory record");
            }
            numEntries = zipModel.getCentralDirectory().getFileHeaders().size();
            if (zipModel.isSplitArchive()) {
                numEntriesOnThisDisk = this.countNumberOfFileHeaderEntriesOnDisk(zipModel.getCentralDirectory().getFileHeaders(), zipModel.getEndCentralDirRecord().getNoOfThisDisk());
            }
            else {
                numEntriesOnThisDisk = numEntries;
            }
            Raw.writeShortLittleEndian(shortByte, 0, (short)numEntriesOnThisDisk);
            this.copyByteArrayToArrayList(shortByte, headrBytesList);
            Raw.writeShortLittleEndian(shortByte, 0, (short)numEntries);
            this.copyByteArrayToArrayList(shortByte, headrBytesList);
            Raw.writeIntLittleEndian(intByte, 0, sizeOfCentralDir);
            this.copyByteArrayToArrayList(intByte, headrBytesList);
            if (offsetCentralDir > 4294967295L) {
                Raw.writeLongLittleEndian(longByte, 0, 4294967295L);
                System.arraycopy(longByte, 0, intByte, 0, 4);
                this.copyByteArrayToArrayList(intByte, headrBytesList);
            }
            else {
                Raw.writeLongLittleEndian(longByte, 0, offsetCentralDir);
                System.arraycopy(longByte, 0, intByte, 0, 4);
                this.copyByteArrayToArrayList(intByte, headrBytesList);
            }
            int commentLength = 0;
            if (zipModel.getEndCentralDirRecord().getComment() != null) {
                commentLength = zipModel.getEndCentralDirRecord().getCommentLength();
            }
            Raw.writeShortLittleEndian(shortByte, 0, (short)commentLength);
            this.copyByteArrayToArrayList(shortByte, headrBytesList);
            if (commentLength > 0) {
                this.copyByteArrayToArrayList(zipModel.getEndCentralDirRecord().getCommentBytes(), headrBytesList);
            }
        }
        catch (final Exception e) {
            throw new ZipException(e);
        }
    }
    
    public void updateLocalFileHeader(final LocalFileHeader localFileHeader, final long offset, final int toUpdate, final ZipModel zipModel, final byte[] bytesToWrite, final int noOfDisk, final SplitOutputStream outputStream) throws ZipException {
        if (localFileHeader == null || offset < 0L || zipModel == null) {
            throw new ZipException("invalid input parameters, cannot update local file header");
        }
        try {
            boolean closeFlag = false;
            SplitOutputStream currOutputStream = null;
            if (noOfDisk != outputStream.getCurrSplitFileCounter()) {
                final File zipFile = new File(zipModel.getZipFile());
                final String parentFile = zipFile.getParent();
                final String fileNameWithoutExt = Zip4jUtil.getZipFileNameWithoutExt(zipFile.getName());
                String fileName = parentFile + System.getProperty("file.separator");
                if (noOfDisk < 9) {
                    fileName = fileName + fileNameWithoutExt + ".z0" + (noOfDisk + 1);
                }
                else {
                    fileName = fileName + fileNameWithoutExt + ".z" + (noOfDisk + 1);
                }
                currOutputStream = new SplitOutputStream(new File(fileName));
                closeFlag = true;
            }
            else {
                currOutputStream = outputStream;
            }
            final long currOffset = currOutputStream.getFilePointer();
            switch (toUpdate) {
                case 14: {
                    currOutputStream.seek(offset + toUpdate);
                    currOutputStream.write(bytesToWrite);
                    break;
                }
                case 18:
                case 22: {
                    this.updateCompressedSizeInLocalFileHeader(currOutputStream, localFileHeader, offset, toUpdate, bytesToWrite, zipModel.isZip64Format());
                    break;
                }
            }
            if (closeFlag) {
                currOutputStream.close();
            }
            else {
                outputStream.seek(currOffset);
            }
        }
        catch (final Exception e) {
            throw new ZipException(e);
        }
    }
    
    private void updateCompressedSizeInLocalFileHeader(final SplitOutputStream outputStream, final LocalFileHeader localFileHeader, final long offset, final long toUpdate, final byte[] bytesToWrite, final boolean isZip64Format) throws ZipException {
        if (outputStream == null) {
            throw new ZipException("invalid output stream, cannot update compressed size for local file header");
        }
        try {
            if (localFileHeader.isWriteComprSizeInZip64ExtraRecord()) {
                if (bytesToWrite.length != 8) {
                    throw new ZipException("attempting to write a non 8-byte compressed size block for a zip64 file");
                }
                long zip64CompressedSizeOffset = offset + toUpdate + 4L + 4L + 2L + 2L + localFileHeader.getFileNameLength() + 2L + 2L + 8L;
                if (toUpdate == 22L) {
                    zip64CompressedSizeOffset += 8L;
                }
                outputStream.seek(zip64CompressedSizeOffset);
                outputStream.write(bytesToWrite);
            }
            else {
                outputStream.seek(offset + toUpdate);
                outputStream.write(bytesToWrite);
            }
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private void copyByteArrayToArrayList(final byte[] byteArray, final List arrayList) throws ZipException {
        if (arrayList == null || byteArray == null) {
            throw new ZipException("one of the input parameters is null, cannot copy byte array to array list");
        }
        for (int i = 0; i < byteArray.length; ++i) {
            arrayList.add(Byte.toString(byteArray[i]));
        }
    }
    
    private byte[] byteArrayListToByteArray(final List arrayList) throws ZipException {
        if (arrayList == null) {
            throw new ZipException("input byte array list is null, cannot conver to byte array");
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        final byte[] retBytes = new byte[arrayList.size()];
        for (int i = 0; i < arrayList.size(); ++i) {
            retBytes[i] = Byte.parseByte(arrayList.get(i));
        }
        return retBytes;
    }
    
    private int countNumberOfFileHeaderEntriesOnDisk(final ArrayList fileHeaders, final int numOfDisk) throws ZipException {
        if (fileHeaders == null) {
            throw new ZipException("file headers are null, cannot calculate number of entries on this disk");
        }
        int noEntries = 0;
        for (int i = 0; i < fileHeaders.size(); ++i) {
            final FileHeader fileHeader = fileHeaders.get(i);
            if (fileHeader.getDiskNumberStart() == numOfDisk) {
                ++noEntries;
            }
        }
        return noEntries;
    }
}
