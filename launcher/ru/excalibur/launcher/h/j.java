// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import java.util.Arrays;
import c.f.ka;
import c.k.L;
import c.p.c.l;
import c.Z;
import c.f.dC;
import ru.excalibur.launcher.p.g;
import java.io.File;
import java.util.List;

public class j
{
    public static final L<Integer> M;
    public static final L<List<String>> f;
    public static final L<Boolean> E;
    private final String K = a;
    public static final L<String> D;
    private boolean B = b;
    private final h a = h.k();
    private j k;
    public static final L<String> G;
    private static final j[] J;
    private B l;
    private j[] A = j.J;
    public static final L<File> H;
    
    public j a() {
        final j j = new j(this.k());
        if (!this.g()) {
            int a;
            int i = a = 0;
            j k = this;
            while (i < k.k()) {
                j.k(this.k(a).a());
                i = ++a;
                k = this;
            }
        }
        return j;
    }
    
    public boolean g() {
        return this.A == j.J;
    }
    
    private static /* synthetic */ String a(final String a) {
        if (a == null || a.isEmpty()) {
            throw new IllegalArgumentException(l.k(Z.k(dC.oc.k(g.a("V1|;80y3}~{?v0w*8<}~v+t29")))));
        }
        return a.toUpperCase();
    }
    
    public boolean a() {
        return false;
    }
    
    public String a() {
        return this.a.k().toString();
    }
    
    public boolean k() {
        return this.k() != null;
    }
    
    public B k() {
        return this.l;
    }
    
    public void g(final j a) {
        this.a.k((Object)a.a);
        if (!a.g()) {
            int a2;
            int i = a2 = 0;
            j j = a;
            while (i < j.k()) {
                final j k = a.k(a2);
                i = ++a2;
                j = a;
                this.a(k.k()).g(k);
            }
        }
    }
    
    static {
        G = new i();
        E = new ru.excalibur.launcher.h.l();
        M = new J();
        D = new M();
        H = new K();
        f = new C();
        J = new j[0];
    }
    
    protected int k(final j a) {
        if (!this.g() && a != null) {
            int a2;
            int i = a2 = 0;
            j j = this;
            while (i < j.k()) {
                if (this.k(a2) == a) {
                    return a2;
                }
                i = ++a2;
                j = this;
            }
        }
        return -1;
    }
    
    private /* synthetic */ void a(final j a) {
        this.k = a;
        this.l = ((a == null) ? ru.excalibur.launcher.h.B.k(this.k()) : a.k().a(this.k()));
    }
    
    public int k(String a) {
        a = a(a);
        if (!this.g()) {
            int a2;
            int i = a2 = 0;
            j j = this;
            while (i < j.k()) {
                if (this.k(a2).k().equals(a)) {
                    return a2;
                }
                i = ++a2;
                j = this;
            }
        }
        return -1;
    }
    
    public String k() {
        return this.K;
    }
    
    public void k() {
        j j = this;
        while (!j.g()) {
            j = this;
            this.a(0);
        }
    }
    
    private /* synthetic */ String k(final String a) {
        final StringBuilder sb = new StringBuilder();
        final boolean b = !this.a().isEmpty() || this.g();
        if (b) {
            sb.append(a).append(c.p.c.l.k(Z.k(dC.oc.k(c.f.h.J.b("U"))))).append(this.a());
        }
        if (!this.g()) {
            if (b) {
                sb.append('\n');
            }
            int a2;
            int i = a2 = 0;
            j j = this;
            while (i < j.k()) {
                final j k = this.k(a2);
                if (a2 > 0) {
                    sb.append('\n');
                }
                final StringBuilder sb2 = sb;
                final StringBuilder append = new StringBuilder().append(a);
                final String a3 = "c";
                ++a2;
                final StringBuilder append2 = append.append(ka.k(c.k.L.g(c.f.c.B.b(g.a(a3)))));
                final j l = k;
                sb2.append(l.k(append2.append(l.k()).toString()));
                i = a2;
                j = this;
            }
        }
        return sb.toString();
    }
    
    public <T> T k(final L<T> a) {
        return this.k(null, a);
    }
    
    public void k(String a) {
        j j;
        if (a == null) {
            a = "";
            j = this;
        }
        else {
            a = a.replaceAll(c.p.c.l.k(Z.k(c.f.c.B.b(c.f.h.J.b("DC")))), ka.k(c.k.L.g(dC.oc.k(g.a("\u0015")))));
            j = this;
        }
        j.a.k((Object)a);
    }
    
    public boolean k(final String a) {
        return this.k(a) != -1;
    }
    
    public j k() {
        return this.k;
    }
    
    public <T> T k(final G a, final L<T> a) {
        return this.k(a, a, (T)null);
    }
    
    public <T> T k(final G a, final L<T> a, final T a) {
        T k = null;
        if (a != null) {
            k = a.k(a, this);
        }
        if (k == null && a != null) {
            k = a;
        }
        return k;
    }
    
    public int k() {
        return this.A.length;
    }
    
    protected void k(j a) {
        if ((a = (j)this.k(a)) != -1) {
            this.a((int)a);
        }
    }
    
    public j a(final int a) {
        if (a < 0 || a >= this.k()) {
            throw new IndexOutOfBoundsException(new StringBuilder().insert(0, c.p.c.l.k(Z.k(c.f.c.B.b(c.f.h.J.b("\\pvt{8vv{}g8#"))))).append(a).append(ka.k(c.k.L.g(dC.oc.k(g.a("j\u001a=ItU!NtU2\u001a6U!T0I"))))).toString());
        }
        final j k = this.k(a);
        final int i;
        j j;
        if ((i = this.k()) == 1) {
            j = k;
            this.A = ru.excalibur.launcher.h.j.J;
        }
        else {
            final j[] array = new j[i - 1];
            if (a > 0) {
                final j[] a2 = this.A;
                final j[] array2 = array;
                final int n = 0;
                System.arraycopy(a2, n, array2, n, a);
            }
            if (a < i - 1) {
                System.arraycopy(this.A, a + 1, array, a, i - (a + 1));
            }
            j = k;
        }
        j.a((j)null);
        return k;
    }
    
    public j g(String a) {
        if ((a = (String)this.k(a)) != -1) {
            return this.a((int)a);
        }
        return null;
    }
    
    public j a(String a) {
        a = a(a);
        final j k;
        if ((k = this.k(a)) == null) {
            return this.k(new j(a));
        }
        return k;
    }
    
    public j k(final int a) {
        if (a < 0 || a >= this.k()) {
            throw new IndexOutOfBoundsException(new StringBuilder().insert(0, c.p.c.l.k(c.k.L.g(dC.oc.k(c.f.h.J.b("\ng c-/ a-j1/u"))))).append(a).append(ka.k(Z.k(c.f.c.B.b(g.a("}L*\u001fc\u00036\u0018c\u0003%L!\u00036\u0002'\u001f"))))).toString());
        }
        return this.A[a];
    }
    
    protected j k(final j a) {
        j j;
        if (this.g()) {
            this.A = new j[] { a };
            j = a;
        }
        else {
            final int k = this.k();
            this.A = Arrays.copyOf(this.A, k + 1);
            final j[] a2 = this.A;
            final int n = k;
            j = a;
            a2[n] = a;
        }
        if (j.k()) {
            a.k().k(a);
        }
        a.a(this);
        return a;
    }
    
    @Override
    public String toString() {
        return this.k(this.k());
    }
    
    public j k(String a) {
        if ((a = (String)this.k(a)) == -1) {
            return null;
        }
        return this.k((int)a);
    }
}
