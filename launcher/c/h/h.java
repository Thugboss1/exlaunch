// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import c.h.f.c;
import c.h.f.l;
import c.h.f.f;
import c.h.f.F;
import c.h.f.d;
import c.h.f.G;
import c.h.f.I;
import c.h.f.C;
import c.h.f.J;
import c.Z;
import c.k.L;
import c.h.f.D;
import ru.excalibur.launcher.c.k;
import ru.excalibur.launcher.k.a;
import c.f.dC;
import c.h.f.i;
import c.h.f.m;
import c.h.f.b;
import c.h.f.A;
import c.h.f.K;
import c.h.f.g;

public final class h implements B
{
    private H A;
    private static final int[] H;
    
    private static /* synthetic */ boolean a(final int a) {
        return a == 61 || a == 351 || a == 352 || a == 353 || a == 354 || a == 355 || a == 356 || a == 360 || a == 361 || a == 365 || a == 367 || a == 371;
    }
    
    public g b(final E a) throws M {
        final g k = this.k();
        boolean a2 = false;
        c.h.f.E i;
        h h;
        if (this.A.k() == 400 && this.A.k(1) == 40) {
            i = new c.h.f.E(344, 0);
            a2 = true;
            h = this;
        }
        else {
            h = this;
            i = this.k(a);
        }
        if (h.A.b() != 400) {
            throw new j(this.A);
        }
        String j;
        c.h.f.E e;
        if (a2) {
            j = "<init>";
            e = i;
        }
        else {
            j = this.A.k();
            e = i;
        }
        e.k(new K(j));
        if (a2 || this.A.k() == 40) {
            return this.k(a, a2, k, i);
        }
        return this.k(a, k, i);
    }
    
    private static /* synthetic */ boolean k(final int a) {
        return a == 301 || a == 303 || a == 306 || a == 334 || a == 324 || a == 326 || a == 317 || a == 312;
    }
    
    private /* synthetic */ D J(E a) throws M {
        if (this.A.b() != 123) {
            throw new j(this.A);
        }
        a = new E(a);
        D h;
        if ((h = this.h(a)) == null) {
            throw new M(k.a(a.a(Z.b(L.a("uY`@i\u0014cCy@s\\0V|[s_")))), this.A);
        }
        final int a2;
        if ((a2 = h.a()) != 304 && a2 != 310) {
            throw new M(c.f.f.a.a(ru.excalibur.launcher.j.B.a(dC.F.k(ru.excalibur.launcher.p.g.a("\u0015w[{\u001ak\u001e8\u0014j[|\u001e~\u001am\u0017l[q\u00158\u001a8\bo\u0012l\u0018p[z\u0017w\u0018s")))), this.A);
        }
        D a3 = new D(66, h);
    Label_0137:
        while (true) {
            h h2 = this;
            while (h2.A.k() != 125) {
                final D h3;
                if ((h3 = this.h(a)) == null) {
                    continue Label_0137;
                }
                final int a4;
                if ((a4 = h3.a()) == 304 || a4 == 310) {
                    a3 = (D)g.k(a3, new D(66, h3));
                    h = h3;
                    h2 = this;
                }
                else {
                    h = (D)g.k(h, new D(66, h3));
                    h2 = this;
                }
            }
            break;
        }
        this.A.b();
        return a3;
    }
    
    private /* synthetic */ g g(E a) throws M {
        a = null;
        h h = this;
        while (h.A.b() == 400) {
            a = (E)g.k((g)a, new K(this.A.k()));
            if (this.A.k() != 46) {
                return (g)a;
            }
            h = this;
            this.A.b();
        }
        throw new j(this.A);
    }
    
    public J k(final E a, final J a) throws M {
        D k = null;
        J j;
        if (this.A.k() == 59) {
            j = a;
            this.A.b();
        }
        else {
            if ((k = this.k(a)) == null) {
                k = new D(66);
            }
            j = a;
        }
        j.k(4).g(k);
        return a;
    }
    
    public h(final H a) {
        this.A = a;
    }
    
    private /* synthetic */ D M(final E a) throws M {
        return this.b(a);
    }
    
    public boolean k() {
        return this.A.k() >= 0;
    }
    
    private /* synthetic */ c.h.f.B D(E a) throws M {
        if (this.A.b() != 40) {
            throw new j(this.A);
        }
        a = (E)this.g(a);
        if (this.A.b() != 41) {
            throw new j(this.A);
        }
        return (c.h.f.B)a;
    }
    
