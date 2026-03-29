// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataOutputStream;
import java.util.Map;
import java.util.HashMap;
import java.io.IOException;
import java.io.DataInputStream;
import c.p.L;
import ru.excalibur.launcher.f.f.i;
import java.io.PrintWriter;

class ua extends g
{
    int l;
    static final int A = 7;
    
    public ua(final int a, final int a) {
        super(a);
        this.l = a;
    }
    
    @Override
    public void k(final PrintWriter a) {
        a.print(c.p.c.i.k(L.k(dC.Da.k(i.g("ktIk[8\u000b")))));
        a.println(this.l);
    }
    
    public ua(final DataInputStream a, final int a) throws IOException {
        super(a);
        this.l = a.readUnsignedShort();
    }
    
    @Override
    public int hashCode() {
        return this.l;
    }
    
    @Override
    public void k(final la a, String a, final String a, final HashMap a) {
        final String a2 = a.a(this.l);
        String s = null;
        String s2;
        if (a2.equals(a)) {
            s2 = a;
            s = a;
        }
        else {
            if (a2.charAt(0) == '[') {
                final String a3 = a2;
                if (a3 != (a = aa.k(a3, a, a))) {
                    s = a;
                }
            }
            s2 = s;
        }
        if (s2 != null) {
            if (a == null) {
                this.l = a.a(s);
                return;
            }
            a.remove(this);
            this.l = a.a(s);
            a.put(this, this);
        }
    }
    
    @Override
    public String k(final la a) {
        return a.a(this.l);
    }
    
    @Override
    public int k(la a, final la a, Map a) {
        a = (la)a.a(this.l);
        if (a != null && (a = ((Map<K, String>)a).get(a)) != null) {
            a = (la)a;
        }
        return a.g((String)a);
    }
    
    @Override
    public int k() {
        return 7;
    }
    
    @Override
    public void k(final DataOutputStream a) throws IOException {
        a.writeByte(7);
        a.writeShort(this.l);
    }
    
    @Override
    public void k(final la a, final Map a, final HashMap a) {
        final String a2 = a.a(this.l);
        String s = null;
        String s2 = null;
        Label_0088: {
            if (a2.charAt(0) == '[') {
                final String a3 = a2;
                final String k;
                if (a3 != (k = aa.k(a3, a))) {
                    s2 = (s = k);
                    break Label_0088;
                }
            }
            else {
                final String s3;
                if ((s3 = a.get(a2)) != null && !s3.equals(a2)) {
                    s = s3;
                }
            }
            s2 = s;
        }
        if (s2 != null) {
            if (a == null) {
                this.l = a.a(s);
                return;
            }
            a.remove(this);
            this.l = a.a(s);
            a.put(this, this);
        }
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof ua && ((ua)a).l == this.l;
    }
}
