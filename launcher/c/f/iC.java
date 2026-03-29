// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import java.io.DataOutputStream;
import ru.excalibur.launcher.k.a;
import c.p.f.K;
import c.d.i;
import ru.excalibur.launcher.f.h.c.I;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.DataInputStream;

class iC extends g
{
    static final int J = 18;
    int l;
    int A;
    
    public iC(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.A = a.readUnsignedShort();
        this.l = a.readUnsignedShort();
    }
    
    @Override
    public void k(final PrintWriter a) {
        final String g = K.g(i.a(I.Z.S.a("4\u0018vYu]>LaH}\u0018;")));
        a.print(ru.excalibur.launcher.f.p.i.a(ru.excalibur.launcher.f.p.a.k(c.p.i.g(a.k("\u000f\r0\f-\u0006\u0002\u001a(\u0002+\n%Ce")))));
        a.print(this.A);
        a.print(ru.excalibur.launcher.f.p.a.a(g));
        a.println(this.l);
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(18);
        a.writeShort(this.A);
        a.writeShort(this.l);
    }
    
    @Override
    public int hashCode() {
        return this.A << 16 ^ this.l;
    }
    
    @Override
    public int k() {
        return 18;
    }
    
    @Override
    public boolean equals(Object a) {
        return a instanceof iC && ((iC)(a = a)).A == this.A && ((iC)a).l == this.l;
    }
    
    @Override
    public int k(final la a, final la a, final Map a) {
        return a.C(this.A, a.k(this.l).k(a, a, a));
    }
    
    public iC(final int a, final int a, final int a) {
        super(a);
        this.A = a;
        this.l = a;
    }
}
