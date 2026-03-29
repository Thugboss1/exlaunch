// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.util;

import java.io.InputStream;
import java.io.IOException;
import java.util.zip.CRC32;
import java.io.FileInputStream;
import java.io.File;
import net.lingala.zip4j.exception.ZipException;
import net.lingala.zip4j.progress.ProgressMonitor;

public class CRCUtil
{
    private static final int BUF_SIZE = 16384;
    
    public static long computeFileCRC(final String inputFile) throws ZipException {
        return computeFileCRC(inputFile, null);
    }
    
    public static long computeFileCRC(final String inputFile, final ProgressMonitor progressMonitor) throws ZipException {
        if (!Zip4jUtil.isStringNotNullAndNotEmpty(inputFile)) {
            throw new ZipException("input file is null or empty, cannot calculate CRC for the file");
        }
        InputStream inputStream = null;
        try {
            Zip4jUtil.checkFileReadAccess(inputFile);
            inputStream = new FileInputStream(new File(inputFile));
            final byte[] buff = new byte[16384];
            int readLen = -2;
            final CRC32 crc32 = new CRC32();
            while ((readLen = inputStream.read(buff)) != -1) {
                crc32.update(buff, 0, readLen);
                if (progressMonitor != null) {
                    progressMonitor.updateWorkCompleted(readLen);
                    if (progressMonitor.isCancelAllTasks()) {
                        progressMonitor.setResult(3);
                        progressMonitor.setState(0);
                        return 0L;
                    }
                    continue;
                }
            }
            return crc32.getValue();
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
        catch (final Exception e2) {
            throw new ZipException(e2);
        }
        finally {
            if (inputStream != null) {
                try {
                    inputStream.close();
                }
                catch (final IOException e3) {
                    throw new ZipException("error while closing the file after calculating crc");
                }
            }
        }
    }
}
