// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.unzip;

import java.io.FileOutputStream;
import net.lingala.zip4j.util.Raw;
import java.io.FileNotFoundException;
import net.lingala.zip4j.core.HeaderReader;
import java.util.Arrays;
import net.lingala.zip4j.model.AESExtraDataRecord;
import net.lingala.zip4j.crypto.StandardDecrypter;
import java.io.RandomAccessFile;
import net.lingala.zip4j.io.InflaterInputStream;
import net.lingala.zip4j.io.BaseInputStream;
import net.lingala.zip4j.io.PartInputStream;
import net.lingala.zip4j.crypto.AESDecrypter;
import net.lingala.zip4j.io.ZipInputStream;
import java.io.OutputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.File;
import net.lingala.zip4j.util.Zip4jUtil;
import net.lingala.zip4j.model.UnzipParameters;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.exception.ZipException;
import java.util.zip.CRC32;
import net.lingala.zip4j.crypto.IDecrypter;
import net.lingala.zip4j.model.LocalFileHeader;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.ZipModel;

public class UnzipEngine
{
    private ZipModel zipModel;
    private FileHeader fileHeader;
    private int currSplitFileCounter;
    private LocalFileHeader localFileHeader;
    private IDecrypter decrypter;
    private CRC32 crc;
    
    public UnzipEngine(final ZipModel zipModel, final FileHeader fileHeader) throws ZipException {
        this.currSplitFileCounter = 0;
        if (zipModel == null || fileHeader == null) {
            throw new ZipException("Invalid parameters passed to StoreUnzip. One or more of the parameters were null");
        }
        this.zipModel = zipModel;
        this.fileHeader = fileHeader;
        this.crc = new CRC32();
    }
    
