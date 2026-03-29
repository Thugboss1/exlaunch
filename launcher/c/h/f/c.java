// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.p.c.b;
import ru.excalibur.launcher.d.G;
import c.Z;
import c.h.M;

public class c extends B
{
    protected B A;
    protected B H;
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
    
    @Override
    public String toString() {
        final StringBuffer sb2;
        final StringBuffer sb = sb2 = new StringBuffer();
        sb2.append(b.k(c.k.L.g(G.g(Z.a("\u0004r|/E<\u0012n")))));
        sb2.append((this.H == null) ? ru.excalibur.launcher.d.c.L.a(c.f.c.M.g(G.g(L.g("9@pBi\u0010")))) : this.H.toString());
        sb.append(b.k(c.k.L.g(G.g(Z.a("n\u0002n")))));
        sb.append((this.A == null) ? ru.excalibur.launcher.d.c.L.a(c.f.c.M.g(G.g(L.g("9@pBi\u0010")))) : this.A.toString());
        sb.append(')');
        return sb.toString();
    }
    
    @Override
    public void k(final B a) {
        this.H = a;
    }
    
    public c(final B a, final B a) {
        this.H = a;
        this.A = a;
    }
    
    @Override
    public B k() {
        return this.H;
    }
    
    @Override
    public B a() {
        return this.A;
    }
    
    @Override
    public void a(final B a) {
        this.A = a;
    }
}
