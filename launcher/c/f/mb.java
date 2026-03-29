// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.ba;
import ru.excalibur.launcher.f.p.i;
import c.p.f.l;
import c.M;
import c.f;

public class mb extends Hc implements Cloneable, L
{
    int KB;
    int Cc;
    la T;
    public static final f S;
    private int V;
    Ja H;
    
    public void f(final int a) {
        this.V = a;
        if (this.V > this.KB) {
            this.KB = this.V;
        }
    }
    
    public int a(final int a, final f a) {
        if (a.k()) {
            if (a == c.f.f || a == c.f.a || a == c.f.A || a == c.f.H || a == c.f.h) {
                this.i(a);
            }
            else {
                if (a == c.f.k) {
                    final int n = 2;
                    this.D(a);
                    return n;
                }
                if (a == c.f.l) {
                    this.J(a);
                }
                else {
                    if (a == c.f.G) {
                        final int n2 = 2;
                        this.j(a);
                        return n2;
                    }
                    throw new RuntimeException(c.f.Ja.k(c.f.K.a(c.p.f.l.g(c.M.k("a4~?7/n+rd")))));
                }
            }
        }
        else {
            this.h(a);
        }
        return 1;
    }
    
    public void k(final float a) {
        if (a == 0.0f || a == 1.0f || a == 2.0f) {
            this.E(11 + (int)a);
            return;
        }
        this.H(this.T.k(a));
    }
    
