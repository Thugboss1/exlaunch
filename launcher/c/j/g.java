// 
// Decompiled by Procyon v0.6.0
// 

package c.j;

import c.f.ca;
import c.f.aa;
import c.f.Yc;
import c.f.A;
import c.M;
import c.f.h.K;
import c.p.c.l;
import ru.excalibur.launcher.k.a;
import c.f.Sa;
import c.f.la;
import c.f.Ua;
import c.f;

public final class g extends L
{
    private String q;
    private String T;
    private String S;
    private int V;
    
    @Override
    public int k(f a, final int a, final Ua a, final la a) throws M {
        final int i;
        if ((i = a.I(a)) == 187) {
            if (a.l((int)(a = (f)a.b(a + 1))).equals(this.S)) {
                if (a.I(a + 3) != 89) {
                    throw new M(c.f.h.K.a(c.p.c.l.a(a.g(c.f.Sa.b("De]\u0000lOfLeWoD*Bs\u0000dO*d_p*WkS*FeUdD")))));
                }
                final int a2 = 0;
                final int n = 0;
                a.b(0, a);
                a.b(n, a + 1);
                a.b(n, a + 2);
                a.b(a2, a + 3);
                ++this.V;
                final A a3;
                if ((a3 = (A)a.k().k("StackMapTable")) != null) {
                    a3.k(a);
                }
                final Yc yc;
                if ((yc = (Yc)a.k().k("StackMap")) != null) {
                    yc.k(a);
                    return a;
                }
            }
        }
        else if (i == 183) {
            a = (f)a.b(a + 1);
            final int k;
            if ((k = a.k(this.S, (int)a)) != 0 && this.V > 0) {
                final int j = this.k(k, a);
                a.b(184, a);
                a.a(j, a + 1);
                --this.V;
            }
        }
        return a;
    }
    
    private /* synthetic */ int k(int a, final la a) {
        final int g = a.g(this.q);
        final int a2 = a.a(this.T);
        a = a.a(c.f.aa.g(this.S, a.a(a)));
        return a.a(g, a.l(a2, a));
    }
    
    public g(final L a, final String a, final String a, final String a) {
        super(a);
        this.S = a;
        this.q = a;
        this.T = a;
    }
    
    @Override
    public void k(final la a, final ca a) {
        this.V = 0;
    }
}
