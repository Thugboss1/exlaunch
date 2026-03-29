// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.c;

import java.util.Iterator;
import java.util.List;
import c.f.Sa;
import ru.excalibur.launcher.f.f.L;
import c.h.D;
import c.f.TA;
import c.c.f.f;
import c.f.h.m;
import java.util.ArrayList;
import ru.excalibur.launcher.h.G;
import ru.excalibur.launcher.h.j;

final class i implements j.L<g>
{
    private /* synthetic */ g a(G a, j a) {
        List<a> list = null;
        int a2;
        int i = a2 = 0;
        j j = a;
        while (i < j.k()) {
            final a a3;
            if ((a3 = a.l.k(a, a.k(a2))) != null) {
                if (list == null) {
                    list = new ArrayList<a>();
                }
                list.add(a3);
            }
            i = ++a2;
            j = a;
        }
        if (list == null) {
            return null;
        }
        Enum<a.K> a4 = ru.excalibur.launcher.p.c.Kru.excalibur.launcher.p.c.a.K.A;
        if (a.k(TA.k(c.c.f.f.k(m.b(c.p.f.g.k("[9Z,\\(O4")))))) {
            a4 = a.A.k(a, a.k(Sa.a(ru.excalibur.launcher.h.G.a(ru.excalibur.launcher.f.f.L.a(c.h.D.a("X\rY\u0018_\u001cL\u0000"))))));
        }
        if (list.size() > 1) {
            final J k = new J();
            Object o = a = (j)list.iterator();
            while (((Iterator)o).hasNext()) {
                a = (G)((Iterator<a>)a).next();
                o = a;
                final J l = k;
                final G a5 = a;
                ((a)a5).k(a4);
                l.a((g)a5);
            }
            return k;
        }
        final a a6 = list.get(0);
        a6.k(a4);
        return a6;
    }
    
    @Override
    public g k(final G a, final j a) {
        g a2;
        if ((a2 = this.a(a, a)) == null) {
            int a3;
            int i = a3 = 0;
            j j = a;
            while (i < j.k()) {
                final g a4;
                if ((a4 = this.a(a, a.k(a3))) != null) {
                    if (a2 == null) {
                        a2 = a4;
                    }
                    else {
                        if (!(a2 instanceof J)) {
                            a2 = new J().a(a2);
                        }
                        ((J)a2).a(a4);
                    }
                }
                i = ++a3;
                j = a;
            }
        }
        return a2;
    }
}
