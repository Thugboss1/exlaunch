// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import c.h.f.h;
import c.h.f.B;
import c.h.f.I;
import c.y;
import c.f.mb;
import c.d.i;
import c.f.aa;
import c.h.f.g;
import c.h.f.K;
import c.ca;
import c.p.c.l;
import c.f.ka;
import c.ba;
import c.f;

public class A extends b
{
    public static final String Yc = "$sig";
    private String EB;
    private f nb;
    public static final String kc = "$class";
    String Hc;
    private int Bd;
    private boolean M;
    private String f;
    L E;
    f[] K;
    f D;
    public static final String B = "$w";
    String a;
    public static final String k = "$cflow";
    public static final String G = "$type";
    String l;
    String H;
    
    private /* synthetic */ void k(final f a, final int a) throws M {
        if (a.k()) {
            final ba ba = (ba)a;
            final String xb = null;
            this.lA = a.k(ba.k());
            this.Rb = a;
            this.XB = xb;
            return;
        }
        if (a.g()) {
            try {
                this.k(a.k(), a + 1);
                return;
            }
            catch (final ca ca) {
                throw new M(new StringBuilder().insert(0, c.p.c.l.k(c.f.ka.a(ru.excalibur.launcher.d.c.L.k(c.h.D.a("<N-E/I'E-\u0000=Y9Es\u0000"))))).append(a.k()).toString());
            }
        }
        this.lA = 307;
        this.Rb = a;
        this.XB = a.k(a.k());
    }
    
    public void k(String a, final String a, final int a, final E a) throws M {
        int a2 = 0;
        String s = a;
        int n = a2;
        char char1;
        while ((char1 = s.charAt(n)) == '[') {
            ++a2;
            s = a;
            n = a2;
        }
        final int k = a.k(char1);
        String a3 = null;
        if (k == 307) {
            if (a2 == 0) {
                final int n2 = 1;
                final String s2 = a;
                a3 = s2.substring(n2, s2.length() - 1);
            }
            else {
                a3 = a.substring(a2 + 1, a.length() - 1);
            }
        }
        a = (String)new c.h.f.E(k, a3, a2, a, new c.h.f.K(a));
        a.k(a, (c.h.f.E)a);
    }
    
    @Override
    public int k(g a) {
        final String h = this.H;
        int n = 0;
        g g = a;
        while (g != null) {
            g g3 = null;
            Label_0069: {
                final c.h.f.b g2;
                if ((g2 = (c.h.f.b)a.g()) instanceof c.h.f.b && g2.a().equals(h)) {
                    if (this.K != null) {
                        n += this.K.length;
                        g3 = a;
                        break Label_0069;
                    }
                }
                else {
                    ++n;
                }
                g3 = a;
            }
            g = (a = g3.k());
        }
        return n;
    }
    
    private /* synthetic */ void a(final String a) {
        final String xb = "java/lang/Class";
        final int rb = 0;
        final int la = 307;
        this.NB.C(c.p.c.l.k(c.d.i.g(ru.excalibur.launcher.d.c.L.k(c.f.aa.D("shohjzpzm&k|w}pd|&]ljj")))), a, ru.excalibur.launcher.p.i.k(c.f.ka.a(c.p.i.g(c.h.D.a("'\u000fe\"y\" /n-hl\\7}*a$4jC)n5nlc\"a$ \u0000c\"|04")))));
        this.lA = la;
        this.Rb = rb;
        this.XB = xb;
    }
    
    @Override
    public void k(g a, final int[] a, final int[] a, final String[] a) throws M {
        final f[] k = this.K;
        final String h = this.H;
        int n = 0;
        g g = a;
        while (g != null) {
            final c.h.f.b g2;
            if ((g2 = (c.h.f.b)a.g()) instanceof c.h.f.b && g2.a().equals(h)) {
                if (k != null) {
                    final int length = k.length;
                    int b = this.b();
                    int n2;
                    int i = n2 = 0;
                    int n3 = length;
                    while (i < n3) {
                        final f f = k[n2];
                        final mb nb = this.NB;
                        final int a2 = b;
                        b = a2 + nb.a(a2, f);
                        final int n4 = n;
                        final int n5 = n++;
                        this.k(f);
                        final int la = this.lA;
                        ++n2;
                        a[n5] = la;
                        a[n4] = this.Rb;
                        a[n4] = this.XB;
                        i = n2;
                        n3 = length;
                    }
                }
            }
            else {
                g2.k(this);
                final int n6 = n;
                a[n++] = this.lA;
                a[n6] = this.Rb;
                a[n6] = this.XB;
            }
            g = (a = a.k());
        }
    }
    
