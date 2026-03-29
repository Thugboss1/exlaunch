// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.crypto.PBKDF2;

class BinTools
{
    public static final String hex = "0123456789ABCDEF";
    
    public static String bin2hex(final byte[] b) {
        if (b == null) {
            return "";
        }
        final StringBuffer sb = new StringBuffer(2 * b.length);
        for (int i = 0; i < b.length; ++i) {
            final int v = (256 + b[i]) % 256;
            sb.append("0123456789ABCDEF".charAt(v / 16 & 0xF));
            sb.append("0123456789ABCDEF".charAt(v % 16 & 0xF));
        }
        return sb.toString();
    }
    
    public static byte[] hex2bin(final String s) {
        String m = s;
        if (s == null) {
            m = "";
        }
        else if (s.length() % 2 != 0) {
            m = "0" + s;
        }
        final byte[] r = new byte[m.length() / 2];
        char h;
        char l;
        for (int i = 0, n = 0; i < m.length(); h = m.charAt(i++), l = m.charAt(i++), r[n] = (byte)(hex2bin(h) * 16 + hex2bin(l)), ++n) {}
        return r;
    }
    
    public static int hex2bin(final char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'A' && c <= 'F') {
            return c - 'A' + 10;
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'a' + 10;
        }
        throw new IllegalArgumentException("Input string may only contain hex digits, but found '" + c + "'");
    }
}
