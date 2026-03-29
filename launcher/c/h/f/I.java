// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.h.M;

public class I extends a
{
    private c.h.a.F H = h;
    
    public void k(final c.h.a.F a) {
        this.H = a;
    }
    
    public c.h.a.F k() {
        return this.H;
    }
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
    
    public static I k(final B a, final B a) {
        return new I(a, new g(a));
    }
}
