// 
// Decompiled by Procyon v0.6.0
// 

package c.p.c;

import c.h.f;
import c.p.i;
import java.lang.reflect.InvocationTargetException;
import c.f.K;
import c.f.dC;
import c.n;

public class J extends RuntimeException
{
    private Throwable H;
    
    public static String g(final String a) {
        final int n = 5 << 3 ^ (0x2 ^ 0x5);
        final int n2 = 4;
        final int n3 = n2 << n2 ^ 0x3;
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
    
    public J(final ClassNotFoundException a) {
        final Throwable h = null;
        super(K.k(K.a(dC.Da.k(n.a("S\u0007\u0011")))) + a.toString());
        this.H = h;
        this.H = a;
    }
    
    public J(final InvocationTargetException a) {
        final Throwable h = null;
        super(f.g(c.p.f.i.k(i.g(n.a("In\u000b")))) + a.getTargetException().toString());
        this.H = h;
        this.H = a.getTargetException();
    }
    
    public J(final IllegalAccessException a) {
        final Throwable h = null;
        super(K.k(c.p.f.i.k(i.g(n.a("&+d")))) + a.toString());
        this.H = h;
        this.H = a;
    }
    
    public J(final String a) {
        final Throwable h = null;
        super(a);
        this.H = h;
    }
    
    public static String a(final String a) {
        final int n = 1 << 3;
        final char c = '\u0003';
        final int n2 = n ^ (c ^ '\u0005');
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
        final int n = 5 << 4 ^ 4 << 1;
        final int n2 = 1 << 3 ^ (0x3 ^ 0x5);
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
    
    public Throwable k() {
        return this.H;
    }
}
