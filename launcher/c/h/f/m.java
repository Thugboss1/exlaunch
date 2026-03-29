// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.h.M;
import c.f.f.a;
import c.p.f.l;
import c.q;
import c.f.Ua;

public class m extends K
{
    protected E H;
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, this.H).append(a.a(l.a(q.g(Ua.RA.a("~"))))).append(this.H.g()).toString();
    }
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
    
    public m(final String a, final E a) {
        super(a);
        this.H = a;
    }
    
    @Override
    public E k() {
        return this.H;
    }
}
