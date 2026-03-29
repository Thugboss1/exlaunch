// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import java.util.Arrays;
import ru.excalibur.launcher.f.p.i;
import ru.excalibur.launcher.j.B;
import ru.excalibur.launcher.f.c.c.L;
import java.util.ArrayList;
import java.util.List;

final class C implements j.L<List<String>>
{
    @Override
    public List<String> k(final G a, final j a) {
        List<String> list;
        if (!a.g()) {
            final int k = a.k();
            list = new ArrayList<String>(k);
            int a2;
            int i = a2 = 0;
            int n = k;
            while (i < n) {
                list.add(j.G.k(a, a.k(a2)));
                i = ++a2;
                n = k;
            }
        }
        else {
            list = Arrays.asList(j.G.k(a, a).split(ru.excalibur.launcher.k.L.a(i.k(ru.excalibur.launcher.j.B.b(ru.excalibur.launcher.f.c.c.L.k("L"))))));
        }
        return list;
    }
}
