// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import java.util.Map;
import c.p.h.B;
import c.p.c.b;
import c.p.c.K;
import ru.excalibur.launcher.f.h.c.I;
import java.io.PrintWriter;

class ub extends g
{
    int l;
    static final int A = 8;
    
    @Override
    public void k(final PrintWriter a) {
        a.print(B.k(b.g(K.g(I.Z.S.a("\";\u0003&\u001f(Ql")))));
        a.println(this.l);
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof ub && ((ub)a).l == this.l;
    }
    
    @Override
    public int hashCode() {
        return this.l;
    }
    
    @Override
    public int k(final la a, final la a, final Map a) {
        return a.k(a.a(this.l));
    }
    
    public ub(final int a, final int a) {
        super(a);
        this.l = a;
    }
    
    @Override
    public int k() {
        return 8;
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(8);
        a.writeShort(this.l);
    }
    
    public ub(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.l = a.readUnsignedShort();
    }
}
