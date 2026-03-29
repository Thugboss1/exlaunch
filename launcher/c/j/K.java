// 
// Decompiled by Procyon v0.6.0
// 

package c.j;

import c.f.mb;
import c.ca;
import c.Da;
import c.f.La;
import c.f.aa;
import c.f.la;
import c.f.Ua;
import c.f;

public class K extends J
{
    protected byte[] aB;
    protected byte[] WC;
    protected int KB;
    protected int Cc;
    protected f[] H;
    
    @Override
    public int k() {
        return this.Cc;
    }
    
    @Override
    protected int k(int a, final int a, final Ua a, final int a, final la a) throws La {
        if (this.V == 0) {
            a = (int)new StringBuilder().insert(0, c.f.aa.a(this.H)).append('V').toString();
            a = (int)c.f.aa.a(this.l, (String)a);
            a = a.k(this.k, (String)a);
            this.V = a.a(a.g(this.A), a);
            this.J = a;
        }
        if (this.WC == null) {
            this.k(this.H, a);
        }
        return this.k(a, a);
    }
    
    public K(final L a, final Da a, final Da a) throws ca {
        final byte[] array = null;
        final int n = 0;
        super(a, a, a);
        this.H = a.k().a();
        this.H = a.a();
        this.Cc = n;
        this.KB = n;
        this.aB = array;
        this.WC = array;
    }
    
    @Override
    public void k(final la a, final c.f.ca a) {
        final byte[] array = null;
        final int cc = 0;
        super.k(a, a);
        this.Cc = cc;
        this.KB = a.b();
        this.aB = array;
        this.WC = array;
    }
    
    protected int k(int a, final Ua a) throws La {
        a.k(a);
        a.a(this.WC);
        a.a(this.aB);
        a = a.k(3);
        a.b(184, a);
        a.a(this.V, a + 1);
        a.a(this.aB);
        return a.k();
    }
    
    private /* synthetic */ void k(mb a, final mb a, final int a, final int a, final f[] a, final int a) {
        if (a < a) {
            final mb a2 = a;
            a = (mb)a.a(a, a[a]);
            this.k(a2, a, a + 1, a, a, (int)(a + a));
            a2.k(a, a[a]);
            return;
        }
        this.Cc = a - this.KB;
    }
    
    protected void k(final f[] a, la a) {
        final mb mb = new mb(a, 0, 0);
        a = (la)new mb(a, 0, 0);
        final int kb = this.KB;
        final int a2 = (a == null) ? 0 : a.length;
        final la la = a;
        ((mb)la).h(kb);
        final mb a3 = mb;
        this.k(a3, (mb)a, 0, a2, a, kb + 1);
        a3.l(kb);
        this.WC = a3.a();
        this.aB = ((mb)la).a();
    }
}
