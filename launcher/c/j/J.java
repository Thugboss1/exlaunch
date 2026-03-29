// 
// Decompiled by Procyon v0.6.0
// 

package c.j;

import c.g;
import c.f;
import c.y;
import c.f.ca;
import c.Da;
import c.f.La;
import c.f.Ua;
import c.f.la;

public class J extends L
{
    protected int V;
    protected String a;
    protected String k;
    protected boolean G;
    protected la J;
    protected String l;
    protected String A;
    protected String H;
    
    protected int k(final int a, final int a, final Ua a, int a, final la a) throws La {
        if (this.V == 0) {
            a = a.l(a.a(this.k), a);
            final int g = a.g(this.A);
            J j;
            la i;
            if (a == 185) {
                j = this;
                this.V = a.g(g, a);
                i = a;
            }
            else {
                if (this.G && a == 182) {
                    a.b(183, a);
                }
                j = this;
                this.V = a.a(g, a);
                i = a;
            }
            j.J = i;
        }
        a.a(this.V, a + 1);
        return a;
    }
    
    public J(final L a, final String a, final Da a) {
        super(a);
        this.a = a;
        this.H = a.k().a();
        final String k = a.k().k();
        this.A = k;
        this.l = k;
        final la j = null;
        this.k = a.a();
        this.J = j;
        this.G = c.La.d(a.k());
    }
    
    public J(final L a, final Da a, final Da a) {
        this(a, a.a(), a);
        this.l = a.k().k();
    }
    
    @Override
    public void k(final la a, final ca a) {
        if (this.J != a) {
            this.V = 0;
        }
    }
    
    private /* synthetic */ boolean k(String a3, y a2) {
        if (this.l.equals(a3)) {
            return true;
        }
        try {
            final y y = a2;
            a3 = (String)y.b(a3);
            a2 = (y)y.b(this.l);
            if (((f)a3).k((f)a2)) {
                try {
                    return ((g)(a2 = (y)((f)a3).k(this.a, this.H))).k().k().equals(this.l);
                }
                catch (final c.ca a2) {
                    return true;
                }
            }
        }
        catch (final c.ca a3) {
            return false;
        }
        return false;
    }
    
    @Override
    public int k(f a, int a, final Ua a, final la a) throws La {
        final int i;
        if ((i = a.I(a)) == 185 || i == 183 || i == 184 || i == 182) {
            final int b = a.b(a + 1);
            final String k;
            if ((k = a.k(this.a, this.H, b)) != null && this.k(k, a.k())) {
                a = (f)a.E(b);
                a = this.k(i, a, a, a.i((int)a), a);
            }
        }
        return a;
    }
}