    private /* synthetic */ J k(final E a, final boolean a, final g a, final c.h.f.E a) throws M {
        if (this.A.b() != 40) {
            throw new j(this.A);
        }
        g k = null;
        h h2;
        if (this.A.k() != 41) {
            int i;
            do {
                g a2 = k;
                h h = this;
                E a3 = a;
                while (true) {
                    k = g.k(a2, (c.h.f.B)h.a(a3));
                    if ((i = this.A.k()) != 44) {
                        break;
                    }
                    a2 = k;
                    h = this;
                    this.A.b();
                    a3 = a;
                }
            } while (i != 41);
            h2 = this;
        }
        else {
            h2 = this;
        }
        h2.A.b();
        a.k(this.k());
        if (a && a.a() > 0) {
            throw new j(this.A);
        }
        g j = null;
        if (this.A.k() == 341) {
            g a4 = j;
            h h3 = this;
            this.A.b();
            E a5 = a;
            while (true) {
                j = g.k(a4, (c.h.f.B)h3.g(a5));
                if (this.A.k() != 44) {
                    break;
                }
                a4 = j;
                h3 = this;
                this.A.b();
                a5 = a;
            }
        }
        return new J(a, new g(a, g.k(k, j, null)));
    }
    
    public D B(final E a) throws M {
        final int k;
        if ((k = this.A.k()) == 123) {
            return this.k(a);
        }
        if (k == 59) {
            this.A.b();
            return new D(66);
        }
        if (k == 400 && this.A.k(1) == 58) {
            this.A.b();
            final String i = this.A.k();
            this.A.b();
            return D.k(76, new K(i), this.B(a));
        }
        if (k == 320) {
            return this.D(a);
        }
        if (k == 346) {
            return this.l(a);
        }
        if (k == 311) {
            return this.G(a);
        }
        if (k == 318) {
            return this.g(a);
        }
        if (k == 343) {
            return this.a(a);
        }
        if (k == 337) {
            return this.E(a);
        }
        if (k == 338) {
            return this.H(a);
        }
        if (k == 333) {
            return this.C(a);
        }
        if (k == 340) {
            return this.d(a);
        }
        if (k == 302) {
            return this.M(a);
        }
        if (k == 309) {
            return this.b(a);
        }
        return this.k(a, false);
    }
    
    private /* synthetic */ int k(int a) {
        while (this.A.k(++a) == 46) {
            if (this.A.k(++a) != 400) {
                return -1;
            }
        }
        while (this.A.k(a++) == 91) {
            if (this.A.k(a++) != 93) {
                return -1;
            }
        }
        return a - 1;
    }
    
    private /* synthetic */ D H(E a) throws M {
        final int b = this.A.b();
        if (this.A.b() != 40) {
            throw new j(this.A);
        }
        final c.h.f.B g = this.g(a);
        if (this.A.b() != 41) {
            throw new j(this.A);
        }
        a = (E)this.k(a);
        return new D(b, g, (g)a);
    }
    
    private /* synthetic */ D E(E a) throws M {
        final E a2 = a;
        final int b = this.A.b();
        final c.h.f.B d = this.D(a2);
        a = (E)this.J(a);
        return new D(b, d, (g)a);
    }
    
    private /* synthetic */ D d(E a) throws M {
        final E a2 = a;
        a = (E)this.A.b();
        final c.h.f.B g = this.g(a2);
        if (this.A.b() != 59) {
            throw new M(k.a(a.a(dC.F.k(L.a("[D\t\u0017@\t\t\u0017\u0013\r\u000e\u0003")))), this.A);
        }
        return new D((int)a, g);
    }
    
    private /* synthetic */ D G(E a) throws M {
        final E a2 = a;
        final int b = this.A.b();
        final D b2 = this.B(a2);
        if (this.A.b() != 346 || this.A.b() != 40) {
            throw new j(this.A);
        }
        a = (E)this.g(a);
        if (this.A.b() != 41 || this.A.b() != 59) {
            throw new j(this.A);
        }
        return new D(b, (c.h.f.B)a, b2);
    }
    
    private /* synthetic */ g k() {
        g a = null;
        h h = this;
        int k;
        while ((k = h.A.k()) == 300 || k == 315 || k == 332 || k == 331 || k == 330 || k == 338 || k == 335 || k == 345 || k == 342 || k == 347) {
            a = new g(new A(this.A.b()), a);
            h = this;
        }
        return a;
    }
    
