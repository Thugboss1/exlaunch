// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import ru.excalibur.launcher.j.B;
import c.f.c.K;
import c.p.f.l;
import c.p.f.g;
import c.T;
import ru.excalibur.launcher.f.c.c.L;
import c.f.aa;
import c.ca;

public class M extends Exception
{
    private String A;
    private H H;
    
    public M(final String a, final H a) {
        this.A = a;
        this.H = a;
    }
    
    public static String b(final String a) {
        final int n = 5 << 3;
        final int n2 = 5 << 4 ^ 0x3;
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
    
    public M(final c.M a) {
        this(a.k());
    }
    
    public M(final String a) {
        final H h = null;
        this.A = a;
        this.H = h;
    }
    
    public static String g(final String a) {
        final int n = 5 << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x3);
        final int n4 = 1 << 3 ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c = (char)n4;
        final int n6 = n3;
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
    
    public static String a(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 0x1;
        final int n3 = (0x3 ^ 0x5) << 4 ^ 5 << 1;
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
    
    public M(final ca a) {
        this(T.k(c.p.L.k(L.a(aa.D("-\u0012 \u001d!\u0007n\u0015'\u001d*S")))) + a.getMessage());
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x5;
        final int n2 = 5 << 4 ^ (0x2 ^ 0x5) << 1;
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
    
    @Override
    public String getMessage() {
        return this.A;
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, B.g(K.k(l.g(g.k("\u00191\u0017.\u00132\u001f~\u001f,\b1\bdZ"))))).append(this.A).toString();
    }
    
    public H k() {
        return this.H;
    }
}
