// 
// Decompiled by Procyon v0.6.0
// 

package c.j;

import c.f.ca;
import c.La;
import c.N;
import c.f.Ua;
import c.f.la;
import c.f;

public final class c extends L
{
    private f v;
    private String O;
    private boolean q;
    private String T;
    private String S;
    private int V;
    private la H;
    
    @Override
    public int k(f a, final int a, final Ua a, final la a) {
        final int i;
        if (((i = a.I(a)) == 180 || i == 178 || i == 181 || i == 179) && (a = (f)c.j.B.k(a.k(), a, this.v, this.T, this.q, a.b(a + 1))) != null) {
            if (this.V == 0) {
                a = (f)a.k(this.S, (String)a);
                this.V = a.k(a.g(this.O), (int)a);
                this.H = a;
            }
            a.a(this.V, a + 1);
        }
        return a;
    }
    
    public c(final L a, final N a, final String a, final String a) {
        final la h = null;
        super(a);
        this.v = a.k();
        this.T = a.a();
        this.q = c.La.d(a.k());
        this.O = a;
        this.S = a;
        this.H = h;
    }
    
    @Override
    public void k(final la a, final ca a) {
        if (this.H != a) {
            this.V = 0;
        }
    }
}
