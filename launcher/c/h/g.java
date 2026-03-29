// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import c.ca;
import c.y;
import c.h.f.I;
import c.h.f.a;
import c.ba;
import c.h.f.h;
import c.f;
import c.h.f.b;
import c.h.f.L;
import c.h.f.B;

public class g extends i
{
    private A H;
    
    void k(c.h.f.B a, final String a, final String a, final String a, final c.h.f.g a) throws M {
        a.k(this);
        this.k(a, new int[a = (c.h.f.B)this.k(a)], new int[a], new String[a]);
        this.k(a);
        this.a();
    }
    
    @Override
    public void k(c.h.f.g a, final int[] a, final int[] a, final String[] a) throws M {
        final f[] k = this.H.K;
        final String h = this.H.H;
        int n = 0;
        c.h.f.g g = a;
        while (g != null) {
            final b g2;
            if ((g2 = (b)a.g()) instanceof b && g2.a().equals(h)) {
                if (k != null) {
                    final int length = k.length;
                    int n2;
                    int i = n2 = 0;
                    int n3 = length;
                    while (i < n3) {
                        final f a2 = k[n2];
                        final int n4 = n;
                        final int n5 = n++;
                        this.k(a2);
                        final int ad = this.Ad;
                        ++n2;
                        a[n5] = ad;
                        a[n4] = this.Bd;
                        a[n4] = this.G;
                        i = n2;
                        n3 = length;
                    }
                }
            }
            else {
                g2.k(this);
                final int n6 = n;
                a[n++] = this.Ad;
                a[n6] = this.Bd;
                a[n6] = this.G;
            }
            g = (a = a.k());
        }
    }
    
    protected void g(final h a) throws M {
        a.b().k(this);
        if (c.h.K.a(this.Ad) || this.Bd > 0) {
            return;
        }
        if (this.H.k(this.Ad, this.Bd, this.G) instanceof ba) {
            final String g = "java/lang/Object";
            final int bd = 0;
            this.Ad = 307;
            this.Bd = bd;
            this.G = g;
        }
    }
    
    @Override
    protected void k(final a a, final int a, final c.h.f.B a, final c.h.f.B a) throws M {
        if (a instanceof b && ((b)a).a().equals(this.H.a)) {
            a.k(this);
            final f[] k;
            if ((k = this.H.K) == null) {
                return;
            }
            final int length = k.length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                this.a(k[n]);
                i = ++n;
                n2 = length;
            }
        }
        else {
            super.k(a, a, a, a);
        }
    }
    
    protected void a(final f a) throws M {
        if (a == c.f.J) {
            this.a();
            return;
        }
        this.k(a);
    }
    
    @Override
    public int k(c.h.f.g a) {
        final String h = this.H.H;
        int n = 0;
        c.h.f.g g = a;
        while (g != null) {
            c.h.f.g g3 = null;
            Label_0078: {
                final b g2;
                if ((g2 = (b)a.g()) instanceof b && g2.a().equals(h)) {
                    if (this.H.K != null) {
                        n += this.H.K.length;
                        g3 = a;
                        break Label_0078;
                    }
                }
                else {
                    ++n;
                }
                g3 = a;
            }
            g = (a = g3.k());
        }
        return n;
    }
    
    public boolean k(c.h.f.g a) {
        return this.H.K != null && a != null && a.k() == null && (a = (c.h.f.g)a.g()) instanceof b && ((b)a).a().equals(this.H.H);
    }
    
    public void a() {
        if (this.Ad == 344) {
            final String g = "java/lang/Object";
            final int bd = 0;
            this.Ad = 307;
            this.Bd = bd;
            this.G = g;
        }
    }
    
    protected void a(h a) throws M {
        final f d = this.H.D;
        a.b().k(this);
        if (this.Ad == 344 || c.h.K.a(this.Ad) || this.Bd > 0) {
            this.a(d);
            return;
        }
        if (d instanceof ba) {
            a = (h)a.k(((ba)d).k());
            final String g = null;
            final int bd = 0;
            this.Ad = (int)a;
            this.Bd = bd;
            this.G = g;
        }
    }
    
    @Override
    public void k(final I a) throws M {
        final c.h.f.B b;
        if ((b = a.b()) instanceof b) {
            final String a2 = ((b)b).a();
            if (this.H.E != null && a2.equals(this.H.Hc)) {
                this.H.E.k(this, (c.h.f.g)a.C());
                return;
            }
            if (a2.equals("$cflow")) {
                this.a((c.h.f.g)a.C());
                return;
            }
        }
        super.k(a);
    }
    
    protected void a(final c.h.f.g a) throws M {
        final String g = null;
        final int bd = 0;
        this.Ad = 324;
        this.Bd = bd;
        this.G = g;
    }
    
    public void k(final f a) throws M {
        this.k(a, 0);
    }
    
    @Override
    public void k(final h a) throws M {
        final c.h.f.g a2;
        final c.h.f.B g;
        if ((a2 = a.a()) != null && a.a() == 0 && (g = a2.g()) instanceof c.h.f.K && a2.k() == null) {
            final String a3;
            if ((a3 = ((c.h.f.K)g).a()).equals(this.H.l)) {
                this.a(a);
                return;
            }
            if (a3.equals("$w")) {
                this.g(a);
                return;
            }
        }
        super.k(a);
    }
    
    public g(final f a, final y a, final A a) {
        super(a, a);
        this.H = a;
    }
    
    private /* synthetic */ void k(final f a, final int a) throws M {
        if (a.k()) {
            final ba ba = (ba)a;
            final String g = null;
            this.Ad = a.k(ba.k());
            this.Bd = a;
            this.G = g;
            return;
        }
        if (a.g()) {
            try {
                this.k(a.k(), a + 1);
                return;
            }
            catch (final ca ca) {
                throw new M(new StringBuilder().insert(0, c.h.M.a(c.p.c.b.g(c.h.f.k(ru.excalibur.launcher.f.f.f.b.g.k("]tL\u007fNsF\u007fL:\\cX\u007f\u0012:"))))).append(a.k()).toString());
            }
        }
        this.Ad = 307;
        this.Bd = a;
        this.G = a.k(a.k());
    }
    
    @Override
    public void k(final b a) throws M {
        final String a2;
        if ((a2 = a.a()).equals(this.H.a)) {
            final String g = "java/lang/Object";
            final int ad = 307;
            final int bd = 1;
            this.Ad = ad;
            this.Bd = bd;
            this.G = g;
            return;
        }
        if (a2.equals("$sig")) {
            final String g2 = "java/lang/Class";
            final int ad2 = 307;
            final int bd2 = 1;
            this.Ad = ad2;
            this.Bd = bd2;
            this.G = g2;
            return;
        }
        if (a2.equals("$type") || a2.equals("$class")) {
            final String g3 = "java/lang/Class";
            final int bd3 = 0;
            this.Ad = 307;
            this.Bd = bd3;
            this.G = g3;
            return;
        }
        super.k(a);
    }
}
