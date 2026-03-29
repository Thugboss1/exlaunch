// 
// Decompiled by Procyon v0.6.0
// 

package c.c.f;

import ru.excalibur.launcher.d.G;
import ru.excalibur.launcher.k.a;
import c.f.ca;
import ru.excalibur.launcher.f.c.c.L;
import c.p.i;
import c.h.f;
import c.f.c.B;

final class D implements c.a
{
    private final String A;
    private int H;
    
    D() {
        final int h = 0;
        this.A = ru.excalibur.launcher.f.c.c.L.b(c.p.i.a(c.h.f.k(c.f.c.B.C("4dO\u001f\u00016\u00184")))) + Integer.toHexString(this.hashCode() & 0xFFF) + ru.excalibur.launcher.d.G.a(ru.excalibur.launcher.k.a.a(c.k.i.a(ca.Aa.a("$"))));
        this.H = h;
    }
    
    @Override
    public String k(final String a) {
        return new StringBuilder().insert(0, a).append(this.A).append(Integer.toHexString(this.H++)).toString();
    }
}
