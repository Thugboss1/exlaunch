// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.Z;
import ru.excalibur.launcher.d.G;
import c.f.f.B;
import c.p.L;
import c.h.D;
import c.M;
import java.io.PrintWriter;
import java.io.DataOutputStream;
import java.util.Map;
import java.io.IOException;
import java.io.DataInputStream;

class sa extends g
{
    static final int J = 15;
    int l;
    int A;
    
    @Override
    public int k() {
        return 15;
    }
    
    public sa(final int a, final int a, final int a) {
        super(a);
        this.l = a;
        this.A = a;
    }
    
    public sa(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.l = a.readUnsignedByte();
        this.A = a.readUnsignedShort();
    }
    
    @Override
    public boolean equals(Object a) {
        return a instanceof sa && ((sa)(a = a)).l == this.l && ((sa)a).A == this.A;
    }
    
    @Override
    public int k(final la a, final la a, final Map a) {
        return a.b(this.l, a.k(this.A).k(a, a, a));
    }
    
    @Override
    public int hashCode() {
        return this.l << 16 ^ this.A;
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(15);
        a.writeByte(this.l);
        a.writeShort(this.A);
    }
    
    @Override
    public void k(final PrintWriter a) {
        final String k = D.k(dC.Ga.k(M.k("Q)\u0014g\u0019l\u0005)^")));
        a.print(Z.g(G.k(B.i.a(L.a("\u007f\u007fFr]~z{\\~^\u007f\u00129")))));
        a.print(this.l);
        a.print(ru.excalibur.launcher.p.g.k(k));
        a.println(this.A);
    }
}
