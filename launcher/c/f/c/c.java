// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import c.f.la;
import java.io.IOException;
import java.lang.reflect.Method;
import c.y;
import c.f.TA;
import ru.excalibur.launcher.f.d.f.g;

public class c extends B
{
    K H;
    
    @Override
    Class k(final ClassLoader a) throws ClassNotFoundException {
        if (this.H == null) {
            throw new ClassNotFoundException(TA.k(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.p.f.c.k(g.k("gu)npjl:zjly`|`\u007fm")))));
        }
        return B.k(a, this.H.k());
    }
    
    @Override
    public String toString() {
        return this.H.toString();
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) throws ClassNotFoundException {
        return c.f.c.A.k(a, this.k(a), a, this.H);
    }
    
    public void k(final K a) {
        this.H = a;
    }
    
    @Override
    public void k(final M a) throws IOException {
        a.a();
        this.H.k(a);
    }
    
    public c(final K a, final la a) {
        super('@', a);
        this.H = a;
    }
    
    public K k() {
        return this.H;
    }
    
    public c(final la a) {
        this(null, a);
    }
    
    @Override
    public void k(final L a) {
        a.k(this);
    }
}
