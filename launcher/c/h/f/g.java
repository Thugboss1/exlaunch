// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.ca;
import c.h.E;
import c.h.M;

public class g extends B
{
    private B A;
    private g H;
    
    @Override
    public B k() {
        return this.A;
    }
    
    public int k() {
        return k(this);
    }
    
    public g(final B a, final g a) {
        this.A = a;
        this.H = a;
    }
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
    
    public void g(final B a) {
        this.A = a;
    }
    
    public g k(int a) {
        g h = this;
        int n = a;
        while (true) {
            --a;
            if (n <= 0) {
                break;
            }
            h = h.H;
            n = a;
        }
        return h;
    }
    
    public B g() {
        return this.A;
    }
    
    public static g k(final B a, final B a, final B a) {
        return new g(a, new g(a, new g(a)));
    }
    
    public g(final B a) {
        final g h = null;
        this.A = a;
        this.H = h;
    }
    
    @Override
    public g k() {
        return this.H;
    }
    
    @Override
    public B a() {
        return this.H;
    }
    
    public static int k(g a) {
        if (a == null) {
            return 0;
        }
        int n = 0;
        g h = null;
        while (h != null) {
            h = a.H;
            ++n;
            a = h;
        }
        return n;
    }
    
    public boolean k(final B a, final B a) {
        g g = this;
        g h = this;
        while (g != null) {
            if (h.A == a) {
                final boolean b = true;
                h.A = a;
                return b;
            }
            g = (h = h.H);
        }
        return false;
    }
    
    @Override
    public void a(final B a) {
        this.H = (g)a;
    }
    
    public void k(final g a) {
        this.H = a;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb;
        (sb = new StringBuffer()).append(ru.excalibur.launcher.k.L.a(ru.excalibur.launcher.d.g.k(B.g(c.f.f.B.i.k(":+")))));
        sb.append(this.k());
        sb.append('>');
        g h;
        g g = h = this;
        while (h != null) {
            final StringBuffer sb2 = sb;
            sb2.append(' ');
            final B a = g.A;
            sb2.append((a == null) ? ca.a(c.g.b(E.a(ru.excalibur.launcher.p.g.a("\u0014\u000e]\fD^")))) : a.toString());
            g = (h = g.H);
        }
        final StringBuffer sb3 = sb;
        sb3.append(')');
        return sb3.toString();
    }
    
    @Override
    public void k(final B a) {
        this.A = a;
    }
    
    public static g k(final g a, final B a) {
        return k(a, new g(a));
    }
    
    public static g k(final g a, final g a) {
        if (a == null) {
            return a;
        }
        g g = a;
        g h = a;
        while (g.H != null) {
            g = (h = h.H);
        }
        h.H = a;
        return a;
    }
}
