// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.aa;
import c.f.U;
import c.f.la;
import c.f.c.B;
import c.h.D;
import c.f.dC;
import c.f.Ua;
import c.h.m;
import c.f.mb;
import ru.excalibur.launcher.h.G;
import c.d.i;
import ru.excalibur.launcher.f.f.f.b;
import c.f.La;
import c.f.ca;

public final class l extends a
{
    public Da k(final String a, final f a) throws M {
        return this.k(a, a, (n)null);
    }
    
    @Override
    int k(ca a2) throws M {
        a2 = (ca)a2.k();
        try {
            final ca ca = a2;
            ((Ua)ca).I();
            return ((Ua)ca).k();
        }
        catch (final La a2) {
            throw new M((Throwable)a2);
        }
    }
    
    public void l(String a2) throws M {
        final f a3;
        (a3 = this.A).I();
        if (this.g()) {
            throw new M(G.g(i.g(c.h.M.k(b.g.k("dhfwt$njnpnekm}au")))));
        }
        final ca i;
        final Ua k = (i = this.H.k()).k();
        final mb a4;
        (a4 = new mb(this.H.k(), i.a(), i.b())).f(i.a());
        final m m = new m(a4, a3);
        try {
            m.k(this.a(), false);
            final Ua ua = k;
            final mb mb = a4;
            final ca ca = i;
            m.k(a2);
            ca.a(a4.g());
            ca.k(mb.l());
            ua.I();
            final mb mb2 = a4;
            final Ua ua2 = k;
            a2 = (String)ua2.k(a4.a());
            ua2.k(mb2.k(), (int)a2);
            this.H.k(a3.k(), a3.k());
        }
        catch (final c.ca a2) {
            throw new M((c.ca)a2);
        }
        catch (final c.h.M a2) {
            throw new M((c.h.M)a2);
        }
        catch (final La a2) {
            throw new M((Throwable)a2);
        }
    }
    
    @Override
    public boolean k() {
        final ca k;
        if ((k = this.k().k()) == null) {
            return false;
        }
        final ca ca = k;
        final la i = ca.k();
        final Ua j = ca.k();
        try {
            final Ua ua = j;
            final int l;
            if ((l = ua.I(ua.k())) != 177) {
                if (l == 42) {
                    final Ua ua2 = j;
                    final int m;
                    final int k2;
                    if (ua2.I(m = ua2.k()) == 183 && (k2 = i.k(this.C(), j.b(m + 1))) != 0 && B.a(D.k(dC.Da.k(c.f.ca.Aa.a("m\u001a\u0013")))).equals(i.a(k2))) {
                        final Ua ua3 = j;
                        if (ua3.I(ua3.k()) == 177 && !j.k()) {
                            return true;
                        }
                    }
                }
                return false;
            }
            return true;
        }
        catch (final La la) {
            return false;
        }
    }
    
    private /* synthetic */ String C() {
        return this.A.k().a();
    }
    
    @Override
    public void a(String a) throws M {
        l l = null;
        String a2 = null;
        Label_0052: {
            if (a == null) {
                if (this.g()) {
                    a = G.g(D.k(dC.Da.k(b.g.k("\u0004"))));
                    l = this;
                    a2 = a;
                    break Label_0052;
                }
                a = B.a(i.g(c.h.M.k(ca.Aa.a(":\b9\u0018;U`F"))));
            }
            l = this;
            a2 = a;
        }
        l.a(a2);
    }
    
    public void k(final l a, final n a) throws M {
        a.k(a.A, a.H, this.A, this.H, a);
    }
    
    protected l(final U a, final f a) {
        super(a, a);
    }
    
