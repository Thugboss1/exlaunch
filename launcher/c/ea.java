// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.j.l;
import c.j.a;
import c.f.Ua;
import c.f.la;
import c.f.U;
import c.j.J;
import c.k.g;
import c.f.La;
import c.f.TA;
import ru.excalibur.launcher.f.h.c.I;
import c.j.B;
import c.j.b;
import c.j.K;
import c.j.i;
import c.j.c;
import c.j.L;

public class ea
{
    protected L H;
    
    public void g(final N a, final f a, final String a) {
        this.H = new c(this.H, a, a.k(), a);
    }
    
    public void a(final N a, final f a, final String a) {
        this.H = new i(this.H, a, a.k(), a);
    }
    
    public void g(final Da a2, final Da a) throws M {
        try {
            this.H = new K(this.H, a2, a);
        }
        catch (final ca a2) {
            throw new M((ca)a2);
        }
    }
    
    public void a(final Da a2, final Da a) throws M {
        try {
            this.H = new b(this.H, a2, a);
        }
        catch (final ca a2) {
            throw new M((ca)a2);
        }
    }
    
    public void k(final N a, final f a, final String a) {
        this.H = new c.j.B(this.H, a, a.k(), a);
    }
    
    public static String b(final String a) {
        final int n = (0x3 ^ 0x5) << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x1);
        final int n4 = 0x3 ^ 0x5;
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
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x1);
        final int n4 = 0x2 ^ 0x5;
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
    
    public void k(final Da a, final Da a) throws M {
        if (!a.k().a().equals(a.k().a())) {
            throw new M(new StringBuilder().insert(0, g(La.a(TA.xa.k(I.Z.S.a("~hjoluxsh!`h~lluni7!"))))).append(a.b()).toString());
        }
        final int k = a.k();
        final int i = a.k();
        if (c.La.l(k) != c.La.l(i) || (c.La.d(k) && !c.La.d(i)) || a.k().C() != a.k().C()) {
            throw new M(new StringBuilder().insert(0, ca.a(ru.excalibur.launcher.f.f.L.g(ru.excalibur.launcher.d.c.L.k(g.a("Ai^hCb\u0005sQwM'En[jIsKo\b"))))).append(a.b()).toString());
        }
        this.H = new J(this.H, a, a);
    }
    
    public ea() {
        final L h = null;
        this.H = h;
    }
    
    protected void k(final f a, final U a, la a) throws M {
        final c.f.ca k;
        if ((k = a.k()) == null || this.H == null) {
            return;
        }
        L i;
        L l = i = this.H;
        while (l != null) {
            final L j = i;
            j.k(a, a, a);
            l = (i = j.k());
        }
        final Ua m = k.k();
        while (m.k()) {
            try {
                int n = m.k();
                L l3;
                for (L l2 = this.H; l2 != null; l2 = l3.k()) {
                    l3 = l2;
                    n = l3.k(a, n, m, a);
                }
                continue;
            }
            catch (final La a2) {
                throw new M(a2);
            }
            break;
        }
        int n2 = 0;
        a = (la)0;
        L l5;
        L l4 = l5 = this.H;
        while (l4 != null) {
            final int k2;
            if ((k2 = l5.k()) > n2) {
                n2 = k2;
            }
            final la a3;
            if ((a3 = (la)l5.a()) > a) {
                a = a3;
            }
            l4 = (l5 = l5.k());
        }
        L l7;
        L l6 = l7 = this.H;
        while (l6 != null) {
            final L l8 = l7;
            l8.k();
            l6 = (l7 = l8.k());
        }
        if (n2 > 0) {
            final c.f.ca ca = k;
            ca.k(ca.b() + n2);
        }
        if (a > 0) {
            final c.f.ca ca2 = k;
            ca2.a((int)(ca2.a() + a));
        }
        try {
            a.k(a.k(), a.k());
        }
        catch (final La a4) {
            throw new M(a4.getMessage(), a4);
        }
    }
    
    public void k(final f a, final f a) {
        this.H = new a(this.H, a.k(), a.k());
    }
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 5 << 1;
        final int n2 = 4 << 3 ^ (0x3 ^ 0x5);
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
    
    public static String k(final String a) {
        final int n = 5 << 3 ^ 0x2;
        final int n2 = 5 << 3;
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
    
    public void k(final String a, final Da a) throws M {
        this.H = new J(this.H, a, a);
    }
    
    public void k(final f a, final B a) throws ca {
        this.H = new l(this.H, a.k(), a);
    }
    
    public void k(final f a, final f a, final String a) {
        this.H = new c.j.g(this.H, a.k(), a.k(), a);
    }
}
