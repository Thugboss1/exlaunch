// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.p.f.K;
import ru.excalibur.launcher.k.f.L;
import c.f.h.J;
import c.f.h.m;
import ru.excalibur.launcher.d.G;
import c.f.c.B;
import ru.excalibur.launcher.f.h.c.I;
import c.p.c.b;

public class M extends Exception
{
    private String A;
    private Throwable H;
    
    public M(final String a, final Throwable a) {
        this(a);
        this.initCause(a);
    }
    
    public M(final ClassFormatError a, final String a) {
        this(G.a(B.k(I.Z.S.k(b.a("gwxxbpj9muoj}9hv|tom49")))) + a, a);
    }
    
    @Override
    public Throwable getCause() {
        if (this.H == this) {
            return null;
        }
        return this.H;
    }
    
    @Override
    public synchronized Throwable initCause(final Throwable a) {
        this.H = a;
        return this;
    }
    
    public static String b(final String a) {
        final int n = 5 << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = (0x2 ^ 0x5) << 3 ^ 0x5;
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
    
    public M(final String a) {
        final Throwable a2 = null;
        super(a);
        this.A = a;
        this.initCause(a2);
    }
    
    public static String g(final String a) {
        final int n = 2 << 3;
        final int n2 = 4;
        final int n3 = n2 << n2;
        final int n4 = 2;
        final int n5 = n3 ^ (n4 << n4 ^ 0x3);
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final int n7 = n5;
        final int n8 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n9 = n6;
            final char c = (char)(a.charAt(n9) ^ n8);
            --n6;
            array3[n9] = c;
            if (n6 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n10 = n6;
            final char char1 = a.charAt(n10);
            final char c2 = (char)n7;
            --n6;
            array4[n10] = (char)(char1 ^ c2);
            i = n6;
        }
        return new String(array2);
    }
    
    public M(final Throwable a) {
        final String a2 = null;
        super(K.k(L.k(J.a(m.k(" ub")))) + a.toString());
        this.A = a2;
        this.initCause(a);
    }
    
    public M(final c.h.M a) {
        this(G.a(B.k(J.a(b.a("O-{+f=q~q,f1f\u00034")))) + a.getMessage(), a);
    }
    
    public M(final ClassNotFoundException a, final String a) {
        this(K.k(B.k(I.Z.S.k(m.k("=?001*~870:~")))) + a, a);
    }
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 4;
        final char c = '\u0003';
        final int n2 = n ^ (c << 2 ^ 0x3);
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
    
    public String k() {
        if (this.A != null) {
            return this.A;
        }
        return this.toString();
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = 2 << 3 ^ (0x2 ^ 0x5);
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
    
    public M(final ca a) {
        this(K.k(L.k(I.Z.S.k(b.a("\u001c<\u00113\u0010)_;\u00163\u001b}")))) + a.getMessage(), a);
    }
}
