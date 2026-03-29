// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.io;

import net.lingala.zip4j.util.Raw;
import java.io.IOException;
import net.lingala.zip4j.exception.ZipException;
import java.io.FileNotFoundException;
import net.lingala.zip4j.util.Zip4jUtil;
import java.io.File;
import java.io.RandomAccessFile;
import java.io.OutputStream;

public class SplitOutputStream extends OutputStream
{
    private RandomAccessFile raf;
    private long splitLength;
    private File zipFile;
    private File outFile;
    private int currSplitFileCounter;
    private long bytesWrittenForThisPart;
    
    public SplitOutputStream(final String name) throws FileNotFoundException, ZipException {
        this(Zip4jUtil.isStringNotNullAndNotEmpty(name) ? new File(name) : null);
    }
    
    public SplitOutputStream(final File file) throws FileNotFoundException, ZipException {
        this(file, -1L);
    }
    
    public SplitOutputStream(final String name, final long splitLength) throws FileNotFoundException, ZipException {
        this(Zip4jUtil.isStringNotNullAndNotEmpty(name) ? null : new File(name), splitLength);
    }
    
    public SplitOutputStream(final File file, final long splitLength) throws FileNotFoundException, ZipException {
        if (splitLength >= 0L && splitLength < 65536L) {
            throw new ZipException("split length less than minimum allowed split length of 65536 Bytes");
        }
        this.raf = new RandomAccessFile(file, "rw");
        this.splitLength = splitLength;
        this.outFile = file;
        this.zipFile = file;
        this.currSplitFileCounter = 0;
        this.bytesWrittenForThisPart = 0L;
    }
    
    @Override
    public void write(final int b) throws IOException {
        final byte[] buff = { (byte)b };
        this.write(buff, 0, 1);
    }
    
    @Override
    public void write(final byte[] b) throws IOException {
        this.write(b, 0, b.length);
    }
    
    @Override
    public void write(final byte[] b, final int off, final int len) throws IOException {
        if (len <= 0) {
            return;
        }
        if (this.splitLength != -1L) {
            if (this.splitLength < 65536L) {
                throw new IOException("split length less than minimum allowed split length of 65536 Bytes");
            }
            if (this.bytesWrittenForThisPart >= this.splitLength) {
                this.startNextSplitFile();
                this.raf.write(b, off, len);
                this.bytesWrittenForThisPart = len;
            }
            else if (this.bytesWrittenForThisPart + len > this.splitLength) {
                if (this.isHeaderData(b)) {
                    this.startNextSplitFile();
                    this.raf.write(b, off, len);
                    this.bytesWrittenForThisPart = len;
                }
                else {
                    this.raf.write(b, off, (int)(this.splitLength - this.bytesWrittenForThisPart));
                    this.startNextSplitFile();
                    this.raf.write(b, off + (int)(this.splitLength - this.bytesWrittenForThisPart), (int)(len - (this.splitLength - this.bytesWrittenForThisPart)));
                    this.bytesWrittenForThisPart = len - (this.splitLength - this.bytesWrittenForThisPart);
                }
            }
            else {
                this.raf.write(b, off, len);
                this.bytesWrittenForThisPart += len;
            }
        }
        else {
            this.raf.write(b, off, len);
            this.bytesWrittenForThisPart += len;
        }
    }
    
    private void startNextSplitFile() throws IOException {
        try {
            final String zipFileWithoutExt = Zip4jUtil.getZipFileNameWithoutExt(this.outFile.getName());
            File currSplitFile = null;
            final String zipFileName = this.zipFile.getAbsolutePath();
            final String parentPath = (this.outFile.getParent() == null) ? "" : (this.outFile.getParent() + System.getProperty("file.separator"));
            if (this.currSplitFileCounter < 9) {
                currSplitFile = new File(parentPath + zipFileWithoutExt + ".z0" + (this.currSplitFileCounter + 1));
            }
            else {
                currSplitFile = new File(parentPath + zipFileWithoutExt + ".z" + (this.currSplitFileCounter + 1));
            }
            this.raf.close();
            if (currSplitFile.exists()) {
                throw new IOException("split file: " + currSplitFile.getName() + " already exists in the current directory, cannot rename this file");
            }
            if (!this.zipFile.renameTo(currSplitFile)) {
                throw new IOException("cannot rename newly created split file");
            }
            this.zipFile = new File(zipFileName);
            this.raf = new RandomAccessFile(this.zipFile, "rw");
            ++this.currSplitFileCounter;
        }
        catch (final ZipException e) {
            throw new IOException(e.getMessage());
        }
    }
    
    private boolean isHeaderData(final byte[] buff) {
        if (buff == null || buff.length < 4) {
            return false;
        }
        final int signature = Raw.readIntLittleEndian(buff, 0);
        final long[] allHeaderSignatures = Zip4jUtil.getAllHeaderSignatures();
        if (allHeaderSignatures != null && allHeaderSignatures.length > 0) {
            for (int i = 0; i < allHeaderSignatures.length; ++i) {
                if (allHeaderSignatures[i] != 134695760L && allHeaderSignatures[i] == signature) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean checkBuffSizeAndStartNextSplitFile(final int bufferSize) throws ZipException {
        if (bufferSize < 0) {
            throw new ZipException("negative buffersize for checkBuffSizeAndStartNextSplitFile");
        }
        if (!this.isBuffSizeFitForCurrSplitFile(bufferSize)) {
            try {
                this.startNextSplitFile();
                this.bytesWrittenForThisPart = 0L;
                return true;
            }
            catch (final IOException e) {
                throw new ZipException(e);
            }
        }
        return false;
    }
    
    public boolean isBuffSizeFitForCurrSplitFile(final int bufferSize) throws ZipException {
        if (bufferSize < 0) {
            throw new ZipException("negative buffersize for isBuffSizeFitForCurrSplitFile");
        }
        return this.splitLength < 65536L || this.bytesWrittenForThisPart + bufferSize <= this.splitLength;
    }
    
    public void seek(final long pos) throws IOException {
        this.raf.seek(pos);
    }
    
    @Override
    public void close() throws IOException {
        if (this.raf != null) {
            this.raf.close();
        }
    }
    
    @Override
    public void flush() throws IOException {
    }
    
    public long getFilePointer() throws IOException {
        return this.raf.getFilePointer();
    }
    
    public boolean isSplitZipFile() {
        return this.splitLength != -1L;
    }
    
    public long getSplitLength() {
        return this.splitLength;
    }
    
    public int getCurrSplitFileCounter() {
        return this.currSplitFileCounter;
    }
}
