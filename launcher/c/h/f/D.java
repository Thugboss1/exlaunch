// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.h.M;
import c.h.f;
import c.Z;
import c.f.dC;
import ru.excalibur.launcher.f.c.c.L;
import c.p.c.K;
import c.f.Sa;
import ru.excalibur.launcher.f.p.i;
import c.h.B;

public class D extends g implements B
{
    protected int H;
    
    public D(final int a, final B a, final g a) {
        super(a, a);
        this.H = a;
    }
    
    @Override
    protected String k() {
        if (this.H < 128) {
            return new StringBuilder().insert(0, L.b(K.k(Sa.k(i.g("\u001fo\u0001u\u0018!"))))).append((char)this.H).toString();
        }
        return new StringBuilder().insert(0, f.g(Z.k(Sa.k(dC.u.k("f4x.az"))))).append(this.H).toString();
    }
    
    public D(final int a) {
        this(a, null);
    }
    
    public static D k(final int a, final B a, final B a) {
        return new D(a, a, new g(a));
    }
    
    public int a() {
        return this.H;
    }
    
    public D(final int a, final B a) {
        super(a);
        this.H = a;
    }
    
    @Override
    public void k(final c.h.f.L a) throws M {
        a.k(this);
    }
    
    public static D k(final int a, final B a, final B a, final B a) {
        return new D(a, a, new g(a, new g(a)));
    }
}
