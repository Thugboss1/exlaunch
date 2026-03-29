// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import ru.excalibur.launcher.f.f.f.K;
import c.f.aa;
import c.h.M;
import c.f.Ja;
import c.p.f.l;
import c.h.D;
import c.h.B;

public class a extends g implements B
{
    protected int H;
    
    public B C() {
        return this.a().k();
    }
    
    public String a() {
        final int h;
        if ((h = this.H) < 128) {
            return String.valueOf((char)h);
        }
        if (350 <= h && h <= 371) {
            return a.Ad[h - 350];
        }
        if (h == 323) {
            return Ja.k(c.k.g.g(l.g(D.a(":< &2<07<4"))));
        }
        return String.valueOf(h);
    }
    
    public void k(final int a) {
        this.H = a;
    }
    
    public static a k(final int a, final B a) {
        return new a(a, a);
    }
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
    
    a(final int a, final B a) {
        super(a);
        this.H = a;
    }
    
    public int a() {
        return this.H;
    }
    
    a(final int a, final B a, final g a) {
        super(a, a);
        this.H = a;
    }
    
    @Override
    protected String k() {
        return new StringBuilder().insert(0, c.f.K.k(K.a(ru.excalibur.launcher.f.c.f.B.k(aa.D("\fxY"))))).append(this.a()).toString();
    }
    
    public B b() {
        return this.k();
    }
    
    public void C(final B a) {
        this.a().k(a);
    }
    
    public void b(final B a) {
        this.k(a);
    }
    
    public static a k(final int a, final B a, final B a) {
        return new a(a, a, new g(a));
    }
}
