// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.f.B;
import ru.excalibur.launcher.f.f.f.K;
import c.f.la;
import ru.excalibur.launcher.d.I;
import c.f.aa;
import c.f.Ua;
import c.f.ca;
import c.f.La;
import c.f.U;

public final class Da extends a
{
    protected String H;
    
    public static Da k(final String a, final f a) throws M {
        return Z.k(a, a);
    }
    
    Da(final U a, final f a) {
        final String h = null;
        super(a, a);
        this.H = h;
    }
    
    public Da(final Da a, final f a, final n a) throws M {
        final boolean a2 = false;
        this(null, a);
        this.k(a, a2, a);
    }
    
    @Override
    void k() {
        this.H = null;
    }
    
    public void l(final String a) {
        this.A.I();
        this.H.g(a);
    }
    
    @Override
    public boolean k() {
        final ca k;
        if ((k = this.k().k()) == null) {
            return (this.k() & 0x400) != 0x0;
        }
        final Ua i = k.k();
        try {
            if (i.k()) {
                final Ua ua = i;
                if (ua.I(ua.k()) == 177 && !i.k()) {
                    return true;
                }
            }
            return false;
        }
        catch (final La la) {
            return false;
        }
    }
    
    public void k(final Da a, final n a) throws M {
        a.k(a.A, a.H, this.A, this.H, a);
    }
    
    @Override
    public int hashCode() {
        return this.C().hashCode();
    }
    
    public f g() throws c.ca {
        return this.a();
    }
    
    public void k(Da a, final K a) throws M {
        this.A.I();
        final f k = this.k();
        f[] a2;
        f g;
        f a3;
        try {
            a2 = this.a();
            g = this.g();
            a3 = k;
        }
        catch (final c.ca a4) {
            throw new M(a4);
        }
        a = (Da)P.k(a3, a3.k(), a, a2, g, a).k();
        this.H.k((ca)a);
        this.H.k(this.H.k() & 0xFFFFFBFF);
    }
    
    @Override
    public String a() {
        return this.H.k();
    }
    
    @Override
    public boolean equals(final Object a) {
        return a != null && a instanceof Da && ((Da)a).C().equals(this.C());
    }
    
    final String C() {
        if (this.H == null) {
            this.H = this.H.k() + aa.d(this.H.a());
        }
        return this.H;
    }
    
    @Override
    public String b() {
        return new StringBuilder().insert(0, this.k().k()).append(c.f.c.M.k(I.k(c.h.M.k(ru.excalibur.launcher.k.a.k("["))))).append(this.a()).append(aa.b(this.g())).toString();
    }
    
    public Da(f a, final String a, final f[] a, f a) {
        final f f = a;
        this(null, a);
        a = (f)f.k().a();
        a = (f)aa.k(a, a);
        this.H = new U((la)a, a, (String)a);
        this.k(1025);
    }
    
    public static Da k(final U a, final f a) throws M {
        if (a.k().a() != a.k()) {
            throw new M(c.p.h.B.k(c.h.f.a(B.i.a(ru.excalibur.launcher.f.f.f.K.M.k("\u0005{\u0003:\u0003\u007f\u0004v\u0006h\u000et\u0000:\u0004v\u0006i\u0014")))));
        }
        return new Da(a, a);
    }
}
