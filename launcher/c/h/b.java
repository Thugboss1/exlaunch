// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import c.f.aa;
import c.h.f.c;
import c.ca;
import c.h.f.H;
import ru.excalibur.launcher.a.l;
import c.f.Yc;
import java.util.ArrayList;
import c.f.la;
import c.h.f.E;
import c.h.f.J;
import c.h.f.A;
import c.h.f.I;
import c.h.f.L;
import c.Da;
import c.f.Sa;
import c.q;
import c.f.La;
import c.h.f.j;
import c.y;
import c.f.mb;
import c.G;
import c.p.c.i;
import c.h.f.g;
import c.h.f.B;
import c.N;
import c.f.U;
import c.f;

public class b extends K
{
    protected f J;
    protected boolean l;
    protected U A;
    protected a H;
    
    private /* synthetic */ void k(N a, boolean a, int a, boolean a) throws M {
        if (a != 0) {
            b b;
            if (a) {
                this.NB.k(179);
                this.NB.M(a ? -2 : -1);
                b = this;
            }
            else {
                this.NB.k(181);
                this.NB.M(a ? -3 : -2);
                b = this;
            }
            b.NB.d(a);
            return;
        }
        final N n = a;
        a = (int)((f)(a = (N)n.k())).k();
        a = (boolean)n.k();
        a = (boolean)((D)a).a((c.f.K)a, a);
        this.NB.I((f)a, ((U)a).k(), ((U)a).a());
    }
    
    @Override
    protected void k(c.h.f.a a, int a, c.h.f.B a, final c.h.f.B a, final boolean a) throws M {
        a = (c.h.f.B)this.k(a, false);
        final boolean l = this.l;
        if (a != 61 && !l) {
            this.NB.E(89);
        }
        b b;
        b b2;
        b b3;
        b b4;
        int a2;
        if (a == 61) {
            final c.f.K k = ((N)a).k();
            this.k(k);
            if (this.k((N)a, k) == null) {
                b = this;
                b2 = this;
                b3 = this;
                b4 = this;
                a2 = this.k((N)a, k);
            }
            else {
                a2 = 0;
                b = this;
                b2 = this;
                b3 = this;
                b4 = this;
            }
        }
        else {
            b = this;
            b2 = this;
            b3 = this;
            b4 = this;
            a2 = this.k((N)a, l);
        }
        final int la = b4.lA;
        final int rb = b3.Rb;
        final String xb = b2.XB;
        b.k(a, a, a, la, rb, xb);
        a = (c.h.f.a)K.k(la, rb);
        if (a) {
            b b5;
            if (l) {
                a = ((a != 0) ? 92 : 89);
                b5 = this;
            }
            else {
                a = ((a != 0) ? 93 : 90);
                b5 = this;
            }
            b5.NB.E(a);
        }
        final String xb2 = xb;
        final int rb2 = rb;
        final int la2 = la;
        this.k((N)a, l, a2, (boolean)a);
        this.lA = la2;
        this.Rb = rb2;
        this.XB = xb2;
    }
    
    public int k(final g a) {
        return c.h.f.g.k(a);
    }
    
