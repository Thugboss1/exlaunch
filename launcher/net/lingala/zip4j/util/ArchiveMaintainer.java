// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.util;

import java.io.UnsupportedEncodingException;
import java.io.FileOutputStream;
import java.util.ArrayList;
import net.lingala.zip4j.model.LocalFileHeader;
import java.io.RandomAccessFile;
import java.io.OutputStream;
import java.io.IOException;
import net.lingala.zip4j.core.HeaderWriter;
import net.lingala.zip4j.core.HeaderReader;
import java.io.FileNotFoundException;
import net.lingala.zip4j.io.SplitOutputStream;
import java.io.File;
import net.lingala.zip4j.exception.ZipException;
import java.util.HashMap;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.ZipModel;

public class ArchiveMaintainer
{
    public HashMap removeZipFile(final ZipModel zipModel, final FileHeader fileHeader, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        if (runInThread) {
            final Thread thread = new Thread("Zip4j") {
                @Override
                public void run() {
                    try {
                        ArchiveMaintainer.this.initRemoveZipFile(zipModel, fileHeader, progressMonitor);
                        progressMonitor.endProgressMonitorSuccess();
                    }
                    catch (final ZipException ex) {}
                }
            };
            thread.start();
            return null;
        }
        final HashMap retMap = this.initRemoveZipFile(zipModel, fileHeader, progressMonitor);
        progressMonitor.endProgressMonitorSuccess();
        return retMap;
    }
    
