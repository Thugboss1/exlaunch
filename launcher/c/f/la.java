// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.OutputStream;
import c.f.h.m;
import c.p.f.i;
import ru.excalibur.launcher.d.K;
import c.p.h.L;
import java.io.PrintWriter;
import java.io.DataOutputStream;
import java.util.Map;
import java.util.HashSet;
import java.util.Set;
import java.io.IOException;
import java.io.DataInputStream;
import c.f;
import java.util.HashMap;

public final class la
{
    public static final int w = 9;
    int s;
    public static final int i = 3;
    public static final int c = 18;
    public static final int I = 5;
    HashMap F;
    public static final int b = 6;
    public static final int m = 11;
    public static final int e = 9;
    public static final int d = 3;
    public static final int j = 16;
    public static final int g = 8;
    int C;
    public static final int L = 15;
    public static final int h = 1;
    public static final int M = 5;
    public static final int f = 12;
    public static final f E;
    public static final int K = 7;
    public static final int D = 8;
    public static final int B = 4;
    public static final int a = 7;
    public static final int k = 4;
    public static final int G = 6;
    public static final int J = 10;
    public static final int l = 1;
    public static final int A = 2;
    ma H;
    
    public int j(final int a) {
        return ((sa)this.k(a)).A;
    }
    
    public String M(int a) {
        a = (int)this.k(a);
        return this.a(((ub)a).l);
    }
    
    public int i(final int a) {
        return ((ha)this.k(a)).A;
    }
    
    public int F(final int a) {
        return ((a)this.k(a)).A;
    }
    
    public String B(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        return this.l(((HA)a).A);
    }
    
    g k(final int a) {
        return this.H.k(a);
    }
    
    public String H(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        if (((String)(a = (int)this.a(((ua)a).l))).charAt(0) == '[') {
            return (String)a;
        }
        return aa.G((String)a);
    }
    
    public int g(String a) {
        a = (String)this.a(aa.C(a));
        return this.k(new ua((int)a, this.C));
    }
    
    public la(final DataInputStream a) throws IOException {
        final int s = 0;
        final HashMap f = null;
        this.F = f;
        this.s = s;
        this.k(a);
    }
    
    public String E(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        if ((a = (int)this.k(((HA)a).l)) == null) {
            return null;
        }
        return this.a(((ha)a).J);
    }
    
    public int k(double a) {
        if ((a = this.k(new pd(a, this.C))) == this.C - 1) {
            this.a();
        }
        return (int)a;
    }
    
    public int l(final int a, final int a) {
        return this.k(new ha(a, a, this.C));
    }
    
    public String d(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        if ((a = (int)this.k(((HA)a).l)) == null) {
            return null;
        }
        return this.a(((ha)a).A);
    }
    
    public String G(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        return this.l(((a)a).A);
    }
    
    public int C(final int a, final int a) {
        return this.k(new iC(a, a, this.C));
    }
    
    private /* synthetic */ int a(final g a) {
        this.H.k(a);
        return this.C++;
    }
    
    public String D(int a) {
        a = (int)this.k(a);
        return this.l(((a)a).A);
    }
    
    public int J(final int a) {
        return ((iC)this.k(a)).l;
    }
    
    public int a(final String a) {
        return this.k(new ba(a, this.C));
    }
    
    public String I(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        if ((a = (int)this.k(((a)a).l)) == null) {
            return null;
        }
        return this.a(((ha)a).A);
    }
    
    public Set k() {
        final HashSet set = new HashSet();
        final ma h = this.H;
        final int c = this.C;
        int a;
        int i = a = 1;
        int n = c;
        while (i < n) {
            final String k;
            if ((k = h.k(a).k(this)) != null) {
                set.add(k);
            }
            i = ++a;
            n = c;
        }
        return set;
    }
    
    public int k(final int a, final la a, final Map a) {
        if (a == 0) {
            return 0;
        }
        return this.k(a).k(this, a, a);
    }
    
    public void k(final String a, final String a) {
        final ma h = this.H;
        final int c = this.C;
        int a2;
        int i = a2 = 1;
        int n = c;
        while (i < n) {
            final g k = h.k(a2);
            ++a2;
            k.k(this, a, a, this.F);
            i = a2;
            n = c;
        }
    }
    
    public int h(final int a) {
        return ((a)this.k(a)).A;
    }
    
    public int M(final int a) {
        return ((iC)this.k(a)).A;
    }
    
    public String l(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        return aa.g(this.a(((ua)a).l));
    }
    
    public int B(final int a) {
        return ((a)this.k(a)).A;
    }
    
    private /* synthetic */ int k(final g a) {
        if (this.F == null) {
            this.F = k(this.H);
        }
        final g g;
        if ((g = this.F.get(a)) != null) {
            return g.H;
        }
        this.H.k(a);
        this.F.put(a, a);
        return this.C++;
    }
    