    private static /* synthetic */ void C() throws M {
        throw new M(c.G.a(c.p.c.i.g(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.c.h.a.l.k("6F0\u00078\n\"F8R1")))));
    }
    
    public b(final mb a, final f a, final y a) {
        final U a2 = null;
        super(a);
        this.H = new a(a);
        this.J = a;
        this.A = a2;
    }
    
    @Override
    protected void k(final j a, final int a, final int a, final String a) throws M {
        this.k(a, null, a, a);
    }
    
    public void k(final f a, final String a, g a, boolean a, final boolean a, final int a, a.F a) throws M {
        final int k;
        final int[] a2 = new int[k = this.k(a)];
        final int[] a3 = new int[k];
        final String[] a4 = new String[k];
        if (a == 0 && a != null && a.k()) {
            final mb nb = this.NB;
            final int a5 = 87;
            final int n = 1;
            nb.E(a5);
            a = n;
        }
        final g a6 = a;
        final int[] a7 = a2;
        final int[] a8 = a3;
        final String[] a9 = a4;
        a = (g)this.NB.a();
        this.k(a6, a7, a8, a9);
        if (a == null) {
            a = this.H.k(a, this.J, this.A, a, a2, a3, a4);
        }
        if (a == null) {
            if (a.equals("<init>")) {
                a = (g)c.f.La.k(c.p.c.i.g(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.p.i.g("t~ybccbrc~e1y~c1q~b\u007fs"))));
            }
            else {
                a = (g)new StringBuilder().insert(0, c.G.a(c.q.k(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("yB@O[C\u0014"))))).append(a).append(c.f.La.k(c.p.c.i.g(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.p.i.g("1y~c1q~b\u007fs1~\u007f7"))))).append(a.k()).toString();
            }
            throw new M((String)a);
        }
        this.k(a, a, (boolean)(a != 0), a, a, a);
    }
    
    public f k() {
        return this.J;
    }
    
    @Override
    protected String a() throws M {
        return c.h.a.k(c.h.a.k(this.J).k());
    }
    
    @Override
    protected void k(final int a, final boolean a, c.h.f.B a, final c.h.f.a a, final boolean a) throws M {
        a = (c.h.f.B)this.k(a, false);
        final boolean l;
        if (!(l = this.l)) {
            this.NB.E(89);
        }
        final int k = this.k((N)a, l);
        final boolean i = K.k(this.lA, this.Rb);
        b b;
        int a2;
        boolean a3;
        int a4;
        if (l) {
            final int n = i ? 92 : 89;
            b = this;
            a2 = n;
            a3 = a;
            a4 = a;
        }
        else {
            final int n2 = i ? 93 : 90;
            b = this;
            a2 = n2;
            a3 = a;
            a4 = a;
        }
        b.k(a2, a3, a4, a, a);
        this.k((N)a, l, k, i);
    }
    
    @Override
    protected void k(final String a) throws M {
        if (this.g() < 49) {
            super.k(a);
            return;
        }
        this.NB.H(this.NB.k().g(a));
    }
    
    @Override
    public void k(final c.h.f.b a) throws M {
        this.k((c.h.f.B)a);
    }
    
    @Override
    protected void k() throws M {
        this.NB.h(0);
        this.NB.g(c.h.a.k(this.J), "<init>", c.f.La.k(c.p.c.i.g(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.c.h.a.l.k("\u00154k")))));
    }
    
    private /* synthetic */ D k(final N a, c.f.K a) throws M {
        if (!c.f.Sa.a(a.k()) || a.k() == this.J) {
            return null;
        }
        if (!this.k((f)(a = (c.f.K)a.k()), this.J)) {
            throw new M(new StringBuilder().insert(0, c.f.La.k(c.q.k(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("[4x1y}"))))).append(a.a()).append(c.G.a(c.p.c.i.g(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.p.i.g("\u000b\u0017E^"))))).append(((f)a).k()).append(c.f.La.k(c.q.k(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("=4n}m/t+|)xs"))))).toString());
        }
        final D k;
        if ((k = ((f)a).k()) != null) {
            return k;
        }
        throw new M(c.G.a(c.p.c.i.g(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.p.i.g("M\u001f_\u001fG^N\fY\u0011YP\u000b^I\u000bLA")))));
    }
    
    protected String k(final String a, final String a, final String a, final U a, f a) throws M {
        if (this.k(a, this.J) && (a = (f)a.k()) != null) {
            return ((D)a).k(a, a, a, a);
        }
        throw new M(new StringBuilder().insert(0, c.f.La.k(c.q.k(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.p.i.g(":t\u0003y\u0018uW"))))).append(a).append(c.G.a(c.p.c.i.g(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("tN'\u0007$U=Q5S1"))))).toString());
    }
    
    private /* synthetic */ void C(final c.h.f.B a) throws M {
        if (this.Rb == 0) {
            throw new M(c.G.a(c.p.c.i.g(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.p.i.g("\nlAnCtL EpTlMe@ Po\u0004a\u0004nKn\u0004aVrEy")))));
        }
        final int rb = 0;
        final int la = 324;
        this.NB.E(190);
        this.lA = la;
        this.Rb = rb;
    }
    
    @Override
    public void k(final j a) throws M {
        throw new M(c.G.a(c.q.k(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("FFUU^\u0014NZN@NUK]]QU\u0014NG\u0007ZH@\u0007GRDW[U@BP")))));
    }
    
    public void k(final Da a) {
        this.A = a.k();
        if (this.k != null) {
            this.k.k(this.A);
        }
    }
    
    private /* synthetic */ void k(final int a, c.h.f.B a, String a, j a) throws M {
        int n;
        if (a == null) {
            if (a == null) {
                throw new M(c.G.a(c.q.k(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.p.i.g("\u000eK@E\u0012V\u0001]@W\t^\u0005")))));
            }
            a.k(this);
            n = a;
        }
        else {
            if (a != null) {
                throw new M(c.f.La.k(c.p.c.i.g(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("g-|&q&a0s1kcs1`\"kca*h&20b&q*t*w'2%}12-w4")))));
            }
            this.NB.K(a.k());
            n = a;
        }
        String b;
        j j;
        if (n == 307) {
            b = this.b(a);
            this.NB.k(a.a(b));
            j = a;
        }
        else {
            b = null;
            a = (c.h.f.B)0;
            switch (a) {
                case 301 -> {
                    final c.h.f.B b2 = (c.h.f.B)4;
                    while (false) {}
                    while (false) {}
                    while (false) {}
                    while (false) {}
                    a = b2;
                    yield this;
                }
                case 306 -> {
                    a = (c.h.f.B)5;
                    yield this;
                }
                case 317 -> {
                    a = (c.h.f.B)6;
                    yield this;
                }
                case 312 -> {
                    a = (c.h.f.B)7;
                    yield this;
                }
                case 303 -> {
                    a = (c.h.f.B)8;
                    yield this;
                }
                case 334 -> {
                    a = (c.h.f.B)9;
                    yield this;
                }
                case 324 -> {
                    a = (c.h.f.B)10;
                    yield this;
                }
                case 326 -> {
                    a = (c.h.f.B)11;
                    yield this;
                }
                default -> {
                    b();
                    yield this;
                }
            }.NB.E(188);
            j = a;
            this.NB.k((int)a);
        }
        if (j != null) {
            final j i = a;
            a = (c.h.f.B)i.k();
            a = (String)i;
            j k = a = (j)0;
            c.h.f.B b4 = a;
            while (k < b4) {
                final String s = a;
                this.NB.E(89);
                this.NB.K((int)a);
                ((g)s).g().k(this);
                if (!K.a(a)) {
                    this.k(this.lA, a);
                }
                final mb nb = this.NB;
                final int a2 = 0;
                ++a;
                nb.E(K.a(a, a2));
                a = (String)((g)a).k();
                k = a;
                b4 = a;
            }
        }
        final String xb = b;
        final int rb = 1;
        this.lA = a;
        this.Rb = rb;
        this.XB = xb;
    }
    
    @Override
    protected String b(final String a) throws M {
        return this.H.g(a);
    }
    
    @Override
    public void k(I a) throws M {
        String s = null;
        f j = null;
        final I i = a;
        final c.h.f.B b = i.b();
        final g g = (g)i.C();
        boolean a2 = false;
        boolean a3 = false;
        int a4 = -1;
        a = (I)a.k();
        b b2 = null;
        f a6 = null;
        String a7 = null;
        g a8 = null;
        Label_0575: {
            if (b instanceof c.h.f.b) {
                final String a5 = ((c.h.f.b)b).a();
                final f k = this.J;
                if (this.dC || (a != null && ((a.F)a).k())) {
                    a2 = true;
                    b2 = this;
                    a6 = k;
                    a7 = a5;
                    a8 = g;
                }
                else {
                    b2 = this;
                    a4 = this.NB.b();
                    this.NB.h(0);
                    a6 = k;
                    a7 = a5;
                    a8 = g;
                }
            }
            else {
                Label_0573: {
                    if (b instanceof A) {
                        a3 = true;
                        s = "<init>";
                        j = this.J;
                        if (this.dC) {
                            throw new M(c.G.a(c.q.k(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.p.i.g("J>HqEm_l^}_qY>H\u007fEpDj\u000b|N>XjJjB}")))));
                        }
                        this.NB.h(0);
                        if (((A)b).k() == 336) {
                            final f l = a.k(j);
                            b2 = this;
                            a6 = l;
                            a7 = s;
                            a8 = g;
                            break Label_0575;
                        }
                    }
                    else if (b instanceof c.h.f.a) {
                        final c.h.f.a a10;
                        final String a9 = ((c.h.f.K)(a10 = (c.h.f.a)b).C()).a();
                        final int a11;
                        if ((a11 = a10.a()) == 35) {
                            final f a12 = this.H.a(((c.h.f.K)a10.b()).a(), false);
                            a2 = true;
                            b2 = this;
                            a6 = a12;
                            a7 = a9;
                            break Label_0573;
                        }
                        if (a11 != 46) {
                            g();
                            b2 = this;
                            a6 = j;
                            a7 = a9;
                            break Label_0573;
                        }
                        final c.h.f.B b3;
                        final String m;
                        if ((m = c.h.i.k(b3 = a10.b())) != null) {
                            a3 = true;
                            final f k2 = a.k(this.J, m);
                            if (this.dC || (a != null && ((a.F)a).k())) {
                                a2 = true;
                                b2 = this;
                                a6 = k2;
                                a7 = a9;
                                break Label_0573;
                            }
                            b2 = this;
                            a4 = this.NB.b();
                            this.NB.h(0);
                            a6 = k2;
                            a7 = a9;
                            break Label_0573;
                        }
                        else {
                            if (b3 instanceof A && ((A)b3).k() == 336) {
                                a3 = true;
                            }
                            b b4;
                            try {
                                b3.k(this);
                                b4 = this;
                            }
                            catch (final c.h.I i2) {
                                if (i2.k() != b3) {
                                    throw i2;
                                }
                                b4 = this;
                                final boolean b5 = true;
                                final c.h.I i3 = i2;
                                final int rb = 0;
                                this.lA = 307;
                                this.Rb = rb;
                                this.XB = i3.k();
                                a2 = b5;
                            }
                            if (b4.Rb > 0) {
                                final f a13 = this.H.a("java.lang.Object", true);
                                b2 = this;
                                a6 = a13;
                                a7 = a9;
                                break Label_0573;
                            }
                            if (this.lA == 307) {
                                final f k3 = this.H.k(this.XB);
                                b2 = this;
                                a6 = k3;
                                a7 = a9;
                                break Label_0573;
                            }
                            g();
                            b2 = this;
                            a6 = j;
                            a7 = a9;
                            break Label_0573;
                        }
                    }
                    else {
                        a();
                    }
                    b2 = this;
                    a6 = j;
                    a7 = s;
                }
                a8 = g;
            }
        }
        b2.k(a6, a7, a8, a2, a3, a4, (a.F)a);
    }
    
    @Override
    protected String k(final g a) throws M {
        return this.H.k(a);
    }
    
    @Override
    protected void k(c.h.f.B a) throws M {
        final N k;
        if ((k = this.k(a, true)) == null) {
            this.C(a);
            return;
        }
        a = (c.h.f.B)this.l;
        final c.h.f.B i;
        if ((i = c.h.i.k(k)) == null) {
            this.k(k, (boolean)a);
            return;
        }
        i.k(this);
        this.k(k.k());
    }
    
    private /* synthetic */ int k(final N a, final boolean a) throws M {
        final c.f.K k = a.k();
        final int i = this.k(k) ? 1 : 0;
        final D j;
        if ((j = this.k(a, k)) != null) {
            final U l = j.k(k, a);
            final int n = 0;
            this.NB.I(a.k(), l.k(), l.a());
            return n;
        }
        final int m = this.k(a, k);
        b b;
        if (a) {
            this.NB.k(178);
            this.NB.M((i != 0) ? 2 : 1);
            b = this;
        }
        else {
            this.NB.k(180);
            this.NB.M(i);
            b = this;
        }
        b.NB.d(m);
        return m;
    }
    
    public f[] a(J a) throws M {
        g g;
        if ((g = a.g()) == null) {
            return (f[])(Object)(a = (J)(Object)new f[0]);
        }
        int n = 0;
        a = (J)(Object)new f[g.k()];
        g g2 = g;
        while (g2 != null) {
            a[n++] = this.H.k((E)g.g());
            g2 = (g = g.k());
        }
        return (f[])(Object)a;
    }
    
    protected void k(final int a, final g a, g a) throws M {
        g g;
        final int k = (g = a).k();
        int a2 = 0;
        while (true) {
            while (g != null) {
                final c.h.f.B g2;
                if ((g2 = a.g()) == null) {
                    final b b = this;
                    final int la = a;
                    b.lA = la;
                    final int n = 307;
                    this.Rb = k;
                    b b2;
                    String a3;
                    if (a == n) {
                        b2 = this;
                        this.XB = this.k(a);
                        a3 = K.k(this.XB, k);
                    }
                    else {
                        a3 = K.k(a, k);
                        b2 = this;
                    }
                    b2.NB.k(a3, a2);
                    return;
                }
                ++a2;
                g2.k(this);
                if (this.lA != 324) {
                    throw new M(c.G.a(c.q.k(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("(I.\b>Q:MjN%ZjI8Z+Qj[#R/")))));
                }
                g = (a = a.k());
            }
            final b b = this;
            final int la = a;
            continue;
        }
    }
    
    public f[] k(J a) throws M {
        g g;
        if ((g = a.b()) == null) {
            return null;
        }
        int n = 0;
        a = (J)(Object)new f[g.k()];
        g g2 = g;
        while (g2 != null) {
            a[n++] = this.H.k((g)g.g());
            g2 = (g = g.k());
        }
        return (f[])(Object)a;
    }
    
    private /* synthetic */ int k(N a, c.f.K a) {
        final la k = this.NB.k();
        a = (N)a.k().k();
        final c.f.K i = a;
        final la la = k;
        a = (N)la.g((String)a);
        a = (c.f.K)a.k();
        return la.a((int)a, (String)a, i.a());
    }
    
    private static /* synthetic */ void b() throws M {
        throw new M(c.G.a(c.q.k(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.p.i.g("F\u0001@@J\u0005S@A\u0018T\u0012A\u0013W\tK\u000e")))));
    }
    
    protected String k(final String a, final f a, final U a) throws M {
        final D k;
        if (this.k(a, this.J) && (k = a.k()) != null) {
            return k.k(a, a, a);
        }
        throw new M(new StringBuilder().insert(0, c.f.La.k(c.p.c.i.g(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("IuX=^|QqXy\u001d~RsNiOh^iRo\u001dtN=MoTk\\iX=Ts\u001d"))))).append(a.k()).toString());
    }
    
    public int g() {
        final c.f.j k;
        if ((k = this.J.k()) == null) {
            return c.f.j.C;
        }
        return k.b();
    }
    
    private /* synthetic */ void k(final ArrayList a, final c.h.f.D a) throws M {
        final mb nb = this.NB;
        final int size = a.size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final int[] a3;
            final int n3;
            final int a2 = n3 = (a3 = (int[])a.get(n))[0];
            final mb mb = nb;
            mb.C(a2, mb.b() - n3 + 1);
            final c c = new c(this, a3) {
                int A = a[n];
                int H = a[n2];
                
                @Override
                protected boolean k(final mb a, final int a) {
                    mb mb = null;
                    switch (a) {
                        case 177: {
                            mb = a;
                            break;
                        }
                        case 176: {
                            mb = a;
                            a.l(this.A);
                            break;
                        }
                        case 172: {
                            mb = a;
                            while (false) {}
                            while (false) {}
                            while (false) {}
                            while (false) {}
                            a.b(this.A);
                            break;
                        }
                        case 173: {
                            mb = a;
                            a.L(this.A);
                            break;
                        }
                        case 175: {
                            mb = a;
                            a.A(this.A);
                            break;
                        }
                        case 174: {
                            mb = a;
                            a.I(this.A);
                            break;
                        }
                        default: {
                            throw new RuntimeException(l.k(c.c.f.f.k(B.g(c.f.Yc.m.k("\bX\u001aX\u0002")))));
                        }
                    }
                    mb.E(167);
                    final boolean b = true;
                    a.d(this.H - a.b() + 3);
                    return b;
                }
            };
            a.k(this);
            c.k(this);
            if (!this.H) {
                final int n4 = n3;
                final int n5 = 3;
                nb.E(167);
                final int n6 = n4 + n5;
                final mb mb2 = nb;
                mb2.d(n6 - mb2.b());
            }
            i = ++n;
            n2 = size;
        }
    }
    
    @Override
    public void k(H a) throws M {
        if (a.k()) {
            this.a(a);
            return;
        }
        final f i;
        final String k = (i = this.H.k(a.g())).k();
        a = (H)a.a();
        this.NB.C(k);
        this.NB.E(89);
        this.k(i, "<init>", a, false, true, -1, null);
        this.lA = 307;
        this.Rb = 0;
        this.XB = a.k(k);
    }
    
    protected N k(final c.h.f.B a, boolean a) throws M {
        if (a instanceof c.h.f.b) {
            final String a2 = ((c.h.f.b)a).a();
            N k;
            try {
                k = this.J.k(a2);
            }
            catch (final ca ca) {
                throw new c.h.I(a2, a);
            }
            final boolean l;
            if (!(l = c.La.l(k.k()))) {
                if (this.dC) {
                    throw new M(new StringBuilder().insert(0, c.f.La.k(c.p.c.i.g(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.p.i.g("\u007fxe7pap~}vs{t7xy1v1deve~r7|re\u007f~s+7"))))).append(a2).toString());
                }
                this.NB.h(0);
            }
            this.l = l;
            return k;
        }
        b b;
        if (a instanceof c.h.f.a) {
            final c.h.f.a a4;
            final int a3;
            if ((a3 = (a4 = (c.h.f.a)a).a()) == 35) {
                final N a5 = this.H.a(((c.h.f.K)a4.b()).a(), (c.h.f.K)a4.C());
                this.l = true;
                return a5;
            }
            if (a3 == 46) {
                N i = null;
                try {
                    a4.b().k(this);
                    N n;
                    if (this.lA == 307 && this.Rb == 0) {
                        n = (i = this.H.k(this.XB, (c.h.f.K)a4.C()));
                    }
                    else {
                        if (a && this.Rb > 0 && ((c.h.f.K)a4.C()).a().equals(c.G.a(c.q.k(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("KQISS\\")))))) {
                            return null;
                        }
                        C();
                        n = i;
                    }
                    final boolean j;
                    if (j = c.La.l(n.k())) {
                        this.NB.E(87);
                    }
                    this.l = j;
                    return i;
                }
                catch (final c.h.I m) {
                    if (m.k() != a4.b()) {
                        throw m;
                    }
                    a = (boolean)a4.C();
                    final N k2 = this.H.k(m.k(), (c.h.f.K)a, a);
                    this.l = true;
                    return k2;
                }
            }
            C();
            b = this;
        }
        else {
            C();
            b = this;
        }
        b.l = false;
        return null;
    }
    
    @Override
    protected String k() {
        return c.h.a.k(this.J.k());
    }
    
    public void k(g a, final int[] a, final int[] a, final String[] a) throws M {
        int n = 0;
        g g = a;
        while (g != null) {
            final g g2 = a;
            final int n2 = n;
            final int n3 = n;
            final c.h.f.B g3 = a.g();
            ++n;
            g3.k(this);
            a[n3] = this.lA;
            a[n2] = this.Rb;
            a[n2] = this.XB;
            g = (a = g2.k());
        }
    }
    
    void k(final String a, final boolean a, final boolean a) throws M {
        int index;
        if ((index = a.indexOf(41)) < 0) {
            g();
        }
        char a2 = a.charAt(++index);
        int n = 0;
        char c = a2;
        while (c == '[') {
            ++n;
            c = (a2 = a.charAt(++index));
        }
        this.Rb = n;
        b b;
        if (a2 == 'L') {
            final int index2;
            if ((index2 = a.indexOf(59, index + 1)) < 0) {
                g();
            }
            b = this;
            final int n2 = index;
            this.lA = 307;
            this.XB = a.substring(n2 + 1, index2);
        }
        else {
            b = this;
            final String xb = null;
            this.lA = a.k(a2);
            this.XB = xb;
        }
        final int la = b.lA;
        if (a && a) {
            if (K.k(la, n)) {
                this.NB.E(93);
                this.NB.E(88);
                this.NB.E(87);
                return;
            }
            if (la == 344) {
                this.NB.E(87);
                return;
            }
            this.NB.E(95);
            this.NB.E(87);
        }
    }
    
    @Override
    protected void a(c.h.f.D a) throws M {
        final mb nb = this.NB;
        final c.h.f.D d;
        if ((d = (c.h.f.D)a.k()) == null) {
            return;
        }
        g k = (g)a.a().k();
        a = (c.h.f.D)a.a().a().k();
        final ArrayList a2 = new ArrayList();
        c c = null;
        if (a != null) {
            c = new c(this) {
                K l = a;
                int A = a2;
                ArrayList H = new ArrayList();
                
                private /* synthetic */ void k(final mb a) {
                    a.E(167);
                    this.H.add(new int[] { a.b(), this.A });
                    a.d(0);
                }
                
                @Override
                protected boolean k(final mb a, final int a) {
                    switch (a) {
                        case 177: {
                            this.k(a);
                            break;
                        }
                        case 176: {
                            a.l(this.k(1));
                            this.k(a);
                            a.h(this.A);
                            break;
                        }
                        case 172: {
                            while (false) {}
                            while (false) {}
                            while (false) {}
                            while (false) {}
                            a.b(this.k(1));
                            this.k(a);
                            a.i(this.A);
                            break;
                        }
                        case 173: {
                            a.L(this.k(2));
                            this.k(a);
                            a.D(this.A);
                            break;
                        }
                        case 175: {
                            a.A(this.k(2));
                            this.k(a);
                            a.j(this.A);
                            break;
                        }
                        case 174: {
                            a.I(this.k(1));
                            this.k(a);
                            a.J(this.A);
                            break;
                        }
                        default: {
                            throw new RuntimeException(B.a(c.p.f.K.g(ru.excalibur.launcher.f.h.c.I.Z.S.k(c.a.H.b("CxQxI")))));
                        }
                    }
                    return false;
                }
                
                private /* synthetic */ int k(final int a) {
                    if (this.A < 0) {
                        this.A = this.l.k();
                        this.l.a(a);
                    }
                    return this.A;
                }
            };
        }
        final mb mb = nb;
        final c.h.f.D d2 = d;
        final int b = nb.b();
        d2.k(this);
        final int b2 = mb.b();
        if (b == b2) {
            throw new M(c.f.La.k(c.p.c.i.g(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.p.i.g("r|gen1ccn1u}xr|")))));
        }
        int n = this.H ? 0 : 1;
        if (n != 0) {
            nb.E(167);
            a2.add(new Integer(nb.b()));
            nb.d(0);
        }
        final int i = this.k();
        this.a(1);
    Label_0200:
        while (true) {
            g g = k;
            while (g != null) {
                final c.h.f.c c2 = (c.h.f.c)k.g();
                k = k.k();
                final E e = (E)c2.k();
                final c.h.f.D d3 = (c.h.f.D)c2.a();
                e.a(i);
                final a h = this.H;
                final E e2 = e;
                final f j;
                e2.k(a.k((j = h.k(e2.a())).k()));
                final c.h.f.D d4 = d3;
                final boolean h2 = false;
                final int a3 = i;
                final mb mb2 = nb;
                final int a4 = 1;
                final int a5 = b;
                final int a6 = b2;
                final mb mb3 = nb;
                mb3.k(a5, a6, mb3.b(), j);
                mb2.M(a4);
                mb2.l(a3);
                this.H = h2;
                if (d4 != null) {
                    d3.k(this);
                }
                if (this.H) {
                    continue Label_0200;
                }
                nb.E(167);
                a2.add(new Integer(nb.b()));
                final mb mb4 = nb;
                final int a7 = 0;
                final int n2 = 1;
                mb4.d(a7);
                n = n2;
                g = k;
            }
            break;
        }
        if (a != null) {
            final mb mb5 = nb;
            c.k(this);
            final int b3 = mb5.b();
            final int a8 = b;
            final int n3 = b3;
            mb5.a(a8, n3, n3, 0);
            mb5.M(1);
            mb5.l(i);
            final c.h.f.D d5 = a;
            this.H = false;
            d5.k(this);
            if (!this.H) {
                final int a9 = 191;
                final mb mb6 = nb;
                mb6.h(i);
                mb6.E(a9);
            }
            this.k(c.H, a);
        }
        final int b4 = nb.b();
        final int n4 = n;
        this.k(a2, b4);
        this.H = (n4 == 0);
        if (a != null && n != 0) {
            a.k(this);
        }
    }
    
    private /* synthetic */ void k(f a, String a, boolean a, boolean a, final int a, a.F a) throws M {
        final Object object = a;
        a = (a.F)object.H;
        final U l;
        final U u = l = object.l;
        String a2 = u.a();
        int k = u.k();
        if (a.equals("<init>")) {
            a = 1;
            if (a != a) {
                throw new M(new StringBuilder().insert(0, c.f.La.k(c.p.c.i.g(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("Sr\u001dnH~U=^rSnIoH~IrO'\u001d"))))).append(a.k()).toString());
            }
            if (a != this.J && c.f.Sa.a(k)) {
                a2 = this.k(a2, (f)a, l);
                this.NB.E(1);
            }
        }
        else if (c.f.Sa.a(k)) {
            if (a == this.J) {
                a = 1;
            }
            else {
                a = 0;
                a = 1;
                final String s = a2;
                if ((k & 0x8) == 0x0) {
                    a2 = c.f.aa.a(((f)a).k(), s);
                }
                k = (c.f.Sa.g(k) | 0x8);
                a = this.k(a, s, a2, l, (f)a);
            }
        }
        boolean b = false;
        b b3;
        String a3;
        boolean a4;
        boolean a5;
        if ((k & 0x8) != 0x0) {
            b b2 = null;
            Label_0287: {
                if (a == 0) {
                    a = 1;
                    if (a >= 0) {
                        b2 = this;
                        this.NB.a(a, 0);
                        break Label_0287;
                    }
                    b = true;
                }
                b2 = this;
            }
            b2.NB.I((f)a, a, a2);
            b3 = this;
            a3 = a2;
            a4 = (a != 0);
            a5 = b;
        }
        else if (a != 0) {
            b3 = this;
            this.NB.g(a, a, a2);
            a3 = a2;
            a4 = (a != 0);
            a5 = b;
        }
        else {
            if (!c.La.g(((f)a).k()) || ((f)a).C() != a.C()) {
                a = (a.F)a;
            }
            if (((f)a).C()) {
                a3 = a2;
                b3 = this;
                a = (f)(c.f.aa.g(a2) + 1);
                this.NB.k((f)a, a, a2, (int)a);
                a4 = (a != 0);
                a5 = b;
            }
            else {
                if (a != 0) {
                    throw new M(new StringBuilder().insert(0, a).append(c.G.a(c.q.k(ru.excalibur.launcher.f.c.f.B.k(ru.excalibur.launcher.f.p.i.g("\u000bwX>Eq_>XjJjB}"))))).toString());
                }
                b3 = this;
                this.NB.C((f)a, a, a2);
                a3 = a2;
                a4 = (a != 0);
                a5 = b;
            }
        }
        b3.k(a3, a4, a5);
    }
    
    private static /* synthetic */ void g() throws M {
        throw new M(c.f.La.k(c.q.k(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.c.h.a.l.k("pBv\u0003\u007fFfK}G")))));
    }
    
    public void a(H a) throws M {
        final H h = a;
        a = (H)h.a();
        final g b = h.b();
        final g g = h.g();
        final j k = h.k();
        if (b.k() <= 1) {
            this.k((int)a, b.g(), c.h.f.E.k(g, '/'), k);
            return;
        }
        if (k != null) {
            throw new M(c.f.La.k(c.q.k(ru.excalibur.launcher.k.a.g(ru.excalibur.launcher.f.p.i.g("\u0004~\u0005c\u000e=W|\u0002}\u0003xZu\u001e|\u0012\u007f\u0004x\u0018\u007f\u0016}Wp\u0005c\u0016hWx\u0019x\u0003x\u0016}\u001ek\u0012cWw\u0018cW\u007f\u0012fWx\u00041\u0019~\u00031\u0004d\u0007a\u0018c\u0003t\u0013")))));
        }
        this.k((int)a, g, b);
    }
    
    private /* synthetic */ boolean k(final f a, f a) {
        try {
            while (a != null) {
                if ((a = a.a()) == a) {
                    return true;
                }
            }
            return false;
        }
        catch (final ca ca) {}
        return false;
    }
    
    private /* synthetic */ boolean k(c.f.K a) throws M {
        a = (c.f.K)a.a();
        int n = 0;
        int rb = 0;
        char c2;
        char c = c2 = ((String)a).charAt(n);
        while (c == '[') {
            ++rb;
            c = (c2 = ((String)a).charAt(++n));
        }
        final char a2 = c2;
        this.Rb = rb;
        this.lA = a.k(a2);
        int n2;
        if (c2 == 'L') {
            n2 = rb;
            final int n3 = n + 1;
            final c.f.K k = a;
            this.XB = ((String)k).substring(n3, ((String)k).indexOf(59, n + 1));
        }
        else {
            this.XB = null;
            n2 = rb;
        }
        return n2 == 0 && (c2 == 'J' || c2 == 'D');
    }
}
