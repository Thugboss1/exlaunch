// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.f.c.D;
import ru.excalibur.launcher.d.G;
import c.f.Ja;
import c.f.La;
import c.f.c.M;

public class i extends B
{
    protected String H;
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, ru.excalibur.launcher.f.p.i.a(La.a(c.p.i.g(M.a("\u0018"))))).append(this.H).append(D.a(c.p.h.B.a(G.g(Ja.a("\u001f"))))).toString();
    }
    
    public i(final String a) {
        this.H = a;
    }
    
    @Override
    public void k(final L a) throws c.h.M {
        a.k(this);
    }
    
    public String a() {
        return this.H;
    }
}
