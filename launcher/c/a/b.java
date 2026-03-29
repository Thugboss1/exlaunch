// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.f.U;
import c.f.Ua;
import c.f.mb;
import c.y;
import c.f.La;
import c.h.f.L;
import c.h.m;
import c.M;
import ru.excalibur.launcher.f.h.c.I;
import ru.excalibur.launcher.k.a;
import c.f.aa;
import c.ca;
import c.Da;
import c.f;
import c.f.la;

public class b extends B
{
    @Override
    public String k() {
        return super.k();
    }
    
    public boolean g() {
        return this.WC.I(this.Cc) == 183 && !this.k().k().k().equals(this.g());
    }
    
    public String b() {
        final la i;
        final int k = this.k(i = this.k());
        final la la = i;
        return la.a(la.i(k));
    }
    
    @Override
    public f[] k() {
        return super.k();
    }
    
    @Override
    public Da k() throws ca {
        return this.a().k(this.a(), this.b());
    }
    
    public String g() {
        final la k = this.k();
        final int cc = this.Cc;
        final int i = this.WC.I(cc);
        final int b = this.WC.b(cc + 1);
        String j;
        if ((j = ((i == 185) ? k.D(b) : k.G(b))).charAt(0) == '[') {
            j = c.f.aa.I(j);
        }
        return j;
    }
    
    @Override
    public void k(final String a) throws M {
        this.ab.a();
        final la k = this.k();
        final int cc = this.Cc;
        final int b = this.WC.b(cc + 1);
        final int i = this.WC.I(cc);
        int a2;
        String s;
        String a3;
        String a4;
        if (i == 185) {
            a2 = 5;
            final la la = k;
            s = la.D(b);
            a3 = la.C(b);
            a4 = la.I(b);
        }
        else {
            if (i != 184 && i != 183 && i != 182) {
                throw new M(c.f.aa.k(ru.excalibur.launcher.f.p.a.k(ru.excalibur.launcher.f.h.c.I.Z.S.k(a.k("5b/-6h/e4i{d5{4n:y2b5")))));
            }
            a2 = 3;
            final la la2 = k;
            s = la2.G(b);
            a3 = la2.k(b);
            a4 = la2.g(b);
        }
        final m m = new m(this.ab);
        final y j = this.ab.k();
        final c.f.ca l = this.WC.k();
        try {
            final String s2 = a4;
            final f[] k2 = c.f.aa.k(s2, j);
            final f a5 = c.f.aa.a(s2, j);
            final m m2 = m;
            final String a6 = s;
            final f[] a7 = k2;
            final int b2 = l.b();
            m2.k(a6, a7, true, b2, this.k());
            final int k3 = m.k(a5, true);
            f a8;
            String a9;
            if (i == 184) {
                a8 = a5;
                a9 = a;
                m.a(s, a3);
            }
            else if (i == 183) {
                a8 = a5;
                a9 = a;
                m.k("$0", s, a3, a4, b);
            }
            else {
                m.k("$0", a3);
                a8 = a5;
                a9 = a;
            }
            B.k(a8, a9);
            final mb k4 = m.k();
            final f[] a10 = k2;
            boolean a11;
            int a12;
            mb a13;
            if (i == 184) {
                a11 = true;
                a12 = b2;
                a13 = k4;
            }
            else {
                a11 = false;
                a12 = b2;
                a13 = k4;
            }
            B.k(a10, a11, a12, a13);
            final f f = a5;
            m.k(l, cc);
            if (f != c.f.J) {
                final int a14 = k3;
                final mb mb = k4;
                mb.a(a5);
                mb.k(a14, a5);
            }
            m.k(a);
            if (a5 != c.f.J) {
                k4.a(k3, a5);
            }
            this.k(cc, k4, a2);
        }
        catch (final c.h.M a15) {
            throw new M(a15);
        }
        catch (final ca a16) {
            throw new M(a16);
        }
        catch (final La la3) {
            throw new M(c.h.f.L.a(c.c.f.M.k(c.M.b(c.c.f.M.a("Sl^uTp\u0011sTjYqU")))));
        }
    }
    
    public String a() {
        final la i;
        final int k = this.k(i = this.k());
        final la la = i;
        return la.a(la.d(k));
    }
    
    @Override
    public c.a k() {
        return super.k();
    }
    
    private /* synthetic */ int k(final la a) {
        final int cc = this.Cc;
        final int i = this.WC.I(cc);
        final int b = this.WC.b(cc + 1);
        if (i == 185) {
            return a.C(b);
        }
        return a.G(b);
    }
    
    protected b(final int a, final Ua a, final f a, final U a) {
        super(a, a, a, a);
    }
    
    @Override
    public int k() {
        return super.k();
    }
    
    protected f a() throws ca {
        return this.ab.k().b(this.g());
    }
}
