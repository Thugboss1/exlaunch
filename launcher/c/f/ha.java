// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.G;
import ru.excalibur.launcher.f.p.i;
import c.a.H;
import ru.excalibur.launcher.f.c.c.L;
import ru.excalibur.launcher.d.K;
import java.io.PrintWriter;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.DataInputStream;
import java.util.HashMap;
import java.util.Map;

class ha extends g
{
    int J;
    static final int l = 12;
    int A;
    
    @Override
    public boolean equals(Object a) {
        return a instanceof ha && ((ha)(a = a)).J == this.J && ((ha)a).A == this.A;
    }
    
    public ha(final int a, final int a, final int a) {
        super(a);
        this.J = a;
        this.A = a;
    }
    
    @Override
    public int k(la a, final la a, final Map a) {
        final la la = a;
        a = (la)la.a(this.J);
        return a.l(a.a((String)a), a.a(aa.k(la.a(this.A), a)));
    }
    
    @Override
    public void k(final la a, String a, final String a, final HashMap a) {
        final String a2 = a.a(this.A);
        if (a2 != (a = aa.k(a2, a, a))) {
            if (a == null) {
                this.A = a.a(a);
                return;
            }
            a.remove(this);
            this.A = a.a(a);
            a.put(this, this);
        }
    }
    
    @Override
    public void k(final la a, Map a, final HashMap a) {
        final String a2 = a.a(this.A);
        if (a2 != (a = aa.k(a2, (Map)a))) {
            if (a == null) {
                this.A = a.a(a);
                return;
            }
            a.remove(this);
            this.A = a.a(a);
            a.put(this, this);
        }
    }
    
    public ha(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.J = a.readUnsignedShort();
        this.A = a.readUnsignedShort();
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(12);
        a.writeShort(this.J);
        a.writeShort(this.A);
    }
    
    @Override
    public int k() {
        return 12;
    }
    
    @Override
    public void k(final PrintWriter a) {
        final String a2 = c.a.H.a(L.a(K.g("*gr>v\"&d")));
        a.print(i.a(G.k(i.b(c.p.L.a(">v\u001dr1y\u0014C\tg\u00157S")))));
        a.print(this.J);
        a.print(ru.excalibur.launcher.h.G.g(a2));
        a.println(this.A);
    }
    
    @Override
    public int hashCode() {
        return this.J << 16 ^ this.A;
    }
}
