// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

import net.lingala.zip4j.unzip.UnzipEngine;
import java.io.FileOutputStream;
import net.lingala.zip4j.crypto.IDecrypter;

public class UnzipEngineParameters
{
    private ZipModel zipModel;
    private FileHeader fileHeader;
    private LocalFileHeader localFileHeader;
    private IDecrypter iDecryptor;
    private FileOutputStream outputStream;
    private UnzipEngine unzipEngine;
    
    public ZipModel getZipModel() {
        return this.zipModel;
    }
    
    public void setZipModel(final ZipModel zipModel) {
        this.zipModel = zipModel;
    }
    
    public FileHeader getFileHeader() {
        return this.fileHeader;
    }
    
    public void setFileHeader(final FileHeader fileHeader) {
        this.fileHeader = fileHeader;
    }
    
    public LocalFileHeader getLocalFileHeader() {
        return this.localFileHeader;
    }
    
    public void setLocalFileHeader(final LocalFileHeader localFileHeader) {
        this.localFileHeader = localFileHeader;
    }
    
    public IDecrypter getIDecryptor() {
        return this.iDecryptor;
    }
    
    public void setIDecryptor(final IDecrypter decrypter) {
        this.iDecryptor = decrypter;
    }
    
    public FileOutputStream getOutputStream() {
        return this.outputStream;
    }
    
    public void setOutputStream(final FileOutputStream outputStream) {
        this.outputStream = outputStream;
    }
    
    public UnzipEngine getUnzipEngine() {
        return this.unzipEngine;
    }
    
    public void setUnzipEngine(final UnzipEngine unzipEngine) {
        this.unzipEngine = unzipEngine;
    }
}
