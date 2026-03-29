// 
// Decompiled by Procyon v0.6.0
// 

package c.p;

import c.M;
import c.a;
import c.f.TA;
import c.h.E;
import c.f.ca;
import c.p.c.K;
import c.La;
import ru.excalibur.launcher.f.f.L;
import c.g;
import java.util.UUID;
import java.util.HashMap;

public abstract class B
{
    private final String A;
    public static HashMap H;
    
    public B(final String a) {
        final String string = UUID.randomUUID().toString();
        B.H.put(string, this);
        this.A = K.a(La.a(L.a(g.a("h9*p6p3b)b4?4~/}3?\u0003p,}\"p#zi1*p6p3b)b4?4~/}3?\u0003p,}\"p#znr!},s!r+bnv%eh3")))) + string + TA.k(E.k(c.p.h.L.k(ca.Aa.a("\u0007#\f$WoV\u007fI~\rd@}\u0005EG`@iQQxq")))) + a + K.a(La.a(L.a(g.a("li*"))));
    }
    
    public static void a(final a a, final B a) throws M {
        a.C(a.toString());
    }
    
    public static void k(final a a, final B a) throws M {
        a.k(a.toString(), false);
    }
    
    public String k() {
        return this.A;
    }
    
    static {
        B.H = new HashMap();
    }
    
    @Override
    public String toString() {
        return this.k();
    }
    
    public abstract void k(final Object[] p0);
    
    public static int k(final a a, final B a, final int a) throws M {
        return a.k(a, a.toString());
    }
    
    public static void k(final a a, final B a, final boolean a) throws M {
        a.k(a.toString(), a);
    }
}
