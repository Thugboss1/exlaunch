// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.unzip;

import net.lingala.zip4j.io.ZipInputStream;
import net.lingala.zip4j.util.Zip4jUtil;
import java.io.File;
import net.lingala.zip4j.util.InternalZipConstants;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.CentralDirectory;
import java.util.ArrayList;
import net.lingala.zip4j.progress.ProgressMonitor;
import net.lingala.zip4j.model.UnzipParameters;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.ZipModel;

public class Unzip
{
    private ZipModel zipModel;
    
    public Unzip(final ZipModel zipModel) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("ZipModel is null");
        }
        this.zipModel = zipModel;
    }
    
    public void extractAll(final UnzipParameters unzipParameters, final String outPath, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        final CentralDirectory centralDirectory = this.zipModel.getCentralDirectory();
        if (centralDirectory == null || centralDirectory.getFileHeaders() == null) {
            throw new ZipException("invalid central directory in zipModel");
        }
        final ArrayList fileHeaders = centralDirectory.getFileHeaders();
        progressMonitor.setCurrentOperation(1);
        progressMonitor.setTotalWork(this.calculateTotalWork(fileHeaders));
        progressMonitor.setState(1);
        if (runInThread) {
            final Thread thread = new Thread("Zip4j") {
                @Override
                public void run() {
                    try {
                        Unzip.this.initExtractAll(fileHeaders, unzipParameters, progressMonitor, outPath);
                        progressMonitor.endProgressMonitorSuccess();
                    }
                    catch (final ZipException ex) {}
                }
            };
            thread.start();
        }
        else {
            this.initExtractAll(fileHeaders, unzipParameters, progressMonitor, outPath);
        }
    }
    
    private void initExtractAll(final ArrayList fileHeaders, final UnzipParameters unzipParameters, final ProgressMonitor progressMonitor, final String outPath) throws ZipException {
        for (int i = 0; i < fileHeaders.size(); ++i) {
            final FileHeader fileHeader = fileHeaders.get(i);
            this.initExtractFile(fileHeader, outPath, unzipParameters, null, progressMonitor);
            if (progressMonitor.isCancelAllTasks()) {
                progressMonitor.setResult(3);
                progressMonitor.setState(0);
                return;
            }
        }
    }
    
    public void extractFile(final FileHeader fileHeader, final String outPath, final UnzipParameters unzipParameters, final String newFileName, final ProgressMonitor progressMonitor, final boolean runInThread) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("fileHeader is null");
        }
        progressMonitor.setCurrentOperation(1);
        progressMonitor.setTotalWork(fileHeader.getCompressedSize());
        progressMonitor.setState(1);
        progressMonitor.setPercentDone(0);
        progressMonitor.setFileName(fileHeader.getFileName());
        if (runInThread) {
            final Thread thread = new Thread("Zip4j") {
                @Override
                public void run() {
                    try {
                        Unzip.this.initExtractFile(fileHeader, outPath, unzipParameters, newFileName, progressMonitor);
                        progressMonitor.endProgressMonitorSuccess();
                    }
                    catch (final ZipException ex) {}
                }
            };
            thread.start();
        }
        else {
            this.initExtractFile(fileHeader, outPath, unzipParameters, newFileName, progressMonitor);
            progressMonitor.endProgressMonitorSuccess();
        }
    }
    
    private void initExtractFile(final FileHeader fileHeader, String outPath, final UnzipParameters unzipParameters, final String newFileName, final ProgressMonitor progressMonitor) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("fileHeader is null");
        }
        try {
            progressMonitor.setFileName(fileHeader.getFileName());
            if (!outPath.endsWith(InternalZipConstants.FILE_SEPARATOR)) {
                outPath += InternalZipConstants.FILE_SEPARATOR;
            }
            final String fileName = fileHeader.getFileName();
            final String completePath = outPath + fileName;
            if (!new File(completePath).getCanonicalPath().startsWith(new File(outPath).getCanonicalPath())) {
                throw new ZipException("illegal file name that breaks out of the target directory: " + fileHeader.getFileName());
            }
            if (fileHeader.isDirectory()) {
                try {
                    if (!Zip4jUtil.isStringNotNullAndNotEmpty(fileName)) {
                        return;
                    }
                    final File file = new File(completePath);
                    if (!file.exists()) {
                        file.mkdirs();
                    }
                    return;
                }
                catch (final Exception e) {
                    progressMonitor.endProgressMonitorError(e);
                    throw new ZipException(e);
                }
            }
            this.checkOutputDirectoryStructure(fileHeader, outPath, newFileName);
            final UnzipEngine unzipEngine = new UnzipEngine(this.zipModel, fileHeader);
            try {
                unzipEngine.unzipFile(progressMonitor, outPath, newFileName, unzipParameters);
            }
            catch (final Exception e2) {
                progressMonitor.endProgressMonitorError(e2);
                throw new ZipException(e2);
            }
        }
        catch (final ZipException e3) {
            progressMonitor.endProgressMonitorError(e3);
            throw e3;
        }
        catch (final Exception e4) {
            progressMonitor.endProgressMonitorError(e4);
            throw new ZipException(e4);
        }
    }
    
    public ZipInputStream getInputStream(final FileHeader fileHeader) throws ZipException {
        final UnzipEngine unzipEngine = new UnzipEngine(this.zipModel, fileHeader);
        return unzipEngine.getInputStream();
    }
    
    private void checkOutputDirectoryStructure(final FileHeader fileHeader, final String outPath, final String newFileName) throws ZipException {
        if (fileHeader == null || !Zip4jUtil.isStringNotNullAndNotEmpty(outPath)) {
            throw new ZipException("Cannot check output directory structure...one of the parameters was null");
        }
        String fileName = fileHeader.getFileName();
        if (Zip4jUtil.isStringNotNullAndNotEmpty(newFileName)) {
            fileName = newFileName;
        }
        if (!Zip4jUtil.isStringNotNullAndNotEmpty(fileName)) {
            return;
        }
        final String compOutPath = outPath + fileName;
        try {
            final File file = new File(compOutPath);
            final String parentDir = file.getParent();
            final File parentDirFile = new File(parentDir);
            if (!parentDirFile.exists()) {
                parentDirFile.mkdirs();
            }
        }
        catch (final Exception e) {
            throw new ZipException(e);
        }
    }
    
    private long calculateTotalWork(final ArrayList fileHeaders) throws ZipException {
        if (fileHeaders == null) {
            throw new ZipException("fileHeaders is null, cannot calculate total work");
        }
        long totalWork = 0L;
        for (int i = 0; i < fileHeaders.size(); ++i) {
            final FileHeader fileHeader = fileHeaders.get(i);
            if (fileHeader.getZip64ExtendedInfo() != null && fileHeader.getZip64ExtendedInfo().getUnCompressedSize() > 0L) {
                totalWork += fileHeader.getZip64ExtendedInfo().getCompressedSize();
            }
            else {
                totalWork += fileHeader.getCompressedSize();
            }
        }
        return totalWork;
    }
}
