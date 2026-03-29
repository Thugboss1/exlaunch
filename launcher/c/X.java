// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.net.MalformedURLException;
import ru.excalibur.launcher.d.K;
import java.net.URL;
import ru.excalibur.launcher.f.c.f.B;
import ru.excalibur.launcher.p.g;
import c.p.f.l;
import c.f.Sa;

public class X implements L
{
    protected byte[] A;
    protected String H;
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, B.a(g.g(l.g(Sa.b("-7;+\u0014\u0013u"))))).append(this.H).toString();
    }
    
    public X(final String a, final byte[] a) {
        this.H = a;
        this.A = a;
    }
    
    @Override
    public URL k(String a) {
        if (this.H.equals(a)) {
            a = new StringBuilder().insert(0, a.replace('.', '/')).append(c.k.L.k(c.k.g.g(c.f.f.B.i.a(K.g("U#\u0017!\b3"))))).toString();
            try {
                return new URL(new StringBuilder().insert(0, B.a(g.g(l.g(Sa.b(")'#+ua\r7;+\u000e<=/6\r#/<=\u001f/;&`"))))).append(a).toString());
            }
            catch (final MalformedURLException ex) {}
        }
        return null;
    }
    
    @Override
    public InputStream k(final String a) {
        if (this.H.equals(a)) {
            return new ByteArrayInputStream(this.A);
        }
        return null;
    }
    
    @Override
    public void k() {
    }
}
