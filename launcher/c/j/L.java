// 
// Decompiled by Procyon v0.6.0
// 

package c.j;

import c.f.ca;
import c.f.La;
import c.f.Ua;
import c.M;
import c.f.U;
import c.f;
import c.f.la;

public abstract class L implements c.f.L
{
    private L H;
    
    public int a() {
        return 0;
    }
    
    public L(final L a) {
        this.H = a;
    }
    
    public int k() {
        return 0;
    }
    
    public void k() {
    }
    
    public void k(final la a, final f a, final U a) throws M {
        this.k(a, a.k());
    }
    
    public abstract int k(final f p0, final int p1, final Ua p2, final la p3) throws M, La;
    
    public L k() {
        return this.H;
    }
    
    public void k(final la a, final ca a) {
    }
}
