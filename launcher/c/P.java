// 
// Decompiled by Procyon v0.6.0
// 

package c;

import ru.excalibur.launcher.d.I;
import c.p.h.L;
import ru.excalibur.launcher.j.B;
import c.f.La;
import java.util.Hashtable;
import c.f.c;
import c.f.ea;
import c.f.Sa;
import java.util.Map;
import c.f.U;
import c.f.j;
import c.h.A;
import c.f.mb;

class P
{
    private static final String H = "_added_m$";
    
    static int k(final mb a, final f[] a, final int a) {
        return A.k(a, a, a);
    }
    
    private static /* synthetic */ String k(final h a, j a, final Da a) throws La, M {
        final Hashtable k;
        String string;
        if ((string = (String)(k = a.k()).get(a)) == null) {
            do {
                string = new StringBuilder().insert(0, "_added_m$").append(a.a()).toString();
            } while (a.k(string) != null);
            final n a2;
            (a2 = new n()).a(a.k().k(), a.k());
            final U u = new U(a.a(), string, a.k(), a2);
            final Hashtable hashtable = k;
            final j j = a;
            final U u2 = u;
            u2.k(Sa.b(u2.k()));
            u.k(new ea(a.a()));
            j.a(u);
            hashtable.put(a, string);
            a = (j)a.a();
            if (a != null) {
                ((g.Fa)a).k(new Da(u, a));
            }
        }
        return string;
    }
    
    protected static int k(final f a, j a, final Da a2, final boolean a, f[] a, final f a, final Da.K a, final mb a) throws M {
        if (!(a instanceof h)) {
            throw new M(new StringBuilder().insert(0, q.a(ru.excalibur.launcher.f.c.c.L.g(L.k(B.k(":\u000b<J<\u000f;\u00069\u00181\u0004?J;\u00069\u0019+"))))).append(a.k()).toString());
        }
        if (!a) {
            a.h(0);
        }
        a = (f[])(Object)k(a, a, a ? 0 : 1);
        int k;
        String s;
        Da a3;
        String a4;
        if (a == null) {
            k = 0;
            s = Da.K.b();
            a3 = a2;
            a4 = s;
        }
        else {
            k = a.k(a);
            s = a.a();
            a3 = a2;
            a4 = s;
        }
        k(a3, a4);
        try {
            a = (j)k((h)a, a, a2);
        }
        catch (final La a2) {
            throw new M((Throwable)a2);
        }
        mb a5;
        f a6;
        if (a) {
            a5 = a;
            a.I(mb.S, (String)a, s);
            a6 = a;
        }
        else {
            a5 = a;
            a.g(mb.S, (String)a, s);
            a6 = a;
        }
        k(a5, a6);
        if (a < k + 2) {
            a = (f[])(Object)(k + 2);
        }
        return (int)(Object)a;
    }
    
    private static /* synthetic */ void k(final mb a, final f a) {
        if (a.k()) {
            final ba ba;
            if ((ba = (ba)a) != f.J) {
                final String c = ba.C();
                final ba ba2 = ba;
                a.l(c);
                a.b(c, ba2.l(), ba.I());
            }
            a.E(ba.a());
            return;
        }
        final int a2 = 176;
        a.b(a);
        a.E(a2);
    }
    
    private static /* synthetic */ void k(final Da a, final String a) throws M {
        if (!a.equals(a.k().a())) {
            throw new M(new StringBuilder().insert(0, I.a(ru.excalibur.launcher.f.c.c.L.g(ru.excalibur.launcher.f.c.f.B.k(c.f.c.B.C("EpSrBgV\"_gFj]f\u0012u[vZ\"S\"PcV\"AkUlSvGpW8\u0012"))))).append(a.k().k()).append('.').append(a.a()).toString());
        }
    }
    
    static mb k(final f a, j a, final Da a, final f[] a, final f a, final Da.K a) throws M {
        final boolean l = c.La.l(a.k());
        final mb a2 = new mb(a.a(), 0, 0);
        a = (j)k(a, a, a, l, a, a, a, a2);
        final boolean a3 = l;
        final mb mb = a2;
        mb.F((int)a);
        mb.k(a3, a, 0);
        return mb;
    }
    
    public static Da k(final f a, String a, final f[] a, f[] a2, final Da a, final Da.K a, final f a) throws M {
        ((a)(a = (String)new Da(a, a, a, a))).k(a.k());
        try {
            ((a)a).k(a2);
        }
        catch (final ca a2) {
            throw new M((ca)(Object)a2);
        }
        a2 = (f[])(Object)k(a, a.k(), a, a, a, a);
        final String s = a;
        ((a)s).k().k(((mb)(Object)a2).k());
        return (Da)s;
    }
}
