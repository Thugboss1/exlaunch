// 
// Decompiled by Procyon v0.6.0
// 

package c.j;

import c.f.ca;
import c.f.K;
import c.ea;
import c.La;
import c.Z;
import c.g;
import c.f.la;
import c.f.Ua;
import c.f;
import c.N;

public final class i extends B
{
    public i(final L a, final N a, final String a, final String a) {
        super(a, a, a, a);
    }
    
    @Override
    public int k(f a, int a, final Ua a, final la a) throws c.f.La {
        final int i;
        if (((i = a.I(a)) == 181 || i == 179) && (a = (f)B.k(a.k(), a, this.l, this.A, this.H, a.b(a + 1))) != null) {
            if (i == 179) {
                final ca k = a.k();
                a.k(a);
                final char char1;
                Ua ua;
                if ((char1 = ((String)a).charAt(0)) == 'J' || char1 == 'D') {
                    ua = a;
                    final ca ca = k;
                    a = a.k(3);
                    a.b(1, a);
                    a.b(91, a + 1);
                    a.b(87, a + 2);
                    ca.a(ca.a() + 2);
                }
                else {
                    ua = a;
                    final ca ca2 = k;
                    a = a.k(2);
                    a.b(1, a);
                    a.b(95, a + 1);
                    ca2.a(k.a() + 1);
                }
                a = ua.k();
            }
            final int g = a.g(a.g(this.G), this.J, new StringBuilder().insert(0, c.p.f.i.a(c.La.a(c.Z.b(c.g.a("\"N`c|c%nklm-E``giv1"))))).append((String)a).append(ru.excalibur.launcher.p.g.k(c.f.K.a(c.f.h.f.k(c.ea.a("\u0000)"))))).toString());
            a.b(184, a);
            a.a(g, a + 1);
        }
        return a;
    }
}
