// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.Yc;
import c.f.ra;
import c.f.dC;
import c.f.A;
import c.f.Ja;
import c.f.mb;
import c.f.Q;
import c.f.ja;
import c.h.m;
import c.f.c;
import c.f.Ua;
import ru.excalibur.launcher.d.G;
import c.f.c.K;
import c.f.Oa;
import c.f.la;
import c.f.La;
import java.util.Map;
import c.f.Sa;
import c.f.aa;
import c.p.c.b;
import ru.excalibur.launcher.d.c.L;
import c.a.H;
import c.f.Oc;
import c.f.U;

public abstract class a extends g
{
    protected U H;
    
    Object[][] k(final boolean a) throws ClassNotFoundException {
        final U k;
        return h.k(a, this.k().k(), (Oc)(k = this.k()).k("RuntimeInvisibleParameterAnnotations"), (Oc)k.k("RuntimeVisibleParameterAnnotations"), k);
    }
    
    public int k(final int a, final String a) throws M {
        return this.k(a, true, a);
    }
    
    @Override
    public String g() {
        return this.H.a();
    }
    
    public void a(final String a, final f a) throws M {
        this.k(a, a, ru.excalibur.launcher.p.g.k(b.g(L.k(c.a.H.b("s\u0013")))));
    }
    
    @Override
    public f[] a() throws ca {
        return aa.k(this.H.a(), this.A.k());
    }
    
    @Override
    public Object[] k() throws ClassNotFoundException {
        return this.k(false);
    }
    
    @Override
    public int k() {
        return Sa.l(this.H.k());
    }
    
    @Override
    public void k(final int a) {
        this.A.I();
        this.H.k(Sa.k(a));
    }
    
    void k(a a, final boolean a, n a) throws M {
        final f a2 = this.A;
        final a a3 = a;
        a = (a)a3.H;
        final f k = a3.k();
        final la a4 = a2.k().a();
        (a = new n(a)).a(k.k(), a2.k());
        try {
            boolean b = false;
            final f g = k.g();
            final f g2 = a2.g();
            String i = null;
            a a5 = null;
            Label_0140: {
                if (g != null && g2 != null) {
                    final String j = g.k();
                    i = g2.k();
                    if (!j.equals(i)) {
                        if (j.equals("java.lang.Object")) {
                            b = true;
                            a5 = this;
                            break Label_0140;
                        }
                        a.k(j, i);
                    }
                }
                a5 = this;
            }
            a5.H = new U(a4, ((U)a).k(), (U)a, a);
            if (a && b) {
                this.H.a(i);
            }
        }
        catch (final ca a6) {
            throw new M(a6);
        }
        catch (final La a7) {
            throw new M(a7);
        }
    }
    
    public U a() {
        this.A.I();
        return this.H;
    }
    
    @Override
    public boolean k(final String a) {
        final U k = this.k();
        return h.k(a, this.k().k(), (Oa)k.k("RuntimeInvisibleAnnotations"), (Oa)k.k("RuntimeVisibleAnnotations"));
    }
    
    public void C(final String a) throws M {
        this.a(a, true);
    }
    
    public void b(String a) throws M {
        final f a2;
        final f f = a2 = this.A;
        f.I();
        final y k = f.k();
        int n = 0;
        while (true) {
            final String string = new StringBuilder().insert(0, G.a(b.g(K.g(c.n.a("MItF}]6"))))).append(n++).toString();
            try {
                a2.a(string);
            }
            catch (final ca ca) {
                k.k(a, this.A.k(), string);
                try {
                    final f b = k.b("c.k.g");
                    a = (String)new N(b, string, a2);
                    final f f2 = a2;
                    final String a3 = a;
                    ((N)a3).k(9);
                    f2.k((N)a3, N.A.a(b));
                    this.a(string + ru.excalibur.launcher.p.g.k(ru.excalibur.launcher.p.g.g(L.k(c.a.H.b("\u001fs_bTd\u0019?\n")))), false);
                    this.k(new StringBuilder().insert(0, string).append(G.a(c.p.c.b.g(K.g(c.n.a("\u0004wR{^:\u0003)"))))).toString(), true);
                }
                catch (final ca a4) {
                    throw new M(a4);
                }
            }
        }
    }
    
