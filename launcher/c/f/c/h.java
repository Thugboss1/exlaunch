// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import c.f.aa;
import c.f.La;
import c.f.dC;
import c.p.f.K;
import c.f.ca;
import java.lang.reflect.Method;
import c.y;
import c.h.D;
import c.d.i;
import c.h.f.L;
import java.io.IOException;
import c.f.la;

public class h extends B
{
    int H;
    
    public h(final String a, final la a) {
        super('c', a);
        this.k(a);
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.g(this.A.a(this.H));
    }
    
    @Override
    Class k(final ClassLoader a) throws ClassNotFoundException {
        return B.k(a, D.b(ru.excalibur.launcher.f.c.c.L.g(i.a(L.g("b'~'&*i(ohK*i5{")))));
    }
    
    @Override
    public void k(final c.f.c.L a) {
        a.k(this);
    }
    
    public h(final int a, final la a) {
        super('c', a);
        this.H = a;
    }
    
    @Override
    Object k(final ClassLoader a, y a, final Method a) throws ClassNotFoundException {
        if (((String)(a = (y)this.k())).equals(c.p.c.i.k(ru.excalibur.launcher.f.c.c.L.g(K.a(ca.Aa.a("\rz\u0012q")))))) {
            return Void.TYPE;
        }
        if (((String)a).equals(D.b(c.p.c.K.k(i.a(L.g("[\\F")))))) {
            return Integer.TYPE;
        }
        if (((String)a).equals(c.p.c.i.k(ru.excalibur.launcher.f.c.c.L.g(K.a(ca.Aa.a("\u0019l\u000fp")))))) {
            return Byte.TYPE;
        }
        if (((String)a).equals(D.b(c.p.c.K.k(i.a(L.g("^]\\U")))))) {
            return Long.TYPE;
        }
        if (((String)a).equals(c.p.c.i.k(ru.excalibur.launcher.f.c.c.L.g(K.a(ca.Aa.a("\u001fz\u000ew\u0017p")))))) {
            return Double.TYPE;
        }
        if (((String)a).equals(D.b(c.p.c.K.k(i.a(L.g("T^]SF")))))) {
            return Float.TYPE;
        }
        if (((String)a).equals(c.p.c.i.k(ru.excalibur.launcher.f.c.c.L.g(K.a(ca.Aa.a("\u0018}\u001ag")))))) {
            return Character.TYPE;
        }
        if (((String)a).equals(D.b(c.p.c.K.k(i.a(L.g("AZ]@F")))))) {
            return Short.TYPE;
        }
        if (((String)a).equals(c.p.c.i.k(ru.excalibur.launcher.f.c.c.L.g(K.a(ca.Aa.a("w\u0014z\u0017p\u001a{")))))) {
            return Boolean.TYPE;
        }
        return B.k(a, (String)a);
    }
    
    public String k() {
        final String a = this.A.a(this.H);
        try {
            return dC.k(a).k();
        }
        catch (final La la) {
            throw new RuntimeException(la);
        }
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, this.k().replace('$', '.')).append(D.b(c.p.c.K.k(K.a(L.g("Cc\u0001a\u001es"))))).toString();
    }
    
    public void k(String a) {
        a = aa.G(a);
        this.H = this.A.a(a);
    }
    
    public h(final la a) {
        final String k = c.p.c.K.k(i.a(ca.Aa.a("w1k13<|>z~^<|#n")));
        super('c', a);
        this.k(c.p.c.i.k(k));
    }
}