    public void k(final L a, final String a) {
        this.Hc = a;
        this.E = a;
    }
    
    public void g(f a) throws M {
        if (this.Rb != 0 || c.h.K.a(this.lA)) {
            return;
        }
        if (a instanceof ba) {
            a = a;
            this.k(this.lA, a.k(((ba)a).k()));
            return;
        }
        throw new M(c.p.c.l.k(c.d.i.g(c.p.i.g(c.f.aa.D("WuSi\u0003aJ\u007fNmWoK")))));
    }
    
    public A(final mb a, final f a, final y a) {
        final L e = null;
        final String s = null;
        final String s2 = null;
        final f f = null;
        final boolean b = false;
        final f[] array = null;
        final String a2 = null;
        super(a, a, a);
        this.a = a2;
        this.H = (String)(Object)array;
        this.K = array;
        this.Bd = (b ? 1 : 0);
        this.M = b;
        this.f = (String)f;
        this.nb = f;
        this.D = (f)s2;
        this.l = s2;
        this.EB = s;
        this.Hc = s;
        this.E = e;
        this.k(new c.h.g(a, a, this));
    }
    
    @Override
    public void k(final I a) throws M {
        final c.h.f.B b;
        if ((b = a.b()) instanceof c.h.f.b) {
            final String a2 = ((c.h.f.b)b).a();
            if (this.E != null && a2.equals(this.Hc)) {
                this.E.k(this, this.NB, (g)a.C());
                return;
            }
            if (a2.equals("$cflow")) {
                this.a((g)a.C());
                return;
            }
        }
        super.k(a);
    }
    
    public boolean k(g a) {
        return this.K != null && a != null && a.k() == null && (a = (g)a.g()) instanceof c.h.f.b && ((c.h.f.b)a).a().equals(this.H);
    }
    
    public int k(final f a, String a, final String a, final E a) throws M {
        final String l = a;
        this.D = a;
        this.l = l;
        this.EB = a;
        if (a == null) {
            return -1;
        }
        this.k((int)((a = (String)this.k()) + this.k(a, a, (int)a, a)));
        return (int)a;
    }
    
    public void a(final f a) {
        this.nb = a;
    }
    
    public int k(final f[] a, boolean a, final String a, String a, String a, boolean a, final int a, final String a, final E a) throws M {
        final String h = a;
        final String a2 = a;
        this.K = a;
        this.a = a2;
        this.H = h;
        this.Bd = a;
        this.M = a;
        if (a != null) {
            this.f = a.a(a);
        }
        this.dC = a;
        a = (a != 0);
        if (a) {
            a = new StringBuilder().insert(0, a).append(c.p.c.l.k(c.f.ka.a(ru.excalibur.launcher.d.c.L.k(c.h.D.a("\u0010"))))).toString();
            a = (String)new c.h.f.E(307, a.k(a), 0, a++ ? 1 : 0, new c.h.f.K(a));
            a.k(a, (c.h.f.E)a);
        }
        String s = a = (String)0;
        f[] array = a;
        while (s < array.length) {
            a += (this.k(a[a], new StringBuilder().insert(0, a).append((int)(a++ + 1)).toString(), a ? 1 : 0, a) != 0);
            s = a;
            array = a;
        }
        if (this.k() < (a ? 1 : 0)) {
            this.k((int)(a ? 1 : 0));
        }
        return a ? 1 : 0;
    }
    