    private /* synthetic */ int k() throws M {
        int n = 0;
        while (this.A.k() == 91) {
            ++n;
            this.A.b();
            if (this.A.b() != 93) {
                throw new M(k.a(ru.excalibur.launcher.j.B.a(Z.b(ru.excalibur.launcher.p.g.a(">L\n\u001fC\u0001\n\u001f\u0010\u0005\r\u000b")))), this.A);
            }
        }
        return n;
    }
    
    private /* synthetic */ D D(final E a) throws M {
        final int b = this.A.b();
        final c.h.f.B d = this.D(a);
        final D b2 = this.B(a);
        D b3;
        if (this.A.k() == 313) {
            this.A.b();
            b3 = this.B(a);
        }
        else {
            b3 = null;
        }
        return new D(b, d, new g(b2, new g(b3)));
    }
    
    private /* synthetic */ D I(final E a) throws M {
        g a2 = null;
        while (true) {
            a2 = g.k(a2, new D(66, new D(69, this.g(a))));
            if (this.A.k() != 44) {
                break;
            }
            this.A.b();
        }
        return (D)a2;
    }
    
    private /* synthetic */ c.h.f.B b(E a) throws M {
        final c.h.f.B i = this.I(a);
        if (this.A.k() != 63) {
            return i;
        }
        this.A.b();
        final c.h.f.B g = this.g(a);
        if (this.A.b() != 58) {
            throw new M(c.f.f.a.a(ru.excalibur.launcher.j.B.a(dC.F.k(L.a("\u007fN,\u001de\u0003,\u001d6\u0007+\t")))), this.A);
        }
        a = (E)this.g(a);
        return new G(i, g, (c.h.f.B)a);
    }
    
    private /* synthetic */ D k(final E a, final c.h.f.E a) throws M {
        g a2 = null;
        int i;
        do {
            a2 = g.k(a2, new D(68, this.k(a, a)));
            if ((i = this.A.b()) == 59) {
                return (D)a2;
            }
        } while (i == 44);
        throw new M(k.a(a.a(dC.F.k(ru.excalibur.launcher.p.g.a("e27a~\u007f7a-{0u")))), this.A);
    }
    
    private /* synthetic */ c.h.f.E a(final E a) throws M {
        final c.h.f.E k = this.k(a);
        if (this.A.b() != 400) {
            throw new j(this.A);
        }
        final String i = this.A.k();
        final c.h.f.E e = k;
        k.k(new K(i));
        e.k(this.k());
        a.k(i, k);
        return e;
    }
    
    public g a(final E a) throws M {
        final g b;
        if ((b = this.b(a)) instanceof J) {
            return this.k(a, (J)b);
        }
        return b;
    }
    
    private /* synthetic */ D l(E a) throws M {
        final E a2 = a;
        final int b = this.A.b();
        final c.h.f.B d = this.D(a2);
        a = (E)this.B(a);
        return new D(b, d, (g)a);
    }
    
    private /* synthetic */ D C(final E a) throws M {
        final D d = new D(this.A.b());
        if (this.A.k() != 59) {
            d.k(this.g(a));
        }
        if (this.A.b() != 59) {
            throw new M(c.f.f.a.a(a.a(dC.F.k(L.a("3`a3(-a3{)f'")))), this.A);
        }
        return d;
    }
    
    private /* synthetic */ D k(final E a, final boolean a) throws M {
        int k;
        int i = k = this.A.k();
        while (i == 315) {
            this.A.b();
            k = (i = this.A.k());
        }
        if (k(k)) {
            return this.k(a, new c.h.f.E(this.A.b(), this.k()));
        }
        final int j;
        if (k == 400 && (j = this.k(0)) >= 0 && this.A.k(j) == 400) {
            return this.k(a, new c.h.f.E(this.g(a), this.k()));
        }
        h h;
        D l;
        if (a) {
            h = this;
            l = this.I(a);
        }
        else {
            l = new D(69, this.g(a));
            h = this;
        }
        if (h.A.b() != 59) {
            throw new M(ru.excalibur.launcher.c.k.a(ru.excalibur.launcher.j.B.a(Z.b(ru.excalibur.launcher.p.g.a("XL\n\u001fC\u0001\n\u001f\u0010\u0005\r\u000b")))), this.A);
        }
        return l;
    }
    
