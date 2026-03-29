// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import java.io.IOException;

public final class I
{
    private static final char[] H;
    
    public static Appendable k(final Appendable a, byte[] a) {
        try {
            final int length = (a = a).length;
            int i = 0;
            while (i < length) {
                final byte b = a[i];
                a.append(I.H[(byte)((b & 0xF0) >> 4)]);
                ++i;
                a.append(I.H[(byte)(b & 0xF)]);
            }
        }
        catch (final IOException ex) {}
        return a;
    }
    
    public static long k(final CharSequence a) {
        long n = 0L;
        int n2 = 0;
        int n4;
        int n3 = n4 = 0;
        CharSequence charSequence = a;
        while (n3 < charSequence.length() && n2 < 16) {
            final char char1;
            if ((char1 = a.charAt(n4)) > '/' && char1 < ':') {
                n2 = (byte)(n2 + 1);
                n = (n << 4 | (long)(char1 - '0'));
            }
            else if (char1 > '@' && char1 < 'G') {
                n2 = (byte)(n2 + 1);
                n = (n << 4 | (long)(char1 - '7'));
            }
            else if (char1 > '`' && char1 < 'g') {
                n2 = (byte)(n2 + 1);
                n = (n << 4 | (long)(char1 - 'W'));
            }
            n3 = ++n4;
            charSequence = a;
        }
        return n;
    }
    
    public static Appendable k(final Appendable a, final short a, final int a) {
        return k(a, (long)a, a);
    }
    
    public static Appendable k(final Appendable a, final int a) {
        return k(a, (long)a, 8);
    }
    
    static {
        H = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
    }
    
    public static Appendable k(final Appendable a, final short a) {
        return k(a, (long)a, 4);
    }
    
    public static Appendable k(final Appendable a, final int a, final int a) {
        return k(a, (long)a, a);
    }
    
    public static short k(final String a) {
        short n = 0;
        int n2 = 0;
        int n4;
        int n3 = n4 = 0;
        String s = a;
        while (n3 < s.length() && n2 < 4) {
            final char char1;
            if ((char1 = a.charAt(n4)) > '/' && char1 < ':') {
                n2 = (byte)(n2 + 1);
                n = (short)((short)(n << 4) | char1 - '0');
            }
            else if (char1 > '@' && char1 < 'G') {
                n2 = (byte)(n2 + 1);
                n = (short)((short)(n << 4) | char1 - '7');
            }
            else if (char1 > '`' && char1 < 'g') {
                n2 = (byte)(n2 + 1);
                n = (short)((short)(n << 4) | char1 - 'W');
            }
            n3 = ++n4;
            s = a;
        }
        return n;
    }
    
    public static Appendable k(final Appendable a, final long a) {
        return k(a, a, 16);
    }
    
    public static Appendable k(final Appendable a, final long a, int a) {
        try {
            a = (a << 2) - 4;
            while (a >= 0) {
                final char[] h = I.H;
                final byte b = (byte)(a >> a);
                final byte b2 = 15;
                a -= 4;
                a.append(h[b & b2]);
            }
        }
        catch (final IOException ex) {}
        return a;
    }
}