    protected void a(g a) throws M {
        final StringBuffer sb = new StringBuffer();
        if (a == null || a.k() != null) {
            throw new M(c.p.c.l.k(c.d.i.g(c.p.i.g(c.f.aa.D("nBh\u0003(@jOcT")))));
        }
        final StringBuffer a2 = sb;
        k(a2, a.g());
        a = (g)a2.toString();
        final Object[] k;
        if ((k = this.H.k().k((String)a)) == null) {
            throw new M(new StringBuilder().insert(0, ru.excalibur.launcher.p.i.k(c.f.ka.a(ru.excalibur.launcher.d.c.L.k(c.h.D.a("8JvV#F>\u0005rF0I9Rl\u0005"))))).append((String)a).toString());
        }
        this.NB.k((String)k[0], (String)k[1], c.p.c.l.k(c.d.i.g(c.p.i.g(c.f.aa.D("ofBzB\u007fPePx\f~VbWeNi\fOE`L{\u0018")))));
        final String xb = null;
        final int rb = 0;
        final int la = 324;
        this.NB.b("c.k.g", ru.excalibur.launcher.p.i.k(c.f.ka.a(ru.excalibur.launcher.d.c.L.k(c.h.D.a("S7I#@")))), c.p.c.l.k(c.d.i.g(c.p.i.g(c.f.aa.D("\u000b%j")))));
        this.lA = la;
        this.Rb = rb;
        this.XB = xb;
    }
    
    public void g() {
        if (this.lA == 344) {
            final String xb = "java/lang/Object";
            final int rb = 0;
            final int la = 307;
            this.NB.E(1);
            this.lA = la;
            this.Rb = rb;
            this.XB = xb;
        }
    }
    
    @Override
    public void k(final h a) throws M {
        final g a2;
        final c.h.f.B g;
        if ((a2 = a.a()) != null && a.a() == 0 && (g = a2.g()) instanceof c.h.f.K && a2.k() == null) {
            final String a3;
            if ((a3 = ((c.h.f.K)g).a()).equals(this.l)) {
                this.g(a);
                return;
            }
            if (a3.equals("$w")) {
                this.a(a);
                return;
            }
        }
        super.k(a);
    }
    
    public void k(final f a) throws M {
        this.k(a, 0);
    }
    
    protected void g(h a) throws M {
        a.b().k(this);
        if (this.lA == 344 || c.h.K.a(this.lA) || this.Rb > 0) {
            this.k(this.D, this.NB);
            return;
        }
        if (this.D instanceof ba) {
            a = (h)a.k(((ba)this.D).k());
            final String xb = null;
            final int rb = 0;
            final h la = a;
            this.k(this.lA, (int)a);
            this.lA = (int)la;
            this.Rb = rb;
            this.XB = xb;
            return;
        }
        throw new M(ru.excalibur.launcher.p.i.k(c.d.i.g(c.p.i.g(c.h.D.a("%\\:S [(\u0012/S?F")))));
    }
    
    public int k(final f a, final String a, final E a) throws M {
        if (a == null) {
            return -1;
        }
        final int k;
        this.k((k = this.k()) + this.k(a, a, k, a));
        return k;
    }
    
    void k(c.h.f.B a, final int a, final String a, final g a) throws M {
        a.k(this);
        this.k(a, new int[a = (c.h.f.B)this.k(a)], new int[a], new String[a]);
        final boolean a2 = false;
        this.NB.k(a, a);
        this.k(a, a2, false);
        this.g();
    }
    
    @Override
    protected void k(final c.h.f.a a, final int a, final c.h.f.B a, final c.h.f.B a, final boolean a) throws M {
        if (a instanceof c.h.f.b && ((c.h.f.b)a).a().equals(this.a)) {
            if (a != 61) {
                throw new M(new StringBuilder().insert(0, ru.excalibur.launcher.p.i.k(c.d.i.g(c.p.i.g(c.f.aa.D("DrB3IcCaGgIa\u0006uIa\u0006"))))).append(this.a).toString());
            }
            a.k(this);
            if (this.Rb != 1 || this.lA != 307) {
                throw new M(new StringBuilder().insert(0, c.p.c.l.k(c.f.ka.a(ru.excalibur.launcher.d.c.L.k(c.h.D.a("I'V(L DiT0P,\u0000/O;\u0000"))))).append(this.a).toString());
            }
            this.k(this.K, this.NB);
            if (!a) {
                this.NB.E(87);
            }
        }
        else {
            super.k(a, a, a, a, a);
        }
    }
    
