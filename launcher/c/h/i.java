// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import c.h.f.d;
import c.h.f.H;
import c.ca;
import c.h.f.j;
import c.N;
import c.h.f.h;
import c.h.f.G;
import c.h.f.I;
import c.h.f.b;
import c.f.La;
import c.f.A;
import c.h.f.C;
import c.h.f.l;
import c.h.f.E;
import c.h.f.m;
import c.h.f.g;
import c.y;
import c.f.U;
import c.f;
import c.h.f.L;

public class i extends L implements c.f.L, B
{
    static final String wb = "java.lang.Object";
    protected int Ad;
    static final String Hc = "java/lang/Class";
    protected int Bd;
    static final String k = "java/lang/String";
    protected String G;
    protected f J;
    static final String l = "java/lang/Object";
    protected U A;
    protected a H;
    
    public i(final f a, final y a) {
        final U a2 = null;
        this.H = new a(a);
        this.J = a;
        this.A = a2;
    }
    
    protected String k(final g a) throws M {
        return this.H.k(a);
    }
    
    @Override
    public void k(m a) throws M {
        final E k = a.k();
        final E e;
        a = (m)(e = k);
        this.Ad = e.g();
        this.Bd = e.a();
        this.G = k.a();
    }
    
    private /* synthetic */ boolean k(final l a, final int a, c.h.f.B a, c.h.f.B a) throws M {
        a = k(a);
        a = k(a);
        c.h.f.B b = null;
        c.h.f.B b2;
        if (a instanceof c.h.f.i && a instanceof c.h.f.i && a == 43) {
            b2 = (b = new c.h.f.i(((c.h.f.i)a).a() + ((c.h.f.i)a).a()));
        }
        else if (a instanceof C) {
            b2 = (b = ((C)a).k(a, a));
        }
        else {
            if (a instanceof c.h.f.M) {
                b = ((c.h.f.M)a).k(a, a);
            }
            b2 = b;
        }
        if (b2 == null) {
            return false;
        }
        final c.h.f.B a2 = null;
        final c.h.f.B a3 = b;
        a.k(43);
        a.b(a3);
        a.C(a2);
        final boolean b3 = true;
        b.k(this);
        return b3;
    }
    
    private /* synthetic */ void g(final c.h.f.B a) throws M {
        this.k(this.k(a));
    }
    
