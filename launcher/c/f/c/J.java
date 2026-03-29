// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.lang.reflect.Method;
import c.y;
import java.io.IOException;
import c.f.la;

public class J extends B
{
    int H;
    
    @Override
    Class k(final ClassLoader a) {
        return Byte.TYPE;
    }
    
    public J(final la a) {
        final byte a2 = 0;
        super('B', a);
        this.k(a2);
    }
    
    @Override
    public String toString() {
        return Byte.toString(this.k());
    }
    
    public J(final int a, final la a) {
        super('B', a);
        this.H = a;
    }
    
    public void k(final byte a) {
        this.H = this.A.k((int)a);
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
    
    public J(final byte a, final la a) {
        super('B', a);
        this.k(a);
    }
    
    public byte k() {
        return (byte)this.A.D(this.H);
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.k(this.k());
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return new Byte(this.k());
    }
}