    protected void a(h a) throws M {
        a.b().k(this);
        if (c.h.K.a(this.lA) || this.Rb > 0) {
            return;
        }
        if ((a = (h)this.H.k(this.lA, this.Rb, this.XB)) instanceof ba) {
            final h h = a = a;
            final String c = ((ba)h).C();
            this.NB.C(c);
            this.NB.E(89);
            A a2;
            if (((ba)h).b() > 1) {
                a2 = this;
                this.NB.E(94);
            }
            else {
                a2 = this;
                this.NB.E(93);
            }
            a2.NB.E(88);
            final String xb = "java/lang/Object";
            final int rb = 0;
            final int la = 307;
            this.NB.g(c, "<init>", new StringBuilder().insert(0, ru.excalibur.launcher.p.i.k(c.d.i.g(ru.excalibur.launcher.d.c.L.k(c.f.aa.D("$"))))).append(((ba)a).k()).append(c.p.c.l.k(c.f.ka.a(c.p.i.g(c.h.D.a("u\\"))))).toString());
            this.lA = la;
            this.Rb = rb;
            this.XB = xb;
        }
    }
    
    protected void k(final f a, final mb a) throws M {
        if (a == c.f.J) {
            this.g();
            return;
        }
        if (this.lA == 344) {
            throw new M(new StringBuilder().insert(0, ru.excalibur.launcher.p.i.k(c.f.ka.a(ru.excalibur.launcher.d.c.L.k(c.f.aa.D("XgGh]`U)EpAl\u0011o^{\u0011"))))).append(this.l).toString());
        }
        if (a instanceof ba) {
            final ba ba;
            final String c = (ba = (ba)a).C();
            final ba ba2 = ba;
            a.l(c);
            a.b(c, ba2.l(), ba.I());
            this.k(a);
            return;
        }
        a.b(a);
        this.k(a);
    }
    
    @Override
    public void k(final c.h.f.b a) throws M {
        final String a2;
        if ((a2 = a.a()).equals(this.a)) {
            k(this.NB, this.K, this.b());
            final String xb = "java/lang/Object";
            final int la = 307;
            final int rb = 1;
            this.lA = la;
            this.Rb = rb;
            this.XB = xb;
            return;
        }
        if (a2.equals("$sig")) {
            final String xb2 = "java/lang/Class";
            final int rb2 = 1;
            final int la2 = 307;
            this.NB.b(c.f.aa.k(this.D, this.K));
            this.NB.C(ru.excalibur.launcher.p.i.k(c.d.i.g(ru.excalibur.launcher.d.c.L.k(c.h.D.a("3y/y*k0k-7+m7l0u<7\u001d}*{")))), c.p.c.l.k(c.f.ka.a(c.p.i.g(c.f.aa.D("yfjS\u007fq\u007fnm")))), ru.excalibur.launcher.p.i.k(c.d.i.g(ru.excalibur.launcher.d.c.L.k(c.h.D.a("qT3y/yvt8v>7\nl+q7\u007fb1\u0002T3y/yvt8v>7\u001at8k*#")))));
            this.lA = la2;
            this.Rb = rb2;
            this.XB = xb2;
            return;
        }
        if (a2.equals("$type")) {
            if (this.nb == null) {
                throw new M(c.p.c.l.k(c.f.ka.a(c.p.i.g(c.f.aa.D("'jznf>jm#plj#\u007fu\u007fjrb|o{")))));
            }
            final String g = c.d.i.g(ru.excalibur.launcher.d.c.L.k(c.h.D.a("\u007f<l\ra)}")));
            this.NB.b(c.f.aa.a(this.nb));
            this.a(ru.excalibur.launcher.p.i.k(g));
        }
        else {
            if (!a2.equals("$class")) {
                super.k(a);
                return;
            }
            if (this.f == null) {
                throw new M(c.p.c.l.k(c.f.ka.a(c.p.i.g(c.f.aa.D(":`rbmp>jm#plj#\u007fu\u007fjrb|o{")))));
            }
            final String g2 = c.d.i.g(ru.excalibur.launcher.d.c.L.k(c.h.D.a(">}-[5y#b")));
            this.NB.b(this.f);
            this.a(ru.excalibur.launcher.p.i.k(g2));
        }
    }
    
