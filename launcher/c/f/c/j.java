// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.lang.reflect.Method;
import c.y;
import c.f.la;
import java.io.IOException;

public class j extends B
{
    int H;
    
    @Override
    Class k(final ClassLoader a) {
        return Character.TYPE;
    }
    
    @Override
    public String toString() {
        return Character.toString(this.k());
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.k(this.k());
    }
    
    public j(final int a, final la a) {
        super('C', a);
        this.H = a;
    }
    
    public char k() {
        return (char)this.A.D(this.H);
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) {
        return new Character(this.k());
    }
    
    public void k(final char a) {
        this.H = this.A.k((int)a);
    }
    
    public j(final char a, final la a) {
        super('C', a);
        this.k(a);
    }
    
    public j(final la a) {
        final char a2 = '\0';
        super('C', a);
        this.k(a2);
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
}
