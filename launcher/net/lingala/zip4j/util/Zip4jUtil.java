// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.util;

import java.nio.ByteBuffer;
import java.io.UnsupportedEncodingException;
import java.util.List;
import java.util.Collection;
import java.util.Arrays;
import java.util.ArrayList;
import net.lingala.zip4j.model.FileHeader;
import net.lingala.zip4j.model.ZipModel;
import java.util.Calendar;
import java.util.TimeZone;
import java.io.File;
import net.lingala.zip4j.exception.ZipException;

public class Zip4jUtil
{
    public static boolean isStringNotNullAndNotEmpty(final String str) {
        return str != null && str.trim().length() > 0;
    }
    
    public static boolean checkOutputFolder(final String path) throws ZipException {
        if (!isStringNotNullAndNotEmpty(path)) {
            throw new ZipException(new NullPointerException("output path is null"));
        }
        final File file = new File(path);
        if (file.exists()) {
            if (!file.isDirectory()) {
                throw new ZipException("output folder is not valid");
            }
            if (!file.canWrite()) {
                throw new ZipException("no write access to output folder");
            }
        }
        else {
            try {
                file.mkdirs();
                if (!file.isDirectory()) {
                    throw new ZipException("output folder is not valid");
                }
                if (!file.canWrite()) {
                    throw new ZipException("no write access to destination folder");
                }
            }
            catch (final Exception e) {
                throw new ZipException("Cannot create destination folder");
            }
        }
        return true;
    }
    
    public static boolean checkFileReadAccess(final String path) throws ZipException {
        if (!isStringNotNullAndNotEmpty(path)) {
            throw new ZipException("path is null");
        }
        if (!checkFileExists(path)) {
            throw new ZipException("file does not exist: " + path);
        }
        try {
            final File file = new File(path);
            return file.canRead();
        }
        catch (final Exception e) {
            throw new ZipException("cannot read zip file");
        }
    }
    
    public static boolean checkFileWriteAccess(final String path) throws ZipException {
        if (!isStringNotNullAndNotEmpty(path)) {
            throw new ZipException("path is null");
        }
        if (!checkFileExists(path)) {
            throw new ZipException("file does not exist: " + path);
        }
        try {
            final File file = new File(path);
            return file.canWrite();
        }
        catch (final Exception e) {
            throw new ZipException("cannot read zip file");
        }
    }
    
    public static boolean checkFileExists(final String path) throws ZipException {
        if (!isStringNotNullAndNotEmpty(path)) {
            throw new ZipException("path is null");
        }
        final File file = new File(path);
        return checkFileExists(file);
    }
    
    public static boolean checkFileExists(final File file) throws ZipException {
        if (file == null) {
            throw new ZipException("cannot check if file exists: input file is null");
        }
        return file.exists();
    }
    
    public static boolean isWindows() {
        final String os = System.getProperty("os.name").toLowerCase();
        return os.indexOf("win") >= 0;
    }
    
