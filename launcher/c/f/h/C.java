// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.f.U;
import c.f.Ua;
import c.f;
import c.ca;
import c.f.aa;
import c.f.La;
import c.h.E;
import ru.excalibur.launcher.p.c;
import c.ea;
import c.p.c.J;
import c.h.M;
import c.f.TA;
import c.q;
import ru.excalibur.launcher.p.g;
import c.f.la;
import c.y;
import c.f.L;

public class C implements L
{
    private int V;
    private final I G;
    private final I J;
    private final y l;
    private final la A;
    private final I H;
    
    private /* synthetic */ I a(final K a) {
        final I a2;
        if ((a2 = a.a()) == c.f.h.I.J) {
            return a.a();
        }
        return a2;
    }
    
    private /* synthetic */ void C(final I a, final K a) throws La {
        final I a2 = a.a();
        final I a3;
        if ((a3 = a.a()) == c.f.h.I.C) {
            this.k(c.f.h.I.L, a2);
            if (a == c.f.h.I.H) {
                this.g(c.f.h.I.C, a);
                return;
            }
            this.g(a, a);
        }
        else {
            final I k;
            if ((k = a3.k()) == null) {
                throw new La(new StringBuilder().insert(0, c.h.M.a(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("3r\t=\u001cs]|\u000fo\u001cd\\=&m\u0012n] ]"))))).append(this.V).append(c.h.E.g(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a(":~G"))))).append(k).toString());
            }
            final I i = this.k(k);
            this.k(a, i);
            this.k(c.f.h.I.L, a2);
            this.g(i, a);
        }
    }
    
    private /* synthetic */ void k(final I a, final I a) throws La {
        if (!a.k(a)) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("8e\rx\u001ei\u0018y]i\u0004m\u0018']"))))).append(a).append(c.h.E.g(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a("d +\u0013~G"))))).append(a).append(c.h.M.a(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("=&m\u0012n] ]"))))).append(this.V).append(c.h.E.g(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a(":"))))).toString());
        }
    }
    
    private /* synthetic */ void k(int a, final K a) throws La {
        C c = null;
        final I j;
        c.g(j, switch (a = this.A.l(a)) {
            case 8 -> {
                c = this;
                j = this.J;
                yield a;
            }
            case 3 -> {
                final I l = c.f.h.I.L;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                c = this;
                yield a;
            }
            case 4 -> {
                final I h = c.f.h.I.h;
                c = this;
                yield a;
            }
            case 5 -> {
                final I b = c.f.h.I.B;
                c = this;
                yield a;
            }
            case 6 -> {
                final I k = c.f.h.I.K;
                c = this;
                yield a;
            }
            case 7 -> {
                c = this;
                final I h2 = this.H;
                yield a;
            }
            default -> throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(ru.excalibur.launcher.p.g.a("!C'\u0002\u000ff\u0000\u0002\u0018R,Qc\u001fc"))))).append(this.V).append(c.h.E.g(TA.a(c.ea.b(c.p.c.J.a("\u0004Ay"))))).append(a).toString());
        });
    }
    
    private /* synthetic */ I b(final String a) throws La {
        f k;
        f b;
        try {
            if (a.charAt(0) == '[') {
                b = (k = c.f.aa.k(a, this.l));
            }
            else {
                k = (b = this.l.b(a));
            }
        }
        catch (final ca ca) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(TA.a(c.ea.b(ru.excalibur.launcher.p.g.a("\u0001K7H&\u0004,K6\u0004$M,@bG.E1WbM,\u0004&A1G0M2P-Vb\u007f2K1\u0004\u007f\u0004"))))).append(this.V).append(c.h.E.g(ru.excalibur.launcher.p.c.a(c.q.g(c.p.c.J.a("c!\u001e"))))).append(ca.getMessage()).toString());
        }
        if (b == null) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(TA.a(c.ea.b(ru.excalibur.launcher.p.g.a("\u0001K7H&\u0004,K6\u0004-F6E+JbP;T'\u0004$K0\u0004&A1G0M2P-Vb\u007f2K1\u0004\u007f\u0004"))))).append(this.V).append(c.h.E.g(ru.excalibur.launcher.p.c.a(c.q.g(c.p.c.J.a("c!\u001e"))))).append(a).toString());
        }
        return c.f.h.I.k(k);
    }
    
    private /* synthetic */ I k(final K a) {
        final I k;
        if ((k = a.k()) == c.f.h.I.J) {
            return a.a(a.a() - 1);
        }
        return k;
    }
    
    private /* synthetic */ I g(final String a) throws La {
        try {
            return c.f.h.I.k(this.l.b(a));
        }
        catch (final ca ca) {
            throw new La(new StringBuilder().insert(0, c.h.E.g(TA.a(c.ea.b(ru.excalibur.launcher.p.g.a("!>\u0017=\u0006q\f>\u0016q\u00048\f5B2\u000e0\u0011\"B\n\u0012>\u0011q_q"))))).append(this.V).append(c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(c.p.c.J.a("\u0016\u0001k"))))).append(a).toString());
        }
    }
    
    private /* synthetic */ void C(int a, int a, final K a) throws La {
        int length;
        int i = length = (a = (int)(Object)this.k((String)(a = (int)this.A.b(a)))).length;
        while (i > 0) {
            this.k(this.k(a[--length]), this.a(a));
            i = length;
        }
        if ((a = (int)this.k((String)a)) != c.f.h.I.f) {
            this.g(this.k((I)a), a);
        }
    }
    
    private /* synthetic */ void a(final I a, final int a, final K a, final c.f.h.f a) throws La {
        final I a2 = this.a(a);
        if (a != c.f.h.I.H || a2 != c.f.h.I.l) {
            this.k(a, a2);
        }
        this.k(a, a2, a);
        this.k(a, a2, a);
    }
    
    private /* synthetic */ void b(final I a, final K a) throws La {
        final I a2 = this.a(a);
        final I a3 = this.a(a);
        this.k(c.f.h.I.L, a2);
        this.k(a, a3);
        this.g(a3, a);
    }
    
    private /* synthetic */ void a(final int a, Ua a, final K a) throws La {
        this.k(c.f.h.I.L, this.a(a));
        K k = null;
        k.k(switch (a = (Ua)a.I(a + 1)) {
            case 4 -> {
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                final I g = this.g(c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(ru.excalibur.launcher.p.g.a("!M,N&C-y\u001e")))));
                k = a;
                yield g;
            }
            case 5 -> {
                final I g2 = this.g(c.h.E.g(TA.a(c.ea.b(c.p.c.J.a("\u00181\u001a+ \u0004")))));
                k = a;
                yield g2;
            }
            case 8 -> {
                final I g3 = this.g(c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(ru.excalibur.launcher.p.g.a("@:V&y\u001e")))));
                k = a;
                yield g3;
            }
            case 9 -> {
                final I g4 = this.g(c.h.E.g(TA.a(c.ea.b(c.p.c.J.a("*\u00136\t- \u0004")))));
                k = a;
                yield g4;
            }
            case 10 -> {
                final I g5 = this.g(c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(ru.excalibur.launcher.p.g.a("*L7y\u001e")))));
                k = a;
                yield g5;
            }
            case 11 -> {
                final I g6 = this.g(c.h.E.g(TA.a(c.ea.b(c.p.c.J.a("\u00176\u0015> \u0004")))));
                k = a;
                yield g6;
            }
            case 6 -> {
                final I g7 = this.g(c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(ru.excalibur.launcher.p.g.a("%N,C7y\u001e")))));
                k = a;
                yield g7;
            }
            case 7 -> {
                final I g8 = this.g(c.h.E.g(TA.a(c.ea.b(c.p.c.J.a("\u001f6\u000e;\u0017< \u0004")))));
                k = a;
                yield g8;
            }
            default -> throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(ru.excalibur.launcher.p.g.a("k-T\"N*FcC1P\"[cV:R&\u0002\u0018R,Qc\u001fc"))))).append(a).append(c.h.E.g(TA.a(c.ea.b(c.p.c.J.a("\u0004Ay"))))).append((int)a).toString());
        });
    }
    
    private /* synthetic */ void k(final int a, final Ua a, final K a) throws La {
        String a2 = this.b(this.A.l(a.b(a + 1))).k().k();
        int i;
        int n;
        if (a.I(a) == 197) {
            n = (i = a.I(a + 3));
        }
        else {
            a2 = new StringBuilder().insert(0, a2).append(c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(ru.excalibur.launcher.p.g.a("y\u001e"))))).toString();
            n = (i = 1);
        }
        while (true) {
            --i;
            if (n <= 0) {
                break;
            }
            n = i;
            this.k(c.f.h.I.L, this.a(a));
        }
        this.g(this.g(a2), a);
    }
    
    private /* synthetic */ void b(int a, final int a, final K a) throws La {
        final I[] k;
        int length;
        int i = length = (k = this.k((String)(a = (int)this.A.I(a)))).length;
        while (i > 0) {
            this.k(this.k(k[--length]), this.a(a));
            i = length;
        }
        this.k(this.b(this.A.D(a)), this.a(a));
        if ((a = (int)this.k((String)a)) != c.f.h.I.f) {
            this.g(this.k((I)a), a);
        }
    }
    
    private /* synthetic */ void g(final int a, final int a, final K a) throws La {
        final int n = 181;
        this.k(this.k(this.a(this.A.d(a))), this.a(a));
        if (a == n) {
            this.k(this.b(this.A.B(a)), this.a(a));
        }
    }
    
    private /* synthetic */ void k(final int a, Ua a, final K a, final c.f.h.f a) throws La {
        final Ua ua = a;
        a = (Ua)ua.I(a + 1);
        final int b = ua.b(a + 2);
        switch (a) {
            case 21L: {
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                this.k(c.f.h.I.L, b, a, a);
                return;
            }
            case 22L: {
                this.k(c.f.h.I.B, b, a, a);
                return;
            }
            case 23L: {
                this.k(c.f.h.I.h, b, a, a);
                return;
            }
            case 24L: {
                this.k(c.f.h.I.K, b, a, a);
                return;
            }
            case 25L: {
                this.k(c.f.h.I.H, b, a, a);
                return;
            }
            case 54L: {
                this.a(c.f.h.I.L, b, a, a);
                return;
            }
            case 55L: {
                this.a(c.f.h.I.B, b, a, a);
                return;
            }
            case 56L: {
                this.a(c.f.h.I.h, b, a, a);
                return;
            }
            case 57L: {
                this.a(c.f.h.I.K, b, a, a);
                return;
            }
            case 58L: {
                this.a(c.f.h.I.H, b, a, a);
                return;
            }
            case 132L: {
                this.k(c.f.h.I.L, a.k(b));
                return;
            }
            case 169L: {
                this.k(c.f.h.I.l, a.k(b));
                return;
            }
            default: {
                throw new La(new StringBuilder().insert(0, c.h.E.g(ru.excalibur.launcher.p.c.a(c.q.g(c.p.c.J.a("RPm_wW\u007f\u001eLw_{;Qk[i_uZ;ekQh\u001e&\u001e"))))).append(a).append(c.h.M.a(TA.a(c.ea.b(ru.excalibur.launcher.p.g.a("yx\u0004"))))).append((int)a).toString());
            }
        }
    }
    
    private /* synthetic */ void k(final I a, final int a, final K a, final c.f.h.f a) throws La {
        final I k;
        final I i = k = a.k(a);
        this.k(a, i);
        this.g(k, a);
        this.k(a, i, a);
    }
    
    private /* synthetic */ void g(final I a, final K a) {
        a.k(a);
        if (a.k() == 2) {
            a.k(c.f.h.I.J);
        }
    }
    
    private /* synthetic */ I a(final String a) throws La {
        f k;
        try {
            k = c.f.aa.k(a, this.l);
        }
        catch (final ca ca) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a("'}\u0011~\u00002\n}\u00102\u0002{\nvDq\bs\u0017aD{\n2\u0000w\u0017q\u0016{\u0014f\u000b`DI\u0014}\u00172Y2"))))).append(this.V).append(c.h.E.g(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("U\u0007("))))).append(ca.getMessage()).toString());
        }
        if (k == null) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a("'}\u0011~\u00002\n}\u00102\u000bp\u0010s\r|Df\u001db\u00012\u0002}\u00162\u0000w\u0017q\u0016{\u0014f\u000b`DI\u0014}\u00172Y2"))))).append(this.V).append(c.h.E.g(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("U\u0007("))))).append(a).toString());
        }
        return c.f.h.I.k(k);
    }
    
    private /* synthetic */ void k(final int a, final I a, final c.f.h.f a) {
        if (a == null) {
            return;
        }
        a.k(a);
        if (a.k() == 2) {
            a.k(a + 1);
        }
    }
    
    public void k(final U a, final int a, final Ua a, final K a, final c.f.h.f a) throws La {
        this.V = a;
        final int i;
        switch (i = a.I(a)) {
            case 0: {
                return;
            }
            case 1: {
                a.k(c.f.h.I.C);
                return;
            }
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8: {
                a.k(c.f.h.I.L);
                return;
            }
            case 9:
            case 10: {
                a.k(c.f.h.I.B);
                a.k(c.f.h.I.J);
                return;
            }
            case 11:
            case 12:
            case 13: {
                a.k(c.f.h.I.h);
                return;
            }
            case 14:
            case 15: {
                a.k(c.f.h.I.K);
                a.k(c.f.h.I.J);
                return;
            }
            case 16:
            case 17: {
                a.k(c.f.h.I.L);
                return;
            }
            case 18: {
                this.k(a.I(a + 1), a);
                return;
            }
            case 19:
            case 20: {
                this.k(a.b(a + 1), a);
                return;
            }
            case 21: {
                this.k(c.f.h.I.L, a.I(a + 1), a, a);
                return;
            }
            case 22: {
                this.k(c.f.h.I.B, a.I(a + 1), a, a);
                return;
            }
            case 23: {
                this.k(c.f.h.I.h, a.I(a + 1), a, a);
                return;
            }
            case 24: {
                this.k(c.f.h.I.K, a.I(a + 1), a, a);
                return;
            }
            case 25: {
                this.k(c.f.h.I.H, a.I(a + 1), a, a);
                return;
            }
            case 26:
            case 27:
            case 28:
            case 29: {
                this.k(c.f.h.I.L, i - 26, a, a);
                return;
            }
            case 30:
            case 31:
            case 32:
            case 33: {
                this.k(c.f.h.I.B, i - 30, a, a);
                return;
            }
            case 34:
            case 35:
            case 36:
            case 37: {
                this.k(c.f.h.I.h, i - 34, a, a);
                return;
            }
            case 38:
            case 39:
            case 40:
            case 41: {
                this.k(c.f.h.I.K, i - 38, a, a);
                return;
            }
            case 42:
            case 43:
            case 44:
            case 45: {
                this.k(c.f.h.I.H, i - 42, a, a);
                return;
            }
            case 46: {
                this.C(c.f.h.I.L, a);
                return;
            }
            case 47: {
                this.C(c.f.h.I.B, a);
                return;
            }
            case 48: {
                this.C(c.f.h.I.h, a);
                return;
            }
            case 49: {
                this.C(c.f.h.I.K, a);
                return;
            }
            case 50: {
                this.C(c.f.h.I.H, a);
                return;
            }
            case 51:
            case 52:
            case 53: {
                this.C(c.f.h.I.L, a);
                return;
            }
            case 54: {
                this.a(c.f.h.I.L, a.I(a + 1), a, a);
                return;
            }
            case 55: {
                this.a(c.f.h.I.B, a.I(a + 1), a, a);
                return;
            }
            case 56: {
                this.a(c.f.h.I.h, a.I(a + 1), a, a);
                return;
            }
            case 57: {
                this.a(c.f.h.I.K, a.I(a + 1), a, a);
                return;
            }
            case 58: {
                this.a(c.f.h.I.H, a.I(a + 1), a, a);
                return;
            }
            case 59:
            case 60:
            case 61:
            case 62: {
                this.a(c.f.h.I.L, i - 59, a, a);
                return;
            }
            case 63:
            case 64:
            case 65:
            case 66: {
                this.a(c.f.h.I.B, i - 63, a, a);
                return;
            }
            case 67:
            case 68:
            case 69:
            case 70: {
                this.a(c.f.h.I.h, i - 67, a, a);
                return;
            }
            case 71:
            case 72:
            case 73:
            case 74: {
                this.a(c.f.h.I.K, i - 71, a, a);
                return;
            }
            case 75:
            case 76:
            case 77:
            case 78: {
                this.a(c.f.h.I.H, i - 75, a, a);
                return;
            }
            case 79: {
                this.a(c.f.h.I.L, a);
                return;
            }
            case 80: {
                this.a(c.f.h.I.B, a);
                return;
            }
            case 81: {
                this.a(c.f.h.I.h, a);
                return;
            }
            case 82: {
                this.a(c.f.h.I.K, a);
                return;
            }
            case 83: {
                this.a(c.f.h.I.H, a);
                return;
            }
            case 84:
            case 85:
            case 86: {
                this.a(c.f.h.I.L, a);
                return;
            }
            case 87: {
                if (a.a() == c.f.h.I.J) {
                    throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a("B+BDq\u0005|D|\u000bfDp\u00012\u0011a\u0001vDe\rf\f2\u00052\u0007s\u0010w\u0003}\u0016kD Dd\u0005~\u0011wH2\u0014}\u00172Y2"))))).append(a).toString());
                }
                break;
            }
            case 88: {
                a.a();
                a.a();
                return;
            }
            case 89: {
                if (a.k() == c.f.h.I.J) {
                    throw new La(new StringBuilder().insert(0, c.h.E.g(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("LhX\u001dk\\f\u001dfR|\u001djX(H{Xl\u001d\u007fT|U(\\(^iImZgOq\u001d:\u001d~\\dHm\u0011(MgN(\u0000("))))).append(a).toString());
                }
                a.k(a.k());
                return;
            }
            case 90:
            case 91: {
                final I k;
                if ((k = a.k()) == c.f.h.I.J) {
                    throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a("V1BDq\u0005|D|\u000bfDp\u00012\u0011a\u0001vDe\rf\f2\u00052\u0007s\u0010w\u0003}\u0016kD Dd\u0005~\u0011wH2\u0014}\u00172Y2"))))).append(a).toString());
                }
                final I a2 = k;
                int a4;
                final int a3 = (a4 = a.a()) - (i - 90) - 1;
                a.k(a2);
                int j = a4;
                int n = a3;
                while (j > n) {
                    a.a(a4, a.a(a4-- - 1));
                    j = a4;
                    n = a3;
                }
                a.a(a3, k);
                return;
            }
            case 92: {
                a.k(a.a(a.a() - 1));
                a.k(a.a(a.a() - 1));
                return;
            }
            case 93:
            case 94: {
                int a5;
                final int n2 = (a5 = a.a()) - (i - 93) - 1;
                final I a6 = a.a(a.a() - 1);
                final I l = a.k();
                a.k(a6);
                a.k(l);
                int n3 = a5;
                int n4 = n2;
                while (n3 > n4) {
                    a.a(a5, a.a(a5-- - 2));
                    n3 = a5;
                    n4 = n2;
                }
                final int a7 = n2;
                a.a(a7, l);
                a.a(a7 - 1, a6);
                return;
            }
            case 95: {
                final I a8 = a.a();
                final I a9 = a.a();
                if (a8.k() == 2 || a9.k() == 2) {
                    throw new La(new StringBuilder().insert(0, c.h.E.g(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("[JiM(^iS(SgI(_m\u001d}NmY(JaI`\u001dk\\|XoRzD(\u000f(KiQ}X{\u0011(MgN(\u0000("))))).append(a).toString());
                }
                final I a10 = a9;
                a.k(a8);
                a.k(a10);
                return;
            }
            case 96: {
                this.k(c.f.h.I.L, a);
                return;
            }
            case 97: {
                this.k(c.f.h.I.B, a);
                return;
            }
            case 98: {
                this.k(c.f.h.I.h, a);
                return;
            }
            case 99: {
                this.k(c.f.h.I.K, a);
                return;
            }
            case 100: {
                this.k(c.f.h.I.L, a);
                return;
            }
            case 101: {
                this.k(c.f.h.I.B, a);
                return;
            }
            case 102: {
                this.k(c.f.h.I.h, a);
                return;
            }
            case 103: {
                this.k(c.f.h.I.K, a);
                return;
            }
            case 104: {
                this.k(c.f.h.I.L, a);
                return;
            }
            case 105: {
                this.k(c.f.h.I.B, a);
                return;
            }
            case 106: {
                this.k(c.f.h.I.h, a);
                return;
            }
            case 107: {
                this.k(c.f.h.I.K, a);
                return;
            }
            case 108: {
                this.k(c.f.h.I.L, a);
                return;
            }
            case 109: {
                this.k(c.f.h.I.B, a);
                return;
            }
            case 110: {
                this.k(c.f.h.I.h, a);
                return;
            }
            case 111: {
                this.k(c.f.h.I.K, a);
                return;
            }
            case 112: {
                this.k(c.f.h.I.L, a);
                return;
            }
            case 113: {
                this.k(c.f.h.I.B, a);
                return;
            }
            case 114: {
                this.k(c.f.h.I.h, a);
                return;
            }
            case 115: {
                this.k(c.f.h.I.K, a);
                return;
            }
            case 116: {
                this.k(c.f.h.I.L, this.k(a));
                return;
            }
            case 117: {
                this.k(c.f.h.I.B, this.k(a));
                return;
            }
            case 118: {
                this.k(c.f.h.I.h, this.k(a));
                return;
            }
            case 119: {
                this.k(c.f.h.I.K, this.k(a));
                return;
            }
            case 120: {
                this.b(c.f.h.I.L, a);
                return;
            }
            case 121: {
                this.b(c.f.h.I.B, a);
                return;
            }
            case 122: {
                this.b(c.f.h.I.L, a);
                return;
            }
            case 123: {
                this.b(c.f.h.I.B, a);
                return;
            }
            case 124: {
                this.b(c.f.h.I.L, a);
                return;
            }
            case 125: {
                this.b(c.f.h.I.B, a);
                return;
            }
            case 126: {
                this.k(c.f.h.I.L, a);
                return;
            }
            case 127: {
                this.k(c.f.h.I.B, a);
                return;
            }
            case 128: {
                this.k(c.f.h.I.L, a);
                return;
            }
            case 129: {
                this.k(c.f.h.I.B, a);
                return;
            }
            case 130: {
                this.k(c.f.h.I.L, a);
                return;
            }
            case 131: {
                this.k(c.f.h.I.B, a);
                return;
            }
            case 132: {
                final int m = a.I(a + 1);
                this.k(c.f.h.I.L, a.k(m));
                this.k(m, c.f.h.I.L, a);
                return;
            }
            case 133: {
                this.k(c.f.h.I.L, this.a(a));
                this.g(c.f.h.I.B, a);
                return;
            }
            case 134: {
                this.k(c.f.h.I.L, this.a(a));
                this.g(c.f.h.I.h, a);
                return;
            }
            case 135: {
                this.k(c.f.h.I.L, this.a(a));
                this.g(c.f.h.I.K, a);
                return;
            }
            case 136: {
                this.k(c.f.h.I.B, this.a(a));
                this.g(c.f.h.I.L, a);
                return;
            }
            case 137: {
                this.k(c.f.h.I.B, this.a(a));
                this.g(c.f.h.I.h, a);
                return;
            }
            case 138: {
                this.k(c.f.h.I.B, this.a(a));
                this.g(c.f.h.I.K, a);
                return;
            }
            case 139: {
                this.k(c.f.h.I.h, this.a(a));
                this.g(c.f.h.I.L, a);
                return;
            }
            case 140: {
                this.k(c.f.h.I.h, this.a(a));
                this.g(c.f.h.I.B, a);
                return;
            }
            case 141: {
                this.k(c.f.h.I.h, this.a(a));
                this.g(c.f.h.I.K, a);
                return;
            }
            case 142: {
                this.k(c.f.h.I.K, this.a(a));
                this.g(c.f.h.I.L, a);
                return;
            }
            case 143: {
                this.k(c.f.h.I.K, this.a(a));
                this.g(c.f.h.I.B, a);
                return;
            }
            case 144: {
                this.k(c.f.h.I.K, this.a(a));
                this.g(c.f.h.I.h, a);
                return;
            }
            case 145:
            case 146:
            case 147: {
                this.k(c.f.h.I.L, a.k());
                return;
            }
            case 148: {
                this.k(c.f.h.I.B, this.a(a));
                this.k(c.f.h.I.B, this.a(a));
                a.k(c.f.h.I.L);
                return;
            }
            case 149:
            case 150: {
                this.k(c.f.h.I.h, this.a(a));
                this.k(c.f.h.I.h, this.a(a));
                a.k(c.f.h.I.L);
                return;
            }
            case 151:
            case 152: {
                this.k(c.f.h.I.K, this.a(a));
                this.k(c.f.h.I.K, this.a(a));
                a.k(c.f.h.I.L);
                return;
            }
            case 153:
            case 154:
            case 155:
            case 156:
            case 157:
            case 158: {
                this.k(c.f.h.I.L, this.a(a));
                return;
            }
            case 159:
            case 160:
            case 161:
            case 162:
            case 163:
            case 164: {
                this.k(c.f.h.I.L, this.a(a));
                this.k(c.f.h.I.L, this.a(a));
                return;
            }
            case 165:
            case 166: {
                this.k(c.f.h.I.H, this.a(a));
                this.k(c.f.h.I.H, this.a(a));
                return;
            }
            case 167: {
                return;
            }
            case 168: {
                a.k(c.f.h.I.l);
                return;
            }
            case 169: {
                this.k(c.f.h.I.l, a.k(a.I(a + 1)));
                return;
            }
            case 170:
            case 171:
            case 172: {
                this.k(c.f.h.I.L, this.a(a));
                return;
            }
            case 173: {
                this.k(c.f.h.I.B, this.a(a));
                return;
            }
            case 174: {
                this.k(c.f.h.I.h, this.a(a));
                return;
            }
            case 175: {
                this.k(c.f.h.I.K, this.a(a));
                return;
            }
            case 176: {
                try {
                    this.k(c.f.h.I.k(c.f.aa.a(a.a(), this.l)), this.a(a));
                }
                catch (final ca ca) {
                    throw new RuntimeException(ca);
                }
            }
            case 177: {
                return;
            }
            case 178: {
                this.a(i, a.b(a + 1), a);
                return;
            }
            case 179: {
                this.g(i, a.b(a + 1), a);
                return;
            }
            case 180: {
                this.a(i, a.b(a + 1), a);
                return;
            }
            case 181: {
                this.g(i, a.b(a + 1), a);
                return;
            }
            case 182:
            case 183:
            case 184: {
                this.k(i, a.b(a + 1), a);
                return;
            }
            case 185: {
                this.b(i, a.b(a + 1), a);
                return;
            }
            case 186: {
                this.C(i, a.b(a + 1), a);
                return;
            }
            case 187: {
                a.k(this.b(this.A.l(a.b(a + 1))));
                return;
            }
            case 188: {
                this.a(a, a, a);
                return;
            }
            case 189: {
                this.k(a, a, a);
                return;
            }
            case 190: {
                final I a11;
                if (!(a11 = this.a(a)).b() && a11 != c.f.h.I.C) {
                    throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a("S\u0016`\u0005kD~\u0001|\u0003f\f2\u0014s\u0017a\u0001vDsD|\u000b|Is\u0016`\u0005kDI\u0014}\u00172Y2"))))).append(a).append(c.h.E.g(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("U\u0007("))))).append(a11).toString());
                }
                a.k(c.f.h.I.L);
                return;
            }
            case 191: {
                this.k(this.G, this.a(a));
                return;
            }
            case 192: {
                this.k(c.f.h.I.H, this.a(a));
                a.k(this.a(this.A.H(a.b(a + 1))));
                return;
            }
            case 193: {
                this.k(c.f.h.I.H, this.a(a));
                a.k(c.f.h.I.L);
                return;
            }
            case 194:
            case 195: {
                this.k(c.f.h.I.H, this.a(a));
                return;
            }
            case 196: {
                this.k(a, a, a, a);
                return;
            }
            case 197: {
                this.k(a, a, a);
                return;
            }
            case 198:
            case 199: {
                this.k(c.f.h.I.H, this.a(a));
                return;
            }
            case 200: {
                return;
            }
            case 201: {
                a.k(c.f.h.I.l);
                break;
            }
        }
    }
    
    private /* synthetic */ I k(final String a) throws La {
        f a2;
        try {
            a2 = c.f.aa.a(a, this.l);
        }
        catch (final ca ca) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(c.p.c.J.a("x$N'_kU$Ok]\"U/\u001b(W*H8\u001b\"Uk_.H(I\"K?T9\u001b\u0010K$Hk\u0006k"))))).append(this.V).append(c.h.E.g(TA.a(c.ea.b(ru.excalibur.launcher.p.g.a("\fXq"))))).append(ca.getMessage()).toString());
        }
        if (a2 == null) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(c.p.c.J.a("\bT>W/\u001b%T?\u001b$Y?Z\"UkI.O>I%\u001b?B;^k]$Ik_.H(I\"K?T9\u001b\u0010K$Hk\u0006k"))))).append(this.V).append(c.h.E.g(TA.a(c.ea.b(ru.excalibur.launcher.p.g.a("\fXq"))))).append(a).toString());
        }
        return c.f.h.I.k(a2);
    }
    
    private /* synthetic */ void a(final int a, final int a, final K a) throws La {
        final I k = this.k(this.a(this.A.d(a)));
        if (a == 180) {
            this.k(this.b(this.A.B(a)), this.a(a));
        }
        this.g(k, a);
    }
    
    public C(final y a2, final la a) {
        final y l = a2;
        this.A = a;
        this.l = l;
        try {
            final String a3 = TA.a(c.ea.b(c.p.c.J.a("F:Z:\u00027M5Kux3^4[:N7I")));
            final String a4 = ru.excalibur.launcher.p.c.a(c.q.g(ru.excalibur.launcher.p.g.a("\\c@c\u0018nWlQ,unWqE")));
            this.J = this.g("java.lang.String");
            this.H = this.g(c.h.E.g(a4));
            this.G = this.g(c.h.M.a(a3));
        }
        catch (final Exception a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    private /* synthetic */ I[] k(String a) throws La {
        f[] k;
        f[] array;
        try {
            array = (k = c.f.aa.k(a, this.l));
        }
        catch (final ca ca) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a("'}\u0011~\u00002\n}\u00102\u0002{\nvDq\bs\u0017aD{\n2\u0000w\u0017q\u0016{\u0014f\u000b`DI\u0014}\u00172Y2"))))).append(this.V).append(c.h.E.g(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("U\u0007("))))).append(ca.getMessage()).toString());
        }
        if (k == null) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.ea.b(c.p.c.J.a("'}\u0011~\u00002\n}\u00102\u000bp\u0010s\r|Db\u0005`\u0005\u007f\u0001f\u0001`\u00172\u0002}\u00162\u0000w\u0017q\u0016{\u0014f\u000b`DI\u0014}\u00172Y2"))))).append(this.V).append(c.h.E.g(TA.a(c.q.g(ru.excalibur.launcher.p.g.a("U\u0007("))))).append(a).toString());
        }
        final I[] array2 = new I[array.length];
        String s = a = (String)0;
        I[] array3 = array2;
        while (s < array3.length) {
            final I[] array4 = array2;
            final f[] array5 = array;
            final String s2 = a++;
            array4[s2] = c.f.h.I.k(array5[s2]);
            s = a;
            array3 = array2;
        }
        return array2;
    }
    
    private /* synthetic */ void a(final I a, K a) throws La {
        final I a2 = this.a(a);
        final K k = a;
        a = (K)k.a();
        final I a3;
        if ((a3 = k.a()) == c.f.h.I.C) {
            this.k(c.f.h.I.L, (I)a);
            return;
        }
        final I i;
        if ((i = a3.k()) == null) {
            throw new La(new StringBuilder().insert(0, c.h.M.a(ru.excalibur.launcher.p.c.a(c.q.g(c.p.c.J.a("\u0005T?\u001b*UkZ9I*Bj\u001b\u0010K$Hk\u0006k"))))).append(this.V).append(c.h.E.g(TA.a(c.ea.b(ru.excalibur.launcher.p.g.a("\fXq"))))).append(i).toString());
        }
        final I j = this.k(i);
        this.k(a, j);
        this.k(c.f.h.I.L, (I)a);
        if (a == c.f.h.I.H) {
            this.k(a, a2);
            return;
        }
        this.k(j, a2);
    }
    
    private /* synthetic */ void k(int a, final int a, final K a) throws La {
        final String g;
        final I[] k;
        int length;
        int i = length = (k = this.k(g = this.A.g(a))).length;
        while (i > 0) {
            this.k(this.k(k[--length]), this.a(a));
            i = length;
        }
        if (a != 184) {
            this.k((I)(a = (int)this.b(this.A.G(a))), this.a(a));
        }
        if ((a = (int)this.k(g)) != c.f.h.I.f) {
            this.g(this.k((I)a), a);
        }
    }
    
    private /* synthetic */ void k(final I a, final K a) throws La {
        final I a2 = this.a(a);
        final I a3 = this.a(a);
        this.k(a, a2);
        this.k(a, a3);
        this.g(a3, a);
    }
    
    private /* synthetic */ I k(final I a) {
        if (a == c.f.h.I.a || a == c.f.h.I.M || a == c.f.h.I.g || a == c.f.h.I.E) {
            return c.f.h.I.L;
        }
        return a;
    }
}
