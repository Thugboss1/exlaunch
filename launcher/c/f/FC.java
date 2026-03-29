// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.DataInputStream;
import c.p.c.b;
import java.io.PrintWriter;

class FC extends g
{
    float l;
    static final int A = 4;
    
    @Override
    public int k() {
        return 4;
    }
    
    public FC(final float a, final int a) {
        super(a);
        this.l = a;
    }
    
    @Override
    public void k(final PrintWriter a) {
        a.print(c.k.g.k(c.k.g.g(dC.oc.k(b.a("c\u0012J\u001fQ^")))));
        a.println(this.l);
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof FC && ((FC)a).l == this.l;
    }
    
    @Override
    public int hashCode() {
        return Float.floatToIntBits(this.l);
    }
    
    public FC(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.l = a.readFloat();
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(4);
        a.writeFloat(this.l);
    }
    
    @Override
    public int k(final la a, final la a, final Map a) {
        return a.k(this.l);
    }
}
