// 
// Decompiled by Procyon v0.6.0
// 

package c.p.c;

public class K
{
    private l A;
    private static B H;
    
    public static Object a(final Object[] a, final int a) throws Throwable {
        return K.H.k(a, a);
    }
    
    public Object k(final Object[] a, final int a) throws Throwable {
        final l a2;
        if ((a2 = this.A) == null) {
            return B.k(this, a, a);
        }
        return a2.k(a, a);
    }
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 4;
        final int n2 = 1;
        final int n3 = n ^ n2 << n2;
        final int n4 = (0x2 ^ 0x5) << 3 ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n3;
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
    
    public static String a(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x5;
        final int n3 = (0x2 ^ 0x5) << 3 ^ 0x1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n4;
            final char c = (char)(a.charAt(n7) ^ n6);
            --n4;
            array3[n7] = c;
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n4;
            final char char1 = a.charAt(n8);
            final char c2 = (char)n5;
            --n4;
            array4[n8] = (char)(char1 ^ c2);
            i = n4;
        }
        return new String(array2);
    }
    
    public static Object a(final Object[] a, final String a) {
        final L l;
        if ((l = (L)a[0]) == null) {
            K.H.k(a, a[1]);
        }
        else {
            l.k().k(a, a[1]);
        }
        return null;
    }
    
    public static String k(final String a) {
        final int n = 4 << 3 ^ 0x1;
        final char c = '\u0004';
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
            final char char1 = a.charAt(n4);
            --n2;
            array3[n4] = (char)(char1 ^ n3);
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n2--;
            array4[n5] = (char)(a.charAt(n5) ^ c2);
            i = n2;
        }
        return new String(array2);
    }
    
    public static Object k(final Object[] a, final String a) {
        if (a[0] == null) {
            return K.H.k(a);
        }
        return ((L)a[0]).k().k(a);
    }
}
