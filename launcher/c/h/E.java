// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import java.util.HashMap;

public final class E extends HashMap
{
    private E H;
    
    public E(final E a) {
        this.H = a;
    }
    
    public void k(final String a, final c.h.f.E a) {
        this.put(a, a);
    }
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 3 ^ 0x4;
        final int n2 = 4;
        final int n3 = n2 << n2 ^ 5 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n;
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
    
    public E() {
        this(null);
    }
    
    public E k() {
        return this.H;
    }
    
    public static String a(final String a) {
        final int n = 4;
        final int n2 = n << n;
        final int n3 = 1;
        final int n4 = n2 ^ n3 << n3;
        final int n5 = 4;
        final int n6 = n5 << n5 ^ (0x2 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n7;
        int i = n7 = length - 1;
        final char[] array2 = array;
        final int n8 = n6;
        final int n9 = n4;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n10 = n7;
            final char c = (char)(a.charAt(n10) ^ n9);
            --n7;
            array3[n10] = c;
            if (n7 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n11 = n7;
            final char char1 = a.charAt(n11);
            final char c2 = (char)n8;
            --n7;
            array4[n11] = (char)(char1 ^ c2);
            i = n7;
        }
        return new String(array2);
    }
    
    public static String k(final String a) {
        final int n = 5 << 4;
        final int n2 = 1;
        final int n3 = n ^ n2 << n2;
        final int n4 = 4;
        final int n5 = n4 << n4 ^ 5 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final char c = (char)n5;
        final int n7 = n3;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n8 = n6;
            final char char1 = a.charAt(n8);
            --n6;
            array3[n8] = (char)(char1 ^ n7);
            if (n6 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n9 = n6--;
            array4[n9] = (char)(a.charAt(n9) ^ c);
            i = n6;
        }
        return new String(array2);
    }
    
    public c.h.f.E k(final String a) {
        final c.h.f.E e;
        if ((e = this.get(a)) == null && this.H != null) {
            return this.H.k(a);
        }
        return e;
    }
}
