// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.crypto.PBKDF2;

class PBKDF2HexFormatter
{
    public boolean fromString(final PBKDF2Parameters p, final String s) {
        if (p == null || s == null) {
            return true;
        }
        final String[] p2 = s.split(":");
        if (p2 == null || p2.length != 3) {
            return true;
        }
        final byte[] salt = BinTools.hex2bin(p2[0]);
        final int iterationCount = Integer.parseInt(p2[1]);
        final byte[] bDK = BinTools.hex2bin(p2[2]);
        p.setSalt(salt);
        p.setIterationCount(iterationCount);
        p.setDerivedKey(bDK);
        return false;
    }
    
    public String toString(final PBKDF2Parameters p) {
        final String s = BinTools.bin2hex(p.getSalt()) + ":" + String.valueOf(p.getIterationCount()) + ":" + BinTools.bin2hex(p.getDerivedKey());
        return s;
    }
}
