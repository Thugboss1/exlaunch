// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.f.Ua;
import c.f.ca;
import c.p.c.K;
import ru.excalibur.launcher.d.G;
import c.h.M;
import c.h.B;

public class H extends g implements B
{
    protected boolean A;
    protected int H;
    
    public H(final g a, final g a) {
        final int h = 307;
        final boolean a2 = false;
        super(a, new g(a));
        this.A = a2;
        this.H = h;
    }
    
    public int a() {
        return this.H;
    }
    
    public g b() {
        return this.a();
    }
    
    @Override
    public g g() {
        return (g)this.k();
    }
    
    public H(final int a, final g a, final j a) {
        final boolean a2 = true;
        super(null, new g(a));
        this.A = a2;
        this.H = a;
        if (a != null) {
            g.k(this, (B)a);
        }
    }
    
    @Override
    public g a() {
        return (g)this.a().k();
    }
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
    
    @Override
    public j k() {
        final B a;
        if ((a = this.a().a()) == null) {
            return null;
        }
        return (j)a.k();
    }
    
    @Override
    protected String k() {
        if (this.A) {
            return c.M.g(K.k(G.g(c.p.f.g.k("z2c\fI"))));
        }
        return M.a(c.M.a(Ua.RA.k(ca.Aa.a("\u00070\u001e"))));
    }
    
    public static H k(final g a, g a, final j a) {
        a = new H(a, a);
        ((H)a).A = true;
        if (a != null) {
            g.k(a, (B)a);
        }
        return (H)a;
    }
    
    public boolean k() {
        return this.A;
    }
}