    public void L(final int a) {
        if (a < 4) {
            this.E(63 + a);
            return;
        }
        if (a < 256) {
            this.E(55);
            this.k(a);
            return;
        }
        final int a2 = 55;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public void l(final String a) {
        this.E(192);
        this.d(this.T.g(a));
    }
    
    public void K(final int a) {
        if (a < 6 && -2 < a) {
            this.E(3 + a);
            return;
        }
        if (a <= 127 && -128 <= a) {
            this.E(16);
            this.k(a);
            return;
        }
        if (a <= 32767 && -32768 <= a) {
            final int n = 8;
            this.E(17);
            this.k(a >> n);
            this.k(a);
            return;
        }
        this.H(this.T.k(a));
    }
    
    public void k(final int a, final String a, final String a, final int a) {
        final int a2 = 0;
        this.k(185);
        this.d(this.T.k(a, a, a));
        this.k(a);
        this.k(a2);
        this.M(c.f.aa.k(a) - 1);
    }
    
    @Override
    public void a(final int a) {
        super.a(a);
    }
    
    public void I(final String a, final String a, final String a) {
        this.k(null, a, a, a);
    }
    
    public void l(final String a, final String a, final String a) {
        this.a(null, a, a, a);
    }
    
    public void A(final int a) {
        if (a < 4) {
            this.E(71 + a);
            return;
        }
        if (a < 256) {
            this.E(57);
            this.k(a);
            return;
        }
        final int a2 = 57;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public void I(final f a, final String a, final String a) {
        boolean c;
        mb mb;
        mb mb2;
        if (a == c.f.mb.S) {
            c = false;
            mb = this;
            mb2 = this;
        }
        else {
            c = a.C();
            mb = this;
            mb2 = this;
        }
        mb.k(mb2.T.k(a), a, a, c);
    }
    
    public void j(final int a) {
        if (a < 4) {
            this.E(38 + a);
            return;
        }
        if (a < 256) {
            this.E(24);
            this.k(a);
            return;
        }
        final int a2 = 24;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public ca k() {
        return new ca(this.T, this.KB, this.Cc, this.a(), this.H);
    }
    
    public void a(final long a) {
        if (a == 0L || a == 1L) {
            this.E(9 + (int)a);
            return;
        }
        this.k(a);
    }
    
    public int k(final int a, final f a) {
        if (a.k()) {
            if (a == c.f.f || a == c.f.a || a == c.f.A || a == c.f.H || a == c.f.h) {
                this.b(a);
            }
            else {
                if (a == c.f.k) {
                    final int n = 2;
                    this.L(a);
                    return n;
                }
                if (a == c.f.l) {
                    this.I(a);
                }
                else {
                    if (a == c.f.G) {
                        final int n2 = 2;
                        this.A(a);
                        return n2;
                    }
                    throw new RuntimeException(c.h.f.L.a(c.p.f.l.a(c.p.f.l.g(ru.excalibur.launcher.f.p.i.g("X?G4\u000e$W Ko")))));
                }
            }
        }
        else {
            this.l(a);
        }
        return 1;
    }
    
    public void b(final int a, final String a, final String a) {
        this.k(182);
        this.d(this.T.g(a, a, a));
        this.M(c.f.aa.k(a) - 1);
    }
    
    public void a(final double a) {
        this.E(20);
        this.d(this.T.k(a));
    }
    
    public void g(final int a, final String a, final String a) {
        this.k(a, a, a, false);
    }
    
    public int l() {
        return this.Cc;
    }
    
    public void C(final String a, final String a, final String a) {
        this.g(this.T.g(a), a, a);
    }
    
    public void b(final String a, final String a, final String a) {
        this.b(this.T.g(a), a, a);
    }
    
    @Override
    public void k(final int a) {
        super.k(a);
    }
    
    public void i(final int a) {
        if (a < 4) {
            this.E(26 + a);
            return;
        }
        if (a < 256) {
            this.E(21);
            this.k(a);
            return;
        }
        final int a2 = 21;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public void b(final f a) {
        this.E(192);
        this.d(this.T.k(a));
    }
    
    public int k(final f[] a, final int a) {
        int n = 0;
        if (a != null) {
            final int length = a.length;
            int n2;
            int i = n2 = 0;
            int n3 = length;
            while (i < n3) {
                final int n4 = n;
                n = n4 + this.a(n4 + a, a[n2++]);
                i = n2;
                n3 = length;
            }
        }
        return n;
    }
    
    public int C() {
        return this.k();
    }
    
    public void C(final int a, final int a) {
        this.a(a, a >> 8);
        this.a(a + 1, a);
    }
    
    public void k(final f a, final String a, final String a, final int a) {
        this.k(this.T.k(a), a, a, a);
    }
    
    public void l(f a, final String a, final String a) {
        this.k(178);
        a = (f)this.T.k(a);
        this.d(this.T.a((int)a, a, a));
        this.M(c.f.aa.k(a));
    }
    
    public void k(boolean a, final int a, final String a, final String a) {
        mb mb;
        int a2;
        String a3;
        if (a) {
            mb = this;
            a2 = ((a = (this.T.k(a, a, a) != 0)) ? 1 : 0);
            a3 = a;
        }
        else {
            mb = this;
            a2 = ((a = (this.T.g(a, a, a) != 0)) ? 1 : 0);
            a3 = a;
        }
        mb.k(a2, a3);
    }
    
    public void k(final long a) {
        this.E(20);
        this.d(this.T.k(a));
    }
    
    public void g(final String a, final String a, final String a) {
        this.k(false, this.T.g(a), a, a);
    }
    
    public mb(final la a) {
        this(a, 0, 0);
    }
    
    public Ja k() {
        return this.H;
    }
    
    public void C(final String a) {
        this.E(187);
        this.d(this.T.g(a));
    }
    
    public int b() {
        return this.k();
    }
    
    public void a(String a, final String a, final String a) {
        this.k(180);
        a = (String)this.T.g(a);
        this.d(this.T.a((int)a, a, a));
        this.M(c.f.aa.k(a) - 1);
    }
    
    public void g(final f a) {
        this.E(187);
        this.d(this.T.k(a));
    }
    
    public void k(final f a, final String a, f a, final f[] a, final int a) {
        a = (f)c.f.aa.k(a, a);
        this.k(a, a, (String)a, a);
    }
    
    public void F(final int a) {
        this.KB = a;
    }
    
    private /* synthetic */ void a(final f a, final String a, final String a, final String a) {
        this.k(179);
        this.d(this.T.a((a == null) ? this.T.k(a) : this.T.g(a), a, a));
        this.M(-c.f.aa.k(a));
    }
    
    @Override
    public void a(final int a, final int a) {
        super.a(a, a);
    }
    
    public void k(final double a) {
        if (a == 0.0 || a == 1.0) {
            this.E(14 + (int)a);
            return;
        }
        this.a(a);
    }
    
    public void J(final int a) {
        if (a < 4) {
            this.E(34 + a);
            return;
        }
        if (a < 256) {
            this.E(23);
            this.k(a);
            return;
        }
        final int a2 = 23;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public la k() {
        return this.T;
    }
    
    public void C(final f a, final String a, final String a) {
        this.b(this.T.k(a), a, a);
    }
    
    public void h(final int a) {
        if (a < 4) {
            this.E(42 + a);
            return;
        }
        if (a < 256) {
            this.E(25);
            this.k(a);
            return;
        }
        final int a2 = 25;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public void M(final int a) {
        this.f(this.V + a);
    }
    
    public void g(final f a, final String a, f a, final f[] a) {
        a = (f)c.f.aa.k(a, a);
        this.g(a, a, (String)a);
    }
    
    public void B(final int a) {
        if (a < 256) {
            this.E(169);
            this.k(a);
            return;
        }
        final int a2 = 169;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public void b(final int a, final int a) {
        this.C(a, a >> 16);
        this.C(a + 2, a);
    }
    
    public int g() {
        return this.KB;
    }
    
    public byte[] a() {
        return this.k();
    }
    
    public void H(final int a) {
        if (a > 255) {
            this.E(19);
            this.d(a);
            return;
        }
        this.E(18);
        this.k(a);
    }
    
    public void b(final f a, final String a, final String a) {
        this.k(a, null, a, a);
    }
    
    public int g(int a) {
        final int k = this.k(a);
        a = this.k(a + 1);
        return (k << 8) + (a & 0xFF);
    }
    
    public void k(final f a, final int a) {
        final int a2 = 189;
        this.K(a);
        this.E(a2);
        this.d(this.T.k(a));
    }
    
    public void a(int a, String a, final String a) {
        a = (String)this.T.k(a, a);
        a = this.T.C(a, (int)a);
        this.k(186);
        this.d(a);
        this.k(0, 0);
        this.M(c.f.aa.k(a));
    }
    
    public void a(final f a, final String a, f a, final f[] a) {
        a = (f)c.f.aa.k(a, a);
        this.C(a, a, (String)a);
    }
    
    private /* synthetic */ void k(final int a, final String a, final String a, boolean a) {
        this.k(184);
        mb mb;
        int a2;
        if (a) {
            mb = this;
            a2 = ((a = (this.T.k(a, a, a) != 0)) ? 1 : 0);
        }
        else {
            mb = this;
            a2 = ((a = (this.T.g(a, a, a) != 0)) ? 1 : 0);
        }
        mb.d(a2);
        this.M(c.f.aa.k(a));
    }
    
    public void E(final int a) {
        this.k(a);
        this.M(mb.V[a]);
    }
    
    public void k(final String a, final String a, final String a, final int a) {
        this.k(this.T.g(a), a, a, a);
    }
    
    public void b(final String a) {
        this.H(this.T.k(a));
    }
    
    public void d(final int a) {
        this.k(a >> 8, a);
    }
    
    public int a() {
        return this.V;
    }
    
    public void g(final f a, final String a, final String a) {
        this.k(a != null && a.C(), this.T.k(a), a, a);
    }
    
    @Override
    public int k(final int a) {
        return super.k(a);
    }
    
    public void k(final int a, final String a, final String a) {
        this.k(false, a, a, a);
    }
    
    public void k(final int a, final String a) {
        this.k(183);
        this.d(a);
        this.M(c.f.aa.k(a) - 1);
    }
    
    public void g(final int a, final int a) {
        final int a2 = 188;
        this.K(a);
        this.E(a2);
        this.k(a);
    }
    
    public void g(final String a) {
        this.E(193);
        this.d(this.T.g(a));
    }
    
    public void G(final int a) {
        this.k(a >> 24, a >> 16, a >> 8, a);
    }
    
    public void k(boolean a, final f[] a, int a) {
        if (!a) {
            ++a;
        }
        if (a != null) {
            a = (boolean)c.f.G;
            final f k = c.f.k;
            final int length = a.length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                final f f;
                if ((f = a[n]) == a || f == k) {
                    a += 2;
                }
                else {
                    ++a;
                }
                i = ++n;
                n2 = length;
            }
        }
        this.Cc = a;
    }
    
    public void a(final f a) {
        if (!a.k()) {
            this.E(1);
            return;
        }
        if (a == c.f.k) {
            this.E(9);
            return;
        }
        if (a == c.f.l) {
            this.E(11);
            return;
        }
        if (a == c.f.G) {
            this.E(14);
            return;
        }
        if (a == c.f.J) {
            throw new RuntimeException(c.f.Ja.k(c.f.K.a(c.f.aa.a(c.M.k("orpy9i`m|\"")))));
        }
        this.E(3);
    }
    
    static {
        S = c.f.la.E;
    }
    
    public void D(final int a) {
        if (a < 4) {
            this.E(30 + a);
            return;
        }
        if (a < 256) {
            this.E(22);
            this.k(a);
            return;
        }
        final int a2 = 22;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public void I(final int a) {
        if (a < 4) {
            this.E(67 + a);
            return;
        }
        if (a < 256) {
            this.E(56);
            this.k(a);
            return;
        }
        final int a2 = 56;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public void l(final int a) {
        if (a < 4) {
            this.E(75 + a);
            return;
        }
        if (a < 256) {
            this.E(58);
            this.k(a);
            return;
        }
        final int a2 = 58;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    private /* synthetic */ void k(final f a, final String a, final String a, final String a) {
        this.k(181);
        final int a2 = (a == null) ? this.T.k(a) : this.T.g(a);
        final int n = -1;
        this.d(this.T.a(a2, a, a));
        this.M(n - c.f.aa.k(a));
    }
    
    public void k(final f a, final String a, f a, final f[] a) {
        a = (f)c.f.aa.k(a, a);
        this.I(a, a, (String)a);
    }
    
    public void C(final int a) {
        this.Cc += a;
    }
    
    public void a(final String a) {
        final String a2 = c.p.f.l.a(c.p.f.l.g(ru.excalibur.launcher.f.p.i.g(":O&O~G?\u0000\u0000\\9@$}$\\5O=")));
        this.k(c.f.Ja.k(c.f.K.a(c.f.aa.a(c.M.k("s|o|7qxs~3Jdji|p")))), c.h.f.L.a(c.p.f.l.a(c.p.f.l.g(ru.excalibur.launcher.f.p.i.g("5\\\"")))), c.f.Ja.k(c.f.K.a(c.f.aa.a(c.M.k("Qs|o|6tv2IopsmNmo||t&")))));
        this.b(a);
        this.b(c.h.f.L.a(a2), c.f.Ja.k(c.p.f.l.a(c.p.f.l.g(ru.excalibur.launcher.f.p.i.g("2$+86:,")))), c.h.f.L.a(c.f.K.a(c.f.aa.a(c.M.k("'-e\u0000y\u0000 \rn\u000fhN\\\u0015}\ba\u00064HY")))));
    }
    
    public void b(final int a) {
        if (a < 4) {
            this.E(59 + a);
            return;
        }
        if (a < 256) {
            this.E(54);
            this.k(a);
            return;
        }
        final int a2 = 54;
        this.E(196);
        this.E(a2);
        this.d(a);
    }
    
    public int k(final f a, final int a) {
        final int n = 1;
        this.k(197);
        this.d(this.T.k(a));
        this.k(a);
        this.M(n - a);
        return a;
    }
    
    public void a(final f a, final String a, final String a) {
        this.a(a, null, a, a);
    }
    
    public void k(String a, final String a, final String a) {
        this.k(178);
        a = (String)this.T.g(a);
        this.d(this.T.a((int)a, a, a));
        this.M(c.f.aa.k(a));
    }
    
    public mb(final la a, final int a, final int a) {
        final int v = 0;
        this.T = a;
        this.KB = a;
        this.Cc = a;
        this.H = new Ja(a);
        this.V = v;
    }
    
    public void k(final int a, final int a, final int a, final f a) {
        this.a(a, a, a, this.T.k(a));
    }
    
    public void a(final int a, final int a, final int a, final int a) {
        this.H.k(a, a, a, a);
    }
    
    @Override
    public Object clone() {
        try {
            final mb mb;
            (mb = (mb)super.clone()).H = (Ja)this.H.clone();
            return mb;
        }
        catch (final CloneNotSupportedException ex) {
            throw new RuntimeException(ex);
        }
    }
    
    public void k(final int a, final int a, final int a, final String a) {
        this.a(a, a, a, this.T.g(a));
    }
    
    public void k(final String a) {
        this.E(189);
        this.d(this.T.g(a));
    }
    
    public int k(final String a, final int a) {
        final int n = 1;
        this.k(197);
        this.d(this.T.g(a));
        this.k(a);
        this.M(n - a);
        return a;
    }
    
    public int k(final f a, final int[] a) {
        final int length = a.length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            this.K(a[n]);
            i = ++n;
            n2 = length;
        }
        final int n3 = length;
        this.M(n3);
        return this.k(a, n3);
    }
    
    public void k(f a, final String a, final String a) {
        this.k(180);
        a = (f)this.T.k(a);
        this.d(this.T.a((int)a, a, a));
        this.M(c.f.aa.k(a) - 1);
    }
    
    public void g(final int a) {
        this.Cc = a;
    }
    
    public void k(f a) {
        if (a == null) {
            this.E(177);
            return;
        }
        if (a.k()) {
            a = a;
            this.E(((ba)a).a());
            return;
        }
        this.E(176);
    }
    
    public int a(int a) {
        final int g = this.g(a);
        a = this.g(a + 2);
        return (g << 16) + (a & 0xFFFF);
    }
}
