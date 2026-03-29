// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.p.h.B;
import c.p.i;
import c.c.f.M;
import c.f.A;
import java.io.InputStream;
import c.c.f.f;
import c.f.dC;
import c.p.c.b;
import java.net.URL;
import java.lang.ref.WeakReference;

public class C implements L
{
    private WeakReference H;
    
    public C(final ClassLoader a) {
        this.H = new WeakReference((T)a);
    }
    
    @Override
    public URL k(String a) {
        a = new StringBuilder().insert(0, a.replace('.', '/')).append(f.a(La.a(dC.Da.k(b.a("X'\u001a%\u00057"))))).toString();
        final ClassLoader classLoader;
        if ((classLoader = (ClassLoader)this.H.get()) == null) {
            return null;
        }
        return classLoader.getResource(a);
    }
    
    @Override
    public InputStream k(String a) {
        a = new StringBuilder().insert(0, a.replace('.', '/')).append(B.k(i.a(M.b(A.q.a("$\u001ef\u001cy\u000e"))))).toString();
        final ClassLoader classLoader;
        if ((classLoader = (ClassLoader)this.H.get()) == null) {
            return null;
        }
        return classLoader.getResourceAsStream(a);
    }
    
    @Override
    public String toString() {
        Object value = null;
        if (this.H != null) {
            value = this.H.get();
        }
        if (value == null) {
            return f.a(La.a(dC.Da.k(b.a("J*\u0003(\u001az"))));
        }
        return value.toString();
    }
    
    @Override
    public void k() {
        this.H = null;
    }
}
