// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataInputStream;
import c.p.c.J;
import ru.excalibur.launcher.a.l;
import c.p.c.b;
import c.f.c.D;
import java.io.PrintWriter;
import java.util.Map;
import java.io.IOException;
import java.io.DataOutputStream;

abstract class a extends g
{
    int l;
    int A;
    
    public abstract String k();
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(this.k());
        a.writeShort(this.A);
        a.writeShort(this.l);
    }
    
    @Override
    public int hashCode() {
        return this.A << 16 ^ this.l;
    }
    
    protected abstract int k(final la p0, final int p1, final int p2);
    
    public a(final int a, final int a, final int a) {
        super(a);
        this.A = a;
        this.l = a;
    }
    
    @Override
    public boolean equals(Object a) {
        return a instanceof a && ((a)(a = a)).A == this.A && ((a)a).l == this.l && a.getClass() == this.getClass();
    }
    
    @Override
    public int k(la a, final la a, final Map a) {
        final la la = a;
        final int k = a.k(this.A).k(a, a, a);
        a = (la)la.k(this.l).k(a, a, a);
        return this.k(a, k, (int)a);
    }
    
    @Override
    public void k(final PrintWriter a) {
        final String k = D.k(a.L.k(S.Ra.k("\niH(K,\u0000=_9Ci\u0005")));
        a.print(this.k() + J.g(ru.excalibur.launcher.a.l.a(b.b(dC.u.k("Y\u0012")))));
        a.print(this.A);
        a.print(ru.excalibur.launcher.d.g.a(k));
        a.println(this.l);
    }
    
    public a(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.A = a.readUnsignedShort();
        this.l = a.readUnsignedShort();
    }
}
