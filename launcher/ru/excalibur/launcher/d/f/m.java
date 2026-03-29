// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d.f;

import ru.excalibur.launcher.a.l;
import c.M;
import ru.excalibur.launcher.k.f.B;
import ru.excalibur.launcher.p.c.g;
import c.h.D;
import c.f.c.K;
import c.p.i;
import c.h.a;
import ru.excalibur.launcher.h.G;
import java.util.ArrayList;
import java.util.List;
import ru.excalibur.launcher.h.j;

final class m implements j.L<List<String>>
{
    private /* synthetic */ List<String> k(List<String> a, final String a) {
        if (a != null && !a.isEmpty()) {
            if (a == null) {
                a = new ArrayList();
            }
            a.add(a);
        }
        return a;
    }
    
    @Override
    public List<String> k(final G a, final j a) {
        List<String> list = null;
        if (a != null && !a.g()) {
            int a2;
            int i = a2 = 0;
            j j = a;
            while (i < j.k()) {
                final j k;
                final g g;
                if (!(k = a.k(a2)).k(c.h.D.b(c.f.c.K.k(c.p.i.g(a.F.k("xifyy"))))) || (g = k.k(ru.excalibur.launcher.f.p.a.a(ru.excalibur.launcher.a.l.a(c.M.b(ru.excalibur.launcher.k.f.B.k("o'q7n"))))).k(a, ru.excalibur.launcher.p.c.g.H)) == null || g.k() == ru.excalibur.launcher.p.c.g.L.A) {
                    if (k.k(c.h.D.b(c.f.c.K.k(c.p.i.g(a.F.k("jkp\u007fyy")))))) {
                        final j l;
                        if ((l = k.k(ru.excalibur.launcher.f.p.a.a(ru.excalibur.launcher.a.l.a(c.M.b(ru.excalibur.launcher.k.f.B.k("$|>h7n")))))).g()) {
                            list = this.k(list, l.k(a, ru.excalibur.launcher.h.j.G));
                        }
                        else {
                            int a3;
                            int n = a3 = 0;
                            j m = l;
                            while (n < m.k()) {
                                final List<String> a4 = list;
                                final j k2 = l.k(a3);
                                ++a3;
                                list = this.k(a4, k2.k(a, ru.excalibur.launcher.h.j.G));
                                n = a3;
                                m = l;
                            }
                        }
                    }
                    else {
                        list = this.k(list, k.k(a, ru.excalibur.launcher.h.j.G));
                    }
                }
                i = ++a2;
                j = a;
            }
        }
        return list;
    }
}
