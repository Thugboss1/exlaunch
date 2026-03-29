// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataInputStream;
import ru.excalibur.launcher.f.f.i;
import c.f.h.K;
import c.h.D;
import ru.excalibur.launcher.k.f.B;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.DataOutputStream;
import java.util.Map;

class pd extends g
{
    static final int A = 6;
    double H;
    
    @Override
    public int k(final la a, final la a, final Map a) {
        return a.k(this.H);
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(6);
        a.writeDouble(this.H);
    }
    
    @Override
    public int hashCode() {
        final long doubleToLongBits = Double.doubleToLongBits(this.H);
        return (int)(doubleToLongBits ^ doubleToLongBits >>> 32);
    }
    
    public pd(final double a, final int a) {
        super(a);
        this.H = a;
    }
    
    @Override
    public void k(final PrintWriter a) {
        a.print(i.a(K.k(D.g(B.k("giVdOc\u0003")))));
        a.println(this.H);
    }
    
    @Override
    public int k() {
        return 6;
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof pd && ((pd)a).H == this.H;
    }
    
    public pd(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.H = a.readDouble();
    }
}
