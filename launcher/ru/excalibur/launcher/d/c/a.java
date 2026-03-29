// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d.c;

import java.util.Optional;
import ru.excalibur.launcher.p.g;
import c.f.Za;
import ru.excalibur.launcher.f.c.c.L;
import c.f.dC;
import c.f.c;
import ru.excalibur.launcher.h.G;
import ru.excalibur.launcher.h.j;

final class a implements j.L<i>
{
    @Override
    public i k(final G a, j a) {
        final i a2 = new i(null);
        final String g = ru.excalibur.launcher.f.c.c.L.g(dC.Ga.k(c.g("prpwa")));
        final i i = a2;
        final j j = a;
        i.k(j.k());
        if (j.k(a.a(g))) {
            a2.a(a.k(ru.excalibur.launcher.d.G.a(ru.excalibur.launcher.d.g.k(ru.excalibur.launcher.p.g.b(Za.g(" \u007f z1"))))).k(a, ru.excalibur.launcher.h.j.G));
        }
        if (a.k(a.a(ru.excalibur.launcher.f.c.c.L.g(dC.Ga.k(c.g("iajqrv~`")))))) {
            final j k = a.k(ru.excalibur.launcher.d.G.a(ru.excalibur.launcher.d.g.k(ru.excalibur.launcher.p.g.b(Za.g("d1g!\u007f&s0")))));
            a2.k(Optional.ofNullable(k.k(a, ru.excalibur.launcher.h.j.G).equalsIgnoreCase(a.a(ru.excalibur.launcher.f.c.c.L.g(dC.Ga.k(c.g("TTOMTJZH"))))) ? null : k.k(a, ru.excalibur.launcher.h.j.E, a2.k())));
        }
        if (a.k(ru.excalibur.launcher.d.G.a(ru.excalibur.launcher.d.g.k(ru.excalibur.launcher.p.g.b(Za.g("&c8s'")))))) {
            a2.k((ru.excalibur.launcher.p.c.g)a.k(a.a(ru.excalibur.launcher.f.c.c.L.g(dC.Ga.k(c.g("vnh~w"))))).k(a, ru.excalibur.launcher.p.c.g.H));
        }
        if (a.k(ru.excalibur.launcher.d.G.a(ru.excalibur.launcher.d.g.k(ru.excalibur.launcher.p.g.b(Za.g("2\u007f8s'")))))) {
            final j l;
            if ((a = (j)(l = a.k(a.a(ru.excalibur.launcher.f.c.c.L.g(dC.Ga.k(c.g("brh~w")))))).k(a, ru.excalibur.launcher.d.c.c.A)) != null) {
                a2.J.add(((ru.excalibur.launcher.d.c.c)a).a(ru.excalibur.launcher.d.G.a(ru.excalibur.launcher.d.g.k(ru.excalibur.launcher.p.g.b(Za.g("{5\u007f:"))))));
                final j m = a;
                final i a3 = a2;
                ((ru.excalibur.launcher.d.c.c)m).k(a3);
                return a3;
            }
            int a4;
            int n = a4 = 0;
            j j2 = l;
            while (n < j2.k()) {
                final j k2;
                if ((a = (j)(k2 = l.k(a4)).k(a, ru.excalibur.launcher.d.c.c.A)) != null) {
                    a2.J.add(((ru.excalibur.launcher.d.c.c)a).a(k2.k()));
                    ((ru.excalibur.launcher.d.c.c)a).k(a2);
                }
                n = ++a4;
                j2 = l;
            }
        }
        return a2;
    }
}
