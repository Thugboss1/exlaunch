// 
// Decompiled by Procyon v0.6.0
// 

package c.p.c;

import c.i;
import c.y;
import c.ca;
import c.M;
import c.q;

public class a extends q
{
    protected A H;
    
    public boolean k(final String a, final String a, final String a) throws M, ca {
        return this.H.k(a, a, a);
    }
    
    public a() throws M, ca {
        final String a = "c.p.c.a";
        this.k(a);
        this.H = new A();
        this.k(y.k(), this.H);
    }
    
    public static void main(final String[] a) throws Throwable {
        new a().k(a);
    }
}