    private /* synthetic */ void k(final Ua a, int a, int a) throws La {
        final int n = a;
        final int a2 = 0;
        a.a(a);
        a.b(a2, a);
        a = ((n + 2 - a > 32767) ? 1 : 0);
        final int a3 = (a != 0) ? 4 : 2;
        final Object k;
        final Object object = k = a.k(a, a3, (boolean)(0 != 0));
        a = object.H + object.A - a3;
        final int n2 = a.g() - a;
        if (a != 0) {
            final int a4 = n2;
            a.b(200, a);
            a.k(a4, a + 1);
            return;
        }
        if (n2 <= 32767) {
            final int a5 = n2;
            a.b(167, a);
            a.a(a5, a + 1);
            return;
        }
        if (k.A < 4) {
            final Object i = a.k(k.H, 2, false);
            a = i.H + i.A + k.A - 4;
        }
        a.b(200, a);
        a.k(a.g() - a, a + 1);
    }
    
    public void g(final String a) throws M {
        this.k(a, false);
    }
    
    public void k(final H a) throws M {
        if (this.A.b()) {
            this.A.I();
        }
        if (a.k(this.A, this.H)) {
            this.A.I();
        }
    }
    
    @Override
    public void k(final String a, final byte[] a) {
        this.A.I();
        this.H.k(new c(this.H.k(), a, a));
    }
    
    public abstract boolean k();
    
    protected a(final f a, final U a) {
        super(a);
        this.H = a;
    }
    
    public abstract String b();
    
    public void k(String a, final String a, final String a) throws M {
        final f a2;
        (a2 = this.A).I();
        try {
            final m m = new m(a2);
            if (a != null) {
                m.k(a, a);
            }
            a = (String)m.k(this, a);
            this.H.k(((mb)a).k());
            this.H.k(this.H.k() & 0xFFFFFBFF);
            this.H.k(a2.k(), a2.k());
            this.A.b();
        }
        catch (final c.h.M a3) {
            throw new M(a3);
        }
        catch (final La a4) {
            throw new M(a4);
        }
    }
    
    public void a(final f a2) throws M {
        this.A.I();
        final String a3 = this.H.a();
        final String k = aa.k(a2, a3);
        final int n = c.La.l(this.k()) ? 0 : 1;
        try {
            this.k(n + aa.g(a3), a2, a3);
        }
        catch (final La a2) {
            throw new M((Throwable)a2);
        }
        this.H.k(k);
    }
    
    public void k(final String a, f a) throws M {
        this.A.I();
        final la k = this.H.k();
        final c.f.ca i;
        if ((i = this.H.k()) == null) {
            throw new M(G.a(ru.excalibur.launcher.p.g.g(K.g(c.a.H.b("v\u00148\u0016}\u000fp\u0014|[z\u0014|\u0002")))));
        }
        ja ja;
        if ((ja = (ja)i.k("LocalVariableTable")) == null) {
            ja = new ja(k);
            i.k().add(ja);
        }
        final c.f.ca ca = i;
        final f a2 = a;
        a = (f)i.b();
        final String a3 = aa.a(a2);
        final f f = a;
        final String a4 = a3;
        ja.k(0, i.g(), k.a(a), k.a(a3), (int)a);
        ca.k((int)(f + aa.k(a4)));
    }
    
    @Override
    protected void k(final StringBuffer a) {
        a.append(' ');
        a.append(this.a());
        a.append(' ');
        a.append(this.H.a());
    }
    
    public void k(final f[] a) throws ca {
        this.A.I();
        if (a == null || a.length == 0) {
            this.H.a();
            return;
        }
        final String[] a2 = new String[a.length];
        int n;
        int i = n = 0;
        f[] array = a;
        while (i < array.length) {
            final String[] array2 = a2;
            final int n2 = n++;
            array2[n2] = a[n2].k();
            i = n;
            array = a;
        }
        Q k;
        if ((k = this.H.k()) == null) {
            k = new Q(this.H.k());
            this.H.k(k);
        }
        k.k(a2);
    }
    
    public U k() {
        return this.H;
    }
    
    @Override
    public Object[] a() {
        try {
            return this.k(true);
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(G.a(b.g(K.g(n.a("\u007f|OjZwIfOv\nwRqOb^{E|")))), ex);
        }
    }
    
