// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.k.g;
import ru.excalibur.launcher.h.G;
import c.p.c.i;
import c.h.M;

public class A extends B
{
    protected int H;
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
    
    public A(final int a) {
        this.H = a;
    }
    
    public int k() {
        return this.H;
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, g.k(G.a(M.k(i.a("[C\b"))))).append(this.H).toString();
    }
}
