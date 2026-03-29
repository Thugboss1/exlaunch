// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.a;

public class l extends RuntimeException
{
    public static l k(final Exception a) {
        final l l = new l(a.getMessage(), a.getCause());
        l.setStackTrace(a.getStackTrace());
        return l;
    }
    
    public l(final String a, final Throwable a) {
        super(a, a);
    }
    
    public l(final String a, final Throwable a, final boolean a, final boolean a) {
        super(a, a, a, a);
    }
    
    public l(final String a) {
        super(a);
    }
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x1);
        final int n4 = (0x2 ^ 0x5) << 4 ^ 4 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c = (char)n4;
        final int n6 = n3;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n5;
            final char char1 = a.charAt(n7);
            --n5;
            array3[n7] = (char)(char1 ^ n6);
            if (n5 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n5--;
            array4[n8] = (char)(a.charAt(n8) ^ c);
            i = n5;
        }
        return new String(array2);
    }
    
    public l(final Throwable a) {
        super(a);
    }
    
    public static String k(final String a) {
        final int n = 2 << 3 ^ 0x5;
        final char c = '\u0002';
        final int length = a.length();
        final char[] array = new char[length];
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final char c2 = c;
        final int n3 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n4 = n2;
            final char c3 = (char)(a.charAt(n4) ^ n3);
            --n2;
            array3[n4] = c3;
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n2;
            final char char1 = a.charAt(n5);
            final char c4 = c2;
            --n2;
            array4[n5] = (char)(char1 ^ c4);
            i = n2;
        }
        return new String(array2);
    }
}