    public void k(String a2, final f a, String a) throws M {
        final f a3;
        (a3 = this.A).I();
        final la k = this.H.k();
        final c.f.ca j;
        final Ua i = (j = this.H.k()).k();
        final mb a4;
        (a4 = new mb(k, j.a(), j.b())).f(1);
        final m m = new m(a4, a3);
        try {
            m.k(this.a(), c.La.l(this.k()));
            final m l = m;
            final String a5 = a2;
            final mb mb = a4;
            mb.l((int)(a2 = (String)m.k(a, a)));
            l.k(a5);
            a = (String)a4.g();
            final int l2 = mb.l();
            if (a > j.a()) {
                j.a((int)a);
            }
            if (l2 > j.b()) {
                j.k(l2);
            }
            final Ua ua = i;
            final c.f.ca ca = j;
            final Ua ua2 = i;
            final mb mb2 = a4;
            a = (String)i.a();
            final int g = ua2.g(mb2.a());
            final Ja k2 = ca.k();
            final int k3 = this.k(j);
            final String s = a;
            k2.k(k3, (int)s, (int)s, k.k(a));
            ua.a(mb2.k(), g);
            this.H.k(a3.k(), a3.k());
        }
        catch (final ca a2) {
            throw new M((ca)a2);
        }
        catch (final c.h.M a2) {
            throw new M((c.h.M)a2);
        }
        catch (final La a2) {
            throw new M((Throwable)a2);
        }
    }
    
    private /* synthetic */ int k(boolean a, final mb a, f a, final int a, final m a, final String a) throws c.h.M {
        if (!a) {
            return 0;
        }
        a = (a.l() != 0);
        a.C(1);
        final int b = a.b();
        a.l(a ? 1 : 0);
        m m;
        String a2;
        if (a.k()) {
            if ((a = (f)((ba)a).k()) == 68) {
                a.k(0.0);
                a.A(a);
                m = a;
                a2 = a;
            }
            else if (a == 70) {
                a.k(0.0f);
                a.I(a);
                m = a;
                a2 = a;
            }
            else if (a == 74) {
                a.a(0L);
                a.L(a);
                m = a;
                a2 = a;
            }
            else if (a == 86) {
                a.E(1);
                a.l(a);
                m = a;
                a2 = a;
            }
            else {
                a.K(0);
                a.b(a);
                m = a;
                a2 = a;
            }
        }
        else {
            a.E(1);
            a.l(a);
            m = a;
            a2 = a;
        }
        m.k(a2);
        final int a3 = 191;
        a.h(a ? 1 : 0);
        a.E(a3);
        return a.b() - b;
    }
    
    private /* synthetic */ void a(String a, final boolean a) throws M {
        final f a2;
        (a2 = this.A).I();
        final c.f.ca k;
        if ((k = this.H.k()) == null) {
            throw new M(ru.excalibur.launcher.p.g.k(ru.excalibur.launcher.p.g.g(L.k(c.a.H.b("x^6\\sE~^r\u0011t^rH")))));
        }
        final Ua i = k.k();
        final m m = new m(a2);
        try {
            m.a(k, m.k(this.a(), c.La.l(this.k())));
            m.k(k, 0);
            final String a3 = a;
            final m j = m;
            j.k(this.a());
            j.k(a3);
            final mb mb = (mb)(a = (String)j.k());
            final int g = mb.g();
            final int l = mb.l();
            if (g > k.a()) {
                k.a(g);
            }
            if (l > k.b()) {
                k.k(l);
            }
            final Ua ua = i;
            final String s = a;
            a = (String)ua.k(((mb)s).a());
            ua.k(((mb)s).k(), (int)a);
            if (a) {
                this.H.k(a2.k(), a2.k());
            }
        }
        catch (final ca a4) {
            throw new M(a4);
        }
        catch (final c.h.M a5) {
            throw new M(a5);
        }
        catch (final La a6) {
            throw new M(a6);
        }
    }
    
    private /* synthetic */ void k(final int a, f a, String a) throws La {
        if ((a = (String)this.H.k()) != null) {
            int b = 1;
            char k = 'L';
            int i = 0;
            String s;
            int a2;
            int a3;
            if (a.k()) {
                final ba ba = (ba)a;
                s = a;
                final ba ba2 = ba;
                b = ba2.b();
                k = ba2.k();
                a2 = a;
                a3 = b;
            }
            else {
                i = this.H.k().k(a);
                s = a;
                a2 = a;
                a3 = b;
            }
            ((c.f.ca)s).k(a2, a3);
            final ja ja;
            if ((ja = (ja)((c.f.ca)a).k("LocalVariableTable")) != null) {
                ja.k(a, b);
            }
            if ((a = (f)((c.f.ca)a).k("LocalVariableTypeTable")) != null) {
                ((ja)a).k(a, b);
            }
            if ((a = (f)((c.f.ca)a).k("StackMapTable")) != null) {
                ((A)a).k(a, c.f.A.k(k), i);
            }
            if ((a = (f)((c.f.ca)a).k("StackMap")) != null) {
                ((Yc)a).k(a, c.f.A.k(k), i);
            }
        }
    }
    