    private static /* synthetic */ void k(final StringBuffer a, c.h.f.B a) throws M {
        if (a instanceof c.h.f.K) {
            a.append(((c.h.f.K)a).a());
            return;
        }
        if (a instanceof c.h.f.a && ((c.h.f.a)(a = a)).a() == 46) {
            final char c = '.';
            k(a, ((c.h.f.a)a).b());
            a.append(c);
            k(a, ((c.h.f.a)a).C());
            return;
        }
        throw new M(ru.excalibur.launcher.p.i.k(c.f.ka.a(c.p.i.g(c.f.aa.D("~zx;8xzwsl")))));
    }
    
    private /* synthetic */ int k(f a, final String a, final int a, final E a) throws M {
        if (a == c.f.J) {
            final String xb = "java/lang/Object";
            final int rb = 0;
            this.lA = 307;
            this.Rb = rb;
            this.XB = xb;
        }
        else {
            this.k(a);
        }
        a = (f)new c.h.f.E(this.lA, this.XB, this.Rb, a, new c.h.f.K(a));
        a.k(a, (c.h.f.E)a);
        if (c.h.K.k(this.lA, this.Rb)) {
            return 2;
        }
        return 1;
    }
    
    protected void k(final f[] a, final mb a) throws M {
        if (a == null) {
            return;
        }
        int b = this.b();
        final int length = a.length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final int a2 = b;
            final int a3 = 50;
            final int a4 = n;
            a.E(89);
            a.K(a4);
            a.E(a3);
            this.k(a[n], a);
            a.k(a2, a[n]);
            b = a2 + (c.h.K.k(this.lA, this.Rb) ? 2 : 1);
            i = ++n;
            n2 = length;
        }
    }
    
    public static int k(final mb a, f[] a, int a) {
        if (a == null) {
            final int n = 1;
            final String a2 = "java.lang.Object";
            a.K(0);
            a.k(a2);
            return n;
        }
        final f[] a3 = { null };
        final int length = a.length;
        final int i = 0;
        final String a4 = "java.lang.Object";
        a.K(length);
        a.k(a4);
        int n2 = i;
        int n3 = length;
        while (i < n3) {
            final int a5 = n2;
            a.E(89);
            a.K(a5);
            mb mb;
            if (a[a5].k()) {
                final ba a6;
                final String c = (a6 = (ba)a[n2]).C();
                final f[] array = a3;
                mb = a;
                final int a7 = a;
                final int a8 = 89;
                a.C(c);
                a.E(a8);
                a += a.a(a7, a6);
                array[0] = a6;
                a.g(c, "<init>", c.f.aa.k(c.f.J, a3));
            }
            else {
                mb = a;
                a.h(a);
                ++a;
            }
            mb.E(83);
            ++n2;
            n3 = length;
        }
        return 8;
    }
    
    @Override
    protected void l(c.h.f.D a) throws M {
        if ((a = (c.h.f.D)a.k()) != null && this.D == c.f.J) {
            this.g((c.h.f.B)a);
            if (c.h.K.k(this.lA, this.Rb)) {
                this.NB.E(88);
            }
            else if (this.lA != 344) {
                this.NB.E(87);
            }
            a = null;
        }
        this.a((c.h.f.B)a);
    }
    
    public int k(final f[] a, final boolean a, final String a, final String a, final String a, final E a) throws M {
        return this.k(a, a, a, a, a, !a, 0, this.k(), a);
    }
    
    private /* synthetic */ int b() {
        return this.Bd + (this.M ? 1 : 0);
    }
}
