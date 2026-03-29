// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.a;

import c.f.h.f;
import c.h.E;
import ru.excalibur.launcher.k.f.L;
import c.f.Za;
import org.apache.commons.lang3.RandomStringUtils;
import java.util.Random;
import java.util.UUID;

final class a extends B
{
    private /* synthetic */ Object k(Object a) {
        if (a instanceof UUID) {
            a = a;
            final Random random = new Random();
            final int count = 16;
            random.setSeed(((UUID)a).getMostSignificantBits() + ((UUID)a).getLeastSignificantBits());
            final int start = 0;
            final int end = 0;
            final boolean b = true;
            return RandomStringUtils.random(count, start, end, b, b, null, random);
        }
        throw new l(f.a(E.k(L.g(Za.g("&8\u00031\b5\u0003t\u00041\u0016t\t;\u001d9\u000e N")))));
    }
    
    @Override
    public String a(final String a, final Object a) throws l {
        return a.A.a(a, this.k(a));
    }
    
    @Override
    public String k(final String a, final Object a) throws l {
        return a.A.k(a, this.k(a));
    }
}
