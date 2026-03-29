// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.f;

public class B<T>
{
    private T A = a;
    private T H = a;
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = 4 << 3 ^ 0x2;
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
    
    public void k() {
        this.H = this.A;
    }
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 3 ^ 0x3;
        final char c = '\u0005';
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
    
    public static <T> B<T> k() {
        final T t = null;
        return new B<T>(t, t);
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x2;
        final int n2 = 4 << 3 ^ 0x3;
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
    
    public static <T> B<T> k(final T a) {
        return new B<T>(a, a);
    }
    
    public static <T> B<T> k(final T a, final T a) {
        return new B<T>(a, a);
    }
    
    public T k() {
        return this.H;
    }
    
    public void k(final T a) {
        this.H = a;
    }
}
