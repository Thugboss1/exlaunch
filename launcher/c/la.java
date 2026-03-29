// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.aa;
import c.f.h.K;
import c.a.H;
import ru.excalibur.launcher.d.G;
import c.f.mb;
import c.f.j;

class la extends P
{
    private static final int A = 0;
    private static final int H = 2;
    
    protected static mb k(final f a, final j a, int a, final Da a, final f[] a, final Da.K a) throws M {
        final int a2 = a.a();
        final mb a3 = new mb(a.a(), 0, 0);
        final boolean b = a != 0;
        final int a4 = 0;
        final mb mb = a3;
        final int n = 0;
        mb.k((boolean)(n != 0), a, n);
        mb.h(a4);
        int k;
        Da da;
        if (!b) {
            k = 1;
            da = a;
            a3.k(a2, "<init>", K.a(c.f.h.f.g(c.a.H.k(G.b("PJ.")))));
        }
        else if (a == 2) {
            da = a;
            final mb mb2 = a3;
            k = mb2.k(a, 1) + 1;
            mb2.k(a2, "<init>", aa.k(a));
        }
        else {
            k = P.k(a3, a, 1);
            int n2;
            int n3;
            int n4;
            if (a == null) {
                n2 = 2;
                a = (int)Da.K.g();
                n3 = k;
                n4 = n2;
            }
            else {
                n2 = a.k(a3) + 2;
                a = (int)a.k();
                n3 = k;
                n4 = n2;
            }
            if (n3 < n4) {
                k = n2;
            }
            a3.k(a2, "<init>", (String)a);
            da = a;
        }
        mb mb3;
        int a5;
        if (da == null) {
            (mb3 = a3).k(177);
            a5 = k;
        }
        else {
            final int i = P.k(a, a, a, false, a, f.J, a, a3);
            if (k < i) {
                k = i;
            }
            mb3 = a3;
            a5 = k;
        }
        mb3.F(a5);
        return a3;
    }
    
    public static l k(final f[] a, f[] a, final int a, final Da a, final Da.K a, final f a) throws M {
        try {
            final l i;
            final l l = i = new l(a, a);
            i.k(a);
            a = (f[])(Object)k(a, a.k(), a, a, a, a);
            i.k().k(((mb)(Object)a).k());
            return l;
        }
        catch (final ca a2) {
            throw new M(a2);
        }
    }
}
