// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.DataInputStream;
import java.util.Map;

public class y extends c
{
    public static final String H = "ConstantValue";
    
    @Override
    public c k(final la a, Map a) {
        a = this.k().k(this.a(), a, (Map)a);
        return new y(a, a);
    }
    
    y(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public y(la a, final int a) {
        final int n = 2;
        super(a, "ConstantValue");
        a = (la)(Object)new byte[n];
        final int n2 = 1;
        final la a2 = a;
        a2[0] = (byte)(a >>> 8);
        a2[n2] = (byte)a;
        this.k((byte[])(Object)a2);
    }
    
    public int a() {
        return Za.a(this.k(), 0);
    }
}
