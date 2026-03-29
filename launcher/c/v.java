// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.net.URL;
import c.f.Sa;
import c.p.c.i;
import ru.excalibur.launcher.a.l;
import c.f.h.f;
import c.h.f.B;
import ru.excalibur.launcher.f.f.f.K;
import java.io.InputStream;

public class v implements L
{
    private Class H;
    
    @Override
    public InputStream k(String a) {
        a = new StringBuilder().insert(0, l.k(f.g(B.g(K.M.k("/"))))).append(a.replace('.', '/')).append(Sa.a(G.k(c.p.c.K.g(i.a("qd3f,t"))))).toString();
        return this.H.getResourceAsStream(a);
    }
    
    @Override
    public URL k(String a) {
        a = new StringBuilder().insert(0, Sa.a(G.k(B.g(K.M.k("J"))))).append(a.replace('.', '/')).append(l.k(f.g(c.p.c.K.g(i.a("(\u0001j\u0003u\u0011"))))).toString();
        return this.H.getResource(a);
    }
    
    @Override
    public void k() {
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, this.H.getName()).append(Sa.a(f.g(B.g(K.M.k("Ks\tq\u0016c"))))).toString();
    }
    
    v() {
        this(Object.class);
    }
    
    public v(final Class a) {
        this.H = a;
    }
}
