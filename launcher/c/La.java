// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.lang.reflect.Modifier;

public class La
{
    public static final int L = 4;
    public static final int h = 2048;
    public static final int M = 1024;
    public static final int f = 8;
    public static final int E = 128;
    public static final int K = 1;
    public static final int D = 16384;
    public static final int B = 128;
    public static final int a = 64;
    public static final int k = 512;
    public static final int G = 2;
    public static final int J = 32;
    public static final int l = 256;
    public static final int A = 8192;
    public static final int H = 16;
    
    public static int b(final int a) {
        return (a & 0xFFFFFFFA) | 0x2;
    }
    
    public static boolean h(final int a) {
        return (a & 0x100) != 0x0;
    }
    
    public static boolean M(final int a) {
        return (a & 0x800) != 0x0;
    }
    
    public static boolean B(final int a) {
        return (a & 0x80) != 0x0;
    }
    
    public static boolean H(final int a) {
        return (a & 0x7) == 0x0;
    }
    
    public static int g(final int a) {
        return (a & 0xFFFFFFFC) | 0x4;
    }
    
    public static boolean E(final int a) {
        return (a & 0x4000) != 0x0;
    }
    
    public static boolean d(final int a) {
        return (a & 0x2) != 0x0;
    }
    
    public static boolean G(final int a) {
        return (a & 0x40) != 0x0;
    }
    
    public static boolean D(final int a) {
        return (a & 0x4) != 0x0;
    }
    
    public static boolean I(final int a) {
        return (a & 0x2000) != 0x0;
    }
    
    public static String a(final String a) {
        final int n = 1 << 3 ^ 0x5;
        final int n2 = (0x2 ^ 0x5) << 4 ^ 4 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c = (char)n2;
        final int n4 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n5 = n3;
            final char char1 = a.charAt(n5);
            --n3;
            array3[n5] = (char)(char1 ^ n4);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n6 = n3--;
            array4[n6] = (char)(a.charAt(n6) ^ c);
            i = n3;
        }
        return new String(array2);
    }
    
    public static int a(final int a) {
        return (a & 0xFFFFFFF9) | 0x1;
    }
    
    public static boolean l(final int a) {
        return (a & 0x8) != 0x0;
    }
    
    public static int k(final int a, final int a) {
        return a & ~a;
    }
    
    public static int k(final int a) {
        return a & 0xFFFFFFF8;
    }
    
    public static boolean C(final int a) {
        return (a & 0x20) != 0x0;
    }
    
    public static boolean b(final int a) {
        return (a & 0x200) != 0x0;
    }
    
    public static boolean g(final int a) {
        return (a & 0x1) != 0x0;
    }
    
    public static boolean a(final int a) {
        return (a & 0x400) != 0x0;
    }
    
    public static String k(final int a) {
        return Modifier.toString(a);
    }
    
    public static String k(final String a) {
        final int n = 4 << 3 ^ (0x2 ^ 0x5);
        final int n2 = (0x2 ^ 0x5) << 4;
        final int n3 = 2;
        final int n4 = n2 ^ (n3 << n3 ^ 0x3);
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n8 = n5;
            final char c = (char)(a.charAt(n8) ^ n7);
            --n5;
            array3[n8] = c;
            if (n5 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n9 = n5;
            final char char1 = a.charAt(n9);
            final char c2 = (char)n6;
            --n5;
            array4[n9] = (char)(char1 ^ c2);
            i = n5;
        }
        return new String(array2);
    }
    
    public static boolean k(final int a) {
        return (a & 0x10) != 0x0;
    }
}
