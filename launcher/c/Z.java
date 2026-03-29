// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.util.Map;
import c.f.Q;
import c.f.la;
import c.f.mb;
import c.f.U;
import c.p.c.J;
import ru.excalibur.launcher.f.p.i;
import c.f.La;
import c.f.Za;
import c.f.h.K;
import ru.excalibur.launcher.d.g;
import c.p.c.b;
import c.f.S;
import c.h.m;

public class Z
{
    public static Da k(final String a, final f a) throws M {
        final String s = null;
        return k(a, a, s, s);
    }
    
    public static Da k(final f a, final String a, final f[] a, final f[] a, final String a, final f a) throws M {
        return k(1, a, a, a, a, a, a);
    }
    
    public static String b(final String a) {
        final int n = 5 << 3 ^ 0x1;
        final int n2 = 3;
        final int n3 = n2 << n2 ^ (0x3 ^ 0x5);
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
    
    public static Da k(final String a, f a2, final String a, final String a) throws M {
        a2 = (f)new m(a2);
        try {
            if (a != null) {
                ((m)a2).k(a, a);
            }
            if ((a2 = (f)((m)a2).k(a)) instanceof Da) {
                return (Da)a2;
            }
        }
        catch (final c.h.M a2) {
            throw new M((c.h.M)a2);
        }
        throw new M(K.a(g.k(b.b(S.Ra.k("S+Id\\dP!I,R ")))));
    }
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 3 ^ (0x3 ^ 0x5);
        final int n2 = 4;
        final int n3 = n2 << n2;
        final int n4 = 2;
        final int n5 = n3 ^ (n4 << n4 ^ 0x1);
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
    
    public static String a(final String a) {
        final int n = 4 << 3;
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
    
    public static Da k(final f a, final String a, final f[] a, final f[] a, final f a) throws ca {
        final Da da = new Da(a, a, a, a);
        da.k(a);
        return da;
    }
    
    public static Da a(final String a, final N a) throws M {
        final c.f.K i;
        final c.f.K k = i = a.k();
        final String a2 = k.a();
        final String string = new StringBuilder().insert(0, K.a(ru.excalibur.launcher.f.p.i.k(La.g(Za.g("t"))))).append(a2).append(J.g(g.k(b.b(S.Ra.k("r4"))))).toString();
        final la j = k.k();
        final U a3;
        (a3 = new U(j, a, string)).k(1);
        final mb mb = new mb(j, 3, 3);
        U u;
        mb mb4;
        try {
            final c.f.K l = i;
            final String m = l.k();
            mb mb3;
            if ((l.k() & 0x8) == 0x0) {
                final int a4 = 1;
                final mb mb2 = mb3 = mb;
                mb2.h(0);
                mb2.a(a4, a.a());
                mb.b(c.f.mb.S, m, a2);
            }
            else {
                (mb3 = mb).a(1, a.a());
                mb.a(c.f.mb.S, m, a2);
            }
            mb3.k((f)null);
            u = a3;
            mb4 = mb;
        }
        catch (final ca a5) {
            throw new M(a5);
        }
        u.k(mb4.k());
        return new Da(a3, a.k());
    }
    
    public static Da k(final int a, f a2, final String a, final f[] a, final f[] a, final String a, final f a) throws M {
        try {
            final Da da;
            a2 = (f)(da = new Da(a2, a, a, a));
            ((a)a2).k(a);
            da.k(a);
            da.a(a);
            return (Da)a2;
        }
        catch (final ca a2) {
            throw new M((ca)a2);
        }
    }
    
    public static Da k(final Da a, final String a, final f a, final n a) throws M {
        final Da da = new Da(a, a, a);
        da.l(a);
        return da;
    }
    
    public static String k(final String a) {
        final int n = 3;
        final int n2 = n << n ^ (0x2 ^ 0x5);
        final int n3 = (0x2 ^ 0x5) << 4 ^ 5 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n4;
            final char char1 = a.charAt(n6);
            --n4;
            array3[n6] = (char)(char1 ^ n5);
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n4--;
            array4[n7] = (char)(a.charAt(n7) ^ c);
            i = n4;
        }
        return new String(array2);
    }
    
    public static Da k(final f a, final String a, final f[] a, final f[] a, final Da a, final Da.K a, final f a) throws M {
        return P.k(a, a, a, a, a, a, a);
    }
    
    public static Da a(final Da a, final f a2) throws M {
        try {
            return k(a, a2);
        }
        catch (final ca a2) {
            throw new M((ca)a2);
        }
    }
    
    public static Da k(final Da a, final f a, final n a) throws M {
        return new Da(a, a, a);
    }
    
    public static Da k(final String a, final N a) throws M {
        final c.f.K i;
        final c.f.K k = i = a.k();
        final String a2 = k.a();
        final String string = new StringBuilder().insert(0, J.g(ru.excalibur.launcher.f.p.i.k(La.g(Za.g("\u0019S"))))).append(a2).toString();
        final la j = k.k();
        final U a3;
        (a3 = new U(j, a, string)).k(1);
        final mb mb = new mb(j, 2, 1);
        U u;
        mb mb4;
        try {
            final c.f.K l = i;
            final String m = l.k();
            mb mb3;
            N n;
            if ((l.k() & 0x8) == 0x0) {
                final mb mb2 = mb3 = mb;
                mb2.h(0);
                mb2.k(c.f.mb.S, m, a2);
                n = a;
            }
            else {
                (mb3 = mb).l(c.f.mb.S, m, a2);
                n = a;
            }
            mb3.k(n.a());
            u = a3;
            mb4 = mb;
        }
        catch (final ca a4) {
            throw new M(a4);
        }
        u.k(mb4.k());
        return new Da(a3, a.k());
    }
    
    private static /* synthetic */ Da k(final Da a, final f a) throws M, ca {
        final U k;
        final U u = k = a.k();
        final String i = u.k();
        final String a2 = u.a();
        final la a3 = a.k().a();
        final U a4;
        final U u2 = a4 = new U(a3, i, a2);
        final U u3 = k;
        u2.k(u3.k());
        final Q j;
        if ((j = u3.k()) != null) {
            a4.k((Q)j.k(a3, (Map)null));
        }
        final mb mb = new mb(a3, 0, 0);
        final boolean l = c.La.l(a.k());
        final f m = a.k();
        final f[] a5 = a.a();
        mb mb3;
        int n;
        Da da;
        if (l) {
            final f a6 = m;
            final mb mb2 = mb3 = mb;
            n = mb2.k(a5, 0);
            mb2.I(a6, i, a2);
            da = a;
        }
        else {
            (mb3 = mb).a(0, m);
            final f a7 = m;
            final mb mb4 = mb;
            n = mb4.k(a5, 1);
            mb4.g(a7, i, a2);
            da = a;
        }
        mb3.k(da.g());
        final mb mb5 = mb;
        mb5.g(++n);
        mb5.F((n < 2) ? 2 : n);
        a4.k(mb.k());
        return new Da(a4, a);
    }
}
