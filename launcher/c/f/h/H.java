// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.f.Ja;
import c.f.ca;
import java.util.HashSet;
import java.util.HashMap;
import c.f.U;
import c.f.La;
import c.f.Ua;
import java.util.Map;
import java.util.Set;
import c.f.L;

public class H implements L
{
    private f[] l;
    Set A;
    Map H;
    
    private /* synthetic */ boolean k(final int a, final Ua a, final f a) throws La {
        this.l[a] = a;
        final int i;
        if ((i = a.I(a)) == 170) {
            final boolean b = false;
            this.k(a, a, a);
            return b;
        }
        if (i == 171) {
            final boolean b2 = false;
            this.a(a, a, a);
            return b2;
        }
        if (c.f.h.h.g(i) || i == 169 || i == 191) {
            return false;
        }
        if (c.f.h.h.a(i)) {
            final int k = c.f.h.h.k(a, a);
            if (i == 168 || i == 201) {
                final f f;
                if ((f = this.H.get(new Integer(k))) == null) {
                    final f a2 = new f(k, a);
                    this.H.put(new Integer(k), a2);
                    this.g(k, a, a2);
                }
                else {
                    f.a(a);
                }
            }
            else {
                this.g(k, a, a);
                if (c.f.h.h.k(i)) {
                    return false;
                }
            }
        }
        return true;
    }
    
    public f[] k(U a) throws La {
        final Ua k = ((ca)(a = (U)a.k())).k();
        this.l = new f[((ca)a).g()];
        final U u = a;
        final int a2 = 0;
        this.H.clear();
        this.A.clear();
        this.g(a2, k, null);
        a = (U)((ca)u).k();
        int n;
        int i = n = 0;
        U u2 = a;
        while (i < ((Ja)u2).k()) {
            this.g(((Ja)a).a(n), k, this.l[((Ja)a).k(n)]);
            i = ++n;
            u2 = a;
        }
        return this.l;
    }
    
    private /* synthetic */ void g(int a, final Ua a, final f a) throws La {
        if (this.A.contains(new Integer(a))) {
            return;
        }
        this.A.add(new Integer(a));
        final int c = a.C();
        a.k(a);
        do {
            a = a.k();
        } while (this.k(a, a, a) && a.k());
        a.k(c);
    }
    
    public H() {
        this.H = new HashMap();
        this.A = new HashSet();
    }
}
