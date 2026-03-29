// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.io.IOException;
import java.lang.reflect.Method;
import c.y;
import c.f.la;

public class g extends B
{
    int H;
    
    public g(final int a, final la a) {
        super('D', a);
        this.H = a;
    }
    
    @Override
    Class k(final ClassLoader a) {
        return Double.TYPE;
    }
    
    @Override
    public String toString() {
        return Double.toString(this.k());
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
    
    public double k() {
        return this.A.k(this.H);
    }
    
    public g(final double a, final la a) {
        super('D', a);
        this.k(a);
    }
    
    public g(final la a) {
        final double a2 = 0.0;
        super('D', a);
        this.k(a2);
    }
    
    public void k(final double a) {
        this.H = this.A.k(a);
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return new Double(this.k());
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.k(this.k());
    }
}
