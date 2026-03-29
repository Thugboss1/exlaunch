// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.lang.reflect.Method;
import c.y;
import java.io.IOException;
import c.f.la;

public class C extends B
{
    int H;
    
    @Override
    Class k(final ClassLoader a) {
        return Float.TYPE;
    }
    
    public void k(final float a) {
        this.H = this.A.k(a);
    }
    
    public C(final la a) {
        final float a2 = 0.0f;
        super('F', a);
        this.k(a2);
    }
    
    public C(final float a, final la a) {
        super('F', a);
        this.k(a);
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.k(this.k());
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
    
    public float k() {
        return this.A.k(this.H);
    }
    
    @Override
    public String toString() {
        return Float.toString(this.k());
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return new Float(this.k());
    }
    
    public C(final int a, final la a) {
        super('F', a);
        this.H = a;
    }
}
