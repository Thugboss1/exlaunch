// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.f.h.J;
import c.f.h.m;
import c.M;
import ru.excalibur.launcher.d.G;
import c.h.a;
import ru.excalibur.launcher.k.f.B;
import java.io.PrintWriter;
import java.util.Map;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.DataOutputStream;

class ba extends g
{
    static final int A = 1;
    String H;
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof ba && ((ba)a).H.equals(this.H);
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(1);
        a.writeUTF(this.H);
    }
    
    @Override
    public int hashCode() {
        return this.H.hashCode();
    }
    
    @Override
    public int k() {
        return 1;
    }
    
    public ba(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.H = a.readUTF();
    }
    
    @Override
    public int k(final la a, final la a, final Map a) {
        return a.a(this.H);
    }
    
    public ba(final String a, final int a) {
        super(a);
        this.H = a;
    }
    
    @Override
    public void k(final PrintWriter a) {
        final String k = c.f.f.B.k(c.h.f.B.g(B.k("w")));
        a.print(m.a(M.a(G.g(a.F.k("O&\\J:P")))));
        a.print(this.H);
        a.println(J.g(k));
    }
}
