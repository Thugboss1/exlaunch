// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.lang.reflect.Method;
import c.y;
import c.f.la;
import java.io.IOException;

public class f extends B
{
    int H;
    
    @Override
    public void k(final M a) throws IOException {
        a.k(this.k());
    }
    
    public f(final int a, final la a) {
        super('J', a);
        this.H = a;
    }
    
    @Override
    Class k(final ClassLoader a) {
        return Long.TYPE;
    }
    
    public long k() {
        return this.A.k(this.H);
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return new Long(this.k());
    }
    
    public f(final la a) {
        final long a2 = 0L;
        super('J', a);
        this.k(a2);
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
    
    @Override
    public String toString() {
        return Long.toString(this.k());
    }
    
    public void k(final long a) {
        this.H = this.A.k(a);
    }
    
    public f(final long a, final la a) {
        super('J', a);
        this.k(a);
    }
}
