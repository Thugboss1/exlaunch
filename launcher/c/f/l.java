// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.DataInputStream;
import ru.excalibur.launcher.d.K;
import c.f.h.m;

class l extends a
{
    static final int J = 10;
    
    @Override
    public String k() {
        return c.f.f.a.a(c.p.c.K.k(K.k(m.E.k("'_\u001eR\u0005^"))));
    }
    
    @Override
    public int k() {
        return 10;
    }
    
    public l(final int a, final int a, final int a) {
        super(a, a, a);
    }
    
    public l(final DataInputStream a, final int a) throws IOException {
        super(a, a);
    }
    
    @Override
    protected int k(final la a, final int a, final int a) {
        return a.a(a, a);
    }
}
