// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.la;
import c.k.g;
import c.f.Ja;
import c.f.mb;
import c.f.h.J;
import ru.excalibur.launcher.f.c.c.L;
import c.h.m;

public class T
{
    public static final int l = 1;
    public static final int A = 0;
    public static final int H = 2;
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 3 ^ 0x4;
        final int n2 = 4;
        final int n3 = n2 << n2;
        final int n4 = 1;
        final int n5 = n3 ^ n4 << n4;
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final char c = (char)n5;
        final int n7 = n;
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
    
    public static l k(final String a, f a2) throws M {
        a2 = (f)new m(a2);
        try {
            if ((a2 = (f)((m)a2).k(a)) instanceof l) {
                return (l)a2;
            }
        }
        catch (final c.h.M a2) {
            throw new M((c.h.M)a2);
        }
        throw new M(J.g(J.k(ru.excalibur.launcher.f.f.L.a(L.k("\u0013\r\tB\u001cB\u001e\r\u0013\u0011\t\u0010\b\u0001\t\r\u000f")))));
    }
    
    public static l k(final l a, final f a, final n a) throws M {
        return new l(a, a, a);
    }
    
    public static l k(final f[] a, final f[] a, final String a, f a2) throws M {
        try {
            final l l;
            a2 = (f)(l = new l(a, a2));
            l.k(a);
            l.a(a);
            return (l)a2;
        }
        catch (final ca a2) {
            throw new M((ca)a2);
        }
    }
    
    public static l a(final f[] a, final f[] a, final f a) throws M {
        final int a2 = 2;
        final Da da = null;
        return k(a, a, a2, da, (Da.K)da, a);
    }
    
    public static String k(final String a) {
        final int n = 5 << 3;
        final int n2 = 5 << 3 ^ 0x3;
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
    
    public static l k(final f a) throws M {
        final l l = new l((f[])null, a);
        final la a2 = a.k().a();
        final int n = 1;
        final mb mb;
        (mb = new mb(a2, n, n)).h(0);
        mb mb2;
        try {
            mb.g(a.g(), "<init>", g.k(c.k.L.g(J.a(Ja.a("tH\n")))));
            mb2 = mb;
        }
        catch (final ca a3) {
            throw new M(a3);
        }
        mb2.k(177);
        final l i = l;
        i.k().k(mb.k());
        return i;
    }
    
    public static l k(final f[] a, final f[] a, final f a) throws M {
        final int a2 = 0;
        final Da da = null;
        return k(a, a, a2, da, (Da.K)da, a);
    }
    
    public static l k(final f[] a, final f[] a, final int a, final Da a, final Da.K a, final f a) throws M {
        return c.la.k(a, a, a, a, a, a);
    }
}
