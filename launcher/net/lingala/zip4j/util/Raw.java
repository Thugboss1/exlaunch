// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.util;

import java.io.IOException;
import net.lingala.zip4j.exception.ZipException;
import java.io.DataInput;

public class Raw
{
    public static long readLongLittleEndian(final byte[] array, final int pos) {
        long temp = 0L;
        temp |= (array[pos + 7] & 0xFF);
        temp <<= 8;
        temp |= (array[pos + 6] & 0xFF);
        temp <<= 8;
        temp |= (array[pos + 5] & 0xFF);
        temp <<= 8;
        temp |= (array[pos + 4] & 0xFF);
        temp <<= 8;
        temp |= (array[pos + 3] & 0xFF);
        temp <<= 8;
        temp |= (array[pos + 2] & 0xFF);
        temp <<= 8;
        temp |= (array[pos + 1] & 0xFF);
        temp <<= 8;
        temp |= (array[pos] & 0xFF);
        return temp;
    }
    
    public static int readLeInt(final DataInput di, final byte[] b) throws ZipException {
        try {
            di.readFully(b, 0, 4);
        }
        catch (final IOException e) {
            throw new ZipException(e);
        }
        return (b[0] & 0xFF) | (b[1] & 0xFF) << 8 | ((b[2] & 0xFF) | (b[3] & 0xFF) << 8) << 16;
    }
    
    public static int readShortLittleEndian(final byte[] b, final int off) {
        return (b[off] & 0xFF) | (b[off + 1] & 0xFF) << 8;
    }
    
    public static final short readShortBigEndian(final byte[] array, final int pos) {
        short temp = 0;
        temp |= (short)(array[pos] & 0xFF);
        temp <<= 8;
        temp |= (short)(array[pos + 1] & 0xFF);
        return temp;
    }
    
    public static int readIntLittleEndian(final byte[] b, final int off) {
        return (b[off] & 0xFF) | (b[off + 1] & 0xFF) << 8 | ((b[off + 2] & 0xFF) | (b[off + 3] & 0xFF) << 8) << 16;
    }
    
    public static byte[] toByteArray(final int in, final int outSize) {
        final byte[] out = new byte[outSize];
        final byte[] intArray = toByteArray(in);
        for (int i = 0; i < intArray.length && i < outSize; ++i) {
            out[i] = intArray[i];
        }
        return out;
    }
    
    public static byte[] toByteArray(final int in) {
        final byte[] out = { (byte)in, (byte)(in >> 8), (byte)(in >> 16), (byte)(in >> 24) };
        return out;
    }
    
    public static final void writeShortLittleEndian(final byte[] array, final int pos, final short value) {
        array[pos + 1] = (byte)(value >>> 8);
        array[pos] = (byte)(value & 0xFF);
    }
    
    public static final void writeIntLittleEndian(final byte[] array, final int pos, final int value) {
        array[pos + 3] = (byte)(value >>> 24);
        array[pos + 2] = (byte)(value >>> 16);
        array[pos + 1] = (byte)(value >>> 8);
        array[pos] = (byte)(value & 0xFF);
    }
    
    public static void writeLongLittleEndian(final byte[] array, final int pos, final long value) {
        array[pos + 7] = (byte)(value >>> 56);
        array[pos + 6] = (byte)(value >>> 48);
        array[pos + 5] = (byte)(value >>> 40);
        array[pos + 4] = (byte)(value >>> 32);
        array[pos + 3] = (byte)(value >>> 24);
        array[pos + 2] = (byte)(value >>> 16);
        array[pos + 1] = (byte)(value >>> 8);
        array[pos] = (byte)(value & 0xFFL);
    }
    
    public static byte bitArrayToByte(final int[] bitArray) throws ZipException {
        if (bitArray == null) {
            throw new ZipException("bit array is null, cannot calculate byte from bits");
        }
        if (bitArray.length != 8) {
            throw new ZipException("invalid bit array length, cannot calculate byte");
        }
        if (!checkBits(bitArray)) {
            throw new ZipException("invalid bits provided, bits contain other values than 0 or 1");
        }
        int retNum = 0;
        for (int i = 0; i < bitArray.length; ++i) {
            retNum += (int)(Math.pow(2.0, i) * bitArray[i]);
        }
        return (byte)retNum;
    }
    
    private static boolean checkBits(final int[] bitArray) {
        for (int i = 0; i < bitArray.length; ++i) {
            if (bitArray[i] != 0 && bitArray[i] != 1) {
                return false;
            }
        }
        return true;
    }
    
    public static void prepareBuffAESIVBytes(final byte[] buff, final int nonce, final int length) {
        buff[0] = (byte)nonce;
        buff[1] = (byte)(nonce >> 8);
        buff[2] = (byte)(nonce >> 16);
        buff[3] = (byte)(nonce >> 24);
        buff[5] = (buff[4] = 0);
        buff[7] = (buff[6] = 0);
        buff[9] = (buff[8] = 0);
        buff[11] = (buff[10] = 0);
        buff[13] = (buff[12] = 0);
        buff[15] = (buff[14] = 0);
    }
    
    public static byte[] convertCharArrayToByteArray(final char[] charArray) {
        if (charArray == null) {
            throw new NullPointerException();
        }
        final byte[] bytes = new byte[charArray.length];
        for (int i = 0; i < charArray.length; ++i) {
            bytes[i] = (byte)charArray[i];
        }
        return bytes;
    }
}