    private static /* synthetic */ void k(final ca a) throws M {
        final Ua k = a.k();
        try {
            int n;
            if ((n = k.I()) >= 0) {
                final String g;
                final int n2;
                if ((n2 = aa.a(g = a.k().g(k.b(n + 1))) + 1) > 3) {
                    n = k.k(n, n2 - 3, false).H;
                }
                final Ua ua = k;
                ua.b(87, n++);
                ua.b(0, n);
                ua.b(0, n + 1);
                final Object object = new Object(g) {
                    private boolean J = false;
                    private int l = n;
                    private String A = a;
                    private int H = n;
                    
                    public boolean g() {
                        return this.J;
                    }
                    
                    public boolean a() {
                        return this.l < this.A.length();
                    }
                    
                    public static String k(final String a) {
                        final int n = 5 << 4 ^ 0x1;
                        final int n2 = (0x3 ^ 0x5) << 4;
                        final int n3 = 1;
                        final int n4 = n2 ^ n3 << n3;
                        final int length = a.length();
                        final char[] array = new char[length];
                        int n5;
                        int i = n5 = length - 1;
                        final char[] array2 = array;
                        final char c = (char)n4;
                        final int n6 = n;
                        while (i >= 0) {
                            final char[] array3 = array2;
                            final int n7 = n5;
                            final char char1 = a.charAt(n7);
                            --n5;
                            array3[n7] = (char)(char1 ^ n6);
                            if (n5 < 0) {
                                break;
                            }
                            final char[] array4 = array2;
                            final int n8 = n5--;
                            array4[n8] = (char)(a.charAt(n8) ^ c);
                            i = n5;
                        }
                        return new String(array2);
                    }
                    
                    public boolean k() {
                        final char k;
                        return (k = this.k()) == 'D' || k == 'J';
                    }
                    
                    public char k() {
                        return this.A.charAt(this.H);
                    }
                    
                    public int k() {
                        int l = this.l;
                        char c;
                        if ((c = this.A.charAt(l)) == '(') {
                            final int i = this.l;
                            ++l;
                            this.l = i + 1;
                            c = this.A.charAt(l);
                            this.J = true;
                        }
                        if (c == ')') {
                            final int j = this.l;
                            ++l;
                            this.l = j + 1;
                            c = this.A.charAt(l);
                            this.J = false;
                        }
                        char c2 = c;
                        while (c2 == '[') {
                            c2 = (c = this.A.charAt(++l));
                        }
                        if (c == 'L') {
                            if ((l = this.A.indexOf(59, l) + 1) <= 0) {
                                throw new IndexOutOfBoundsException(c.p.f.l.k(c.f.f.B.k(dC.Ga.k(Ua.RA.a("+o-.-k:m;g9z&|")))));
                            }
                        }
                        else {
                            ++l;
                        }
                        final int k = l;
                        this.H = this.l;
                        this.l = k;
                        return this.H;
                    }
                };
                while (true) {
                    final Object object2 = object;
                    object2.k();
                    if (!object2.g()) {
                        break;
                    }
                    final Ua ua2 = k;
                    int a2;
                    int a3;
                    if (object.k()) {
                        a2 = 88;
                        a3 = n;
                    }
                    else {
                        a2 = 87;
                        a3 = n;
                    }
                    ++n;
                    ua2.b(a2, a3);
                }
            }
        }
        catch (final La a4) {
            throw new M(a4);
        }
    }
    
    @Override
    public String a() {
        if (this.H.k()) {
            return "<clinit>";
        }
        return this.A.a();
    }
    
    public l(f[] a, f a) {
        this((U)null, a);
        a = (f)a.k().a();
        a = (f[])(Object)aa.k(a);
        final int a2 = 1;
        this.H = new U((la)a, "<init>", (String)(Object)a);
        this.k(a2);
    }
    
    public Da k(final String a, final f a2, n a) throws M {
        final Da da;
        (da = new Da(null, a2)).k(this, false, a);
        Da da2 = null;
        String a3 = null;
        Label_0083: {
            if (this.a() && (a = (n)da.k().k()) != null) {
                k((ca)a);
                try {
                    this.H.k(a2.k(), a2.k());
                    da2 = da;
                    a3 = a;
                    break Label_0083;
                }
                catch (final La a2) {
                    throw new M((Throwable)a2);
                }
            }
            da2 = da;
            a3 = a;
        }
        da2.l(a3);
        return da;
    }
    
    public boolean b() throws M {
        final ca k;
        if ((k = this.H.k()) != null) {
            final Ua i = k.k();
            try {
                return i.l() >= 0;
            }
            catch (final La a) {
                throw new M(a);
            }
        }
        return false;
    }
    
    public boolean g() {
        return this.H.k();
    }
    
    public l(final l a, final f a, final n a) throws M {
        this((U)null, a);
        this.k(a, true, a);
    }
    
    @Override
    public String b() {
        return new StringBuilder().insert(0, this.k().k()).append(this.a() ? aa.b(this.g()) : G.g(i.g(c.h.M.k(b.g.k(")8dhnjnp9,."))))).toString();
    }
    
    public boolean a() {
        return this.H.g();
    }
}
