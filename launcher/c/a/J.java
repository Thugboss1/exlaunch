// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.a;
import c.f.U;
import c.f.Ua;
import c.y;
import c.f.La;
import ru.excalibur.launcher.f.p.i;
import c.h.M;
import c.G;
import c.p.c.K;
import c.f.ca;
import c.h.f.g;
import c.f.mb;
import c.h.A;
import c.h.L;
import c.f;
import c.h.m;

public class J extends B
{
    @Override
    public void k(final String a) throws c.M {
        this.ab.a();
        this.k();
        final int cc = this.Cc;
        final int b = this.WC.b(cc + 1);
        final m m = new m(this.ab);
        final y k = this.ab.k();
        final ca i = this.WC.k();
        try {
            final f[] array = { k.b("java.lang.Object") };
            final f f = c.f.f;
            final m j = m;
            final int b2 = i.b();
            j.k("java.lang.Object", array, true, b2, this.k());
            final f a2 = f;
            final m l = m;
            final int k2 = l.k(f, true);
            l.k(new c.h.L(b) {
                int H = a;
                
                @Override
                public void k(final A a, final mb a, final g a) throws c.h.M {
                    if (a.k(a) != 1) {
                        throw new c.h.M(ru.excalibur.launcher.d.g.a(c.G.k(c.p.c.K.g(c.f.ca.Aa.a("\u000fdY{HqNp\u0003=\u000bwJzE{_4_u@q\u000byDfN4_|Jz\u000b{Eq\u000bdJfJyN`Nf\u000brDf\u000b}Eg_uEwN{M")))));
                    }
                    a.k(a, new int[1], new int[1], new String[1]);
                    a.E(193);
                    a.d(this.H);
                    a.k(c.f.f);
                }
                
                @Override
                public void k(final c.h.g a, final g a) throws c.h.M {
                    a.k(a, new int[1], new int[1], new String[1]);
                    a.k(c.f.f);
                }
            });
            l.k(this.a());
            B.k(a2, a);
            final m m2 = m;
            final mb k3 = m2.k();
            final ca a3 = i;
            final int a4 = cc;
            B.k(array, true, b2, k3);
            m2.k(a3, a4);
            final int a5 = k2;
            final mb mb = k3;
            mb.a(f);
            mb.k(a5, f);
            final mb mb2 = k3;
            final int a6 = k2;
            final f a7 = f;
            m.k(a);
            mb2.a(a6, a7);
            this.k(cc, k3, 3);
        }
        catch (final c.h.M a8) {
            throw new c.M(a8);
        }
        catch (final c.ca a9) {
            throw new c.M(a9);
        }
        catch (final La la) {
            throw new c.M(c.k.g.k(ru.excalibur.launcher.f.p.i.k(c.M.b(c.p.c.J.a("\u001dM\u0010T\u001aQ_R\u001aK\u0017P\u001b")))));
        }
    }
    
    public f a() throws c.ca {
        return this.ab.k().d(this.k().l(this.WC.b(this.Cc + 1)));
    }
    
    @Override
    public f[] k() {
        return super.k();
    }
    
    protected J(final int a, final Ua a, final f a, final U a) {
        super(a, a, a, a);
    }
    
    @Override
    public a k() {
        return super.k();
    }
    
    @Override
    public String k() {
        return super.k();
    }
    
    @Override
    public int k() {
        return super.k();
    }
}