    public void unzipFile(final ProgressMonitor progressMonitor, final String outPath, final String newFileName, final UnzipParameters unzipParameters) throws ZipException {
        if (this.zipModel == null || this.fileHeader == null || !Zip4jUtil.isStringNotNullAndNotEmpty(outPath)) {
            throw new ZipException("Invalid parameters passed during unzipping file. One or more of the parameters were null");
        }
        InputStream is = null;
        OutputStream os = null;
        try {
            final byte[] buff = new byte[4096];
            int readLength = -1;
            is = this.getInputStream();
            os = this.getOutputStream(outPath, newFileName);
            while ((readLength = is.read(buff)) != -1) {
                os.write(buff, 0, readLength);
                progressMonitor.updateWorkCompleted(readLength);
                if (progressMonitor.isCancelAllTasks()) {
                    progressMonitor.setResult(3);
                    progressMonitor.setState(0);
                    return;
                }
            }
            this.closeStreams(is, os);
            UnzipUtil.applyFileAttributes(this.fileHeader, new File(this.getOutputFileNameWithPath(outPath, newFileName)), unzipParameters);
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
        finally {
            this.closeStreams(is, os);
        }
    }
    
    public ZipInputStream getInputStream() throws ZipException {
        if (this.fileHeader == null) {
            throw new ZipException("file header is null, cannot get inputstream");
        }
        RandomAccessFile raf = null;
        try {
            raf = this.createFileHandler("r");
            final String errMsg = "local header and file header do not match";
            if (!this.checkLocalHeader()) {
                throw new ZipException(errMsg);
            }
            this.init(raf);
            long comprSize = this.localFileHeader.getCompressedSize();
            long offsetStartOfData = this.localFileHeader.getOffsetStartOfData();
            if (this.localFileHeader.isEncrypted()) {
                if (this.localFileHeader.getEncryptionMethod() == 99) {
                    if (!(this.decrypter instanceof AESDecrypter)) {
                        throw new ZipException("invalid decryptor when trying to calculate compressed size for AES encrypted file: " + this.fileHeader.getFileName());
                    }
                    comprSize -= ((AESDecrypter)this.decrypter).getSaltLength() + ((AESDecrypter)this.decrypter).getPasswordVerifierLength() + 10;
                    offsetStartOfData += ((AESDecrypter)this.decrypter).getSaltLength() + ((AESDecrypter)this.decrypter).getPasswordVerifierLength();
                }
                else if (this.localFileHeader.getEncryptionMethod() == 0) {
                    comprSize -= 12L;
                    offsetStartOfData += 12L;
                }
            }
            int compressionMethod = this.fileHeader.getCompressionMethod();
            if (this.fileHeader.getEncryptionMethod() == 99) {
                if (this.fileHeader.getAesExtraDataRecord() == null) {
                    throw new ZipException("AESExtraDataRecord does not exist for AES encrypted file: " + this.fileHeader.getFileName());
                }
                compressionMethod = this.fileHeader.getAesExtraDataRecord().getCompressionMethod();
            }
            raf.seek(offsetStartOfData);
            switch (compressionMethod) {
                case 0: {
                    return new ZipInputStream(new PartInputStream(raf, offsetStartOfData, comprSize, this));
                }
                case 8: {
                    return new ZipInputStream(new InflaterInputStream(raf, offsetStartOfData, comprSize, this));
                }
                default: {
                    throw new ZipException("compression type not supported");
                }
            }
        }
        catch (final ZipException e) {
            if (raf != null) {
                try {
                    raf.close();
                }
                catch (final IOException ex) {}
            }
            throw e;
        }
        catch (final Exception e2) {
            if (raf != null) {
                try {
                    raf.close();
                }
                catch (final IOException ex2) {}
            }
            throw new ZipException(e2);
        }
    }
    
    private void init(final RandomAccessFile raf) throws ZipException {
        if (this.localFileHeader == null) {
            throw new ZipException("local file header is null, cannot initialize input stream");
        }
        try {
            this.initDecrypter(raf);
        }
        catch (final ZipException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private void initDecrypter(final RandomAccessFile raf) throws ZipException {
        if (this.localFileHeader == null) {
            throw new ZipException("local file header is null, cannot init decrypter");
        }
        if (this.localFileHeader.isEncrypted()) {
            if (this.localFileHeader.getEncryptionMethod() == 0) {
                this.decrypter = new StandardDecrypter(this.fileHeader, this.getStandardDecrypterHeaderBytes(raf));
            }
            else {
                if (this.localFileHeader.getEncryptionMethod() != 99) {
                    throw new ZipException("unsupported encryption method");
                }
                this.decrypter = new AESDecrypter(this.localFileHeader, this.getAESSalt(raf), this.getAESPasswordVerifier(raf));
            }
        }
    }
    
    private byte[] getStandardDecrypterHeaderBytes(final RandomAccessFile raf) throws ZipException {
        try {
            final byte[] headerBytes = new byte[12];
            raf.seek(this.localFileHeader.getOffsetStartOfData());
            raf.read(headerBytes, 0, 12);
            return headerBytes;
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private byte[] getAESSalt(final RandomAccessFile raf) throws ZipException {
        if (this.localFileHeader.getAesExtraDataRecord() == null) {
            return null;
        }
        try {
            final AESExtraDataRecord aesExtraDataRecord = this.localFileHeader.getAesExtraDataRecord();
            final byte[] saltBytes = new byte[this.calculateAESSaltLength(aesExtraDataRecord)];
            raf.seek(this.localFileHeader.getOffsetStartOfData());
            raf.read(saltBytes);
            return saltBytes;
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private byte[] getAESPasswordVerifier(final RandomAccessFile raf) throws ZipException {
        try {
            final byte[] pvBytes = new byte[2];
            raf.read(pvBytes);
            return pvBytes;
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
    }
    
    private int calculateAESSaltLength(final AESExtraDataRecord aesExtraDataRecord) throws ZipException {
        if (aesExtraDataRecord == null) {
            throw new ZipException("unable to determine salt length: AESExtraDataRecord is null");
        }
        switch (aesExtraDataRecord.getAesStrength()) {
            case 1: {
                return 8;
            }
            case 2: {
                return 12;
            }
            case 3: {
                return 16;
            }
            default: {
                throw new ZipException("unable to determine salt length: invalid aes key strength");
            }
        }
    }
    
    public void checkCRC() throws ZipException {
        if (this.fileHeader != null) {
            if (this.fileHeader.getEncryptionMethod() == 99) {
                if (this.decrypter != null && this.decrypter instanceof AESDecrypter) {
                    final byte[] tmpMacBytes = ((AESDecrypter)this.decrypter).getCalculatedAuthenticationBytes();
                    final byte[] storedMac = ((AESDecrypter)this.decrypter).getStoredMac();
                    final byte[] calculatedMac = new byte[10];
                    if (calculatedMac == null || storedMac == null) {
                        throw new ZipException("CRC (MAC) check failed for " + this.fileHeader.getFileName());
                    }
                    System.arraycopy(tmpMacBytes, 0, calculatedMac, 0, 10);
                    if (!Arrays.equals(calculatedMac, storedMac)) {
                        throw new ZipException("invalid CRC (MAC) for file: " + this.fileHeader.getFileName());
                    }
                }
            }
            else {
                final long calculatedCRC = this.crc.getValue() & 0xFFFFFFFFL;
                if (calculatedCRC != this.fileHeader.getCrc32()) {
                    String errMsg = "invalid CRC for file: " + this.fileHeader.getFileName();
                    if (this.localFileHeader.isEncrypted() && this.localFileHeader.getEncryptionMethod() == 0) {
                        errMsg += " - Wrong Password?";
                    }
                    throw new ZipException(errMsg);
                }
            }
        }
    }
    
    private boolean checkLocalHeader() throws ZipException {
        RandomAccessFile rafForLH = null;
        try {
            rafForLH = this.checkSplitFile();
            if (rafForLH == null) {
                rafForLH = new RandomAccessFile(new File(this.zipModel.getZipFile()), "r");
            }
            final HeaderReader headerReader = new HeaderReader(rafForLH);
            this.localFileHeader = headerReader.readLocalFileHeader(this.fileHeader);
            if (this.localFileHeader == null) {
                throw new ZipException("error reading local file header. Is this a valid zip file?");
            }
            if (this.localFileHeader.getCompressionMethod() != this.fileHeader.getCompressionMethod()) {
                return false;
            }
            return true;
        }
        catch (final FileNotFoundException e) {
            throw new ZipException(e);
        }
        finally {
            if (rafForLH != null) {
                try {
                    rafForLH.close();
                }
                catch (final IOException ex) {}
                catch (final Exception ex2) {}
            }
        }
    }
    
    private RandomAccessFile checkSplitFile() throws ZipException {
        if (this.zipModel.isSplitArchive()) {
            final int diskNumberStartOfFile = this.fileHeader.getDiskNumberStart();
            this.currSplitFileCounter = diskNumberStartOfFile + 1;
            final String curZipFile = this.zipModel.getZipFile();
            String partFile = null;
            if (diskNumberStartOfFile == this.zipModel.getEndCentralDirRecord().getNoOfThisDisk()) {
                partFile = this.zipModel.getZipFile();
            }
            else if (diskNumberStartOfFile >= 9) {
                partFile = curZipFile.substring(0, curZipFile.lastIndexOf(".")) + ".z" + (diskNumberStartOfFile + 1);
            }
            else {
                partFile = curZipFile.substring(0, curZipFile.lastIndexOf(".")) + ".z0" + (diskNumberStartOfFile + 1);
            }
            try {
                final RandomAccessFile raf = new RandomAccessFile(partFile, "r");
                if (this.currSplitFileCounter == 1) {
                    final byte[] splitSig = new byte[4];
                    raf.read(splitSig);
                    if (Raw.readIntLittleEndian(splitSig, 0) != 134695760L) {
                        throw new ZipException("invalid first part split file signature");
                    }
                }
                return raf;
            }
            catch (final FileNotFoundException e) {
                throw new ZipException(e);
            }
            catch (final IOException e2) {
                throw new ZipException(e2);
            }
        }
        return null;
    }
    
    private RandomAccessFile createFileHandler(final String mode) throws ZipException {
        if (this.zipModel == null || !Zip4jUtil.isStringNotNullAndNotEmpty(this.zipModel.getZipFile())) {
            throw new ZipException("input parameter is null in getFilePointer");
        }
        try {
            RandomAccessFile raf = null;
            if (this.zipModel.isSplitArchive()) {
                raf = this.checkSplitFile();
            }
            else {
                raf = new RandomAccessFile(new File(this.zipModel.getZipFile()), mode);
            }
            return raf;
        }
        catch (final FileNotFoundException e) {
            throw new ZipException(e);
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private FileOutputStream getOutputStream(final String outPath, final String newFileName) throws ZipException {
        if (!Zip4jUtil.isStringNotNullAndNotEmpty(outPath)) {
            throw new ZipException("invalid output path");
        }
        try {
            final File file = new File(this.getOutputFileNameWithPath(outPath, newFileName));
            if (!file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            if (file.exists()) {
                file.delete();
            }
            final FileOutputStream fileOutputStream = new FileOutputStream(file);
            return fileOutputStream;
        }
        catch (final FileNotFoundException e) {
            throw new ZipException(e);
        }
    }
    
    private String getOutputFileNameWithPath(final String outPath, final String newFileName) throws ZipException {
        String fileName = null;
        if (Zip4jUtil.isStringNotNullAndNotEmpty(newFileName)) {
            fileName = newFileName;
        }
        else {
            fileName = this.fileHeader.getFileName();
        }
        return outPath + System.getProperty("file.separator") + fileName;
    }
    
    public RandomAccessFile startNextSplitFile() throws IOException, FileNotFoundException {
        final String currZipFile = this.zipModel.getZipFile();
        String partFile = null;
        if (this.currSplitFileCounter == this.zipModel.getEndCentralDirRecord().getNoOfThisDisk()) {
            partFile = this.zipModel.getZipFile();
        }
        else if (this.currSplitFileCounter >= 9) {
            partFile = currZipFile.substring(0, currZipFile.lastIndexOf(".")) + ".z" + (this.currSplitFileCounter + 1);
        }
        else {
            partFile = currZipFile.substring(0, currZipFile.lastIndexOf(".")) + ".z0" + (this.currSplitFileCounter + 1);
        }
        ++this.currSplitFileCounter;
        try {
            if (!Zip4jUtil.checkFileExists(partFile)) {
                throw new IOException("zip split file does not exist: " + partFile);
            }
        }
        catch (final ZipException e) {
            throw new IOException(e.getMessage());
        }
        return new RandomAccessFile(partFile, "r");
    }
    
    private void closeStreams(InputStream is, OutputStream os) throws ZipException {
        try {
            if (is != null) {
                is.close();
                is = null;
            }
        }
        catch (final IOException e) {
            if (e != null && Zip4jUtil.isStringNotNullAndNotEmpty(e.getMessage()) && e.getMessage().indexOf(" - Wrong Password?") >= 0) {
                throw new ZipException(e.getMessage());
            }
        }
        finally {
            try {
                if (os != null) {
                    os.close();
                    os = null;
                }
            }
            catch (final IOException ex) {}
        }
    }
    
    public void updateCRC(final int b) {
        this.crc.update(b);
    }
    
    public void updateCRC(final byte[] buff, final int offset, final int len) {
        if (buff != null) {
            this.crc.update(buff, offset, len);
        }
    }
    
    public FileHeader getFileHeader() {
        return this.fileHeader;
    }
    
    public IDecrypter getDecrypter() {
        return this.decrypter;
    }
    
    public ZipModel getZipModel() {
        return this.zipModel;
    }
    
    public LocalFileHeader getLocalFileHeader() {
        return this.localFileHeader;
    }
}
