// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.model;

import net.lingala.zip4j.util.InternalZipConstants;
import net.lingala.zip4j.util.Zip4jUtil;
import java.util.TimeZone;

public class ZipParameters implements Cloneable
{
    private int compressionMethod;
    private int compressionLevel;
    private boolean encryptFiles;
    private int encryptionMethod;
    private boolean readHiddenFiles;
    private char[] password;
    private int aesKeyStrength;
    private boolean includeRootFolder;
    private String rootFolderInZip;
    private TimeZone timeZone;
    private int sourceFileCRC;
    private String defaultFolderPath;
    private String fileNameInZip;
    private boolean isSourceExternalStream;
    
    public ZipParameters() {
        this.compressionMethod = 8;
        this.encryptFiles = false;
        this.readHiddenFiles = true;
        this.encryptionMethod = -1;
        this.aesKeyStrength = -1;
        this.includeRootFolder = true;
        this.timeZone = TimeZone.getDefault();
    }
    
    public int getCompressionMethod() {
        return this.compressionMethod;
    }
    
    public void setCompressionMethod(final int compressionMethod) {
        this.compressionMethod = compressionMethod;
    }
    
    public boolean isEncryptFiles() {
        return this.encryptFiles;
    }
    
    public void setEncryptFiles(final boolean encryptFiles) {
        this.encryptFiles = encryptFiles;
    }
    
    public int getEncryptionMethod() {
        return this.encryptionMethod;
    }
    
    public void setEncryptionMethod(final int encryptionMethod) {
        this.encryptionMethod = encryptionMethod;
    }
    
    public int getCompressionLevel() {
        return this.compressionLevel;
    }
    
    public void setCompressionLevel(final int compressionLevel) {
        this.compressionLevel = compressionLevel;
    }
    
    public boolean isReadHiddenFiles() {
        return this.readHiddenFiles;
    }
    
    public void setReadHiddenFiles(final boolean readHiddenFiles) {
        this.readHiddenFiles = readHiddenFiles;
    }
    
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }
    
    public char[] getPassword() {
        return this.password;
    }
    
    public void setPassword(final String password) {
        if (password == null) {
            return;
        }
        this.setPassword(password.toCharArray());
    }
    
    public void setPassword(final char[] password) {
        this.password = password;
    }
    
    public int getAesKeyStrength() {
        return this.aesKeyStrength;
    }
    
    public void setAesKeyStrength(final int aesKeyStrength) {
        this.aesKeyStrength = aesKeyStrength;
    }
    
    public boolean isIncludeRootFolder() {
        return this.includeRootFolder;
    }
    
    public void setIncludeRootFolder(final boolean includeRootFolder) {
        this.includeRootFolder = includeRootFolder;
    }
    
    public String getRootFolderInZip() {
        return this.rootFolderInZip;
    }
    
    public void setRootFolderInZip(String rootFolderInZip) {
        if (Zip4jUtil.isStringNotNullAndNotEmpty(rootFolderInZip)) {
            if (!rootFolderInZip.endsWith("\\") && !rootFolderInZip.endsWith("/")) {
                rootFolderInZip += InternalZipConstants.FILE_SEPARATOR;
            }
            rootFolderInZip = rootFolderInZip.replaceAll("\\\\", "/");
        }
        this.rootFolderInZip = rootFolderInZip;
    }
    
    public TimeZone getTimeZone() {
        return this.timeZone;
    }
    
    public void setTimeZone(final TimeZone timeZone) {
        this.timeZone = timeZone;
    }
    
    public int getSourceFileCRC() {
        return this.sourceFileCRC;
    }
    
    public void setSourceFileCRC(final int sourceFileCRC) {
        this.sourceFileCRC = sourceFileCRC;
    }
    
    public String getDefaultFolderPath() {
        return this.defaultFolderPath;
    }
    
    public void setDefaultFolderPath(final String defaultFolderPath) {
        this.defaultFolderPath = defaultFolderPath;
    }
    
    public String getFileNameInZip() {
        return this.fileNameInZip;
    }
    
    public void setFileNameInZip(final String fileNameInZip) {
        this.fileNameInZip = fileNameInZip;
    }
    
    public boolean isSourceExternalStream() {
        return this.isSourceExternalStream;
    }
    
    public void setSourceExternalStream(final boolean isSourceExternalStream) {
        this.isSourceExternalStream = isSourceExternalStream;
    }
}
