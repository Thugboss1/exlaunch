// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import java.util.HashMap;

public final class f extends HashMap
{
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x1;
        final int n2 = (0x2 ^ 0x5) << 3;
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
    
    public void k(final String a, final int a) {
        this.put(a, new Integer(a));
    }
    
    public static String a(final String a) {
        final int n = 0x2 ^ 0x5;
        final char c = '\u0003';
        final int n2 = n << c ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c2 = (char)n2;
        final char c3 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n4 = n3;
            final char char1 = a.charAt(n4);
            --n3;
            array3[n4] = (char)(char1 ^ c3);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n3--;
            array4[n5] = (char)(a.charAt(n5) ^ c2);
            i = n3;
        }
        return new String(array2);
    }
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 0x3;
        final int n3 = 4 << 3 ^ 0x2;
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
    
    public int k(String a) {
        if ((a = this.get(a)) == null) {
            return -1;
        }
        return (int)a;
    }
}
