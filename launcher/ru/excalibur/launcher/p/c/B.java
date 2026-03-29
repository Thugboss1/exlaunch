// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.c;

import java.util.Iterator;
import java.util.HashSet;
import ru.excalibur.launcher.k.d;
import ru.excalibur.launcher.p.c.f.g;
import java.util.Collection;
import c.p.f.l;
import ru.excalibur.launcher.f.h.c.I;
import c.f.h.f;
import c.p.i;
import ru.excalibur.launcher.f.c.c.L;
import c.f.TA;
import ru.excalibur.launcher.h.G;
import ru.excalibur.launcher.h.j;

final class B implements j.L<a>
{
    @Override
    public a k(final G a, final j a) {
        final String k;
        if ((k = a.k()).equalsIgnoreCase(c.f.h.f.a(i.a(ru.excalibur.launcher.f.c.c.L.a(TA.Ca.k("\"L D!"))))) || k.equalsIgnoreCase(c.p.h.L.a(ru.excalibur.launcher.k.f.L.k(c.p.f.l.g(I.Z.S.a("_Y]QFO\\U@R\\")))))) {
            final Collection collection;
            if ((collection = a.k(a, j.f)) != null) {
                final Collection collection2 = collection;
                return new ru.excalibur.launcher.p.c.f.a(collection2.toArray(new String[collection2.size()]));
            }
        }
        else if (k.equalsIgnoreCase(c.f.h.f.a(i.a(ru.excalibur.launcher.f.c.c.L.a(TA.Ca.k("Y7[4F D3G1L\u007fD=M7"))))) || k.equalsIgnoreCase(c.p.h.L.a(ru.excalibur.launcher.k.f.L.k(c.p.f.l.g(I.Z.S.a("_Y]Z@NB]A_J")))))) {
            final Boolean b;
            if ((b = a.k(a, j.E)) != null) {
                return new g(b);
            }
        }
        else if (k.equalsIgnoreCase(c.f.h.f.a(i.a(ru.excalibur.launcher.f.c.c.L.a(TA.Ca.k(" H?")))))) {
            final Integer n;
            if ((n = a.k(a, j.M)) != null && n > 0) {
                return new ru.excalibur.launcher.p.c.f.B(n);
            }
        }
        else if (k.equalsIgnoreCase(c.p.h.L.a(ru.excalibur.launcher.k.f.L.k(c.p.f.l.g(I.Z.S.a("OVO\u0002HVLJ"))))) || k.equalsIgnoreCase(c.f.h.f.a(i.a(ru.excalibur.launcher.f.c.c.L.a(TA.Ca.k("F!")))))) {
            final Collection collection3;
            if ((collection3 = a.k(a, j.f)) != null) {
                HashSet<d.f> set = null;
                final Iterator iterator = collection3.iterator();
            Label_0322:
                while (true) {
                    Iterator iterator2 = iterator;
                Label_0324:
                    while (iterator2.hasNext()) {
                        final String s = (String)iterator.next();
                        final Enum<d.f> values;
                        final int length = (values = d.f.values()).length;
                        int n2;
                        int i = n2 = 0;
                        int n3 = length;
                        while (i < n3) {
                            final Enum<d.f> enum1;
                            if ((enum1 = values[n2]).name().equalsIgnoreCase(s)) {
                                if (set == null) {
                                    set = new HashSet<d.f>();
                                }
                                set.add(enum1);
                                iterator2 = iterator;
                                continue Label_0324;
                            }
                            i = ++n2;
                            n3 = length;
                        }
                        continue Label_0322;
                    }
                    break;
                }
                if (set != null) {
                    final HashSet<d.f> set2 = set;
                    return new ru.excalibur.launcher.p.c.f.i(set2.toArray(new d.f[set2.size()]));
                }
            }
        }
        else {
            final String s2;
            if ((k.equalsIgnoreCase(c.p.h.L.a(ru.excalibur.launcher.k.f.L.k(c.p.f.l.g(I.Z.S.a("OVO\u0002]]_G"))))) || k.equalsIgnoreCase(c.f.h.f.a(i.a(ru.excalibur.launcher.f.c.c.L.a(TA.Ca.k("H J:")))))) && (s2 = a.k(a, j.G)) != null) {
                final Enum<d.M> values2;
                final int length2 = (values2 = d.M.values()).length;
                int n4;
                int j = n4 = 0;
                int n5 = length2;
                while (j < n5) {
                    final Enum<d.M> a2;
                    if ((a2 = values2[n4]).name().equalsIgnoreCase(s2)) {
                        return new ru.excalibur.launcher.p.c.f.L(a2);
                    }
                    j = ++n4;
                    n5 = length2;
                }
            }
        }
        return null;
    }
}
