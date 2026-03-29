// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.f.U;
import c.f.Ua;
import c.y;
import c.f.la;
import c.f.La;
import ru.excalibur.launcher.p.i;
import ru.excalibur.launcher.f.f.f.K;
import c.h.a;
import c.f.mb;
import c.h.A;
import c.h.M;
import c.h.g;
import c.h.L;
import c.f.aa;
import c.h.m;
import c.l;
import c.ca;
import c.f;

public class I extends B
{
    String WC;
    int KB;
    
    private /* synthetic */ f a() throws ca {
        return this.ab.k().b(this.WC);
    }
    
    @Override
    public int k() {
        return super.k();
    }
    
    @Override
    public String k() {
        return super.k();
    }
    
    public String g() {
        return this.WC;
    }
    
    @Override
    public f[] k() {
        return super.k();
    }
    
    @Override
    public l k() throws ca {
        return this.a().k(this.k().g(this.WC.b(this.Cc + 1)));
    }
    
    @Override
    public void k(final String a) throws c.M {
        this.ab.a();
        final int kb = this.KB;
        final int b = this.WC.b(kb + 1);
        final int c = this.C();
        final int n = kb + c;
        int i;
        int a2 = i = kb;
        int n2 = n;
        while (i < n2) {
            this.WC.b(0, a2);
            i = ++a2;
            n2 = n;
        }
        final la k = this.k();
        final int cc = this.Cc;
        final int b2 = this.WC.b(cc + 1);
        final String g = k.g(b2);
        final m m = new m(this.ab);
        final y j = this.ab.k();
        final c.f.ca l = this.WC.k();
        try {
            final f[] k2 = c.f.aa.k(g, j);
            final f b3 = j.b(this.WC);
            final m m2 = m;
            final int b4 = l.b();
            m2.k(this.WC, k2, true, b4, this.k());
            final m m3 = m;
            final f f = b3;
            final int k3 = m3.k(f, true);
            m3.k(new c.h.L(b3, b, b2) {
                f l = a;
                int A = a;
                int H = a;
                
                @Override
                public void k(final g a, final c.h.f.g a) throws M {
                    a.k(this.l, "<init>", a);
                    a.k(this.l);
                }
                
                @Override
                public void k(final A a, final mb a, final c.h.f.g a) throws M {
                    final int a2 = 89;
                    a.E(187);
                    a.d(this.H);
                    a.E(a2);
                    a.k(this.l, "<init>", a, false, true, -1, null);
                    a.k(this.l);
                }
            });
            B.k(f, a);
            final m m4 = m;
            final mb k4 = m4.k();
            final c.f.ca a3 = l;
            final int a4 = cc;
            B.k(k2, true, b4, k4);
            m4.k(a3, a4);
            final int a5 = k3;
            final mb mb = k4;
            mb.a(b3);
            mb.k(a5, b3);
            m.k(a);
            if (c > 3) {
                k4.h(k3);
            }
            this.k(cc, k4, 3);
        }
        catch (final M a6) {
            throw new c.M(a6);
        }
        catch (final ca a7) {
            throw new c.M(a7);
        }
        catch (final La la) {
            throw new c.M(ru.excalibur.launcher.p.i.k(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.j.B.b(c.p.L.a("S\u001b^\u0002T\u0007\u0011\u0004T\u001dY\u0006U")))));
        }
    }
    
    @Override
    public c.a k() {
        return super.k();
    }
    
    public String a() {
        return this.k().g(this.WC.b(this.Cc + 1));
    }
    
    private /* synthetic */ int C() throws c.M {
        final int i;
        if ((i = this.WC.I(this.KB + 3)) == 89) {
            if (this.WC.I(this.KB + 4) == 94 && this.WC.I(this.KB + 5) == 88) {
                return 6;
            }
            return 4;
        }
        else {
            if (i == 90 && this.WC.I(this.KB + 4) == 95) {
                return 5;
            }
            return 3;
        }
    }
    
    protected I(final int a, final Ua a, final f a, final U a, final String a, final int a) {
        super(a, a, a, a);
        this.WC = a;
        this.KB = a;
    }
}
