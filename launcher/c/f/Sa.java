// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

public class Sa
{
    public static final int d = 32768;
    public static final int j = 32;
    public static final int g = 16384;
    public static final int C = 2048;
    public static final int L = 128;
    public static final int h = 2;
    public static final int M = 128;
    public static final int f = 64;
    public static final int E = 16;
    public static final int K = 8;
    public static final int D = 512;
    public static final int B = 8192;
    public static final int a = 1;
    public static final int k = 64;
    public static final int G = 32;
    public static final int J = 256;
    public static final int l = 4;
    public static final int A = 1024;
    public static final int H = 4096;
    
    public static int l(final int a) {
        return a;
    }
    
    public static boolean b(final int a) {
        return (a & 0x7) == 0x0;
    }
    
    public static String b(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ (0x2 ^ 0x5) << 1;
        final int n2 = 4 << 3 ^ (0x3 ^ 0x5);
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
    
    public static int C(final int a) {
        return (a & 0xFFFFFFF9) | 0x1;
    }
    
    public static String g(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (3 << 2 ^ 0x3);
        final int n3 = 5 << 4 ^ (3 << 2 ^ 0x1);
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n4;
            final char char1 = a.charAt(n6);
            --n4;
            array3[n6] = (char)(char1 ^ n5);
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n4--;
            array4[n7] = (char)(a.charAt(n7) ^ c);
            i = n4;
        }
        return new String(array2);
    }
    
    public static int k(final int a, final int a) {
        return a & ~a;
    }
    
    public static boolean g(final int a) {
        return (a & 0x1) != 0x0;
    }
    
    public static int b(final int a) {
        return (a & 0xFFFFFFFA) | 0x2;
    }
    
    public static boolean a(final int a) {
        return (a & 0x2) != 0x0;
    }
    
    public static boolean k(final int a) {
        return (a & 0x4) != 0x0;
    }
    
    public static int g(final int a) {
        return a & 0xFFFFFFF8;
    }
    
    public static int a(final int a) {
        return (a & 0xFFFFFFFC) | 0x4;
    }
    
    public static int k(final int a) {
        return a;
    }
    
    public static String a(final String a) {
        final int n = 3;
        final int n2 = n << n;
        final char c = '\u0003';
        final char c2 = '\u0005';
        final int n3 = n2 ^ (c ^ c2);
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final char c3 = c2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n4;
            final char c4 = (char)(a.charAt(n6) ^ c3);
            --n4;
            array3[n6] = c4;
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n4;
            final char char1 = a.charAt(n7);
            final char c5 = (char)n5;
            --n4;
            array4[n7] = (char)(char1 ^ c5);
            i = n4;
        }
        return new String(array2);
    }
    
    public static String k(final String a) {
        final int n = 1 << 3 ^ 0x5;
        final int n2 = 5 << 3 ^ 0x2;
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
}
