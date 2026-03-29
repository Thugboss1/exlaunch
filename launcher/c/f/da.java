// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.DataInputStream;
import java.util.Map;

public class da extends ja
{
    public static final String A = "LocalVariableTypeTable";
    
    @Override
    String k(final String a, final String a, final String a) {
        return dC.k(a, a, a);
    }
    
    @Override
    String k(final String a, final Map a) {
        return dC.k(a, a);
    }
    
    @Override
    ja k(final la a, final byte[] a) {
        return new da(a, a);
    }
    
    da(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public da(final la a) {
        super(a, "LocalVariableTypeTable", new byte[2]);
        final byte[] s = this.S;
        final int n = 0;
        Za.a(n, s, n);
    }
}