    public static void setFileReadOnly(final File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null. cannot set read only file attribute");
        }
        if (file.exists()) {
            file.setReadOnly();
        }
    }
    
    public static void setFileHidden(final File file) throws ZipException {
    }
    
    public static void setFileArchive(final File file) throws ZipException {
    }
    
    public static void setFileSystemMode(final File file) throws ZipException {
    }
    
    public static long getLastModifiedFileTime(final File file, final TimeZone timeZone) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null, cannot read last modified file time");
        }
        if (!file.exists()) {
            throw new ZipException("input file does not exist, cannot read last modified file time");
        }
        return file.lastModified();
    }
    
    public static String getFileNameFromFilePath(final File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null, cannot get file name");
        }
        if (file.isDirectory()) {
            return null;
        }
        return file.getName();
    }
    
    public static long getFileLengh(final String file) throws ZipException {
        if (!isStringNotNullAndNotEmpty(file)) {
            throw new ZipException("invalid file name");
        }
        return getFileLengh(new File(file));
    }
    
    public static long getFileLengh(final File file) throws ZipException {
        if (file == null) {
            throw new ZipException("input file is null, cannot calculate file length");
        }
        if (file.isDirectory()) {
            return -1L;
        }
        return file.length();
    }
    
    public static long javaToDosTime(final long time) {
        final Calendar cal = Calendar.getInstance();
        cal.setTimeInMillis(time);
        final int year = cal.get(1);
        if (year < 1980) {
            return 2162688L;
        }
        return year - 1980 << 25 | cal.get(2) + 1 << 21 | cal.get(5) << 16 | cal.get(11) << 11 | cal.get(12) << 5 | cal.get(13) >> 1;
    }
    
    public static long dosToJavaTme(final int dosTime) {
        final int sec = 2 * (dosTime & 0x1F);
        final int min = dosTime >> 5 & 0x3F;
        final int hrs = dosTime >> 11 & 0x1F;
        final int day = dosTime >> 16 & 0x1F;
        final int mon = (dosTime >> 21 & 0xF) - 1;
        final int year = (dosTime >> 25 & 0x7F) + 1980;
        final Calendar cal = Calendar.getInstance();
        cal.set(year, mon, day, hrs, min, sec);
        cal.set(14, 0);
        return cal.getTime().getTime();
    }
    
    public static FileHeader getFileHeader(final ZipModel zipModel, String fileName) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot determine file header for fileName: " + fileName);
        }
        if (!isStringNotNullAndNotEmpty(fileName)) {
            throw new ZipException("file name is null, cannot determine file header for fileName: " + fileName);
        }
        FileHeader fileHeader = null;
        fileHeader = getFileHeaderWithExactMatch(zipModel, fileName);
        if (fileHeader == null) {
            fileName = fileName.replaceAll("\\\\", "/");
            fileHeader = getFileHeaderWithExactMatch(zipModel, fileName);
            if (fileHeader == null) {
                fileName = fileName.replaceAll("/", "\\\\");
                fileHeader = getFileHeaderWithExactMatch(zipModel, fileName);
            }
        }
        return fileHeader;
    }
    
    public static FileHeader getFileHeaderWithExactMatch(final ZipModel zipModel, final String fileName) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("zip model is null, cannot determine file header with exact match for fileName: " + fileName);
        }
        if (!isStringNotNullAndNotEmpty(fileName)) {
            throw new ZipException("file name is null, cannot determine file header with exact match for fileName: " + fileName);
        }
        if (zipModel.getCentralDirectory() == null) {
            throw new ZipException("central directory is null, cannot determine file header with exact match for fileName: " + fileName);
        }
        if (zipModel.getCentralDirectory().getFileHeaders() == null) {
            throw new ZipException("file Headers are null, cannot determine file header with exact match for fileName: " + fileName);
        }
        if (zipModel.getCentralDirectory().getFileHeaders().size() <= 0) {
            return null;
        }
        final ArrayList fileHeaders = zipModel.getCentralDirectory().getFileHeaders();
        for (int i = 0; i < fileHeaders.size(); ++i) {
            final FileHeader fileHeader = fileHeaders.get(i);
            final String fileNameForHdr = fileHeader.getFileName();
            if (isStringNotNullAndNotEmpty(fileNameForHdr)) {
                if (fileName.equalsIgnoreCase(fileNameForHdr)) {
                    return fileHeader;
                }
            }
        }
        return null;
    }
    
    public static int getIndexOfFileHeader(final ZipModel zipModel, final FileHeader fileHeader) throws ZipException {
        if (zipModel == null || fileHeader == null) {
            throw new ZipException("input parameters is null, cannot determine index of file header");
        }
        if (zipModel.getCentralDirectory() == null) {
            throw new ZipException("central directory is null, ccannot determine index of file header");
        }
        if (zipModel.getCentralDirectory().getFileHeaders() == null) {
            throw new ZipException("file Headers are null, cannot determine index of file header");
        }
        if (zipModel.getCentralDirectory().getFileHeaders().size() <= 0) {
            return -1;
        }
        final String fileName = fileHeader.getFileName();
        if (!isStringNotNullAndNotEmpty(fileName)) {
            throw new ZipException("file name in file header is empty or null, cannot determine index of file header");
        }
        final ArrayList fileHeaders = zipModel.getCentralDirectory().getFileHeaders();
        for (int i = 0; i < fileHeaders.size(); ++i) {
            final FileHeader fileHeaderTmp = fileHeaders.get(i);
            final String fileNameForHdr = fileHeaderTmp.getFileName();
            if (isStringNotNullAndNotEmpty(fileNameForHdr)) {
                if (fileName.equalsIgnoreCase(fileNameForHdr)) {
                    return i;
                }
            }
        }
        return -1;
    }
    
    public static ArrayList getFilesInDirectoryRec(final File path, final boolean readHiddenFiles) throws ZipException {
        if (path == null) {
            throw new ZipException("input path is null, cannot read files in the directory");
        }
        final ArrayList result = new ArrayList();
        final File[] filesAndDirs = path.listFiles();
        final List filesDirs = Arrays.asList(filesAndDirs);
        if (!path.canRead()) {
            return result;
        }
        for (int i = 0; i < filesDirs.size(); ++i) {
            final File file = filesDirs.get(i);
            if (file.isHidden() && !readHiddenFiles) {
                return result;
            }
            result.add(file);
            if (file.isDirectory()) {
                final List deeperList = getFilesInDirectoryRec(file, readHiddenFiles);
                result.addAll(deeperList);
            }
        }
        return result;
    }
    
    public static String getZipFileNameWithoutExt(final String zipFile) throws ZipException {
        if (!isStringNotNullAndNotEmpty(zipFile)) {
            throw new ZipException("zip file name is empty or null, cannot determine zip file name");
        }
        String tmpFileName = zipFile;
        if (zipFile.indexOf(System.getProperty("file.separator")) >= 0) {
            tmpFileName = zipFile.substring(zipFile.lastIndexOf(System.getProperty("file.separator")));
        }
        if (tmpFileName.indexOf(".") > 0) {
            tmpFileName = tmpFileName.substring(0, tmpFileName.lastIndexOf("."));
        }
        return tmpFileName;
    }
    
    public static byte[] convertCharset(final String str) throws ZipException {
        try {
            byte[] converted = null;
            final String charSet = detectCharSet(str);
            if (charSet.equals("Cp850")) {
                converted = str.getBytes("Cp850");
            }
            else if (charSet.equals("UTF8")) {
                converted = str.getBytes("UTF8");
            }
            else {
                converted = str.getBytes();
            }
            return converted;
        }
        catch (final UnsupportedEncodingException err) {
            return str.getBytes();
        }
        catch (final Exception e) {
            throw new ZipException(e);
        }
    }
    
    public static String decodeFileName(final byte[] data, final boolean isUTF8) {
        if (isUTF8) {
            try {
                return new String(data, "UTF8");
            }
            catch (final UnsupportedEncodingException e) {
                return new String(data);
            }
        }
        return getCp850EncodedString(data);
    }
    
    public static String getCp850EncodedString(final byte[] data) {
        try {
            final String retString = new String(data, "Cp850");
            return retString;
        }
        catch (final UnsupportedEncodingException e) {
            return new String(data);
        }
    }
    
    public static String getAbsoluteFilePath(final String filePath) throws ZipException {
        if (!isStringNotNullAndNotEmpty(filePath)) {
            throw new ZipException("filePath is null or empty, cannot get absolute file path");
        }
        final File file = new File(filePath);
        return file.getAbsolutePath();
    }
    
    public static boolean checkArrayListTypes(final ArrayList sourceList, final int type) throws ZipException {
        if (sourceList == null) {
            throw new ZipException("input arraylist is null, cannot check types");
        }
        if (sourceList.size() <= 0) {
            return true;
        }
        boolean invalidFound = false;
        switch (type) {
            case 1: {
                for (int i = 0; i < sourceList.size(); ++i) {
                    if (!(sourceList.get(i) instanceof File)) {
                        invalidFound = true;
                        break;
                    }
                }
                break;
            }
            case 2: {
                for (int i = 0; i < sourceList.size(); ++i) {
                    if (!(sourceList.get(i) instanceof String)) {
                        invalidFound = true;
                        break;
                    }
                }
                break;
            }
        }
        return !invalidFound;
    }
    
    public static String detectCharSet(final String str) throws ZipException {
        if (str == null) {
            throw new ZipException("input string is null, cannot detect charset");
        }
        try {
            byte[] byteString = str.getBytes("Cp850");
            String tempString = new String(byteString, "Cp850");
            if (str.equals(tempString)) {
                return "Cp850";
            }
            byteString = str.getBytes("UTF8");
            tempString = new String(byteString, "UTF8");
            if (str.equals(tempString)) {
                return "UTF8";
            }
            return InternalZipConstants.CHARSET_DEFAULT;
        }
        catch (final UnsupportedEncodingException e) {
            return InternalZipConstants.CHARSET_DEFAULT;
        }
        catch (final Exception e2) {
            return InternalZipConstants.CHARSET_DEFAULT;
        }
    }
    
    public static int getEncodedStringLength(final String str) throws ZipException {
        if (!isStringNotNullAndNotEmpty(str)) {
            throw new ZipException("input string is null, cannot calculate encoded String length");
        }
        final String charset = detectCharSet(str);
        return getEncodedStringLength(str, charset);
    }
    
    public static int getEncodedStringLength(final String str, final String charset) throws ZipException {
        if (!isStringNotNullAndNotEmpty(str)) {
            throw new ZipException("input string is null, cannot calculate encoded String length");
        }
        if (!isStringNotNullAndNotEmpty(charset)) {
            throw new ZipException("encoding is not defined, cannot calculate string length");
        }
        ByteBuffer byteBuffer = null;
        try {
            if (charset.equals("Cp850")) {
                byteBuffer = ByteBuffer.wrap(str.getBytes("Cp850"));
            }
            else if (charset.equals("UTF8")) {
                byteBuffer = ByteBuffer.wrap(str.getBytes("UTF8"));
            }
            else {
                byteBuffer = ByteBuffer.wrap(str.getBytes(charset));
            }
        }
        catch (final UnsupportedEncodingException e) {
            byteBuffer = ByteBuffer.wrap(str.getBytes());
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
        return byteBuffer.limit();
    }
    
    public static boolean isSupportedCharset(final String charset) throws ZipException {
        if (!isStringNotNullAndNotEmpty(charset)) {
            throw new ZipException("charset is null or empty, cannot check if it is supported");
        }
        try {
            new String("a".getBytes(), charset);
            return true;
        }
        catch (final UnsupportedEncodingException e) {
            return false;
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
    }
    
    public static ArrayList getSplitZipFiles(final ZipModel zipModel) throws ZipException {
        if (zipModel == null) {
            throw new ZipException("cannot get split zip files: zipmodel is null");
        }
        if (zipModel.getEndCentralDirRecord() == null) {
            return null;
        }
        final ArrayList retList = new ArrayList();
        final String currZipFile = zipModel.getZipFile();
        final String zipFileName = new File(currZipFile).getName();
        String partFile = null;
        if (!isStringNotNullAndNotEmpty(currZipFile)) {
            throw new ZipException("cannot get split zip files: zipfile is null");
        }
        if (!zipModel.isSplitArchive()) {
            retList.add(currZipFile);
            return retList;
        }
        final int numberOfThisDisk = zipModel.getEndCentralDirRecord().getNoOfThisDisk();
        if (numberOfThisDisk == 0) {
            retList.add(currZipFile);
            return retList;
        }
        for (int i = 0; i <= numberOfThisDisk; ++i) {
            if (i == numberOfThisDisk) {
                retList.add(zipModel.getZipFile());
            }
            else {
                String fileExt = ".z0";
                if (i > 9) {
                    fileExt = ".z";
                }
                partFile = ((zipFileName.indexOf(".") >= 0) ? currZipFile.substring(0, currZipFile.lastIndexOf(".")) : currZipFile);
                partFile = partFile + fileExt + (i + 1);
                retList.add(partFile);
            }
        }
        return retList;
    }
    
    public static String getRelativeFileName(final String file, final String rootFolderInZip, final String rootFolderPath) throws ZipException {
        if (!isStringNotNullAndNotEmpty(file)) {
            throw new ZipException("input file path/name is empty, cannot calculate relative file name");
        }
        String fileName = null;
        if (isStringNotNullAndNotEmpty(rootFolderPath)) {
            final File rootFolderFile = new File(rootFolderPath);
            String rootFolderFileRef = rootFolderFile.getPath();
            if (!rootFolderFileRef.endsWith(InternalZipConstants.FILE_SEPARATOR)) {
                rootFolderFileRef += InternalZipConstants.FILE_SEPARATOR;
            }
            String tmpFileName = file.substring(rootFolderFileRef.length());
            if (tmpFileName.startsWith(System.getProperty("file.separator"))) {
                tmpFileName = tmpFileName.substring(1);
            }
            final File tmpFile = new File(file);
            if (tmpFile.isDirectory()) {
                tmpFileName = tmpFileName.replaceAll("\\\\", "/");
                tmpFileName += "/";
            }
            else {
                String bkFileName = tmpFileName.substring(0, tmpFileName.lastIndexOf(tmpFile.getName()));
                bkFileName = bkFileName.replaceAll("\\\\", "/");
                tmpFileName = bkFileName + tmpFile.getName();
            }
            fileName = tmpFileName;
        }
        else {
            final File relFile = new File(file);
            if (relFile.isDirectory()) {
                fileName = relFile.getName() + "/";
            }
            else {
                fileName = getFileNameFromFilePath(new File(file));
            }
        }
        if (isStringNotNullAndNotEmpty(rootFolderInZip)) {
            fileName = rootFolderInZip + fileName;
        }
        if (!isStringNotNullAndNotEmpty(fileName)) {
            throw new ZipException("Error determining file name");
        }
        return fileName;
    }
    
    public static long[] getAllHeaderSignatures() {
        final long[] allSigs = { 67324752L, 134695760L, 33639248L, 101010256L, 84233040L, 134630224L, 134695760L, 117853008L, 101075792L, 1L, 39169L };
        return allSigs;
    }
}
