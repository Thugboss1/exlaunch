// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.c;

public class k extends RuntimeException
{
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 4 << 1;
        final int n2 = (0x2 ^ 0x5) << 4 ^ 0x3;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final int n4 = n2;
        final int n5 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n3;
            final char c = (char)(a.charAt(n6) ^ n5);
            --n3;
            array3[n6] = c;
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n3;
            final char char1 = a.charAt(n7);
            final char c2 = (char)n4;
            --n3;
            array4[n7] = (char)(char1 ^ c2);
            i = n3;
        }
        return new String(array2);
    }
    
    public k(final Throwable a) {
        super(a);
    }
    
    public k(final String a) {
        super(a);
    }
    
    public static k k(final Exception a) {
        return k(a.getMessage(), a);
    }
    
    public k(final String a, final Throwable a, final boolean a, final boolean a) {
        super(a, a, a, a);
    }
    
    public static String k(final String a) {
        final char c = '\u0001';
        final int n = (0x2 ^ 0x5) << 3 ^ 0x4;
        final int length = a.length();
        final char[] array = new char[length];
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final char c2 = (char)n;
        final char c3 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n3 = n2;
            final char char1 = a.charAt(n3);
            --n2;
            array3[n3] = (char)(char1 ^ c3);
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n4 = n2--;
            array4[n4] = (char)(a.charAt(n4) ^ c2);
            i = n2;
        }
        return new String(array2);
    }
    
    public static k k(final String a, final Exception a) {
        final k k = new k(a, a.getCause());
        k.setStackTrace(a.getStackTrace());
        return k;
    }
    
    public k(final String a, final Throwable a) {
        super(a, a);
    }
}
