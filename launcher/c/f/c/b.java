// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.io.IOException;
import c.f.la;
import c.f.aa;
import ru.excalibur.launcher.p.g;
import c.k.i;
import c.n;
import ru.excalibur.launcher.f.c.c.L;
import c.q;
import c.f.dC;
import ru.excalibur.launcher.f.c.h.a;
import java.lang.reflect.Method;
import c.y;

public class b extends B
{
    int A;
    int H;
    
    @Override
    Object k(final ClassLoader a2, final y a, final Method a) throws ClassNotFoundException {
        try {
            return this.k(a2).getField(this.k()).get(null);
        }
        catch (final NoSuchFieldException a2) {
            throw new ClassNotFoundException(new StringBuilder().insert(0, this.a()).append(L.b(q.k(dC.F.k(a.l.k("A"))))).append(this.k()).toString());
        }
        catch (final IllegalAccessException a2) {
            throw new ClassNotFoundException(new StringBuilder().insert(0, this.a()).append(g.k(M.g(i.a(n.a("3"))))).append(this.k()).toString());
        }
    }
    
    public String a() {
        return aa.I(this.A.a(this.A));
    }
    
    public b(final la a) {
        final int n = 0;
        super('e', a);
        this.H = n;
        this.A = n;
    }
    
    @Override
    public void k(final c.f.c.L a) {
        a.k(this);
    }
    
    public String k() {
        return this.A.a(this.H);
    }
    
    @Override
    Class k(final ClassLoader a) throws ClassNotFoundException {
        return B.k(a, this.a());
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, this.a()).append(g.k(M.g(dC.F.k(a.l.k("\u0018"))))).append(this.k()).toString();
    }
    
    public void a(final String a) {
        this.H = this.A.a(a);
    }
    
    public void k(final String a) {
        this.A = this.A.a(aa.G(a));
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.k(this.A.a(this.A), this.k());
    }
    
    public b(final int a, final int a, final la a) {
        super('e', a);
        this.A = a;
        this.H = a;
    }
}
