// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.n;
import ru.excalibur.launcher.p.c;
import c.f.c.B;
import java.io.IOException;
import java.io.DataInputStream;

class HA extends a
{
    static final int J = 9;
    
    public HA(final DataInputStream a, final int a) throws IOException {
        super(a, a);
    }
    
    @Override
    protected int k(final la a, final int a, final int a) {
        return a.k(a, a);
    }
    
    @Override
    public String k() {
        return n.b(c.a(dC.Da.k(B.C(" \t\u0003\f\u0002"))));
    }
    
    public HA(final int a, final int a, final int a) {
        super(a, a, a);
    }
    
    @Override
    public int k() {
        return 9;
    }
}
