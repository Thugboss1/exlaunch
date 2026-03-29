// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import java.util.Iterator;

public abstract class L<T>
{
    private boolean H;
    
    public static String a(final String a) {
        final int n = 2 << 3 ^ (0x3 ^ 0x5);
        final int n2 = (0x2 ^ 0x5) << 4 ^ 2 << 1;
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
    
    public void a() {
        this.H = true;
    }
    
    public L() {
        final boolean h = true;
        this.H = h;
    }
    
    public static <T, C extends L<T>> C k(final Iterable<T> a, final C a) {
        if (a.k()) {
            final Iterator<T> iterator = a.iterator();
            while (iterator.hasNext()) {
                a.k(iterator.next());
                if (!a.k()) {
                    return a;
                }
            }
        }
        return a;
    }
    
    public void k() {
        this.H = false;
    }
    
    public boolean k() {
        return this.H;
    }
    
    public abstract void k(final T p0);
    
    public static String k(final String a) {
        final int n = 5 << 3;
        final int n2 = 2 << 3 ^ 0x5;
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