    @Override
    public void k(final l a) throws M {
        final int a2;
        if (c.h.K.k(a2 = a.a()) >= 0) {
            if (a2 == 43) {
                final c.h.f.a k;
                if ((k = this.k(a)) != null) {
                    final I i = c.h.f.I.k((c.h.f.B)c.h.f.a.k(46, k, new b(ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.d.K.a(c.f.La.g(c.f.A.q.a(" X\u0007C&^:P")))))), null);
                    final String g = "java/lang/String";
                    final c.h.f.B a3 = null;
                    a.b(i);
                    a.C(a3);
                    this.G = g;
                }
            }
            else {
                final c.h.f.B b = a.b();
                final c.h.f.B c = a.C();
                b.k(this);
                final c.h.f.B b2 = c;
                final int ad = this.Ad;
                b2.k(this);
                if (!this.k(a, a2, b, c)) {
                    this.a(a, a2, ad);
                }
            }
        }
        else {
            this.k((c.h.f.B)a);
        }
    }
    
    @Override
    public void k(final c.h.f.f a) throws M {
        final int a2 = a.a();
        final c.h.f.B b = a.b();
        final c.h.f.B c = a.C();
        if (b instanceof m) {
            this.k(a, a2, (m)b, ((m)b).k(), c);
            return;
        }
        if (b instanceof c.h.f.a && ((c.h.f.a)b).a() == 65) {
            this.k(a, a2, (c.h.f.a)b, c);
            return;
        }
        this.k(a, a2, b, c);
    }
    
    public int k(final g a) {
        return c.h.f.g.k(a);
    }
    
    @Override
    public void k(final G a) throws M {
        this.k(a.b());
        a.C().k(this);
        final int ad = this.Ad;
        final int bd = this.Bd;
        final String g = this.G;
        final int n = bd;
        a.l().k(this);
        if (n == 0 && bd == this.Bd) {
            if (c.h.K.a(ad, this.Ad)) {
                a.l(new h(this.Ad, 0, a.C()));
                return;
            }
            if (c.h.K.a(this.Ad, ad)) {
                final int ad2 = ad;
                a.C(new h(ad, 0, a.l()));
                this.Ad = ad2;
            }
        }
    }
    
    public void g(final c.h.f.a a) throws M {
        a.b().k(this);
        if (this.Bd == 0) {
            throw new c.h.I(ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.d.K.a(c.f.La.g(c.M.k("B\u000e@\fZ\u0003")))), a);
        }
        final int bd = 0;
        this.Ad = 324;
        this.Bd = bd;
    }
    
    @Override
    public void k(final h a) throws M {
        final String k = this.k(a.a());
        a.b().k(this);
        this.Ad = a.g();
        this.Bd = a.a();
        this.G = k;
    }
    
    private /* synthetic */ N k(final c.h.f.a a, final String a) throws M {
        final b a2 = (b)a.C();
        final N k = this.H.k(a, a2, a);
        final b b = a2;
        final N a3 = k;
        a.k(35);
        a.b(new c.h.f.K(a.a(a)));
        b.k(a3);
        return a3;
    }
    
    void k(final String a) throws M {
        int index;
        if ((index = a.indexOf(41)) < 0) {
            a();
        }
        char a2 = a.charAt(++index);
        int bd = 0;
        char c = a2;
        while (c == '[') {
            ++bd;
            c = (a2 = a.charAt(++index));
        }
        this.Bd = bd;
        if (a2 == 'L') {
            final int index2;
            if ((index2 = a.indexOf(59, index + 1)) < 0) {
                a();
            }
            final int n = index;
            final int ad = 307;
            final int n2 = 1;
            this.Ad = ad;
            this.G = a.substring(n + n2, index2);
            return;
        }
        final String g = null;
        this.Ad = a.k(a2);
        this.G = g;
    }
    
    protected void a(c.h.f.B a) throws M {
        this.k(this.k(a));
        if ((a = (c.h.f.B)this.Ad) == 324 || a == 303 || a == 306 || a == 334) {
            this.Ad = 324;
        }
    }
    
    static c.h.f.B k(final c.h.f.B a) {
        if (a instanceof l) {
            final l l;
            if ((l = (l)a).a() == 43 && l.C() == null) {
                return l.k();
            }
        }
        else if (a instanceof c.h.f.a) {
            final c.h.f.a a3;
            final int a2;
            if ((a2 = (a3 = (c.h.f.a)a).a()) == 35) {
                final c.h.f.B k;
                if ((k = k((b)a3.C())) != null) {
                    return k;
                }
            }
            else if (a2 == 43 && a3.a() == null) {
                return a3.k();
            }
        }
        else {
            final c.h.f.B i;
            if (a instanceof b && (i = k((b)a)) != null) {
                return i;
            }
        }
        return a;
    }
    
    public void a(final c.h.f.a a) throws M {
        final String g = "java/lang/Class";
        final int bd = 0;
        this.Ad = 307;
        this.Bd = bd;
        this.G = g;
    }
    
    @Override
    public void k(j a) throws M {
        a = a;
    Label_0002:
        while (true) {
            j j = a;
            while (j != null) {
                final j i = a;
                final c.h.f.B g = i.g();
                a = (j)i.k();
                if (g == null) {
                    continue Label_0002;
                }
                j = a;
                g.k(this);
            }
            break;
        }
    }
    
    public void k(c.h.f.B a, final c.h.f.B a) throws M {
        a.k(this);
        a = (c.h.f.B)this.Ad;
        final int bd = this.Bd;
        final String g = this.G;
        final c.h.f.B ad = a;
        a.k(this);
        this.Ad = (int)ad;
        this.Bd = bd - 1;
        this.G = g;
    }
    
    private /* synthetic */ boolean k(final c.h.f.a a, final int a, c.h.f.B a) {
        c.h.f.a a3;
        if ((a = k(a)) instanceof C) {
            final C c;
            final long k = (c = (C)a).k();
            C c2;
            long a2;
            if (a == 45) {
                final long n = -k;
                c2 = c;
                a2 = n;
            }
            else {
                if (a != 126) {
                    return false;
                }
                final long n2 = ~k;
                c2 = c;
                a2 = n2;
            }
            c2.k(a2);
            a3 = a;
        }
        else {
            if (!(a instanceof c.h.f.M)) {
                return false;
            }
            final c.h.f.M m = (c.h.f.M)a;
            if (a != 45) {
                return false;
            }
            a3 = a;
            final c.h.f.M i = m;
            i.k(-i.k());
        }
        a3.k(43);
        return true;
    }
    
    protected static StringBuffer k(final StringBuffer a, final int a2, int a, final String a) {
        StringBuffer sb;
        String s;
        if (a2 == 307) {
            final String a3 = a.a(a);
            sb = a;
            s = a3;
        }
        else if (a2 == 412) {
            final String k = ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.d.K.a(ru.excalibur.launcher.j.B.b(c.f.A.q.a("daAfHw"))));
            sb = a;
            s = k;
        }
        else {
            try {
                final String i = a.k(a2);
                sb = a;
                s = i;
            }
            catch (final M a2) {
                final String a4 = ru.excalibur.launcher.k.f.B.a(c.p.f.i.k(c.f.La.g(c.M.k("1"))));
                sb = a;
                s = a4;
            }
        }
        sb.append(s);
        int n = a;
        while (true) {
            --a;
            if (n <= 0) {
                break;
            }
            n = a;
            a.append(ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.d.K.a(ru.excalibur.launcher.j.B.b(c.f.A.q.a("p^")))));
        }
        return a;
    }
    
    public a.F k(f a, final String a, g a) throws M {
        final int k;
        final int[] a2 = new int[k = this.k(a)];
        final int[] a3 = new int[k];
        final String[] a4 = new String[k];
        this.k(a, a2, a3, a4);
        if ((a = (g)this.H.k(a, this.J, this.A, a, a2, a3, a4)) == null) {
            final String i = a.k();
            a = (f)k(a2, a3, a4);
            String a5;
            if (a.equals("<init>")) {
                a5 = new StringBuilder().insert(0, ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.d.K.a(ru.excalibur.launcher.j.B.b(c.M.k("2>?1>+q9815\u007f20?,%-$<%0#\u007f"))))).append(i).append((String)a).toString();
            }
            else {
                a5 = new StringBuilder().insert(0, a).append((String)a).append(ru.excalibur.launcher.k.f.B.a(c.p.f.i.k(c.f.La.g(c.f.A.q.a("n<!&n4!' 6n; r"))))).append(i).toString();
            }
            throw new M(a5);
        }
        final g g = a;
        this.k(((a.F)g).l.a());
        return (a.F)g;
    }
    
    protected N k(c.h.f.B a2) throws M {
        if (a2 instanceof b) {
            final b b;
            final String a3 = (b = (b)a2).a();
            try {
                final N k;
                if (c.La.l((k = this.J.k(a3)).k())) {
                    b.k(k);
                }
                return k;
            }
            catch (final ca ca) {
                throw new c.h.I(a3, a2);
            }
        }
        if (a2 instanceof c.h.f.a) {
            final c.h.f.a a5;
            final int a4;
            if ((a4 = (a5 = (c.h.f.a)a2).a()) == 35) {
                final b a6 = (b)a5.C();
                a2 = (c.h.f.B)this.H.a(((c.h.f.K)a5.b()).a(), a6);
                final b b2 = a6;
                final c.h.f.B a7 = a2;
                b2.k((N)a7);
                return (N)a7;
            }
            if (a4 == 46) {
                try {
                    a5.b().k(this);
                }
                catch (final c.h.I i) {
                    if (i.k() != a5.b()) {
                        throw i;
                    }
                    return this.k(a5, i.k());
                }
                c.h.f.B b3 = null;
                try {
                    if (this.Ad == 307 && this.Bd == 0) {
                        return this.H.k(this.G, (c.h.f.K)a5.C());
                    }
                }
                catch (final M a2) {
                    b3 = a2;
                }
                if ((a2 = a5.b()) instanceof c.h.f.K) {
                    return this.k(a5, ((c.h.f.K)a2).a());
                }
                if (b3 != null) {
                    throw b3;
                }
            }
        }
        throw new M(ru.excalibur.launcher.k.f.B.a(ru.excalibur.launcher.d.K.a(ru.excalibur.launcher.j.B.b(c.M.k("/a) +i!e) ,c.e>s")))));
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
            a[n3] = this.Ad;
            a[n2] = this.Bd;
            a[n2] = this.G;
            g = (a = g2.k());
        }
    }
    
    protected String b(final String a) throws M {
        return this.H.g(a);
    }
    
    @Override
    public void k(final I a) throws M {
        final String s = null;
        final c.h.f.B b = a.b();
        final g g = (g)a.C();
        i i;
        f j = null;
        String a3;
        g a4;
        if (b instanceof b) {
            final String a2 = ((b)b).a();
            i = this;
            j = this.J;
            a3 = a2;
            a4 = g;
        }
        else if (b instanceof c.h.f.A) {
            final String s2 = "<init>";
            if (((c.h.f.A)b).k() == 336) {
                i = this;
                a.k(this.J);
                a3 = s2;
                a4 = g;
            }
            else {
                i = this;
                final f k = this.J;
                a3 = s2;
                a4 = g;
            }
        }
        else {
            if (b instanceof c.h.f.a) {
                final c.h.f.a a6;
                final String a5 = ((c.h.f.K)(a6 = (c.h.f.a)b).C()).a();
                final int a7;
                if ((a7 = a6.a()) == 35) {
                    this.H.a(((c.h.f.K)a6.b()).a(), false);
                    i = this;
                    a3 = a5;
                }
                else if (a7 == 46) {
                    final c.h.f.B b2;
                    final String l;
                    if ((l = k(b2 = a6.b())) != null) {
                        i = this;
                        a.k(this.J, l);
                        a3 = a5;
                    }
                    else {
                        i m;
                        try {
                            b2.k(this);
                            m = this;
                        }
                        catch (final c.h.I i2) {
                            if (i2.k() != b2) {
                                throw i2;
                            }
                            m = this;
                            final c.h.f.a a8 = a6;
                            final c.h.I i3 = i2;
                            final int bd = 0;
                            this.Ad = 307;
                            this.Bd = bd;
                            this.G = i3.k();
                            a8.k(35);
                            a6.b(new c.h.f.K(a.a(this.G)));
                        }
                        if (m.Bd > 0) {
                            this.H.a("java.lang.Object", true);
                            i = this;
                            a3 = a5;
                        }
                        else if (this.Ad == 307) {
                            this.H.k(this.G);
                            i = this;
                            a3 = a5;
                        }
                        else {
                            a();
                            i = this;
                            a3 = a5;
                        }
                    }
                }
                else {
                    a();
                    i = this;
                    a3 = a5;
                }
            }
            else {
                k();
                i = this;
                a3 = s;
            }
            a4 = g;
        }
        a.k(i.k(j, a3, a4));
    }
    
    private static /* synthetic */ void a() throws M {
        throw new M(ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.d.K.a(c.f.La.g(c.f.A.q.a("6V0\u00179R _;S")))));
    }
    
    private static /* synthetic */ c.h.f.B k(final b a) {
        return k(a.k());
    }
    
    @Override
    public void k(final c.h.f.a a) throws M {
        final int a2 = a.a();
        final c.h.f.B b = a.b();
        if (a2 == 46) {
            final String a3;
            if ((a3 = ((c.h.f.K)a.C()).a()).equals(ru.excalibur.launcher.k.f.B.a(c.p.f.i.k(ru.excalibur.launcher.j.B.b(c.M.k("'_%]?R")))))) {
                try {
                    this.g(a);
                    return;
                }
                catch (final c.h.I i) {
                    this.g((c.h.f.B)a);
                    return;
                }
            }
            if (a3.equals(ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.d.K.a(c.f.La.g(c.f.A.q.a("T8V'D")))))) {
                this.a(a);
                return;
            }
            this.g((c.h.f.B)a);
        }
        else if (a2 == 35) {
            if (((c.h.f.K)a.C()).a().equals(ru.excalibur.launcher.k.f.B.a(c.p.f.i.k(ru.excalibur.launcher.j.B.b(c.M.k("Y'[8I")))))) {
                this.a(a);
                return;
            }
            this.g((c.h.f.B)a);
        }
        else {
            if (a2 == 65) {
                this.k(b, a.C());
                return;
            }
            if (a2 == 362 || a2 == 363) {
                this.k(a2, b, a);
                return;
            }
            if (a2 == 33) {
                this.k((c.h.f.B)a);
                return;
            }
            if (a2 == 67) {
                k();
                return;
            }
            b.k(this);
            if (!this.k(a, a2, b) && (a2 == 45 || a2 == 126) && c.h.K.k(this.Ad)) {
                this.Ad = 324;
            }
        }
    }
    
    @Override
    public void k(c.h.f.A a) throws M {
        final c.h.f.A a2 = a;
        this.Bd = 0;
        switch (a = (c.h.f.A)a2.k()) {
            case 410:
            case 411: {
                this.Ad = 301;
                return;
            }
            case 412: {
                this.Ad = 412;
                return;
            }
            case 336:
            case 339: {
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                this.Ad = 307;
                if (a == 339) {
                    this.G = this.a();
                    return;
                }
                this.G = this.k();
                return;
            }
            default: {
                k();
            }
        }
    }
    
    private /* synthetic */ void a(final l a, final int a, final int a) throws M {
        final int ad = this.Ad;
        i i;
        if (a == 364 || a == 366 || a == 370) {
            i = this;
            this.Ad = a;
        }
        else {
            i = this;
            this.k(a, a, ad);
        }
        if (c.h.K.k(i.Ad) && this.Ad != 301) {
            this.Ad = 324;
        }
    }
    
    @Override
    public void k(final b a) throws M {
        this.g(a);
    }
    
    public void a(H a) throws M {
        final H h = a;
        a = (H)h.a();
        final g b = h.b();
        final g g = h.g();
        final j k;
        if ((k = h.k()) != null) {
            k.k(this);
        }
        if (b.k() > 1) {
            this.k((int)a, g, b);
            return;
        }
        final c.h.f.B g2;
        if ((g2 = b.g()) != null) {
            g2.k(this);
        }
        final int bd = 1;
        this.Ad = (int)a;
        this.Bd = bd;
        if (a == 307) {
            this.G = this.k(g);
            return;
        }
        this.G = null;
    }
    
    @Override
    public void k(final c.h.f.i a) throws M {
        final String g = "java/lang/String";
        final int bd = 0;
        this.Ad = 307;
        this.Bd = bd;
        this.G = g;
    }
    
    protected static void k() throws M {
        throw new M(ru.excalibur.launcher.k.f.B.a(c.p.f.i.k(ru.excalibur.launcher.j.B.b(c.f.A.q.a("\u0000P\u0012P\n")))));
    }
    
    @Override
    public void k(H a) throws M {
        if (a.k()) {
            this.a(a);
            return;
        }
        final f k = this.H.k(a.g());
        final String i = k.k();
        a = (H)a.a();
        this.k(k, "<init>", a);
        final String a2 = i;
        final int bd = 0;
        this.Ad = 307;
        this.Bd = bd;
        this.G = a.k(a2);
    }
    
    private /* synthetic */ void k(N a) throws M {
        a = (N)a.k().a();
        int n = 0;
        int bd = 0;
        char c2;
        char c = c2 = ((String)a).charAt(n);
        while (c == '[') {
            ++bd;
            c = (c2 = ((String)a).charAt(++n));
        }
        final char a2 = c2;
        this.Bd = bd;
        this.Ad = a.k(a2);
        if (c2 == 'L') {
            final int n2 = n + 1;
            final N n3 = a;
            this.G = ((String)n3).substring(n2, ((String)n3).indexOf(59, n + 1));
            return;
        }
        this.G = null;
    }
    
    private /* synthetic */ void k(c.h.f.a a, int a, c.h.f.a a, final c.h.f.B a) throws M {
        this.k(a.b(), a.C());
        a = (c.h.f.a)this.Ad;
        a = this.Bd;
        a = (c.h.f.a)this.G;
        final c.h.f.a ad = a;
        a.k(this);
        this.Ad = (int)ad;
        this.Bd = a;
        this.G = (String)a;
    }
    
    private static /* synthetic */ boolean k(final c.h.f.B a) {
        return a instanceof l && ((l)a).a() == 43;
    }
    
    static String k(final c.h.f.B a) {
        final c.h.f.a a2;
        final c.h.f.B c;
        if (a instanceof c.h.f.a && (a2 = (c.h.f.a)a).a() == 46 && (c = a2.C()) instanceof c.h.f.A && ((c.h.f.A)c).k() == 336) {
            return ((c.h.f.K)a2.b()).a();
        }
        return null;
    }
    
    private /* synthetic */ void k(final l a, final int a, final int a) throws M {
        if (c.h.K.a(a, a)) {
            a.k((c.h.f.B)new h(a, 0, a.b()));
            return;
        }
        this.Ad = a;
    }
    
    protected void k(c.h.f.a a, int a, c.h.f.B a, final c.h.f.B a) throws M {
        this.k(this.k(a));
        a = (c.h.f.a)this.Ad;
        a = this.Bd;
        a = (c.h.f.B)this.G;
        final c.h.f.a ad = a;
        a.k(this);
        this.Ad = (int)ad;
        this.Bd = a;
        this.G = (String)a;
    }
    
    protected void k(final int a, final g a, g a) throws M {
        g g;
        final int k = (g = a).k();
        int n = 0;
        while (true) {
            while (g != null) {
                final c.h.f.B g2;
                if ((g2 = a.g()) == null) {
                    final i i = this;
                    final int ad = a;
                    i.Ad = ad;
                    final int n2 = 307;
                    this.Bd = k;
                    if (a == n2) {
                        this.G = this.k(a);
                        return;
                    }
                    this.G = null;
                    return;
                }
                else {
                    ++n;
                    final g g3 = a;
                    g2.k(this);
                    g = (a = g3.k());
                }
            }
            final i i = this;
            final int ad = a;
            continue;
        }
    }
    
    protected static String k(final int[] a, final int[] a, final String[] a) {
        final StringBuffer sb = new StringBuffer();
        sb.append('(');
        final int length;
        if ((length = a.length) > 0) {
            int n = 0;
            StringBuffer a2 = sb;
            int[] array = a;
            int n2 = n;
            while (true) {
                k(a2, array[n2], a[n], a[n]);
                if (++n >= length) {
                    break;
                }
                (a2 = sb).append(',');
                array = a;
                n2 = n;
            }
        }
        final StringBuffer sb2 = sb;
        sb2.append(')');
        return sb2.toString();
    }
    
    private /* synthetic */ void k(c.h.f.a a, final int a, final m a, E a, final c.h.f.B a) throws M {
        final E e = a;
        a = (c.h.f.a)e.g();
        a = (E)e.a();
        final String a2 = e.a();
        if (a != 61) {
            this.k(a);
        }
        a.k(this);
        final String g = a2;
        final E bd = a;
        this.Ad = (int)a;
        this.Bd = (int)bd;
        this.G = g;
    }
    
    protected String a() {
        return c.h.a.k(this.J.k());
    }
    
    @Override
    public void k(C a) throws M {
        final C c = a;
        this.Bd = 0;
        if ((a = (C)c.k()) == 402 || a == 401) {
            this.Ad = ((a == 402) ? 324 : 306);
            return;
        }
        this.Ad = 326;
    }
    
    @Override
    public void k(final c.h.f.M a) throws M {
        this.Bd = 0;
        if (a.k() == 405) {
            this.Ad = 312;
            return;
        }
        this.Ad = 317;
    }
    
    @Override
    public void k(final d a) throws M {
        a.b().k(this);
        this.Ad = 301;
        this.Bd = 0;
    }
    
    protected String k() throws M {
        return c.h.a.k(c.h.a.k(this.J).k());
    }
    
    private /* synthetic */ c.h.f.a k(final l a) throws M {
        final c.h.f.B b = a.b();
        final c.h.f.B c;
        if ((c = a.C()) == null) {
            final c.h.f.a a2 = null;
            b.k(this);
            return a2;
        }
        if (k(b)) {
            final c.h.f.a k;
            if ((k = this.k((l)b)) != null) {
                final c.h.f.a a3 = k;
                final c.h.f.B a4 = c;
                a4.k(this);
                final int bd = 0;
                this.Ad = 307;
                this.Bd = bd;
                this.G = "java/lang/StringBuffer";
                return k((c.h.f.B)a3, a4);
            }
        }
        else {
            b.k(this);
        }
        final int ad = this.Ad;
        final int bd2 = this.Bd;
        final String g = this.G;
        final int a5 = 43;
        final l a6 = (l)b;
        c.k(this);
        if (this.k(a, a5, (c.h.f.B)a6, c)) {
            return null;
        }
        if ((ad == 307 && bd2 == 0 && "java/lang/String".equals(g)) || (this.Ad == 307 && this.Bd == 0 && "java/lang/String".equals(this.G))) {
            final H a7 = new H(c.h.f.g.k(new c.h.f.K(ru.excalibur.launcher.f.p.B.k(c.p.f.i.k(c.f.La.g(c.M.k("B0^0"))))), new c.h.f.K(ru.excalibur.launcher.k.f.B.a(ru.excalibur.launcher.d.K.a(ru.excalibur.launcher.j.B.b(c.f.A.q.a("[=Y;"))))), new c.h.f.K(ru.excalibur.launcher.f.p.B.k(c.p.f.i.k(c.f.La.g(c.M.k("{%Z8F6j$N7M#")))))), null);
            final l a8 = (l)b;
            final String g2 = "java/lang/StringBuffer";
            final int bd3 = 0;
            this.Ad = 307;
            this.Bd = bd3;
            this.G = g2;
            return k((c.h.f.B)k((c.h.f.B)a7, (c.h.f.B)a8), c);
        }
        this.a(a, 43, ad);
        return null;
    }
    
    private /* synthetic */ void k(int a, c.h.f.B a, final c.h.f.a a) throws M {
        a = ((a == null) ? 1 : 0);
        if (a != 0) {
            a = a.C();
        }
        if (a instanceof m) {
            final int n = a = (int)((m)a).k();
            this.Ad = ((E)a).g();
            this.Bd = ((E)n).a();
            return;
        }
        if (a instanceof c.h.f.a && ((c.h.f.a)(a = (int)a)).a() == 65) {
            this.k(((c.h.f.a)a).b(), ((c.h.f.a)a).C());
            if ((a = this.Ad) == 324 || a == 303 || a == 306 || a == 334) {
                this.Ad = 324;
            }
            return;
        }
        this.a(a);
    }
    
    public void k(final U a) {
        this.A = a;
    }
    
    private /* synthetic */ void k(final c.h.f.B a) throws M {
        i i = null;
        Label_0158: {
            final int k;
            if ((k = c.h.K.k(a)) == 358) {
                final l l;
                final l a2 = l = (l)a;
                l.b().k(this);
                final int ad = this.Ad;
                final int bd = this.Bd;
                l.C().k(this);
                if (bd == 0 && this.Bd == 0) {
                    this.k(a2, ad, this.Ad);
                    i = this;
                    break Label_0158;
                }
            }
            else {
                if (k == 33) {
                    ((c.h.f.a)a).b().k(this);
                    i = this;
                    break Label_0158;
                }
                if (k == 369 || k == 368) {
                    final l j = (l)a;
                    final c.h.f.B b = j.b();
                    i = this;
                    b.k(this);
                    j.C().k(this);
                    break Label_0158;
                }
                a.k(this);
            }
            i = this;
        }
        i.Ad = 301;
        this.Bd = 0;
    }
    
    public static c.h.f.B k(final N a) {
        if (a == null) {
            return null;
        }
        final Object k;
        if ((k = a.k()) == null) {
            return null;
        }
        if (k instanceof String) {
            return new c.h.f.i((String)k);
        }
        if (k instanceof Double || k instanceof Float) {
            return new c.h.f.M(((Number)k).doubleValue(), (k instanceof Double) ? 405 : 404);
        }
        if (k instanceof Number) {
            return new C(((Number)k).longValue(), (k instanceof Long) ? 403 : 402);
        }
        if (k instanceof Boolean) {
            return new c.h.f.A(k ? 410 : 411);
        }
        return null;
    }
    
    private static /* synthetic */ c.h.f.a k(final c.h.f.B a, final c.h.f.B a) {
        return c.h.f.I.k((c.h.f.B)c.h.f.a.k(46, a, new b(ru.excalibur.launcher.k.f.B.a(c.p.f.i.k(ru.excalibur.launcher.j.B.b(c.f.A.q.a("P\u0016A\u0003_\u0002")))))), new g(a));
    }
}
