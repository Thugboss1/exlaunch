// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.c;

import ru.excalibur.launcher.h.G;
import ru.excalibur.launcher.h.j;

final class l implements j.L<a.K>
{
    @Override
    public a.K k(G a, j a) {
        if ((a = (j)a.k(a, j.G)) != null) {
            final int length = (a = (G)(Object)ru.excalibur.launcher.p.c.Kru.excalibur.launcher.p.c.a.K.values()).length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                final Enum<a.K> enum1;
                if ((enum1 = a[n]).name().equalsIgnoreCase((String)a)) {
                    return enum1;
                }
                i = ++n;
                n2 = length;
            }
        }
        return ru.excalibur.launcher.p.c.Kru.excalibur.launcher.p.c.a.K.A;
    }
}
