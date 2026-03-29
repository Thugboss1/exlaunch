// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.f.h.J;
import c.p.c.K;
import c.c.f.f;
import c.ca;
import c.M;
import c.f.aa;
import c.h.B;

public class h extends g implements B
{
    protected int A;
    protected int H;
    
    public h(final g a, final int a, final B a) {
        final int h = 307;
        super(a, new g(a));
        this.H = h;
        this.A = a;
    }
    
    public B b() {
        return this.a().k();
    }
    
    @Override
    public g a() {
        return (g)this.k();
    }
    
    public String k() {
        return new StringBuilder().insert(0, B.a(ca.k(M.b(aa.ia.k("e\nu\u001f<"))))).append(this.H).append(J.g(ru.excalibur.launcher.p.g.g(K.g(f.g("\u001c"))))).append(this.A).toString();
    }
    
    public int g() {
        return this.H;
    }
    
    public void b(final B a) {
        this.a().k(a);
    }
    
    public int a() {
        return this.A;
    }
    
    @Override
    public void k(final L a) throws c.h.M {
        a.k(this);
    }
    
    public h(final int a, final int a, final B a) {
        super(null, new g(a));
        this.H = a;
        this.A = a;
    }
}
