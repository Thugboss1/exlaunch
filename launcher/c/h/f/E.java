// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.h.M;
import c.f.Za;
import c.f.aa;
import c.p.c.J;
import c.h.B;

public class E extends g implements B
{
    protected int J;
    protected int l;
    protected String A;
    protected int H;
    
    private static /* synthetic */ void k(final StringBuffer a, g a, final char a) {
        g g = a;
        while (true) {
            final B g2;
            g g3;
            if ((g2 = g.g()) instanceof K) {
                a.append(((K)g2).a());
                g3 = a;
            }
            else {
                if (g2 instanceof g) {
                    k(a, (g)g2, a);
                }
                g3 = a;
            }
            if ((a = g3.k()) == null) {
                break;
            }
            a.append(a);
            g = a;
        }
    }
    
    public static String k(final g a, final char a) {
        if (a == null) {
            return null;
        }
        final StringBuffer a2 = new StringBuffer();
        k(a2, a, a);
        return a2.toString();
    }
    
    public int b() {
        return this.H;
    }
    
    public String a() {
        return this.A;
    }
    
    public E(final int a, final int a) {
        final String a2 = null;
        final int h = -1;
        super(null);
        this.J = a;
        this.l = a;
        this.H = h;
        this.A = a2;
    }
    
    public E(final int a, final String a, final int a, final int a, final K a) {
        final B a2 = null;
        super(null);
        this.J = a;
        this.l = a;
        this.H = a;
        this.A = a;
        this.k(a);
        g.k(this, a2);
    }
    
    public E k(final K a, int a, final B a) {
        final E a2;
        a = (int)(a2 = new E(this.J, this.l + a));
        ((E)a).A = this.A;
        a2.k(a);
        g.k(a2, a);
        return a2;
    }
    
    public void k(final String a) {
        this.A = a;
    }
    
    public void k(final K a) {
        this.k(a);
    }
    
    public E(final g a, final int a) {
        final char a2 = '/';
        final int h = -1;
        final int j = 307;
        super(null);
        this.J = j;
        this.l = a;
        this.H = h;
        this.A = k(a, a2);
    }
    
    @Override
    public K k() {
        return (K)this.k();
    }
    
    public void a(final int a) {
        this.H = a;
    }
    
    public int g() {
        return this.J;
    }
    
    public B b() {
        final g k;
        if ((k = this.k()) != null) {
            return k.g();
        }
        return null;
    }
    
    public String k() {
        return Za.a(aa.l(c.f.c.K.g(c.p.c.J.a("dIc@"))));
    }
    
    public int a() {
        return this.l;
    }
    
    public void k(final int a) {
        this.l += a;
    }
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
}
