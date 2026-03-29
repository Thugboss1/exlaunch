// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataInputStream;
import java.util.HashMap;
import java.util.Map;
import java.io.IOException;
import java.io.DataOutputStream;
import ru.excalibur.launcher.f.f.L;
import c.Z;
import java.io.PrintWriter;

class V extends g
{
    static final int l = 16;
    int A;
    
    @Override
    public void k(final PrintWriter a) {
        a.print(L.k(Z.k(dC.Da.k(Sa.b("\u0018\f!\u0001:\r\u0001\u0010%\fuJ")))));
        a.println(this.A);
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(16);
        a.writeShort(this.A);
    }
    
    @Override
    public int hashCode() {
        return this.A;
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof V && ((V)a).A == this.A;
    }
    
    public V(final int a, final int a) {
        super(a);
        this.A = a;
    }
    
    @Override
    public int k() {
        return 16;
    }
    
    @Override
    public int k(la a, final la a, final Map a) {
        a = (la)aa.k((String)(a = (la)a.a(this.A)), a);
        return a.I(a.a((String)a));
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
    
    public V(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.A = a.readUnsignedShort();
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
}
