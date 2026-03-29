// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.f.La;
import c.ba;
import ru.excalibur.launcher.f.p.i;
import ru.excalibur.launcher.p.f.c;
import c.f.Yc;
import java.util.Iterator;
import c.f.Q;
import c.f.Ja;
import c.f.la;
import c.y;
import java.util.LinkedList;
import c.f.j;
import c.l;
import c.h.D;
import c.f.ca;
import c.a;
import c.M;
import c.f.mb;
import c.f.U;
import c.f.Ua;
import c.f;
import c.f.L;

public abstract class B implements L
{
    f ab;
    int aB;
    Ua WC;
    boolean KB;
    int Cc;
    int V;
    U A;
    static final String H = "java.lang.Object";
    
    static final void k(final f[] a, final boolean a, final int a, final mb a) {
        k(0, a.length, a, a + 1, a);
        if (a) {
            a.E(1);
        }
        a.l(a);
    }
    
    protected B(final int a, final Ua a, final f a, final U a) {
        this.Cc = a;
        this.WC = a;
        this.ab = a;
        this.A = a;
    }
    
    protected final int b() {
        return this.aB;
    }
    
    public void k(final String a, final H a) throws M {
        this.k(a);
        if (a != null) {
            this.k(a, this.WC);
        }
    }
    
    public a k() {
        final U a = this.A;
        final a[] k;
        int n;
        int i = n = (k = this.ab.k()).length - 1;
        while (i >= 0) {
            if (k[n].k() == a) {
                return k[n];
            }
            i = --n;
        }
        final l j;
        if ((j = this.ab.k()) != null && j.k() == a) {
            return j;
        }
        int n2;
        int l = n2 = k.length - 1;
        while (l >= 0) {
            if (this.A.k().equals(k[n2].k().k()) && this.A.a().equals(k[n2].k().a())) {
                return k[n2];
            }
            l = --n2;
        }
        throw new RuntimeException(c.f.c.B.a(c.c.f.M.k(c.h.D.g(c.f.ca.Aa.a("H]Z]B\u0006\u000eRAH\u000eZAI@X")))));
    }
    
    protected final int g() {
        return this.V;
    }
    
    public String k() {
        final j k;
        if ((k = this.ab.k()) == null) {
            return null;
        }
        return k.k();
    }
    
    public abstract void k(final String p0) throws M;
    
    protected void k(final H a, final Ua a) throws M {
        final ca k;
        final ca ca = k = a.k();
        final int b = ca.b();
        final int a2 = k.a();
        final int b2 = this.b();
        k.a(this.g());
        k.k(b2);
        final Object a3 = new Object(b2) {
            int l = a;
            int A = a2;
            L H = h;
            
            void k(final int a, final int a) {
                if (this.l < a) {
                    this.l = a;
                }
                if (this.A < a) {
                    this.A = a;
                }
            }
        };
        final int a4 = a.a();
        final int c = a.C();
        a.k(this.Cc);
        if (a.k(this.ab, this.A, a3, a, c)) {
            this.KB = true;
        }
        a.k(c + a.a() - a4);
        final int a5 = a2;
        final ca ca2 = ca;
        ca2.k(b);
        ca2.a(a5);
        this.aB = a3.l;
        this.V += a3.A;
    }
    
    public f[] k() {
        final y k = this.ab.k();
        final la i = this.A.k();
        final LinkedList list = new LinkedList();
        try {
            final Ja j = this.A.k().k();
            final int cc = this.Cc;
            for (int l = j.k(), a = 0; a < l; ++a) {
                final int b;
                if (j.k(a) <= cc && cc < j.g(a) && (b = j.b(a)) > 0) {
                    try {
                        k(list, k.b(i.l(b)));
                    }
                    catch (final c.ca ca) {}
                }
            }
        }
        catch (final NullPointerException ex) {}
        final Q m;
        final String[] k2;
        if ((m = this.A.k()) != null && (k2 = m.k()) != null) {
            final int length = k2.length;
            int n2;
            int n = n2 = 0;
            int n3 = length;
            while (n < n3) {
                try {
                    k(list, k.b(k2[n2]));
                }
                catch (final c.ca ca2) {}
                n = ++n2;
                n3 = length;
            }
        }
        final LinkedList list2 = list;
        return list2.toArray(new f[list2.size()]);
    }
    
    private static /* synthetic */ void k(final LinkedList a, final f a) {
        final Iterator iterator = a.iterator();
        while (iterator.hasNext()) {
            if (iterator.next() == a) {
                return;
            }
        }
        a.add(a);
    }
    
    protected final boolean a() {
        return this.KB;
    }
    
    public int a() {
        return this.Cc;
    }
    
    static final boolean k(final f a, String a) throws M {
        a = (String)(a.indexOf("$_") >= 0);
        if (a == 0 && a != c.f.J) {
            throw new M(ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.f.p.i.k(ru.excalibur.launcher.p.f.c.k(Yc.m.k("?\u0013.[9\u001e8\u000e'\u000f\"\u0015,[=\u001a'\u000e.[\"\bk\u0015$\u000fk\b?\u00149\u001e/[\"\u0015k_\u0014")))));
        }
        return (boolean)a;
    }
    
    protected final boolean k() {
        return (this.A.k() & 0x8) != 0x0;
    }
    
    public int k() {
        return this.A.k(this.Cc);
    }
    
    private static /* synthetic */ void k(final int a, final int a, final f[] a, final int a, final mb a) {
        if (a >= a) {
            return;
        }
        final f a2;
        int b;
        int n;
        if ((a2 = a[a]) instanceof ba) {
            b = ((ba)a2).b();
            n = a;
        }
        else {
            b = 1;
            n = a;
        }
        k(n + 1, a, a, a + b, a);
        a.k(a, a2);
    }
    
    protected final la k() {
        return this.A.k();
    }
    
    protected void k(int a, final mb a, final int a) throws La {
        final byte[] a2 = a.a();
        this.KB = true;
        final int a3 = a2.length - a;
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            this.WC.b(0, a + n);
            i = ++n;
            n2 = a;
        }
        if (a3 > 0) {
            a = this.WC.k(a, a3, false).H;
        }
        this.WC.k(a2, a);
        this.WC.k(a.k(), a);
        this.aB = a.l();
        this.V = a.g();
    }
    
    public f k() {
        return this.ab;
    }
}
