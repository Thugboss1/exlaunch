// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import java.io.IOException;
import java.io.DataInputStream;

public class Tb extends c
{
    public static final String H = "SourceFile";
    
    public Tb(la a, String a) {
        final la la = a;
        final String a2 = a;
        super(a, "SourceFile");
        a = (la)la.a(a2);
        a = (String)(Object)new byte[2];
        final int n = 1;
        final String a3 = a;
        a3[0] = (byte)(a >>> 8);
        a3[n] = (byte)a;
        this.k((byte[])(Object)a3);
    }
    
    Tb(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    @Override
    public c k(final la a, final Map a) {
        return new Tb(a, this.a());
    }
    
    public String a() {
        return this.k().a(Za.a(this.k(), 0));
    }
}
