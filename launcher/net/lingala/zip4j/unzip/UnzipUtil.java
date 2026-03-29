// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.unzip;

import net.lingala.zip4j.util.Zip4jUtil;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.model.UnzipParameters;
import java.io.File;
import net.lingala.zip4j.model.FileHeader;

public class UnzipUtil
{
    public static void applyFileAttributes(final FileHeader fileHeader, final File file) throws ZipException {
        applyFileAttributes(fileHeader, file, null);
    }
    
    public static void applyFileAttributes(final FileHeader fileHeader, final File file, final UnzipParameters unzipParameters) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("cannot set file properties: file header is null");
        }
        if (file == null) {
            throw new ZipException("cannot set file properties: output file is null");
        }
        if (!Zip4jUtil.checkFileExists(file)) {
            throw new ZipException("cannot set file properties: file doesnot exist");
        }
        if (unzipParameters == null || !unzipParameters.isIgnoreDateTimeAttributes()) {
            setFileLastModifiedTime(fileHeader, file);
        }
        if (unzipParameters == null) {
            setFileAttributes(fileHeader, file, true, true, true, true);
        }
        else if (unzipParameters.isIgnoreAllFileAttributes()) {
            setFileAttributes(fileHeader, file, false, false, false, false);
        }
        else {
            setFileAttributes(fileHeader, file, !unzipParameters.isIgnoreReadOnlyFileAttribute(), !unzipParameters.isIgnoreHiddenFileAttribute(), !unzipParameters.isIgnoreArchiveFileAttribute(), !unzipParameters.isIgnoreSystemFileAttribute());
        }
    }
    
    private static void setFileAttributes(final FileHeader fileHeader, final File file, final boolean setReadOnly, final boolean setHidden, final boolean setArchive, final boolean setSystem) throws ZipException {
        if (fileHeader == null) {
            throw new ZipException("invalid file header. cannot set file attributes");
        }
        final byte[] externalAttrbs = fileHeader.getExternalFileAttr();
        if (externalAttrbs == null) {
            return;
        }
        final int atrrib = externalAttrbs[0];
        switch (atrrib) {
            case 1: {
                if (setReadOnly) {
                    Zip4jUtil.setFileReadOnly(file);
                    break;
                }
                break;
            }
            case 2:
            case 18: {
                if (setHidden) {
                    Zip4jUtil.setFileHidden(file);
                    break;
                }
                break;
            }
            case 32:
            case 48: {
                if (setArchive) {
                    Zip4jUtil.setFileArchive(file);
                    break;
                }
                break;
            }
            case 3: {
                if (setReadOnly) {
                    Zip4jUtil.setFileReadOnly(file);
                }
                if (setHidden) {
                    Zip4jUtil.setFileHidden(file);
                    break;
                }
                break;
            }
            case 33: {
                if (setArchive) {
                    Zip4jUtil.setFileArchive(file);
                }
                if (setReadOnly) {
                    Zip4jUtil.setFileReadOnly(file);
                    break;
                }
                break;
            }
            case 34:
            case 50: {
                if (setArchive) {
                    Zip4jUtil.setFileArchive(file);
                }
                if (setHidden) {
                    Zip4jUtil.setFileHidden(file);
                    break;
                }
                break;
            }
            case 35: {
                if (setArchive) {
                    Zip4jUtil.setFileArchive(file);
                }
                if (setReadOnly) {
                    Zip4jUtil.setFileReadOnly(file);
                }
                if (setHidden) {
                    Zip4jUtil.setFileHidden(file);
                    break;
                }
                break;
            }
            case 38: {
                if (setReadOnly) {
                    Zip4jUtil.setFileReadOnly(file);
                }
                if (setHidden) {
                    Zip4jUtil.setFileHidden(file);
                }
                if (setSystem) {
                    Zip4jUtil.setFileSystemMode(file);
                    break;
                }
                break;
            }
        }
    }
    
    private static void setFileLastModifiedTime(final FileHeader fileHeader, final File file) throws ZipException {
        if (fileHeader.getLastModFileTime() <= 0) {
            return;
        }
        if (file.exists()) {
            file.setLastModified(Zip4jUtil.dosToJavaTme(fileHeader.getLastModFileTime()));
        }
    }
}
