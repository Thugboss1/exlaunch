// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import c.y;
import c.ca;
import ru.excalibur.launcher.f.h.c.I;
import c.p.f.K;
import ru.excalibur.launcher.f.c.c.L;
import c.f.la;

public class H extends B
{
    B[] A;
    B H;
    
    public B[] k() {
        return this.A;
    }
    
    public void k(final B[] a) {
        this.A = a;
        if (a != null && a.length > 0) {
            this.H = a[0];
        }
    }
    
    public H(final B a, final la a) {
        final B[] a2 = null;
        super('[', a);
        this.H = a;
        this.A = a2;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer(L.b(K.g(ru.excalibur.launcher.k.f.L.g(L.k("$")))));
        if (this.A != null) {
            int n;
            int i = n = 0;
            H h = this;
            while (i < h.A.length) {
                final StringBuffer sb2 = sb;
                final B[] a = this.A;
                final int n2 = n;
                sb2.append(a[n2].toString());
                if (n2 + 1 < this.A.length) {
                    sb.append(ru.excalibur.launcher.f.f.L.k(ca.k(ru.excalibur.launcher.d.c.L.k(I.Z.S.a("-V")))));
                }
                i = ++n;
                h = this;
            }
        }
        final StringBuffer sb3 = sb;
        sb3.append(L.b(K.g(ru.excalibur.launcher.k.f.L.g(L.k("\"")))));
        return sb3.toString();
    }
    
    public B k() {
        return this.H;
    }
    
    @Override
    public void k(final c.f.c.L a) {
        a.k(this);
    }
    
    @Override
    Object k(final ClassLoader a, final y a, final Method a) throws ClassNotFoundException {
        if (this.A == null) {
            throw new ClassNotFoundException(new StringBuilder().insert(0, L.b(K.g(ru.excalibur.launcher.d.c.L.k(I.Z.S.a("%\u0002k\f9\u001f*\u0014k\b'\b&\b%\u00198M-\u0002>\u0003/Wk"))))).append(a.getName()).toString());
        }
        final int length = this.A.length;
        Class<?> clazz;
        if (this.H == null) {
            if ((clazz = a.getReturnType().getComponentType()) == null || length > 0) {
                throw new ClassNotFoundException(new StringBuilder().insert(0, ru.excalibur.launcher.f.f.L.k(ca.k(ru.excalibur.launcher.k.f.L.g(L.k("\u00009\r \u0007%B*\u00109\u00032B?\u001b;\u0007qB"))))).append(a.getName()).toString());
            }
        }
        else {
            clazz = this.H.k(a);
        }
        final Object instance = Array.newInstance(clazz, length);
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final Object o = instance;
            final B[] a2 = this.A;
            final int n3 = n++;
            Array.set(o, n3, a2[n3].k(a, a, a));
            i = n;
            n2 = length;
        }
        return instance;
    }
    
    public H(final la a) {
        final B[] a2 = null;
        final B h = null;
        super('[', a);
        this.H = h;
        this.A = a2;
    }
    
    @Override
    public void k(final M a) throws IOException {
        final int a2 = (this.A == null) ? 0 : this.A.length;
        final int i = 0;
        a.g(a2);
        int n = i;
        int n2 = a2;
        while (i < n2) {
            this.A[n].k(a);
            ++n;
            n2 = a2;
        }
    }
    
    @Override
    Class k(final ClassLoader a) throws ClassNotFoundException {
        if (this.H == null) {
            throw new ClassNotFoundException(ru.excalibur.launcher.f.f.L.k(ca.k(ru.excalibur.launcher.d.c.L.k(I.Z.S.a("\u0018nV`\u0004s\u0017xVu\u000fq\u0013!\u0005q\u0013b\u001fg\u001fd\u0012")))));
        }
        return Array.newInstance(this.H.k(a), 0).getClass();
    }
}