    public HashMap initRemoveZipFile(final ZipModel zipModel, final FileHeader fileHeader, final ProgressMonitor progressMonitor) throws ZipException {
        if (fileHeader == null || zipModel == null) {
            throw new ZipException("input parameters is null in maintain zip file, cannot remove file from archive");
        }
        OutputStream outputStream = null;
        File zipFile = null;
        RandomAccessFile inputStream = null;
        boolean successFlag = false;
        String tmpZipFileName = null;
        final HashMap retMap = new HashMap();
        try {
            final int indexOfFileHeader = Zip4jUtil.getIndexOfFileHeader(zipModel, fileHeader);
            if (indexOfFileHeader < 0) {
                throw new ZipException("file header not found in zip model, cannot remove file");
            }
            if (zipModel.isSplitArchive()) {
                throw new ZipException("This is a split archive. Zip file format does not allow updating split/spanned files");
            }
            long currTime = System.currentTimeMillis();
            tmpZipFileName = zipModel.getZipFile() + currTime % 1000L;
            for (File tmpFile = new File(tmpZipFileName); tmpFile.exists(); tmpFile = new File(tmpZipFileName)) {
                currTime = System.currentTimeMillis();
                tmpZipFileName = zipModel.getZipFile() + currTime % 1000L;
            }
            try {
                outputStream = new SplitOutputStream(new File(tmpZipFileName));
            }
            catch (final FileNotFoundException e1) {
                throw new ZipException(e1);
            }
            zipFile = new File(zipModel.getZipFile());
            inputStream = this.createFileHandler(zipModel, "r");
            final HeaderReader headerReader = new HeaderReader(inputStream);
            final LocalFileHeader localFileHeader = headerReader.readLocalFileHeader(fileHeader);
            if (localFileHeader == null) {
                throw new ZipException("invalid local file header, cannot remove file from archive");
            }
            long offsetLocalFileHeader = fileHeader.getOffsetLocalHeader();
            if (fileHeader.getZip64ExtendedInfo() != null && fileHeader.getZip64ExtendedInfo().getOffsetLocalHeader() != -1L) {
                offsetLocalFileHeader = fileHeader.getZip64ExtendedInfo().getOffsetLocalHeader();
            }
            long offsetEndOfCompressedFile = -1L;
            long offsetStartCentralDir = zipModel.getEndCentralDirRecord().getOffsetOfStartOfCentralDir();
            if (zipModel.isZip64Format() && zipModel.getZip64EndCentralDirRecord() != null) {
                offsetStartCentralDir = zipModel.getZip64EndCentralDirRecord().getOffsetStartCenDirWRTStartDiskNo();
            }
            final ArrayList fileHeaderList = zipModel.getCentralDirectory().getFileHeaders();
            if (indexOfFileHeader == fileHeaderList.size() - 1) {
                offsetEndOfCompressedFile = offsetStartCentralDir - 1L;
            }
            else {
                final FileHeader nextFileHeader = fileHeaderList.get(indexOfFileHeader + 1);
                if (nextFileHeader != null) {
                    offsetEndOfCompressedFile = nextFileHeader.getOffsetLocalHeader() - 1L;
                    if (nextFileHeader.getZip64ExtendedInfo() != null && nextFileHeader.getZip64ExtendedInfo().getOffsetLocalHeader() != -1L) {
                        offsetEndOfCompressedFile = nextFileHeader.getZip64ExtendedInfo().getOffsetLocalHeader() - 1L;
                    }
                }
            }
            if (offsetLocalFileHeader < 0L || offsetEndOfCompressedFile < 0L) {
                throw new ZipException("invalid offset for start and end of local file, cannot remove file");
            }
            if (indexOfFileHeader == 0) {
                if (zipModel.getCentralDirectory().getFileHeaders().size() > 1) {
                    this.copyFile(inputStream, outputStream, offsetEndOfCompressedFile + 1L, offsetStartCentralDir, progressMonitor);
                }
            }
            else if (indexOfFileHeader == fileHeaderList.size() - 1) {
                this.copyFile(inputStream, outputStream, 0L, offsetLocalFileHeader, progressMonitor);
            }
            else {
                this.copyFile(inputStream, outputStream, 0L, offsetLocalFileHeader, progressMonitor);
                this.copyFile(inputStream, outputStream, offsetEndOfCompressedFile + 1L, offsetStartCentralDir, progressMonitor);
            }
            if (progressMonitor.isCancelAllTasks()) {
                progressMonitor.setResult(3);
                progressMonitor.setState(0);
                return null;
            }
            zipModel.getEndCentralDirRecord().setOffsetOfStartOfCentralDir(((SplitOutputStream)outputStream).getFilePointer());
            zipModel.getEndCentralDirRecord().setTotNoOfEntriesInCentralDir(zipModel.getEndCentralDirRecord().getTotNoOfEntriesInCentralDir() - 1);
            zipModel.getEndCentralDirRecord().setTotNoOfEntriesInCentralDirOnThisDisk(zipModel.getEndCentralDirRecord().getTotNoOfEntriesInCentralDirOnThisDisk() - 1);
            zipModel.getCentralDirectory().getFileHeaders().remove(indexOfFileHeader);
            for (int i = indexOfFileHeader; i < zipModel.getCentralDirectory().getFileHeaders().size(); ++i) {
                long offsetLocalHdr = zipModel.getCentralDirectory().getFileHeaders().get(i).getOffsetLocalHeader();
                if (zipModel.getCentralDirectory().getFileHeaders().get(i).getZip64ExtendedInfo() != null && zipModel.getCentralDirectory().getFileHeaders().get(i).getZip64ExtendedInfo().getOffsetLocalHeader() != -1L) {
                    offsetLocalHdr = zipModel.getCentralDirectory().getFileHeaders().get(i).getZip64ExtendedInfo().getOffsetLocalHeader();
                }
                zipModel.getCentralDirectory().getFileHeaders().get(i).setOffsetLocalHeader(offsetLocalHdr - (offsetEndOfCompressedFile - offsetLocalFileHeader) - 1L);
            }
            final HeaderWriter headerWriter = new HeaderWriter();
            headerWriter.finalizeZipFile(zipModel, outputStream);
            successFlag = true;
            retMap.put("offsetCentralDir", Long.toString(zipModel.getEndCentralDirRecord().getOffsetOfStartOfCentralDir()));
            return retMap;
        }
        catch (final ZipException e2) {
            progressMonitor.endProgressMonitorError(e2);
            throw e2;
        }
        catch (final Exception e3) {
            progressMonitor.endProgressMonitorError(e3);
            throw new ZipException(e3);
        }
        finally {
            try {
                if (inputStream != null) {
                    inputStream.close();
                }
                if (outputStream != null) {
                    outputStream.close();
                }
            }
            catch (final IOException e4) {
                throw new ZipException("cannot close input stream or output stream when trying to delete a file from zip file");
            }
            if (successFlag) {
                this.restoreFileName(zipFile, tmpZipFileName);
            }
            else {
                final File newZipFile = new File(tmpZipFileName);
                newZipFile.delete();
            }
        }
        return retMap;
    }
    
