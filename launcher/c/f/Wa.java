// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataInputStream;
import c.f.c.M;
import c.a.H;
import c.p.c.b;
import java.io.PrintWriter;
import java.util.Map;
import java.io.IOException;
import java.io.DataOutputStream;

class Wa extends g
{
    long l;
    static final int A = 5;
    
    @Override
    public int k() {
        return 5;
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(5);
        a.writeLong(this.l);
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof Wa && ((Wa)a).l == this.l;
    }
    
    @Override
    public int k(final la a, final la a, final Map a) {
        return a.k(this.l);
    }
    
    public Wa(final long a, final int a) {
        super(a);
        this.l = a;
    }
    
    @Override
    public int hashCode() {
        return (int)(this.l ^ this.l >>> 32);
    }
    
    @Override
    public void k(final PrintWriter a) {
        a.print(M.k(c.a.H.a(dC.oc.k(b.a("3A\u0011I_")))));
        a.println(this.l);
    }
    
    public Wa(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.l = a.readLong();
    }
}
