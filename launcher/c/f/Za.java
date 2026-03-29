// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

public class Za
{
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 5 << 1;
        final int n2 = 5 << 4;
        final int n3 = 2;
        final int n4 = n2 ^ (n3 << n3 ^ 0x1);
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c = (char)n4;
        final int n6 = n;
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
    
    public static void a(final int a, final byte[] a, final int a) {
        a[a] = (byte)(a >>> 8);
        a[a + 1] = (byte)a;
    }
    
    public static int g(final byte[] a, final int a) {
        return a[a] << 24 | (a[a + 1] & 0xFF) << 16 | (a[a + 2] & 0xFF) << 8 | (a[a + 3] & 0xFF);
    }
    
    public static String a(final String a) {
        final int n = 5 << 3 ^ 0x2;
        final int n2 = 2 << 3 ^ 0x4;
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
    
    public static int a(final byte[] a, final int a) {
        return (a[a] & 0xFF) << 8 | (a[a + 1] & 0xFF);
    }
    
    public static int k(final byte[] a, final int a) {
        return a[a] << 8 | (a[a + 1] & 0xFF);
    }
    
    public static void k(final int a, final byte[] a, final int a) {
        final int n = 1;
        a[a] = (byte)(a >>> 24);
        a[a + n] = (byte)(a >>> 16);
        a[a + 2] = (byte)(a >>> 8);
        a[a + 3] = (byte)a;
    }
    
    static void k(final byte[] a, final int a, final byte[] a, final int a) {
        final int n = 1;
        a[a] = a[a];
        a[a + n] = a[a + 1];
        a[a + 2] = a[a + 2];
        a[a + 3] = a[a + 3];
    }
    
    public static String k(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 2 << 1;
        final int n2 = 5 << 4 ^ (0x2 ^ 0x5);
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
}
