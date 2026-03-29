// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.a;

import c.p.c.J;
import ru.excalibur.launcher.f.f.f.K;
import ru.excalibur.launcher.f.p.a;
import c.f.c;
import c.h.f;
import c.Z;
import ru.excalibur.launcher.k.d;

public class L
{
    private B G;
    private Object J;
    public static final L l;
    public static final L A;
    public static final L H;
    
    public L k(final Object a) {
        this.J = a;
        return this;
    }
    
    static {
        A = new L().k(B.H).k(d.k().k());
        H = new L().k(B.A).k((Object)a.a(c.k(f.k(Z.a("_rVkOi\"\u001e/\u001f/\u0019Rg-\u001f")))));
        l = new L().k(B.A).k((Object)J.g(K.a(c.h.f.B.g(c.k.L.a("5N<W%/I%\u0016OG$\u0002'I}")))));
    }
    
    private static /* synthetic */ B k(final B a) {
        if (a == null) {
            throw new l(a.a(c.k(c.h.f.B.g(Z.a(":\\\u001c@\u0006B\u000b[\u0010\\_A\u000bS\u0011V\u001e@\u001b\u0012\u0011]\u000b\u0012\u001bW\u0019[\u0011W\u001b\u0013")))));
        }
        return a;
    }
    
    public String a(final String a) throws l {
        return k(this.k()).k(a, this.k());
    }
    
    public B k() {
        return this.G;
    }
    
    public Object k() {
        return this.J;
    }
    
    public L k(final B a) {
        this.G = a;
        return this;
    }
    
    public String k(final String a) throws l {
        return k(this.k()).a(a, this.k());
    }
}
