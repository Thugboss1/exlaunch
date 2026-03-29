// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.a;
import c.f.La;
import c.f.la;
import c.h.M;
import c.h.f.g;
import c.f.mb;
import c.h.A;
import c.h.L;
import c.h.m;
import c.ba;
import c.f.U;
import c.f.Ua;
import c.ca;
import c.Z;
import c.h.D;
import c.f.aa;
import c.f.h.J;
import c.f.c.K;
import c.f.dC;
import c.f.Ja;
import c.f;

public class c extends B
{
    int KB;
    
    f k(final int a) {
        switch (a) {
            case 4: {
                final f f = c.f.f;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                return f;
            }
            case 5: {
                return c.f.a;
            }
            case 6: {
                return c.f.l;
            }
            case 7: {
                return c.f.G;
            }
            case 8: {
                return c.f.A;
            }
            case 9: {
                return c.f.H;
            }
            case 10: {
                return c.f.h;
            }
            case 11: {
                return c.f.k;
            }
            default: {
                throw new RuntimeException(new StringBuilder().insert(0, c.f.h.J.g(c.f.c.K.k(dC.oc.k(c.f.Ja.a("xK~\n{^cZ\u007f\u0010:"))))).append(a).toString());
            }
        }
    }
    
    public f a() throws ca {
        if (this.KB == 188) {
            return this.k(this.WC.I(this.Cc + 1));
        }
        if (this.KB == 189 || this.KB == 197) {
            final String l = this.k().l(this.WC.b(this.Cc + 1));
            return c.f.aa.k(c.f.aa.k(l, c.f.aa.b(l)), this.ab.k());
        }
        throw new RuntimeException(new StringBuilder().insert(0, c.Z.g(c.h.f.B.k(c.h.D.g(c.p.c.J.a("Y6_wT'X8_2\u0001w"))))).append(this.KB).toString());
    }
    
    @Override
    public int k() {
        return super.k();
    }
    
    protected c(final int a, final Ua a, final f a, final U a, final int a) {
        super(a, a, a, a);
        this.KB = a;
    }
    
    public int l() {
        if (this.KB == 197) {
            return this.WC.I(this.Cc + 3);
        }
        return 1;
    }
    
    @Override
    public String k() {
        return super.k();
    }
    
    public int C() {
        if (this.KB == 188) {
            return 1;
        }
        if (this.KB == 189 || this.KB == 197) {
            return c.f.aa.b(this.k().l(this.WC.b(this.Cc + 1))) + ((this.KB == 189) ? 1 : 0);
        }
        throw new RuntimeException(new StringBuilder().insert(0, c.f.h.J.g(c.h.f.B.k(c.h.D.g(c.f.Ja.a("\u0012Y\u0014\u0018\u001fH\u0013W\u0014]J\u0018"))))).append(this.KB).toString());
    }
    
    private /* synthetic */ void a(final String a) throws M, ca, La, c.M {
        this.ab.a();
        final la k = this.k();
        final int cc = this.Cc;
        int i = 1;
        int a2;
        int a3;
        String a4;
        c c;
        if (this.KB == 188) {
            final String string = new StringBuilder().insert(0, c.f.h.J.g(c.f.c.K.k(dC.oc.k(c.p.c.J.a("\r"))))).append(((ba)this.k(a2 = this.WC.I(this.Cc + 1))).k()).toString();
            a3 = 2;
            a4 = string;
            c = this;
        }
        else if (this.KB == 189) {
            final String l;
            String s;
            if ((l = k.l(a2 = this.WC.b(cc + 1))).startsWith(c.Z.g(c.h.f.B.k(c.h.D.g(c.f.Ja.a("@")))))) {
                s = new StringBuilder().insert(0, c.f.h.J.g(c.f.c.K.k(dC.oc.k(c.p.c.J.a("\r"))))).append(l).toString();
            }
            else {
                s = new StringBuilder().insert(0, c.Z.g(c.h.f.B.k(c.h.D.g(c.f.Ja.a("KW"))))).append(l).append(c.f.h.J.g(c.f.c.K.k(dC.oc.k(c.p.c.J.a("m"))))).toString();
            }
            a3 = 3;
            a4 = s;
            c = this;
        }
        else {
            if (this.KB != 197) {
                throw new RuntimeException(new StringBuilder().insert(0, c.Z.g(c.h.f.B.k(c.h.D.g(c.f.Ja.a("rzt;\u007fkstt~*;"))))).append(this.KB).toString());
            }
            final String j = k.l(a2 = this.WC.b(this.Cc + 1));
            i = this.WC.I(this.Cc + 3);
            a3 = 4;
            a4 = j;
            c = this;
        }
        final f m = c.f.aa.k(a4, c.ab.k());
        final m m2 = new m(this.ab);
        final c.f.ca k2 = this.WC.k();
        final f[] array = new f[i];
        int n2;
        int n = n2 = 0;
        int n3 = i;
        while (n < n3) {
            array[n2++] = c.f.h;
            n = n2;
            n3 = i;
        }
        final int b = k2.b();
        m2.k("java.lang.Object", array, true, b, this.k());
        B.k(m, a);
        final m m3 = m2;
        final int k3 = m3.k(m, true);
        final m m4 = m2;
        m3.k(new c.h.L(m, this.KB, a2, i) {
            int J = a;
            int l = a;
            f A = a;
            int H = a;
            
            @Override
            public void k(final A a, final mb a, final g a) throws M {
                final int k;
                if ((k = a.k(a)) != this.H) {
                    throw new M(c.f.c.a(ru.excalibur.launcher.j.B.a(ru.excalibur.launcher.f.c.c.L.a(ru.excalibur.launcher.f.c.c.L.k("\u0006VPIACGB\n\u000f\u0002QKRJ\u0006C\u0006UTMHE\u0006LSODGT\u0002ID\u0006RGPGOCVCPU")))));
                }
                a.k(a, new int[k], new int[k], new String[k]);
                a.E(this.l);
                A a2;
                L l;
                if (this.l == 189) {
                    a2 = a;
                    l = this;
                    a.d(this.J);
                }
                else if (this.l == 188) {
                    a2 = a;
                    l = this;
                    a.k(this.J);
                }
                else {
                    final int n = 1;
                    a.d(this.J);
                    a.k(this.H);
                    a.M(n - this.H);
                    a2 = a;
                    l = this;
                }
                a2.k(l.A);
            }
            
            @Override
            public void k(final c.h.g a, final g a) throws M {
                a.k(this.A);
            }
        });
        final mb k4 = m4.k();
        final c.f.ca a5 = k2;
        final int a6 = cc;
        B.k(array, true, b, k4);
        m3.k(a5, a6);
        final int a7 = cc;
        final mb mb = k4;
        final m m5 = m2;
        final int n4 = k3;
        final mb mb2 = k4;
        mb2.E(1);
        mb2.l(n4);
        m5.k(a);
        mb.h(n4);
        this.k(a7, k4, a3);
    }
    
    @Override
    public void k(final String a2) throws c.M {
        try {
            this.a(a2);
        }
        catch (final M a2) {
            throw new c.M((M)a2);
        }
        catch (final ca a2) {
            throw new c.M((ca)a2);
        }
        catch (final La a2) {
            throw new c.M(c.Z.g(c.f.c.K.k(dC.oc.k(c.p.c.J.a("\u0017\u0013\u001a\n\u0010\u000fU\f\u0010\u0015\u001d\u000e\u0011")))));
        }
    }
    
    @Override
    public f[] k() {
        return super.k();
    }
    
    @Override
    public a k() {
        return super.k();
    }
}
