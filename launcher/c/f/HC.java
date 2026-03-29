// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataInputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import c.p.i;
import ru.excalibur.launcher.d.I;
import c.p.h.L;
import c.c.f.f;
import java.io.PrintWriter;
import java.util.Map;

class HC extends g
{
    static final int l = 3;
    int A;
    
    public HC(final int a, final int a) {
        super(a);
        this.A = a;
    }
    
    @Override
    public int k(final la a, final la a, final Map a) {
        return a.k(this.A);
    }
    
    @Override
    public void k(final PrintWriter a) {
        a.print(i.k(I.k(L.k(f.g("/\u001b\u0012\u0010\u0001\u0010\u0014U")))));
        a.println(this.A);
    }
    
    @Override
    public int k() {
        return 3;
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(3);
        a.writeInt(this.A);
    }
    
    @Override
    public int hashCode() {
        return this.A;
    }
    
    public HC(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.A = a.readInt();
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof HC && ((HC)a).A == this.A;
    }
}
