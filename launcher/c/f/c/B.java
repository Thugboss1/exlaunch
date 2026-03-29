// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.lang.reflect.Method;
import c.y;
import java.io.IOException;
import c.h.f.L;
import ru.excalibur.launcher.f.h.c.I;
import c.f.aa;
import c.h.m;
import c.p.f.K;
import ru.excalibur.launcher.f.c.h.a;
import c.f.la;

public abstract class B
{
    la A;
    char H;
    
    public static String C(final String a) {
        final char c = '\u0001';
        final int n = 4 << 3 ^ 0x4;
        final int length = a.length();
        final char[] array = new char[length];
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final char c2 = (char)n;
        final char c3 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n3 = n2;
            final char char1 = a.charAt(n3);
            --n2;
            array3[n3] = (char)(char1 ^ c3);
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n4 = n2--;
            array4[n4] = (char)(a.charAt(n4) ^ c2);
            i = n2;
        }
        return new String(array2);
    }
    
    static Class k(final ClassLoader a, final String a) throws ClassNotFoundException, D {
        try {
            return Class.forName(g(a), true, a);
        }
        catch (final LinkageError a2) {
            throw new D(a, a2);
        }
    }
    
    B(final char a, final la a) {
        this.A = a;
        this.H = a;
    }
    
    public static String b(final String a) {
        final int n = (0x3 ^ 0x5) << 4;
        final int n2 = 1;
        final int n3 = n ^ n2 << n2;
        final int n4 = (0x2 ^ 0x5) << 4 ^ 0x5;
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
    
    private static /* synthetic */ String g(final String a) {
        int index;
        if ((index = a.indexOf(m.k(c.f.c.K.k(K.a(a.l.k("Up")))))) != -1) {
            final StringBuffer sb = new StringBuffer(aa.G(a.substring(0, index)));
            int i = index;
            while (i != -1) {
                sb.insert(0, ru.excalibur.launcher.f.p.B.k(L.k(I.Z.S.k(I.Z.S.a("7")))));
                index = (i = a.indexOf(m.k(c.f.c.K.k(K.a(a.l.k("Up")))), index + 1));
            }
            return sb.toString().replace('/', '.');
        }
        return a;
    }
    
    abstract Class k(final ClassLoader p0) throws ClassNotFoundException;
    
    public abstract void k(final M p0) throws IOException;
    
    public abstract void k(final c.f.c.L p0);
    
    abstract Object k(final ClassLoader p0, final y p1, final Method p2) throws ClassNotFoundException;
    
    public static String a(final String a) {
        final int n = 0x2 ^ 0x5;
        final int n2 = 0x2 ^ 0x5;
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
    
    public static String k(final String a) {
        final char c = '\u0004';
        final int n = 3;
        final int n2 = n << n ^ (0x3 ^ 0x5);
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
}
