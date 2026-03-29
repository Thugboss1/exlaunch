// 
// Decompiled by Procyon v0.6.0
// 

package c.d;

import java.util.Iterator;
import java.util.Map;
import ru.excalibur.launcher.f.p.B;
import c.f.Ja;
import c.M;
import java.security.ProtectionDomain;
import c.ca;
import c.p.f.K;
import c.h.D;
import c.f;
import c.C;
import java.lang.ref.WeakReference;
import c.y;

public class a extends y
{
    protected L G;
    protected WeakReference J;
    protected i l;
    protected C A;
    boolean H;
    
    public void a(final f a) {
        super.k(a.k(), a, false);
    }
    
    protected a(final ClassLoader a, final y a, final L a, final boolean a) {
        final boolean h = true;
        super(a);
        this.l = new i();
        this.H = h;
        this.G = a;
        this.J = new WeakReference((T)a);
        if (a != null) {
            this.a(this.A = new C(a));
        }
        this.G = true;
        if (!a && a == null) {
            this.H = true;
        }
    }
    
    public synchronized void k(final f a) {
        if (this.G.k()) {
            a.k();
        }
        this.a.remove(a.k());
        this.l.put(a.k(), a);
    }
    
    public boolean k() {
        return false;
    }
    
    public synchronized void C(final String a) {
        this.a.remove(a);
        this.l.remove(a);
    }
    
    protected f H(final String a) {
        final f f;
        if ((f = this.a.get(a)) != null) {
            return f;
        }
        synchronized (this.l) {
            return (f)this.l.get(a);
        }
    }
    
    @Override
    public ClassLoader a() {
        final ClassLoader g;
        if ((g = this.g()) == null && !this.H) {
            throw new IllegalStateException(c.p.f.K.k(c.h.D.k(c.f.h.f.k(c.h.D.a("w]UBG}[PPTF\u0011\\PG\u0011VTQ_\u0014VUCVPST\u0014R[]XTWEQU")))));
        }
        return g;
    }
    
    public synchronized f E(final String a) throws ca {
        this.l.remove(a);
        f k;
        if ((k = this.a.get(a)) == null) {
            if ((k = this.k(a, true)) == null) {
                throw new ca(a);
            }
            super.k(a, k, false);
        }
        return k;
    }
    
    @Override
    protected void k(final String a, final f a, final boolean a) {
        if (a) {
            super.k(a, a, a);
            return;
        }
        if (this.G.k()) {
            a.k();
        }
        this.l.put(a, a);
    }
    
    static {
        y.E = false;
        y.K = false;
    }
    
    @Deprecated
    protected a(final ClassLoader a, final y a, final L a) {
        this(a, a, a, false);
    }
    
    @Override
    public Class k(final f a, final ClassLoader a, final ProtectionDomain a) throws M {
        this.a(a);
        return super.k(a, this.g(), a);
    }
    
    protected ClassLoader g() {
        return (ClassLoader)this.J.get();
    }
    
    public void g() {
        this.k((c.L)this.A);
        this.A.k();
        this.a.clear();
        this.l.clear();
    }
    
    @Override
    protected f k(final String a) {
        f f;
        if ((f = this.H(a)) == null) {
            int n = 0;
            final ClassLoader g;
            if ((g = this.g()) != null) {
                final int lastIndex = a.lastIndexOf(36);
                ClassLoader classLoader;
                String s;
                if (lastIndex < 0) {
                    final String string = new StringBuilder().insert(0, a.replaceAll(ru.excalibur.launcher.k.f.L.a(ru.excalibur.launcher.f.p.B.a(c.f.h.f.k(Ja.a("m\u000b\u0018\n")))), c.p.f.K.k(c.h.D.k(c.M.b(c.h.D.a("\u0005")))))).append(ru.excalibur.launcher.k.f.L.a(ru.excalibur.launcher.f.p.B.a(c.f.h.f.k(Ja.a("\u00184Z6E$"))))).toString();
                    classLoader = g;
                    s = string;
                }
                else {
                    final StringBuilder sb = new StringBuilder();
                    final int n2 = 0;
                    final String string2 = sb.insert(n2, a.substring(n2, lastIndex).replaceAll(c.p.f.K.k(c.h.D.k(c.M.b(c.h.D.a("{v\u000ew")))), ru.excalibur.launcher.k.f.L.a(ru.excalibur.launcher.f.p.B.a(c.f.h.f.k(Ja.a("x")))))).append(a.substring(lastIndex)).append(c.p.f.K.k(c.h.D.k(c.M.b(c.h.D.a("\u000eILKSY"))))).toString();
                    classLoader = g;
                    s = string2;
                }
                n = ((classLoader.getResource(s) != null) ? 1 : 0);
            }
            if (n == 0) {
                final Map k;
                final Map map = k = this.G.k();
                synchronized (map) {
                    final Iterator iterator = k.values().iterator();
                    a a2;
                Label_0307:
                    do {
                        Iterator iterator2 = iterator;
                        while (iterator2.hasNext()) {
                            if (!(a2 = (a)iterator.next()).k()) {
                                continue Label_0307;
                            }
                            iterator2 = iterator;
                            this.G.k(a2.a());
                        }
                        return f;
                    } while ((f = a2.H(a)) == null);
                    return f;
                }
            }
        }
        return f;
    }
}
