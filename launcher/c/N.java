// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.util.ListIterator;
import c.f.Oa;
import c.f.aa;
import java.util.Map;
import c.f.la;
import c.f.dC;
import c.f.c;
import c.h.f.B;
import c.f.TA;
import c.f.Sa;
import c.f.j;
import c.f.h.m;
import c.f.f.a;
import c.p.L;
import c.f.K;

public class N extends g
{
    protected K A;
    static final String H = "java.lang.String";
    
    @Override
    protected void k(final StringBuffer a) {
        a.append(' ');
        a.append(this.a());
        a.append(' ');
        a.append(this.A.a());
    }
    
    @Override
    public void k(final int a) {
        this.A.I();
        this.A.k(Sa.k(a));
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, this.k().k()).append(B.a(ru.excalibur.launcher.f.p.a.k(c.f.c.K.g(TA.Ca.k("\u0011"))))).append(this.a()).append(c.f.h.m.a(a.k(ea.b(L.a("i"))))).append(this.A.a()).toString();
    }
    
    public static N k(final String a, f a2) throws M {
        a2 = (f)new c.h.m(a2);
        try {
            if ((a2 = (f)((c.h.m)a2).k(a)) instanceof N) {
                return (N)a2;
            }
        }
        catch (final c.h.M a2) {
            throw new M((c.h.M)a2);
        }
        throw new M(B.a(ru.excalibur.launcher.f.p.a.k(ea.b(TA.Ca.k("u_o\u0010z\u0010}Y~\\\u007f")))));
    }
    
    protected B k() {
        return null;
    }
    
    @Override
    public void k(final String a, final byte[] a) {
        this.A.I();
        this.A.k(new c(this.A.k(), a, a));
    }
    
    @Override
    public void k(final String a) {
        this.A.I();
        this.A.k(new dC(this.A.k(), a));
    }
    
    public K a() {
        this.A.I();
        return this.A;
    }
    
    public N(N a, f a) throws M {
        final N n = a;
        this(a.A.a(), a.A.k(), a);
        a = (f)n.A.k().listIterator();
        final K a2;
        final K k = a2 = this.A;
        k.k(a.A.k());
        a = (N)k.k();
        f f = a;
        while (((ListIterator)f).hasNext()) {
            final c c = ((ListIterator<c>)a).next();
            f = a;
            a2.k(c.k((la)a, (Map)null));
        }
    }
    
    public f a() throws ca {
        return aa.k(this.A.a(), this.A.k());
    }
    
    public Object k() {
        final int a;
        if ((a = this.A.a()) == 0) {
            return null;
        }
        final la k;
        switch ((k = this.A.k()).l(a)) {
            case 5: {
                return new Long(k.k(a));
            }
            case 4: {
                return new Float(k.k(a));
            }
            case 6: {
                return new Double(k.k(a));
            }
            case 3: {
                final la la = k;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                final int d = la.D(a);
                if (B.a(ru.excalibur.launcher.f.p.a.k(c.f.c.K.g(L.a("F")))).equals(this.A.a())) {
                    return new Boolean(d != 0);
                }
                return new Integer(d);
            }
            case 8: {
                return k.M(a);
            }
            default: {
                throw new RuntimeException(new StringBuilder().insert(0, c.f.h.m.a(c.f.f.a.k(ea.b(TA.Ca.k("\u0012W\u0014\u0016\u0004W\u0017\fP"))))).append(k.l(a)).append(B.a(ru.excalibur.launcher.f.p.a.k(c.f.c.K.g(L.a("\t}]<"))))).append(a).toString());
            }
        }
    }
    
    @Override
    public Object[] k() throws ClassNotFoundException {
        return this.k(false);
    }
    
    @Override
    public Object k(final Class a) throws ClassNotFoundException {
        final K k = this.k();
        return h.k(a, this.k().k(), (Oa)k.a("RuntimeInvisibleAnnotations"), (Oa)k.a("RuntimeVisibleAnnotations"));
    }
    
    @Override
    public f k() {
        return super.k();
    }
    
    public void k(final f a) {
        this.A.I();
        this.A.k(aa.a(a));
    }
    
    @Override
    public String g() {
        return this.A.a();
    }
    
    @Override
    public String k() {
        final dC dc;
        if ((dc = (dC)this.A.a("Signature")) == null) {
            return null;
        }
        return dc.a();
    }
    
    @Override
    public String a() {
        return this.A.k();
    }
    
    private /* synthetic */ Object[] k(final boolean a) throws ClassNotFoundException {
        final K k = this.k();
        return h.k(a, this.k().k(), (Oa)k.a("RuntimeInvisibleAnnotations"), (Oa)k.a("RuntimeVisibleAnnotations"));
    }
    
    @Override
    public byte[] k(String a) {
        if ((a = (String)this.A.a(a)) == null) {
            return null;
        }
        return ((c)a).k();
    }
    
    public void a(final String a) {
        this.A.I();
        this.A.a(a);
    }
    
    public N(final f a, final String a, final f a) throws M {
        this(aa.a(a), a, a);
    }
    
    @Override
    public int k() {
        return Sa.l(this.A.k());
    }
    
    @Override
    public boolean k(final String a) {
        final K k = this.k();
        return h.k(a, this.k().k(), (Oa)k.a("RuntimeInvisibleAnnotations"), (Oa)k.a("RuntimeVisibleAnnotations"));
    }
    
    N(final K a, final f a) {
        super(a);
        this.A = a;
    }
    
    @Override
    public Object[] a() {
        try {
            return this.k(true);
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(c.f.h.m.a(a.k(c.f.c.K.g(TA.Ca.k("b:R,G1T R0\u00171O7R$C=X:")))), ex);
        }
    }
    
    A k() {
        final B k;
        if ((k = this.k()) == null) {
            return null;
        }
        return N.A.k(k);
    }
    
    public K k() {
        return this.A;
    }
}
