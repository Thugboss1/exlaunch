// 
// Decompiled by Procyon v0.6.0
// 

package c.j;

import c.f.Sa;
import c.k.g;
import c.f.Ua;
import c.La;
import c.N;
import c.ca;
import c.f.la;
import c.y;
import c.f;

public class B extends L
{
    protected String G;
    protected String J;
    protected f l;
    protected String A;
    protected boolean H;
    
    static String k(final y a, final la a, final f a, final String a, final boolean a, final int a) {
        if (!a.E(a).equals(a)) {
            return null;
        }
        try {
            final f b;
            if ((b = a.b(a.B(a))) == a || (!a && k(b, a, a))) {
                return a.d(a);
            }
        }
        catch (final ca ca) {}
        return null;
    }
    
    public B(final L a, final N a, final String a, final String a) {
        super(a);
        this.l = a.k();
        this.A = a.a();
        this.G = a;
        this.J = a;
        this.H = c.La.d(a.k());
    }
    
    static boolean k(final f a, final f a, String a2) {
        if (!a.a(a)) {
            return false;
        }
        try {
            return ((N)(a2 = (String)a.k(a2))).k() == a;
        }
        catch (final ca a2) {
            return false;
        }
    }
    
    @Override
    public int k(f a, int a, final Ua a, final la a) throws c.f.La {
        final int i;
        if (((i = a.I(a)) == 180 || i == 178) && (a = (f)k(a.k(), a, this.l, this.A, this.H, a.b(a + 1))) != null) {
            if (i == 178) {
                final int a2 = 1;
                a.k(a);
                a = a.k(a2);
                a.b(1, a);
                a = a.k();
            }
            a = (f)new StringBuilder().insert(0, c.f.Sa.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.d.c.L.k(c.k.g.a("\u001d\u0016_;C;\u001a6T4Ruz8_?V.\u000es"))))).append((String)a).toString();
            final int g = a.g(a.g(this.G), this.J, (String)a);
            a.b(184, a);
            a.a(g, a + 1);
            return a;
        }
        return a;
    }
}
