// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.h.M;
import ru.excalibur.launcher.p.B;
import ru.excalibur.launcher.p.g;
import java.io.IOException;
import java.io.DataInputStream;

class Ma extends a
{
    static final int J = 11;
    
    public Ma(final DataInputStream a, final int a) throws IOException {
        super(a, a);
    }
    
    @Override
    public String k() {
        return c.g.g(M.g(B.l.k(ru.excalibur.launcher.p.g.a("i\u0004T\u000fR\fA\tE"))));
    }
    
    public Ma(final int a, final int a, final int a) {
        super(a, a, a);
    }
    
    @Override
    protected int k(final la a, final int a, final int a) {
        return a.g(a, a);
    }
    
    @Override
    public int k() {
        return 11;
    }
}