    @Override
    public Object[][] a() throws ClassNotFoundException {
        return this.k(false);
    }
    
    private /* synthetic */ Object[] k(final boolean a) throws ClassNotFoundException {
        final U k = this.k();
        return h.k(a, this.k().k(), (Oa)k.k("RuntimeInvisibleAnnotations"), (Oa)k.k("RuntimeVisibleAnnotations"));
    }
    
    public void k(final String a, boolean a) throws M {
        final f a2;
        (a2 = this.A).I();
        final la k = this.H.k();
        final c.f.ca i;
        if ((i = this.H.k()) == null) {
            throw new M(ru.excalibur.launcher.p.g.k(ru.excalibur.launcher.p.g.g(L.k(n.a("\u000bpEr\u0000k\rp\u0001?\u0007p\u0001f")))));
        }
        final c.f.ca ca = i;
        final Ua j = ca.k();
        final mb mb;
        (mb = new mb(k, 0, ca.b() + 1)).f(i.a() + 1);
        final m m = new m(mb, a2);
        try {
            m.a(i, m.k(this.a(), c.La.l(this.k())));
            final f a3 = this.a();
            final c.f.ca a4 = i;
            final m l = m;
            final int k2 = l.k(a3, true);
            l.k(a4, 0);
            final Ua ua = j;
            int k3 = this.k(a, mb, a3, k2, m, a);
            int a5 = ua.a();
            if (a) {
                final Ja k4 = i.k();
                final int k5 = this.k(i);
                final int n = a5;
                k4.k(k5, n, n, 0);
            }
            a = false;
            int a6 = 0;
            int n2 = 1;
            int n3 = 0;
        Label_0438:
            while (true) {
                Ua ua2 = j;
                while (ua2.k()) {
                    final int k6;
                    if ((k6 = j.k()) >= a5) {
                        n3 = n2;
                        break Label_0438;
                    }
                    final int i2;
                    if ((i2 = j.I(k6)) != 176 && i2 != 172 && i2 != 174 && i2 != 173 && i2 != 175 && i2 != 177) {
                        continue Label_0438;
                    }
                    if (n2 != 0) {
                        final mb a7 = mb;
                        a = (this.k(a7, m, a, k, a3, k2) != 0);
                        final Ua ua3 = j;
                        final int g = ua3.g(mb.a());
                        ua3.a(a7.k(), g);
                        k3 = (a6 = ua3.a() - (a ? 1 : 0)) - g;
                        n2 = (false ? 1 : 0);
                    }
                    this.k(j, a6, k6);
                    a5 = (a6 = (ua2 = j).a() - (a ? 1 : 0)) - k3;
                }
                n3 = n2;
                break;
            }
            if (n3 != 0) {
                final mb mb2 = mb;
                final Ua ua4 = j;
                ua4.a(mb2.k(), ua4.g(mb.a()));
            }
            final c.f.ca ca2 = i;
            final mb mb3 = mb;
            ca2.a(mb3.g());
            ca2.k(mb3.l());
            this.H.k(a2.k(), a2.k());
        }
        catch (final ca a8) {
            throw new M(a8);
        }
        catch (final c.h.M a9) {
            throw new M(a9);
        }
        catch (final La a10) {
            throw new M(a10);
        }
    }
    
    @Override
    public Object[][] k() {
        try {
            return this.k(true);
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(G.a(ru.excalibur.launcher.p.g.g(L.k(c.a.H.b("[*k<~!m0k .!v'k4z-a*")))), ex);
        }
    }
    
    public void k(final ea a) throws M {
        this.A.I();
        a.k(this.k(), this.H, this.H.k());
    }
    
    static void k(final f a, U a2, final f a, final U a, n a) throws M {
        a.I();
        (a = new n(a)).a(a.k(), a.k());
        U u = null;
        U u2 = null;
        Label_0080: {
            try {
                if ((a2 = (U)a2.k()) != null) {
                    a = (n)((c.f.ca)a2).k(a.k(), a);
                    a.k((c.f.ca)a);
                    u = a;
                    u2 = a;
                    break Label_0080;
                }
            }
            catch (final c.f.ca.Aa a2) {
                throw new M((Throwable)a2);
            }
            u = a;
            u2 = a;
        }
        u.k(u2.k() & 0xFFFFFBFF);
        a.b();
    }
    
