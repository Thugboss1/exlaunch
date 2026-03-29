// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import ru.excalibur.launcher.d.K;
import c.N;
import c.p.h.L;
import c.f.h.f;
import c.f.f.B;
import ru.excalibur.launcher.p.g;

final class M implements j.L<String>
{
    @Override
    public String k(G a, j a) {
        if (!((String)(a = (j)j.G.k(a, a).trim())).isEmpty()) {
            a = (G)((String)a).toLowerCase();
            a = (j)new StringBuffer((String)a);
            G g = (G)0;
            G g2;
            j j;
            if (((String)a).startsWith(c.p.h.L.a(c.f.h.f.g(c.f.f.B.i.a(ru.excalibur.launcher.p.g.a("\u000b8\u0017<YcL")))))) {
                g2 = (g = (G)7);
                j = a;
            }
            else {
                if (((String)a).startsWith(c.h.f.B.a(c.c.f.M.k(ru.excalibur.launcher.d.K.k(N.A.k(";z'~ 4|!")))))) {
                    g = (G)8;
                }
                g2 = g;
                j = a;
            }
            while (g2 < ((StringBuffer)j).length()) {
                if ((a = (G)((StringBuffer)a).charAt((int)g)) == 64) {
                    return null;
                }
                if (a == 47) {
                    a = (G)1;
                    G g3 = g;
                    G g4 = a;
                    while (g3 + g4 < ((StringBuffer)a).length() && ((StringBuffer)a).charAt((int)(g + a)) == '/') {
                        ++a;
                        g3 = g;
                        g4 = a;
                    }
                    if (a > 1) {
                        ((StringBuffer)a).delete((int)(g + 1), (int)(g + a));
                    }
                }
                g2 = ++g;
                j = a;
            }
            return ((StringBuffer)a).toString();
        }
        return null;
    }
}
