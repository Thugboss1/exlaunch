// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import c.T;
import c.f.Ja;
import c.f.h.J;
import c.ea;
import c.Z;
import java.io.IOException;
import c.f.la;
import java.lang.reflect.Method;
import c.y;

public class a extends B
{
    int H;
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return this.k();
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
    
    public a(final int a, final la a) {
        super('s', a);
        this.H = a;
    }
    
    public String k() {
        return this.A.a(this.H);
    }
    
    @Override
    Class k(final ClassLoader a) {
        return String.class;
    }
    
    public void k(final String a) {
        this.H = this.A.a(a);
    }
    
    public a(final String a, final la a) {
        super('s', a);
        this.k(a);
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.a(this.k());
    }
    
    public a(final la a) {
        final String a2 = "";
        super('s', a);
        this.k(a2);
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, c.p.h.L.a(ea.k(c.p.h.L.k(Z.a("F"))))).append(this.k()).append(T.k(Ja.g(c.h.f.B.g(J.b("s"))))).toString();
    }
}
