// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.io.IOException;
import java.lang.reflect.Method;
import c.y;
import c.f.la;

public class G extends B
{
    int H;
    
    public G(final la a) {
        final short a2 = 0;
        super('S', a);
        this.k(a2);
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return new Short(this.k());
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.k(this.k());
    }
    
    public short k() {
        return (short)this.A.D(this.H);
    }
    
    @Override
    Class k(final ClassLoader a) {
        return Short.TYPE;
    }
    
    @Override
    public String toString() {
        return Short.toString(this.k());
    }
    
    public void k(final short a) {
        this.H = this.A.k((int)a);
    }
    
    public G(final short a, final la a) {
        super('S', a);
        this.k(a);
    }
    
    public G(final int a, final la a) {
        super('S', a);
        this.H = a;
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
}
