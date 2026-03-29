// 
// Decompiled by Procyon v0.6.0
// 

package c;

import ru.excalibur.launcher.h.G;
import c.p.f.g;
import c.f.Ja;
import java.io.IOException;
import java.io.DataOutputStream;
import c.f.j;

class d extends h
{
    protected boolean H;
    
    d(final String a, y a, final boolean a, final f a) {
        final boolean a2 = true;
        super(a, a);
        this.A = a2;
        d d;
        if (a || a == null) {
            a = null;
            d = this;
        }
        else {
            a = (y)a.k();
            d = this;
        }
        d.B = new j(a, a, (String)a);
        if (a && a != null) {
            this.B.k(new String[] { a.k() });
        }
        this.k(La.a(this.k()));
        this.H = a;
    }
    
    @Override
    public void k(final DataOutputStream a) throws M, IOException {
        d d = null;
        DataOutputStream a2 = null;
        Label_0040: {
            if (!this.H) {
                try {
                    final boolean h = true;
                    this.E();
                    this.H = h;
                    d = this;
                    a2 = a;
                    break Label_0040;
                }
                catch (final ca a3) {
                    throw new M(a3);
                }
            }
            d = this;
            a2 = a;
        }
        d.k(a2);
    }
    
    @Override
    public void k(final l a) throws M {
        this.H = true;
        super.k(a);
    }
    
    private /* synthetic */ boolean k(int a, f a) {
        if (La.d(a)) {
            return false;
        }
        if (!La.H(a)) {
            return true;
        }
        a = (int)this.b();
        a = (f)a.b();
        if (a == null) {
            return a == null;
        }
        return ((String)a).equals(a);
    }
    
    public void E() throws M, ca {
        final f g;
        final l[] k = (g = this.g()).k();
        int n = 0;
        int n2;
        int i = n2 = 0;
        l[] array = k;
        while (i < array.length) {
            final l l = k[n2];
            final int j;
            if (this.k(j = l.k(), g)) {
                final f[] a = l.a();
                final f[] m = l.k();
                ++n;
                final l a2 = T.a(a, m, this);
                a2.k(j & 0x7);
                this.k(a2);
            }
            i = ++n2;
            array = k;
        }
        if (n < 1) {
            throw new M(new StringBuilder().insert(0, ru.excalibur.launcher.a.l.k(Ja.g(ea.b(Z.a("\u0017jYl\u0017m\u001cw\u0010q\u0018g\u0015`Yf\u0016k\nq\u000bp\u001aq\u0016wYl\u0017%"))))).append(g.k()).toString());
        }
    }
    
    @Override
    protected void k(final StringBuffer a) {
        if (this.H) {
            a.append(ru.excalibur.launcher.d.g.a(ru.excalibur.launcher.h.G.a(c.p.f.l.g(g.k("\u0000b\u001b@\u0007m\u001bw\u001av\u000bw\u0007qH")))));
        }
        super.k(a);
    }
}
