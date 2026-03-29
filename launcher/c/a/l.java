// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.f.S;
import ru.excalibur.launcher.p.i;
import c.p.f.K;
import c.f.Sa;
import c.ba;
import c.ea;
import c.f.La;
import c.f.mb;
import c.h.A;
import c.h.M;
import c.h.g;
import c.h.L;
import c.f.aa;
import c.h.m;
import c.a;
import c.f.U;
import c.f.Ua;
import c.ca;
import c.f.la;
import c.f;
import c.N;

public class l extends B
{
    int KB;
    
    @Override
    public String k() {
        return super.k();
    }
    
    @Override
    public int k() {
        return super.k();
    }
    
    public boolean C() {
        return k(this.KB);
    }
    
    public N k() throws ca {
        final f a = this.a();
        final int b = this.WC.b(this.Cc + 1);
        final la k = this.k();
        return a.k(k.E(b), k.d(b));
    }
    
    protected l(final int a, final Ua a, final f a, final U a, final int a) {
        super(a, a, a, a);
        this.KB = a;
    }
    
    public String b() {
        return this.k().B(this.WC.b(this.Cc + 1));
    }
    
    private /* synthetic */ f a() throws ca {
        return this.ab.k().b(this.b());
    }
    
    public boolean b() {
        return this.KB == 180 || this.KB == 178;
    }
    
    static boolean k(final int a) {
        return a == 178 || a == 179;
    }
    
    @Override
    public f[] k() {
        return super.k();
    }
    
    public boolean g() {
        return this.KB == 181 || this.KB == 179;
    }
    
    public String g() {
        return this.k().d(this.WC.b(this.Cc + 1));
    }
    
    @Override
    public a k() {
        return super.k();
    }
    
    @Override
    public void k(final String a) throws c.M {
        this.ab.a();
        final la k = this.k();
        final int cc = this.Cc;
        final int b = this.WC.b(cc + 1);
        final c.h.m m = new c.h.m(this.ab);
        final c.f.ca i = this.WC.k();
        try {
            final f j = c.f.aa.k(k.d(b), this.ab.k());
            final boolean b2;
            f[] array;
            f l;
            c.f.ca ca;
            if (b2 = this.b()) {
                array = new f[0];
                l = j;
                ca = i;
            }
            else {
                final f[] array2 = array = new f[] { null };
                array2[0] = j;
                l = c.f.J;
                ca = i;
            }
            final int b3 = ca.b();
            m.k(k.B(b), array, true, b3, this.k());
            boolean k2 = B.k(l, a);
            if (b2) {
                k2 = true;
            }
            final int k3 = m.k(l, k2);
            c.h.m m2;
            if (b2) {
                (m2 = m).k(new c.h.L(l, this.KB, b, b3) {
                    int J = a;
                    f l = a;
                    int A = a;
                    int H = a;
                    
                    @Override
                    public void k(final g a, final c.h.f.g a) throws M {
                        a.k(this.l);
                    }
                    
                    @Override
                    public void k(final A a, mb a, c.h.f.g a) throws M {
                        if (a != null && !a.k(a)) {
                            throw new M(c.ea.g(c.f.La.a(ru.excalibur.launcher.f.c.f.B.k(c.g.a("\u001b(M7\\=Z<\u0017q\u001f;^6Q7KxK9T=\u001f9\u001f(^*^5Z,Z*\u001f>P*\u001f>V=S<\u001f*Z9[1Q?")))));
                        }
                        L l;
                        if (c.a.l.k(this.A)) {
                            a = (c.h.f.g)0;
                            l = this;
                        }
                        else {
                            a = (c.h.f.g)(-1);
                            l = this;
                            a.h(this.H);
                        }
                        mb mb;
                        L i;
                        if (l.l instanceof ba) {
                            a += (c.h.f.g)((ba)this.l).b();
                            mb = a;
                            i = this;
                        }
                        else {
                            ++a;
                            mb = a;
                            i = this;
                        }
                        mb.k(i.A);
                        final c.h.f.g a2 = a;
                        a.d(this.J);
                        a.M((int)a2);
                        a.k(this.l);
                    }
                });
            }
            else {
                (m2 = m).k(j);
                m.k(new c.h.L(array[0], this.KB, b, b3) {
                    f J = a;
                    int l = a;
                    int A = a;
                    int H = a;
                    
                    @Override
                    public void k(final A a, final mb a, final c.h.f.g a) throws M {
                        if (a.k(a) != 1) {
                            throw new M(ru.excalibur.launcher.p.i.k(c.p.f.K.g(c.f.h.m.b(c.f.Sa.b("nD8[)Q/Pb\u001djW+Z$[>\u0014>U!QjY%F/\u0014>\\+Zj[$QjD+F+Y/@/FjR%FjR#Q&PjC8]>]$S")))));
                        }
                        int n;
                        A a2;
                        c.h.f.g a3;
                        if (c.a.l.k(this.l)) {
                            n = 0;
                            a2 = a;
                            a3 = a;
                        }
                        else {
                            n = -1;
                            a2 = a;
                            a3 = a;
                            a.h(this.A);
                        }
                        a2.k(a3, new int[1], new int[1], new String[1]);
                        a.g(this.J);
                        mb mb;
                        L l;
                        if (this.J instanceof ba) {
                            n -= ((ba)this.J).b();
                            mb = a;
                            l = this;
                        }
                        else {
                            --n;
                            mb = a;
                            l = this;
                        }
                        mb.k(l.l);
                        final int a4 = n;
                        a.d(this.H);
                        a.M(a4);
                        a.k(c.f.J);
                        a.g();
                    }
                    
                    @Override
                    public void k(final g a, final c.h.f.g a) throws M {
                        a.k(a, new int[1], new int[1], new String[1]);
                        a.k(c.f.J);
                        a.a();
                    }
                });
            }
            final mb k4 = m2.k();
            final boolean b4 = k2;
            final c.h.m m3 = m;
            final c.f.ca a2 = i;
            final int a3 = cc;
            B.k(array, this.C(), b3, k4);
            m3.k(a2, a3);
            c.h.m m4 = null;
            String a5 = null;
            Label_0363: {
                if (b4) {
                    if (l == c.f.J) {
                        m4 = m;
                        final int a4 = k3;
                        final mb mb = k4;
                        mb.E(1);
                        mb.l(a4);
                        a5 = a;
                        break Label_0363;
                    }
                    final mb mb2 = k4;
                    final int a6 = k3;
                    final mb mb3 = k4;
                    final f f = l;
                    mb3.a(f);
                    mb2.k(a6, f);
                }
                m4 = m;
                a5 = a;
            }
            m4.k(a5);
            if (b2) {
                k4.a(k3, l);
            }
            this.k(cc, k4, 3);
        }
        catch (final M a7) {
            throw new c.M(a7);
        }
        catch (final ca a8) {
            throw new c.M(a8);
        }
        catch (final La la) {
            throw new c.M(c.h.f.L.a(c.k.i.k(ru.excalibur.launcher.k.f.L.g(c.f.S.Ra.k("vI{PqU4VqO|Tp")))));
        }
    }
    
    public String a() {
        return this.k().E(this.WC.b(this.Cc + 1));
    }
}
