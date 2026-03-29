// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.lang.reflect.Method;
import c.y;
import java.io.IOException;
import c.f.la;
import c.p.L;
import c.f.dC;
import c.p.f.i;
import c.f.La;
import ru.excalibur.launcher.p.g;

public class l extends B
{
    int H;
    
    @Override
    public String toString() {
        if (this.k()) {
            return g.k(i.k(La.g(g.a("~i\u007f~"))));
        }
        return L.g(ru.excalibur.launcher.j.B.a(dC.Da.k(dC.u.k("\u0011`\u001br\u0012"))));
    }
    
    public l(final la a) {
        final boolean a2 = false;
        super('Z', a);
        this.k(a2);
    }
    
    @Override
    Class k(final ClassLoader a) {
        return Boolean.TYPE;
    }
    
    public l(final boolean a, final la a) {
        super('Z', a);
        this.k(a);
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.k(this.k());
    }
    
    @Override
    public void k(final c.f.c.L a) {
        a.k(this);
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return new Boolean(this.k());
    }
    
    public boolean k() {
        return this.A.D(this.H) != 0;
    }
    
    public void k(final boolean a) {
        this.H = this.A.k((int)(a ? 1 : 0));
    }
    
    public l(final int a, final la a) {
        super('Z', a);
        this.H = a;
    }
}