    private /* synthetic */ c.h.f.E k(E a) throws M {
        final int k;
        if (k(k = this.A.k()) || k == 344) {
            this.A.b();
            return new c.h.f.E(k, this.k());
        }
        final g g = this.g(a);
        a = (E)this.k();
        return new c.h.f.E(g, (int)a);
    }
    
    private /* synthetic */ D b(E a) throws M {
        a = (E)this.A.b();
        a = (E)new D((int)a);
        int n;
        if ((n = this.A.b()) == 400) {
            ((g)a).k(new K(this.A.k()));
            n = this.A.b();
        }
        if (n != 59) {
            throw new M(c.f.f.a.a(ru.excalibur.launcher.j.B.a(Z.b(L.a("\u000e\u001e\\M\u0015S\\MFW[Y")))), this.A);
        }
        return (D)a;
    }
    
    private /* synthetic */ F k(E a, final g a, final c.h.f.E a) throws M {
        c.h.f.B g = null;
        if (this.A.k() == 61) {
            this.A.b();
            g = this.g(a);
        }
        if ((a = (E)this.A.b()) == 59) {
            return new F(a, new g(a, new g(g)));
        }
        if (a == 44) {
            throw new M(k.a(a.a(Z.b(ru.excalibur.launcher.p.g.a("-@.WbA,KbH+K.JbM#@bL'\u000e&K!B#\\'JbG,\u000e-@'\u000e&K!B#\\#Z+A,")))), this.A);
        }
        throw new j(this.A);
    }
    
    public c.h.f.B g(E a) throws M {
        final c.h.f.B b = this.b(a);
        if (!a(this.A.k())) {
            return b;
        }
        final E a2 = a;
        a = (E)this.A.b();
        return f.k((int)a, b, this.g(a2));
    }
    
    private /* synthetic */ D g(E a) throws M {
        final int b = this.A.b();
        final E e = new E(a);
        if (this.A.b() != 40) {
            throw new j(this.A);
        }
        h h;
        if (this.A.k() == 59) {
            h = this;
            this.A.b();
            a = null;
        }
        else {
            h = this;
            a = (E)this.k(e, true);
        }
        c.h.f.B g;
        h h2;
        if (h.A.k() == 59) {
            g = null;
            h2 = this;
        }
        else {
            h2 = this;
            g = this.g(e);
        }
        if (h2.A.b() != 59) {
            throw new M(c.f.f.a.a(ru.excalibur.launcher.j.B.a(dC.F.k(L.a("~N,\u001de\u0003,\u001d6\u0007+\t")))), this.A);
        }
        c.h.f.B i;
        h h3;
        if (this.A.k() == 41) {
            i = null;
            h3 = this;
        }
        else {
            h3 = this;
            i = this.I(e);
        }
        if (h3.A.b() != 41) {
            throw new M(k.a(a.a(Z.b(ru.excalibur.launcher.p.g.a("\u0007bG1\u000e/G1]+@%")))), this.A);
        }
        return new D(b, (c.h.f.B)a, new g(g, new g(i, this.B(e))));
    }
    
    static {
        H = new int[] { 0, 0, 0, 0, 1, 6, 0, 0, 0, 1, 2, 0, 2, 0, 1, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 4, 0, 4, 0 };
    }
    
    private /* synthetic */ D a(final E a) throws M {
        this.A.b();
        h h = this;
        final D k = this.k(a);
        g i = null;
        while (h.A.k() == 305) {
            this.A.b();
            if (this.A.b() != 40) {
                throw new j(this.A);
            }
            final E e = new E(a);
            final c.h.f.E a2;
            if ((a2 = this.a(e)).a() > 0 || a2.g() != 307) {
                throw new j(this.A);
            }
            if (this.A.b() != 41) {
                throw new j(this.A);
            }
            h = this;
            i = g.k(i, new c(a2, this.k(e)));
        }
        c.h.f.B j = null;
        if (this.A.k() == 316) {
            this.A.b();
            j = this.k(a);
        }
        return D.k(343, k, i, j);
    }
    
    private /* synthetic */ D k(E a) throws M {
        if (this.A.b() != 123) {
            throw new j(this.A);
        }
        g a2 = null;
        a = new E(a);
    Label_0038:
        while (true) {
            h h = this;
            while (h.A.k() != 125) {
                final D b;
                if ((b = this.B(a)) == null) {
                    continue Label_0038;
                }
                a2 = g.k(a2, new D(66, b));
                h = this;
            }
            break;
        }
        this.A.b();
        if (a2 == null) {
            return new D(66);
        }
        return (D)a2;
    }
}