    public int k(final f a) {
        if (a == la.E) {
            return this.s;
        }
        if (!a.g()) {
            return this.g(a.k());
        }
        return this.g(aa.k(a));
    }
    
    public int k(final String a, final String a) {
        return this.l(this.a(a), this.a(a));
    }
    
    public void k(final DataOutputStream a) throws IOException {
        a.writeShort(this.C);
        final ma h = this.H;
        final int c = this.C;
        int a2;
        int i = a2 = 1;
        int n = c;
        while (i < n) {
            h.k(a2).k(a);
            i = ++a2;
            n = c;
        }
    }
    
    public int H(final int a) {
        return ((V)this.k(a)).A;
    }
    
    public int E(final int a) {
        return ((a)this.k(a)).l;
    }
    
    public int b(final int a, final int a) {
        return this.k(new sa(a, a, this.C));
    }
    
    public la(final String a) {
        final g a2 = null;
        final int c = 0;
        final HashMap f = null;
        this.H = new ma();
        this.F = f;
        this.C = c;
        this.a(a2);
        this.s = this.g(a);
    }
    
    public int d(final int a) {
        return ((ha)this.k(a)).J;
    }
    
    static {
        E = null;
    }
    
    public int k(final String a, final int a) {
        return this.k(a, "<init>", a);
    }
    
    public int g(final int a, final int a) {
        return this.k(new Ma(a, a, this.C));
    }
    
    public double k(final int a) {
        return ((pd)this.k(a)).H;
    }
    
    public int g(final int a, String a, final String a) {
        a = (String)this.k(a, a);
        return this.a(a, (int)a);
    }
    
    public int G(final int a) {
        return ((a)this.k(a)).l;
    }
    
    public int k(final float a) {
        return this.k(new FC(a, this.C));
    }
    
    public float k(final int a) {
        return ((FC)this.k(a)).l;
    }
    
    public int D(final int a) {
        return ((HC)this.k(a)).A;
    }
    
    public int I(final int a) {
        return this.k(new V(a, this.C));
    }
    
    public String C(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        if ((a = (int)this.k(((a)a).l)) == null) {
            return null;
        }
        return this.a(((ha)a).J);
    }
    
    public int l(final int a) {
        return this.k(a).k();
    }
    
    public String b(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        if ((a = (int)this.k(((iC)a).l)) == null) {
            return null;
        }
        return this.a(((ha)a).A);
    }
    
    public int a(final int a, final int a) {
        return this.k(new l(a, a, this.C));
    }
    
    public int a(final int a, String a, final String a) {
        a = (String)this.k(a, a);
        return this.k(a, (int)a);
    }
    
    public int k(String a) {
        a = (String)this.a(a);
        return this.k(new ub((int)a, this.C));
    }
    
    public long k(final int a) {
        return ((Wa)this.k(a)).l;
    }
    
    public int C(final int a) {
        return ((a)this.k(a)).l;
    }
    
    public int k(final int a, final int a) {
        return this.k(new HA(a, a, this.C));
    }
    
    public String g(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        if ((a = (int)this.k(((a)a).l)) == null) {
            return null;
        }
        return this.a(((ha)a).A);
    }
    
    public String a(final int a) {
        return ((ba)this.k(a)).H;
    }
    
    public int g() {
        return this.s;
    }
    
    private static /* synthetic */ HashMap k(final ma a) {
        final HashMap hashMap = new HashMap();
        int n = 1;
        ma ma = a;
        int a2 = n;
        while (true) {
            final g k = ma.k(a2);
            ++n;
            final g g = k;
            if (k == null) {
                break;
            }
            final HashMap hashMap2 = hashMap;
            final g g2 = g;
            hashMap2.put(g2, g2);
            ma = a;
            a2 = n;
        }
        return hashMap;
    }
    
    public int k(final int a, String a, final String a) {
        a = (String)this.k(a, a);
        return this.g(a, (int)a);
    }
    
    public Object k(final int a) {
        final g k = this.k(a);
        if (k instanceof ub) {
            return this.M(a);
        }
        if (k instanceof FC) {
            return new Float(this.k(a));
        }
        if (k instanceof HC) {
            return new Integer(this.D(a));
        }
        if (k instanceof Wa) {
            return new Long(this.k(a));
        }
        if (k instanceof pd) {
            return new Double(this.k(a));
        }
        return null;
    }
    
    public int k(String a, final String a, int a) {
        a = (int)this.k(a);
        if (this.l(((a)a).A).equals(a)) {
            a = (String)this.k(((a)a).l);
            if (this.a(((ha)a).J).equals(a)) {
                return ((ha)a).A;
            }
        }
        return 0;
    }
    
