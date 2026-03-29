// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.crypto.engine;

public class ZipCryptoEngine
{
    private final int[] keys;
    private static final int[] CRC_TABLE;
    
    public ZipCryptoEngine() {
        this.keys = new int[3];
    }
    
    public void initKeys(final char[] password) {
        this.keys[0] = 305419896;
        this.keys[1] = 591751049;
        this.keys[2] = 878082192;
        for (int i = 0; i < password.length; ++i) {
            this.updateKeys((byte)(password[i] & '\u00ff'));
        }
    }
    
    public void updateKeys(final byte charAt) {
        this.keys[0] = this.crc32(this.keys[0], charAt);
        final int[] keys = this.keys;
        final int n = 1;
        keys[n] += (this.keys[0] & 0xFF);
        this.keys[1] = this.keys[1] * 134775813 + 1;
        this.keys[2] = this.crc32(this.keys[2], (byte)(this.keys[1] >> 24));
    }
    
    private int crc32(final int oldCrc, final byte charAt) {
        return oldCrc >>> 8 ^ ZipCryptoEngine.CRC_TABLE[(oldCrc ^ charAt) & 0xFF];
    }
    
    public byte decryptByte() {
        final int temp = this.keys[2] | 0x2;
        return (byte)(temp * (temp ^ 0x1) >>> 8);
    }
    
    static {
        CRC_TABLE = new int[256];
        for (int i = 0; i < 256; ++i) {
            int r = i;
            for (int j = 0; j < 8; ++j) {
                if ((r & 0x1) == 0x1) {
                    r = (r >>> 1 ^ 0xEDB88320);
                }
                else {
                    r >>>= 1;
                }
            }
            ZipCryptoEngine.CRC_TABLE[i] = r;
        }
    }
}
