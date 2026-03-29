// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.zip;

import net.lingala.zip4j.model.EndCentralDirRecord;
import java.io.FileNotFoundException;
import java.util.HashMap;
import net.lingala.zip4j.model.FileHeader;
import java.io.RandomAccessFile;
import net.lingala.zip4j.util.ArchiveMaintainer;
import java.io.InputStream;
import java.io.IOException;
import java.io.FileInputStream;
import net.lingala.zip4j.util.CRCUtil;
import java.io.OutputStream;
import net.lingala.zip4j.io.ZipOutputStream;
import net.lingala.zip4j.io.SplitOutputStream;
import net.lingala.zip4j.util.Zip4jUtil;
import java.io.File;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.model.ZipParameters;
import java.util.ArrayList;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipModel;

public class ZipEngine
{
    private ZipModel zipModel;
    
    public ZipEngine(final ZipModel zipModel) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null in ZipEngine constructor");
        }
        this.zipModel = zipModel;
    }
    
    public void addFiles(final ArrayList fileList, final ZipParameters parameters, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        if (fileList == null || parameters == null) {
            throw new ZipException("one of the input parameters is null when adding files");
        }
        if (fileList.size() <= 0) {
            throw new ZipException("no files to add");
        }
        progressMonitor.setCurrentOperation(0);
        progressMonitor.setState(1);
        progressMonitor.setResult(1);
        if (runInThread) {
            progressMonitor.setTotalWork(this.calculateTotalWork(fileList, parameters));
            progressMonitor.setFileName(fileList.get(0).getAbsolutePath());
            final Thread thread = new Thread("Zip4j") {
                @Override
                public void run() {
                    try {
                        ZipEngine.this.initAddFiles(fileList, parameters, progressMonitor);
                    }
                    catch (final ZipException ex) {}
                }
            };
            thread.start();
        }
        else {
            this.initAddFiles(fileList, parameters, progressMonitor);
        }
    }
    
    private void initAddFiles(final ArrayList fileList, final ZipParameters parameters, final ProgressMonitor progressMonitor) throws ZipException {
        if (fileList == null || parameters == null) {
            throw new ZipException("one of the input parameters is null when adding files");
        }
        if (fileList.size() <= 0) {
            throw new ZipException("no files to add");
        }
        if (this.zipModel.getEndCentralDirRecord() == null) {
            this.zipModel.setEndCentralDirRecord(this.createEndOfCentralDirectoryRecord());
        }
        ZipOutputStream outputStream = null;
        InputStream inputStream = null;
        try {
            this.checkParameters(parameters);
            this.removeFilesIfExists(fileList, parameters, progressMonitor);
            final boolean isZipFileAlreadExists = Zip4jUtil.checkFileExists(this.zipModel.getZipFile());
            final SplitOutputStream splitOutputStream = new SplitOutputStream(new File(this.zipModel.getZipFile()), this.zipModel.getSplitLength());
            outputStream = new ZipOutputStream(splitOutputStream, this.zipModel);
            if (isZipFileAlreadExists) {
                if (this.zipModel.getEndCentralDirRecord() == null) {
                    throw new ZipException("invalid end of central directory record");
                }
                splitOutputStream.seek(this.zipModel.getEndCentralDirRecord().getOffsetOfStartOfCentralDir());
            }
            final byte[] readBuff = new byte[4096];
            int readLen = -1;
            for (int i = 0; i < fileList.size(); ++i) {
                if (progressMonitor.isCancelAllTasks()) {
                    progressMonitor.setResult(3);
                    progressMonitor.setState(0);
                    return;
                }
                final ZipParameters fileParameters = (ZipParameters)parameters.clone();
                progressMonitor.setFileName(fileList.get(i).getAbsolutePath());
                if (!fileList.get(i).isDirectory()) {
                    if (fileParameters.isEncryptFiles() && fileParameters.getEncryptionMethod() == 0) {
                        progressMonitor.setCurrentOperation(3);
                        fileParameters.setSourceFileCRC((int)CRCUtil.computeFileCRC(fileList.get(i).getAbsolutePath(), progressMonitor));
                        progressMonitor.setCurrentOperation(0);
                        if (progressMonitor.isCancelAllTasks()) {
                            progressMonitor.setResult(3);
                            progressMonitor.setState(0);
                            return;
                        }
                    }
                    if (Zip4jUtil.getFileLengh(fileList.get(i)) == 0L) {
                        fileParameters.setCompressionMethod(0);
                    }
                }
                outputStream.putNextEntry(fileList.get(i), fileParameters);
                if (fileList.get(i).isDirectory()) {
                    outputStream.closeEntry();
                }
                else {
                    inputStream = new FileInputStream(fileList.get(i));
                    while ((readLen = inputStream.read(readBuff)) != -1) {
                        if (progressMonitor.isCancelAllTasks()) {
                            progressMonitor.setResult(3);
                            progressMonitor.setState(0);
                            return;
                        }
                        outputStream.write(readBuff, 0, readLen);
                        progressMonitor.updateWorkCompleted(readLen);
                    }
                    outputStream.closeEntry();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                }
            }
            outputStream.finish();
            progressMonitor.endProgressMonitorSuccess();
        }
        catch (final ZipException e) {
            progressMonitor.endProgressMonitorError(e);
            throw e;
        }
        catch (final Exception e2) {
            progressMonitor.endProgressMonitorError(e2);
            throw new ZipException(e2);
        }
        finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                }
                catch (final IOException ex) {}
            }
            if (outputStream != null) {
                try {
                    outputStream.close();
                }
                catch (final IOException ex2) {}
            }
        }
    }
    
    public void addStreamToZip(final InputStream inputStream, final ZipParameters parameters) throws ZipException {
        if (inputStream == null || parameters == null) {
            throw new ZipException("one of the input parameters is null, cannot add stream to zip");
        }
        ZipOutputStream outputStream = null;
        try {
            this.checkParameters(parameters);
            final boolean isZipFileAlreadExists = Zip4jUtil.checkFileExists(this.zipModel.getZipFile());
            final SplitOutputStream splitOutputStream = new SplitOutputStream(new File(this.zipModel.getZipFile()), this.zipModel.getSplitLength());
            outputStream = new ZipOutputStream(splitOutputStream, this.zipModel);
            if (isZipFileAlreadExists) {
                if (this.zipModel.getEndCentralDirRecord() == null) {
                    throw new ZipException("invalid end of central directory record");
                }
                splitOutputStream.seek(this.zipModel.getEndCentralDirRecord().getOffsetOfStartOfCentralDir());
            }
            final byte[] readBuff = new byte[4096];
            int readLen = -1;
            outputStream.putNextEntry(null, parameters);
            if (!parameters.getFileNameInZip().endsWith("/") && !parameters.getFileNameInZip().endsWith("\\")) {
                while ((readLen = inputStream.read(readBuff)) != -1) {
                    outputStream.write(readBuff, 0, readLen);
                }
            }
            outputStream.closeEntry();
            outputStream.finish();
        }
        catch (final ZipException e) {
            throw e;
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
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
    
    public void addFolderToZip(final File file, final ZipParameters parameters, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        if (file == null || parameters == null) {
            throw new ZipException("one of the input parameters is null, cannot add folder to zip");
        }
        if (!Zip4jUtil.checkFileExists(file.getAbsolutePath())) {
            throw new ZipException("input folder does not exist");
        }
        if (!file.isDirectory()) {
            throw new ZipException("input file is not a folder, user addFileToZip method to add files");
        }
        if (!Zip4jUtil.checkFileReadAccess(file.getAbsolutePath())) {
            throw new ZipException("cannot read folder: " + file.getAbsolutePath());
        }
        String rootFolderPath = null;
        if (parameters.isIncludeRootFolder()) {
            if (file.getAbsolutePath() != null) {
                rootFolderPath = ((file.getAbsoluteFile().getParentFile() != null) ? file.getAbsoluteFile().getParentFile().getAbsolutePath() : "");
            }
            else {
                rootFolderPath = ((file.getParentFile() != null) ? file.getParentFile().getAbsolutePath() : "");
            }
        }
        else {
            rootFolderPath = file.getAbsolutePath();
        }
        parameters.setDefaultFolderPath(rootFolderPath);
        ArrayList fileList = Zip4jUtil.getFilesInDirectoryRec(file, parameters.isReadHiddenFiles());
        if (parameters.isIncludeRootFolder()) {
            if (fileList == null) {
                fileList = new ArrayList();
            }
            fileList.add(file);
        }
        this.addFiles(fileList, parameters, progressMonitor, runInThread);
    }
    
    private void checkParameters(final ZipParameters parameters) throws ZipException {
        if (parameters == null) {
            throw new ZipException("cannot validate zip parameters");
        }
        if (parameters.getCompressionMethod() != 0 && parameters.getCompressionMethod() != 8) {
            throw new ZipException("unsupported compression type");
        }
        if (parameters.getCompressionMethod() == 8 && parameters.getCompressionLevel() < 0 && parameters.getCompressionLevel() > 9) {
            throw new ZipException("invalid compression level. compression level dor deflate should be in the range of 0-9");
        }
        if (parameters.isEncryptFiles()) {
            if (parameters.getEncryptionMethod() != 0 && parameters.getEncryptionMethod() != 99) {
                throw new ZipException("unsupported encryption method");
            }
            if (parameters.getPassword() == null || parameters.getPassword().length <= 0) {
                throw new ZipException("input password is empty or null");
            }
        }
        else {
            parameters.setAesKeyStrength(-1);
            parameters.setEncryptionMethod(-1);
        }
    }
    
    private void removeFilesIfExists(final ArrayList fileList, final ZipParameters parameters, final ProgressMonitor progressMonitor) throws ZipException {
        if (this.zipModel == null || this.zipModel.getCentralDirectory() == null || this.zipModel.getCentralDirectory().getFileHeaders() == null || this.zipModel.getCentralDirectory().getFileHeaders().size() <= 0) {
            return;
        }
        RandomAccessFile outputStream = null;
        try {
            for (int i = 0; i < fileList.size(); ++i) {
                final File file = fileList.get(i);
                final String fileName = Zip4jUtil.getRelativeFileName(file.getAbsolutePath(), parameters.getRootFolderInZip(), parameters.getDefaultFolderPath());
                final FileHeader fileHeader = Zip4jUtil.getFileHeader(this.zipModel, fileName);
                if (fileHeader != null) {
                    if (outputStream != null) {
                        outputStream.close();
                        outputStream = null;
                    }
                    final ArchiveMaintainer archiveMaintainer = new ArchiveMaintainer();
                    progressMonitor.setCurrentOperation(2);
                    final HashMap retMap = archiveMaintainer.initRemoveZipFile(this.zipModel, fileHeader, progressMonitor);
                    if (progressMonitor.isCancelAllTasks()) {
                        progressMonitor.setResult(3);
                        progressMonitor.setState(0);
                        return;
                    }
                    progressMonitor.setCurrentOperation(0);
                    if (outputStream == null) {
                        outputStream = this.prepareFileOutputStream();
                        if (retMap != null && retMap.get("offsetCentralDir") != null) {
                            long offsetCentralDir = -1L;
                            try {
                                offsetCentralDir = Long.parseLong(retMap.get("offsetCentralDir"));
                            }
                            catch (final NumberFormatException e) {
                                throw new ZipException("NumberFormatException while parsing offset central directory. Cannot update already existing file header");
                            }
                            catch (final Exception e2) {
                                throw new ZipException("Error while parsing offset central directory. Cannot update already existing file header");
                            }
                            if (offsetCentralDir >= 0L) {
                                outputStream.seek(offsetCentralDir);
                            }
                        }
                    }
                }
            }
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
    
    private RandomAccessFile prepareFileOutputStream() throws ZipException {
        final String outPath = this.zipModel.getZipFile();
        if (!Zip4jUtil.isStringNotNullAndNotEmpty(outPath)) {
            throw new ZipException("invalid output path");
        }
        try {
            final File outFile = new File(outPath);
            if (!outFile.getParentFile().exists()) {
                outFile.getParentFile().mkdirs();
            }
            return new RandomAccessFile(outFile, "rw");
        }
        catch (final FileNotFoundException e) {
            throw new ZipException(e);
        }
    }
    
    private EndCentralDirRecord createEndOfCentralDirectoryRecord() {
        final EndCentralDirRecord endCentralDirRecord = new EndCentralDirRecord();
        endCentralDirRecord.setSignature(101010256L);
        endCentralDirRecord.setNoOfThisDisk(0);
        endCentralDirRecord.setTotNoOfEntriesInCentralDir(0);
        endCentralDirRecord.setTotNoOfEntriesInCentralDirOnThisDisk(0);
        endCentralDirRecord.setOffsetOfStartOfCentralDir(0L);
        return endCentralDirRecord;
    }
    
    private long calculateTotalWork(final ArrayList fileList, final ZipParameters parameters) throws ZipException {
        if (fileList == null) {
            throw new ZipException("file list is null, cannot calculate total work");
        }
        long totalWork = 0L;
        for (int i = 0; i < fileList.size(); ++i) {
            if (fileList.get(i) instanceof File && fileList.get(i).exists()) {
                if (parameters.isEncryptFiles() && parameters.getEncryptionMethod() == 0) {
                    totalWork += Zip4jUtil.getFileLengh(fileList.get(i)) * 2L;
                }
                else {
                    totalWork += Zip4jUtil.getFileLengh(fileList.get(i));
                }
                if (this.zipModel.getCentralDirectory() != null && this.zipModel.getCentralDirectory().getFileHeaders() != null && this.zipModel.getCentralDirectory().getFileHeaders().size() > 0) {
                    final String relativeFileName = Zip4jUtil.getRelativeFileName(fileList.get(i).getAbsolutePath(), parameters.getRootFolderInZip(), parameters.getDefaultFolderPath());
                    final FileHeader fileHeader = Zip4jUtil.getFileHeader(this.zipModel, relativeFileName);
                    if (fileHeader != null) {
                        totalWork += Zip4jUtil.getFileLengh(new File(this.zipModel.getZipFile())) - fileHeader.getCompressedSize();
                    }
                }
            }
        }
        return totalWork;
    }
}