    int a() {
        return this.a(new P(this.C));
    }
    
    public String k(final String a, final String a, int a) {
        a = (int)this.k(a);
        final ha ha = (ha)this.k(((a)a).l);
        if (this.a(ha.J).equals(a) && this.a(ha.A).equals(a)) {
            return this.l(((a)a).A);
        }
        return null;
    }
    
    public void k(final PrintWriter a) {
        final int c = this.C;
        int a2;
        int i = a2 = 1;
        int n = c;
        while (i < n) {
            final String k = c.p.f.i.k(ru.excalibur.launcher.d.K.k(c.p.h.L.b("{")));
            a.print(a2);
            a.print(c.f.K.k(k));
            this.H.k(a2).k(a);
            i = ++a2;
            n = c;
        }
    }
    
    public int b(final int a) {
        return ((sa)this.k(a)).l;
    }
    
    public int k(long a) {
        if ((a = this.k(new Wa(a, this.C))) == this.C - 1) {
            this.a();
        }
        return (int)a;
    }
    
    public int k() {
        return this.C;
    }
    
    public int g(final int a) {
        return ((HA)this.k(a)).A;
    }
    
    public int a(final int a) {
        return ((HA)this.k(a)).l;
    }
    
    private /* synthetic */ void k(final DataInputStream a) throws IOException {
        int unsignedShort = a.readUnsignedShort();
        final g a2 = null;
        final int c = 0;
        this.H = new ma(unsignedShort);
        this.C = c;
        this.a(a2);
        while (--unsignedShort > 0) {
            final int k;
            if ((k = this.k(a)) == 5 || k == 6) {
                this.a();
                --unsignedShort;
            }
        }
    }
    
    public int k(final int a) {
        return this.k(new HC(a, this.C));
    }
    
    public void k(final Map a) {
        final ma h = this.H;
        final int c = this.C;
        int n;
        int i = n = 1;
        int n2 = c;
        while (i < n2) {
            h.k(n++).k(this, a, this.F);
            i = n;
            n2 = c;
        }
    }
    
    void k(final int a) {
        this.s = a;
    }
    
    void a() {
        this.F = null;
    }
    
    private /* synthetic */ int k(final DataInputStream a) throws IOException {
        final int unsignedByte;
        la la = null;
        la.a(switch (unsignedByte = a.readUnsignedByte()) {
            case 1 -> {
                final ba ba = new ba(a, this.C);
                la = this;
                yield ba;
            }
            case 3 -> {
                final HC hc = new HC(a, this.C);
                la = this;
                yield hc;
            }
            case 4 -> {
                final FC fc = new FC(a, this.C);
                la = this;
                yield fc;
            }
            case 5 -> {
                final Wa wa = new Wa(a, this.C);
                la = this;
                yield wa;
            }
            case 6 -> {
                final pd pd = new pd(a, this.C);
                la = this;
                yield pd;
            }
            case 7 -> {
                final ua ua = new ua(a, this.C);
                la = this;
                yield ua;
            }
            case 8 -> {
                final ub ub = new ub(a, this.C);
                la = this;
                yield ub;
            }
            case 9 -> {
                final HA ha = new HA(a, this.C);
                la = this;
                yield ha;
            }
            case 10 -> {
                final l l = new l(a, this.C);
                la = this;
                yield l;
            }
            case 11 -> {
                final Ma ma = new Ma(a, this.C);
                la = this;
                yield ma;
            }
            case 12 -> {
                final ha ha2 = new ha(a, this.C);
                la = this;
                yield ha2;
            }
            case 15 -> {
                final sa sa = new sa(a, this.C);
                la = this;
                yield sa;
            }
            case 16 -> {
                final V v = new V(a, this.C);
                la = this;
                yield v;
            }
            case 18 -> {
                final iC ic = new iC(a, this.C);
                la = this;
                yield ic;
            }
            default -> throw new IOException(new StringBuilder().insert(0, c.p.f.i.a(ru.excalibur.launcher.d.g.k(c.f.h.m.b(Ua.RA.a("T\u0014K\u001bQ\u0013YZ^\u0015S\tI\u001bS\u000e\u001d\u000eD\nX@\u001d"))))).append(unsignedByte).append(c.f.K.k(c.p.f.i.k(ru.excalibur.launcher.d.K.k(c.p.h.L.b("\b:\\{"))))).append(this.C).toString());
        });
        return unsignedByte;
    }
    
    public void k() {
        this.k(new PrintWriter(System.out, true));
    }
    
    public String k(int a) {
        if ((a = (int)this.k(a)) == null) {
            return null;
        }
        if ((a = (int)this.k(((a)a).l)) == null) {
            return null;
        }
        return this.a(((ha)a).J);
    }
    
    public String k() {
        return this.l(this.s);
    }
}
