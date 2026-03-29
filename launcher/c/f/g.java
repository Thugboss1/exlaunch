// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.OutputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;

abstract class g
{
    int H;
    
    public void k(final la a, final Map a, final HashMap a) {
    }
    
    public abstract int k(final la p0, final la p1, final Map p2);
    
    public void k(final la a, final String a, final String a, final HashMap a) {
    }
    
    public abstract void k(final PrintWriter p0);
    
    public abstract void k(final DataOutputStream p0) throws IOException;
    
    @Override
    public String toString() {
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final PrintWriter printWriter = new PrintWriter(byteArrayOutputStream);
        final ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
        this.k(printWriter);
        return byteArrayOutputStream2.toString();
    }
    
    public String k(final la a) {
        return null;
    }
    
    public g(final int a) {
        this.H = a;
    }
    
    public abstract int k();
}