    @Override
    public Object k(final Class a) throws ClassNotFoundException {
        final U k = this.k();
        return h.k(a, this.k().k(), (Oa)k.k("RuntimeInvisibleAnnotations"), (Oa)k.k("RuntimeVisibleAnnotations"));
    }
    
    int k(final c.f.ca a) throws M {
        return 0;
    }
    
    private /* synthetic */ int k(final mb a, final m a, final String a, la a, final f a, final int a) throws c.h.M {
        a = (la)a.b();
        if (a == f.J) {
            final int a2 = 177;
            a.E(1);
            a.l(a);
            a.k(a);
            a.E(a2);
            if (a.l() < 1) {
                final mb mb = a;
                a.g(1);
                return (int)(mb.b() - a);
            }
        }
        else {
            a.k(a, a);
            a.k(a);
            a.a(a, a);
            if (a.k()) {
                a.E(((ba)a).a());
                final mb mb = a;
                return (int)(mb.b() - a);
            }
            a.E(176);
        }
        final mb mb = a;
        return (int)(mb.b() - a);
    }
    
    f a() throws ca {
        return aa.a(this.H.a(), this.A.k());
    }
    
    public void a(final String a) throws M {
        final String s = null;
        this.k(a, s, s);
    }
    
    @Override
    public void k(final String a) {
        this.A.I();
        this.H.k(new dC(this.H.k(), a));
    }
    
    public void k(final f a2) throws M {
        this.A.I();
        final String a3 = this.H.a();
        final String a4 = aa.a(a2, a3);
        try {
            int a5;
            f a6;
            String a7;
            if (c.La.l(this.k())) {
                a5 = 0;
                a6 = a2;
                a7 = a3;
            }
            else {
                a5 = 1;
                a6 = a2;
                a7 = a3;
            }
            this.k(a5, a6, a7);
        }
        catch (final La a2) {
            throw new M((Throwable)a2);
        }
        this.H.k(a4);
    }
    
    @Override
    public byte[] k(String a) {
        if ((a = (String)this.H.k(a)) == null) {
            return null;
        }
        return ((c)a).k();
    }
    
    @Override
    public f[] k() throws ca {
        final Q k;
        String[] i;
        a a;
        if ((k = this.H.k()) == null) {
            i = null;
            a = this;
        }
        else {
            i = k.k();
            a = this;
        }
        return a.A.k().k(i);
    }
    
    @Override
    public String k() {
        final dC dc;
        if ((dc = (dC)this.H.k("Signature")) == null) {
            return null;
        }
        return dc.a();
    }
    
    public int k(int a, boolean a, String a2) throws M {
        final c.f.ca k;
        if ((k = this.H.k()) == null) {
            throw new M(ru.excalibur.launcher.p.g.k(b.g(K.g(n.a("\\\b\u0012\nW\u0013Z\bVGP\bV\u001e")))));
        }
        final ra ra;
        if ((ra = (ra)k.k("LineNumberTable")) == null) {
            throw new M(G.a(ru.excalibur.launcher.p.g.g(L.k(c.a.H.b("*adb-`!.*{)l!|dg*h+")))));
        }
        final Object i = ra.k(a);
        a = i.H;
        final int a3 = i.A;
        if (!a) {
            return a;
        }
        a = (boolean)this.A;
        final c.f.ca ca = k;
        ((f)a).I();
        final Ua j = ca.k();
        final m m = new m((f)a);
        try {
            m.k(k, a3);
            m.k(this.a(), c.La.l(this.k()));
            final String a4 = a2;
            final m l = m;
            l.k(k.b());
            l.k(a4);
            a2 = (String)l.k();
            final c.f.ca ca2 = k;
            final String s = a2;
            final int l2 = ((mb)s).l();
            final int g = ((mb)s).g();
            ca2.k(l2);
            if (g > k.a()) {
                k.a(g);
            }
            final Ua ua = j;
            final int a5 = a3;
            final String s2 = a2;
            ua.k(((mb)s2).k(), ua.k(a5, ((mb)s2).a()));
            this.H.k(((f)a).k(), ((f)a).k());
            return a;
        }
        catch (final ca a2) {
            throw new M((ca)a2);
        }
        catch (final c.h.M a2) {
            throw new M((c.h.M)a2);
        }
        catch (final La a2) {
            throw new M((Throwable)a2);
        }
    }
}