    private void restoreFileName(final File zipFile, final String tmpZipFileName) throws ZipException {
        if (!zipFile.delete()) {
            throw new ZipException("cannot delete old zip file");
        }
        final File newZipFile = new File(tmpZipFileName);
        if (!newZipFile.renameTo(zipFile)) {
            throw new ZipException("cannot rename modified zip file");
        }
    }
    
    private void copyFile(final RandomAccessFile inputStream, final OutputStream outputStream, final long start, final long end, final ProgressMonitor progressMonitor) throws ZipException {
        if (inputStream == null || outputStream == null) {
            throw new ZipException("input or output stream is null, cannot copy file");
        }
        if (start < 0L) {
            throw new ZipException("starting offset is negative, cannot copy file");
        }
        if (end < 0L) {
            throw new ZipException("end offset is negative, cannot copy file");
        }
        if (start > end) {
            throw new ZipException("start offset is greater than end offset, cannot copy file");
        }
        if (start == end) {
            return;
        }
        if (progressMonitor.isCancelAllTasks()) {
            progressMonitor.setResult(3);
            progressMonitor.setState(0);
            return;
        }
        try {
            inputStream.seek(start);
            int readLen = -2;
            long bytesRead = 0L;
            final long bytesToRead = end - start;
            byte[] buff;
            if (end - start < 4096L) {
                buff = new byte[(int)(end - start)];
            }
            else {
                buff = new byte[4096];
            }
            while ((readLen = inputStream.read(buff)) != -1) {
                outputStream.write(buff, 0, readLen);
                progressMonitor.updateWorkCompleted(readLen);
                if (progressMonitor.isCancelAllTasks()) {
                    progressMonitor.setResult(3);
                    return;
                }
                bytesRead += readLen;
                if (bytesRead == bytesToRead) {
                    break;
                }
                if (bytesRead + buff.length <= bytesToRead) {
                    continue;
                }
                buff = new byte[(int)(bytesToRead - bytesRead)];
            }
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private RandomAccessFile createFileHandler(final ZipModel zipModel, final String mode) throws ZipException {
        if (zipModel == null || !Zip4jUtil.isStringNotNullAndNotEmpty(zipModel.getZipFile())) {
            throw new ZipException("input parameter is null in getFilePointer, cannot create file handler to remove file");
        }
        try {
            return new RandomAccessFile(new File(zipModel.getZipFile()), mode);
        }
        catch (final FileNotFoundException e) {
            throw new ZipException(e);
        }
    }
    
    public void mergeSplitZipFiles(final ZipModel zipModel, final File outputZipFile, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        if (runInThread) {
            final Thread thread = new Thread("Zip4j") {
                @Override
                public void run() {
                    try {
                        ArchiveMaintainer.this.initMergeSplitZipFile(zipModel, outputZipFile, progressMonitor);
                    }
                    catch (final ZipException ex) {}
                }
            };
            thread.start();
        }
        else {
            this.initMergeSplitZipFile(zipModel, outputZipFile, progressMonitor);
        }
    }
    
    private void initMergeSplitZipFile(final ZipModel zipModel, final File outputZipFile, final ProgressMonitor progressMonitor) throws ZipException {
        if (zipModel == null) {
            final ZipException e = new ZipException("one of the input parameters is null, cannot merge split zip file");
            progressMonitor.endProgressMonitorError(e);
            throw e;
        }
        if (!zipModel.isSplitArchive()) {
            final ZipException e = new ZipException("archive not a split zip file");
            progressMonitor.endProgressMonitorError(e);
            throw e;
        }
        OutputStream outputStream = null;
        RandomAccessFile inputStream = null;
        final ArrayList fileSizeList = new ArrayList();
        long totBytesWritten = 0L;
        boolean splitSigRemoved = false;
        try {
            final int totNoOfSplitFiles = zipModel.getEndCentralDirRecord().getNoOfThisDisk();
            if (totNoOfSplitFiles <= 0) {
                throw new ZipException("corrupt zip model, archive not a split zip file");
            }
            outputStream = this.prepareOutputStreamForMerge(outputZipFile);
            for (int i = 0; i <= totNoOfSplitFiles; ++i) {
                inputStream = this.createSplitZipFileHandler(zipModel, i);
                int start = 0;
                Long end = new Long(inputStream.length());
                if (i == 0 && zipModel.getCentralDirectory() != null && zipModel.getCentralDirectory().getFileHeaders() != null && zipModel.getCentralDirectory().getFileHeaders().size() > 0) {
                    final byte[] buff = new byte[4];
                    inputStream.seek(0L);
                    inputStream.read(buff);
                    if (Raw.readIntLittleEndian(buff, 0) == 134695760L) {
                        start = 4;
                        splitSigRemoved = true;
                    }
                }
                if (i == totNoOfSplitFiles) {
                    end = new Long(zipModel.getEndCentralDirRecord().getOffsetOfStartOfCentralDir());
                }
                this.copyFile(inputStream, outputStream, start, end, progressMonitor);
                totBytesWritten += end - start;
                if (progressMonitor.isCancelAllTasks()) {
                    progressMonitor.setResult(3);
                    progressMonitor.setState(0);
                    return;
                }
                fileSizeList.add(end);
                try {
                    inputStream.close();
                }
                catch (final IOException ex) {}
            }
            final ZipModel newZipModel = (ZipModel)zipModel.clone();
            newZipModel.getEndCentralDirRecord().setOffsetOfStartOfCentralDir(totBytesWritten);
            this.updateSplitZipModel(newZipModel, fileSizeList, splitSigRemoved);
            final HeaderWriter headerWriter = new HeaderWriter();
            headerWriter.finalizeZipFileWithoutValidations(newZipModel, outputStream);
            progressMonitor.endProgressMonitorSuccess();
        }
        catch (final IOException e2) {
            progressMonitor.endProgressMonitorError(e2);
            throw new ZipException(e2);
        }
        catch (final Exception e3) {
            progressMonitor.endProgressMonitorError(e3);
            throw new ZipException(e3);
        }
        finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                }
                catch (final IOException ex2) {}
            }
            if (inputStream != null) {
                try {
                    inputStream.close();
                }
                catch (final IOException ex3) {}
            }
        }
    }
    
    private RandomAccessFile createSplitZipFileHandler(final ZipModel zipModel, final int partNumber) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot create split file handler");
        }
        if (partNumber < 0) {
            throw new ZipException("invlaid part number, cannot create split file handler");
        }
        try {
            final String curZipFile = zipModel.getZipFile();
            String partFile = null;
            if (partNumber == zipModel.getEndCentralDirRecord().getNoOfThisDisk()) {
                partFile = zipModel.getZipFile();
            }
            else if (partNumber >= 9) {
                partFile = curZipFile.substring(0, curZipFile.lastIndexOf(".")) + ".z" + (partNumber + 1);
            }
            else {
                partFile = curZipFile.substring(0, curZipFile.lastIndexOf(".")) + ".z0" + (partNumber + 1);
            }
            final File tmpFile = new File(partFile);
            if (!Zip4jUtil.checkFileExists(tmpFile)) {
                throw new ZipException("split file does not exist: " + partFile);
            }
            return new RandomAccessFile(tmpFile, "r");
        }
        catch (final FileNotFoundException e) {
            throw new ZipException(e);
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private OutputStream prepareOutputStreamForMerge(final File outFile) throws ZipException {
        if (outFile == null) {
            throw new ZipException("outFile is null, cannot create outputstream");
        }
        try {
            return new FileOutputStream(outFile);
        }
        catch (final FileNotFoundException e) {
            throw new ZipException(e);
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private void updateSplitZipModel(final ZipModel zipModel, final ArrayList fileSizeList, final boolean splitSigRemoved) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot update split zip model");
        }
        zipModel.setSplitArchive(false);
        this.updateSplitFileHeader(zipModel, fileSizeList, splitSigRemoved);
        this.updateSplitEndCentralDirectory(zipModel);
        if (zipModel.isZip64Format()) {
            this.updateSplitZip64EndCentralDirLocator(zipModel, fileSizeList);
            this.updateSplitZip64EndCentralDirRec(zipModel, fileSizeList);
        }
    }
    
    private void updateSplitFileHeader(final ZipModel zipModel, final ArrayList fileSizeList, final boolean splitSigRemoved) throws ZipException {
        try {
            if (zipModel.getCentralDirectory() == null) {
                throw new ZipException("corrupt zip model - getCentralDirectory, cannot update split zip model");
            }
            final int fileHeaderCount = zipModel.getCentralDirectory().getFileHeaders().size();
            int splitSigOverhead = 0;
            if (splitSigRemoved) {
                splitSigOverhead = 4;
            }
            for (int i = 0; i < fileHeaderCount; ++i) {
                long offsetLHToAdd = 0L;
                for (int j = 0; j < zipModel.getCentralDirectory().getFileHeaders().get(i).getDiskNumberStart(); ++j) {
                    offsetLHToAdd += fileSizeList.get(j);
                }
                zipModel.getCentralDirectory().getFileHeaders().get(i).setOffsetLocalHeader(zipModel.getCentralDirectory().getFileHeaders().get(i).getOffsetLocalHeader() + offsetLHToAdd - splitSigOverhead);
                zipModel.getCentralDirectory().getFileHeaders().get(i).setDiskNumberStart(0);
            }
        }
        catch (final ZipException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private void updateSplitEndCentralDirectory(final ZipModel zipModel) throws ZipException {
        try {
            if (zipModel == null) {
                throw new ZipException("zip model is null - cannot update end of central directory for split zip model");
            }
            if (zipModel.getCentralDirectory() == null) {
                throw new ZipException("corrupt zip model - getCentralDirectory, cannot update split zip model");
            }
            zipModel.getEndCentralDirRecord().setNoOfThisDisk(0);
            zipModel.getEndCentralDirRecord().setNoOfThisDiskStartOfCentralDir(0);
            zipModel.getEndCentralDirRecord().setTotNoOfEntriesInCentralDir(zipModel.getCentralDirectory().getFileHeaders().size());
            zipModel.getEndCentralDirRecord().setTotNoOfEntriesInCentralDirOnThisDisk(zipModel.getCentralDirectory().getFileHeaders().size());
        }
        catch (final ZipException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    private void updateSplitZip64EndCentralDirLocator(final ZipModel zipModel, final ArrayList fileSizeList) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot update split Zip64 end of central directory locator");
        }
        if (zipModel.getZip64EndCentralDirLocator() == null) {
            return;
        }
        zipModel.getZip64EndCentralDirLocator().setNoOfDiskStartOfZip64EndOfCentralDirRec(0);
        long offsetZip64EndCentralDirRec = 0L;
        for (int i = 0; i < fileSizeList.size(); ++i) {
            offsetZip64EndCentralDirRec += fileSizeList.get(i);
        }
        zipModel.getZip64EndCentralDirLocator().setOffsetZip64EndOfCentralDirRec(zipModel.getZip64EndCentralDirLocator().getOffsetZip64EndOfCentralDirRec() + offsetZip64EndCentralDirRec);
        zipModel.getZip64EndCentralDirLocator().setTotNumberOfDiscs(1);
    }
    
    private void updateSplitZip64EndCentralDirRec(final ZipModel zipModel, final ArrayList fileSizeList) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot update split Zip64 end of central directory record");
        }
        if (zipModel.getZip64EndCentralDirRecord() == null) {
            return;
        }
        zipModel.getZip64EndCentralDirRecord().setNoOfThisDisk(0);
        zipModel.getZip64EndCentralDirRecord().setNoOfThisDiskStartOfCentralDir(0);
        zipModel.getZip64EndCentralDirRecord().setTotNoOfEntriesInCentralDirOnThisDisk(zipModel.getEndCentralDirRecord().getTotNoOfEntriesInCentralDir());
        long offsetStartCenDirWRTStartDiskNo = 0L;
        for (int i = 0; i < fileSizeList.size(); ++i) {
            offsetStartCenDirWRTStartDiskNo += fileSizeList.get(i);
        }
        zipModel.getZip64EndCentralDirRecord().setOffsetStartCenDirWRTStartDiskNo(zipModel.getZip64EndCentralDirRecord().getOffsetStartCenDirWRTStartDiskNo() + offsetStartCenDirWRTStartDiskNo);
    }
    
    public void setComment(final ZipModel zipModel, final String comment) throws ZipException {
        if (comment == null) {
            throw new ZipException("comment is null, cannot update Zip file with comment");
        }
        if (zipModel == null) {
            throw new ZipException("zipModel is null, cannot update Zip file with comment");
        }
        String encodedComment = comment;
        byte[] commentBytes = comment.getBytes();
        int commentLength = comment.length();
        if (Zip4jUtil.isSupportedCharset("windows-1254")) {
            try {
                encodedComment = new String(comment.getBytes("windows-1254"), "windows-1254");
                commentBytes = encodedComment.getBytes("windows-1254");
                commentLength = encodedComment.length();
            }
            catch (final UnsupportedEncodingException e) {
                encodedComment = comment;
                commentBytes = comment.getBytes();
                commentLength = comment.length();
            }
        }
        if (commentLength > 65535) {
            throw new ZipException("comment length exceeds maximum length");
        }
        zipModel.getEndCentralDirRecord().setComment(encodedComment);
        zipModel.getEndCentralDirRecord().setCommentBytes(commentBytes);
        zipModel.getEndCentralDirRecord().setCommentLength(commentLength);
        SplitOutputStream outputStream = null;
        try {
            final HeaderWriter headerWriter = new HeaderWriter();
            outputStream = new SplitOutputStream(zipModel.getZipFile());
            if (zipModel.isZip64Format()) {
                outputStream.seek(zipModel.getZip64EndCentralDirRecord().getOffsetStartCenDirWRTStartDiskNo());
            }
            else {
                outputStream.seek(zipModel.getEndCentralDirRecord().getOffsetOfStartOfCentralDir());
            }
            headerWriter.finalizeZipFileWithoutValidations(zipModel, outputStream);
        }
        catch (final FileNotFoundException e2) {
            throw new ZipException(e2);
        }
        catch (final IOException e3) {
            throw new ZipException(e3);
        }
        finally {
            if (outputStream != null) {
                try {
                    outputStream.close();
                }
                catch (final IOException ex) {}
            }
        }
    }
    
    public void initProgressMonitorForRemoveOp(final ZipModel zipModel, final FileHeader fileHeader, final ProgressMonitor progressMonitor) throws ZipException {
        if (zipModel == null || fileHeader == null || progressMonitor == null) {
            throw new ZipException("one of the input parameters is null, cannot calculate total work");
        }
        progressMonitor.setCurrentOperation(2);
        progressMonitor.setFileName(fileHeader.getFileName());
        progressMonitor.setTotalWork(this.calculateTotalWorkForRemoveOp(zipModel, fileHeader));
        progressMonitor.setState(1);
    }
    
    private long calculateTotalWorkForRemoveOp(final ZipModel zipModel, final FileHeader fileHeader) throws ZipException {
        return Zip4jUtil.getFileLengh(new File(zipModel.getZipFile())) - fileHeader.getCompressedSize();
    }
    
    public void initProgressMonitorForMergeOp(final ZipModel zipModel, final ProgressMonitor progressMonitor) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot calculate total work for merge op");
        }
        progressMonitor.setCurrentOperation(4);
        progressMonitor.setFileName(zipModel.getZipFile());
        progressMonitor.setTotalWork(this.calculateTotalWorkForMergeOp(zipModel));
        progressMonitor.setState(1);
    }
    
    private long calculateTotalWorkForMergeOp(final ZipModel zipModel) throws ZipException {
        long totSize = 0L;
        if (zipModel.isSplitArchive()) {
            final int totNoOfSplitFiles = zipModel.getEndCentralDirRecord().getNoOfThisDisk();
            String partFile = null;
            final String curZipFile = zipModel.getZipFile();
            final int partNumber = 0;
            for (int i = 0; i <= totNoOfSplitFiles; ++i) {
                if (partNumber == zipModel.getEndCentralDirRecord().getNoOfThisDisk()) {
                    partFile = zipModel.getZipFile();
                }
                else if (partNumber >= 9) {
                    partFile = curZipFile.substring(0, curZipFile.lastIndexOf(".")) + ".z" + (partNumber + 1);
                }
                else {
                    partFile = curZipFile.substring(0, curZipFile.lastIndexOf(".")) + ".z0" + (partNumber + 1);
                }
                totSize += Zip4jUtil.getFileLengh(new File(partFile));
            }
        }
        return totSize;
    }
}
