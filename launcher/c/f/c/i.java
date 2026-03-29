// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.io.IOException;
import java.lang.reflect.Method;
import c.y;
import c.f.la;

public class i extends B
{
    int H;
    
    public i(final la a) {
        final int a2 = 0;
        super('I', a);
        this.k(a2);
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return new Integer(this.k());
    }
    
    @Override
    Class k(final ClassLoader a) {
        return Integer.TYPE;
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.l(this.k());
    }
    
    public void k(final int a) {
        this.H = this.A.k(a);
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
    
    @Override
    public String toString() {
        return Integer.toString(this.k());
    }
    
    public i(final int a, final la a) {
        super('I', a);
        this.H = a;
    }
    
    public int k() {
        return this.A.D(this.H);
    }
    
    public i(final la a, final int a) {
        super('I', a);
        this.k(a);
    }
}
