// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.a;
import c.f.U;
import c.f.Ua;
import c.y;
import ru.excalibur.launcher.f.f.i;
import c.f.La;
import c.f.c;
import c.ca;
import c.h.M;
import ru.excalibur.launcher.a.l;
import c.f.mb;
import c.h.A;
import c.h.L;
import c.f;
import c.h.m;

public class g extends B
{
    @Override
    public void k(final String a) throws c.M {
        this.ab.a();
        this.k();
        final int cc = this.Cc;
        final int b = this.WC.b(cc + 1);
        final m m = new m(this.ab);
        final y k = this.ab.k();
        final c.f.ca i = this.WC.k();
        try {
            final f[] array = { k.b("java.lang.Object") };
            final f a2 = this.a();
            final m j = m;
            final int b2 = i.b();
            j.k("java.lang.Object", array, true, b2, this.k());
            final m l = m;
            final f f = a2;
            final int k2 = l.k(f, true);
            l.k(new c.h.L(b, a2) {
                int A = a;
                f H = a;
                
                @Override
                public void k(final A a, final mb a, final c.h.f.g a) throws M {
                    if (a.k(a) != 1) {
                        throw new M(c.a.H.g(ru.excalibur.launcher.a.l.a(c.h.f.k(c.f.c.B.C("\rf[yJsLr\u0001?\tuHxGy]6]wBs\t{FdL6]~Hx\tyGs\tfHdH{LbLd\tpFd\tuHe]")))));
                    }
                    a.k(a, new int[1], new int[1], new String[1]);
                    a.E(192);
                    a.d(this.A);
                    a.k(this.H);
                }
                
                @Override
                public void k(final c.h.g a, final c.h.f.g a) throws M {
                    a.k(a, new int[1], new int[1], new String[1]);
                    a.k(this.H);
                }
            });
            B.k(f, a);
            final m m2 = m;
            final mb k3 = m2.k();
            final c.f.ca a3 = i;
            final int a4 = cc;
            B.k(array, true, b2, k3);
            m2.k(a3, a4);
            final int a5 = k2;
            final mb mb = k3;
            mb.a(a2);
            mb.k(a5, a2);
            final mb mb2 = k3;
            final int a6 = k2;
            final f a7 = a2;
            m.k(a);
            mb2.a(a6, a7);
            this.k(cc, k3, 3);
        }
        catch (final M a8) {
            throw new c.M(a8);
        }
        catch (final ca a9) {
            throw new c.M(a9);
        }
        catch (final La la) {
            throw new c.M(c.M.g(ru.excalibur.launcher.f.f.i.k(c.f.La.g(c.f.c.g("a\u001fl\u0006f\u0003#\u0000f\u0019k\u0002g")))));
        }
    }
    
    public f a() throws ca {
        return this.ab.k().d(this.k().l(this.WC.b(this.Cc + 1)));
    }
    
    @Override
    public String k() {
        return super.k();
    }
    
    @Override
    public int k() {
        return super.k();
    }
    
    @Override
    public f[] k() {
        return super.k();
    }
    
    protected g(final int a, final Ua a, final f a, final U a) {
        super(a, a, a, a);
    }
    
    @Override
    public c.a k() {
        return super.k();
    }
}
