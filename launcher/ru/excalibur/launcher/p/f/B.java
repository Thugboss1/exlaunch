// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.f;

import c.h.f;
import ru.excalibur.launcher.p.g;
import c.f.Ja;
import c.f.Yc;
import c.ea;
import c.G;
import c.M;
import c.p.c.i;
import c.p.f.K;
import c.q;
import java.util.HashMap;
import ru.excalibur.launcher.f.c.f.L;

public enum B implements L<ru.excalibur.launcher.p.f.L>
{
    J(c.p.c.i.k(K.g(q.g(c.f.f.B.g("ilmzvfqv\u000evg")))), 0) {
        {
            final String a3 = c.p.i.a(M.b(c.f.f.B.g(">c7bXb3`7s:r")));
            super(a, a2, null);
            final ru.excalibur.launcher.p.f.L k = this.k(G.a(a3));
            final int a4 = 8;
            final int n = 8;
            final ru.excalibur.launcher.p.f.L i = k.k(n, a4, n);
            final int a5 = 0;
            final int n2 = 0;
            i.k(n2, a5, (boolean)(n2 != 0));
            final ru.excalibur.launcher.p.f.L j = this.k(ea.g(c.c.f.M.k(ru.excalibur.launcher.f.f.f.K.k(c.f.f.B.g("@\\I]&V^\\ZUI@")))));
            final int a6 = 8;
            final int n3 = 8;
            j.k(n3, a6, n3).k(32, 0, false);
            this.k(G.a(c.p.i.a(M.b(c.f.f.B.g("4i2\u007fXb3`7s:r"))))).k(8, 12, 4).k(16, 16, false);
            final ru.excalibur.launcher.p.f.L l = this.k(ea.g(c.c.f.M.k(ru.excalibur.launcher.f.f.f.K.k(c.f.f.B.g("@XF]WKA^@M&]M_ILDM")))));
            final int a7 = 12;
            final int n4 = 4;
            l.k(n4, a7, n4).k(40, 16, false);
            final ru.excalibur.launcher.p.f.L m = this.k(G.a(c.p.i.a(M.b(c.f.f.B.g("n7h2y:c0rXb3`7s:r")))));
            final int a8 = 12;
            final int n5 = 4;
            m.k(n5, a8, n5).k(40, 16, true);
        }
    };
    
    private final HashMap<String, J> l;
    
    H(c.h.M.a(Ja.g(ru.excalibur.launcher.d.G.g(Yc.m.k("\r!\t7\u0012+\u0015;j;c")))), 1) {
        {
            final String a3 = f.a(ru.excalibur.launcher.f.f.L.a(g.a("0<9=V==?9,4-")));
            super(a, a2, null);
            final ru.excalibur.launcher.p.f.L k = this.k(c.p.f.g.g(a3));
            final int a4 = 8;
            final int n = 8;
            final ru.excalibur.launcher.p.f.L i = k.k(n, a4, n);
            final int a5 = 0;
            final int n2 = 0;
            i.k(n2, a5, (boolean)(n2 != 0));
            final ru.excalibur.launcher.p.f.L j = this.k(c.h.f.B.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.d.c.L.k(c.h.M.b("a h!\u0007*\u007f {)h<")))));
            final int a6 = 8;
            final int n3 = 8;
            j.k(n3, a6, n3).k(32, 0, false);
        }
    };
    
    protected J k(final String a) {
        ru.excalibur.launcher.p.f.L l;
        if ((l = this.l.get(a)) == null) {
            this.l.put(a, l = new ru.excalibur.launcher.p.f.L(a) {
                private int a;
                private boolean k;
                private int G;
                private final String J = a;
                private int l;
                private int A;
                private int H;
                
                public J k(final int a, final int a, final boolean a) {
                    this.l = a;
                    this.G = a;
                    this.k = a;
                    return this;
                }
                
                public J k(final int a, final int a, final int a) {
                    this.a = a;
                    this.A = a;
                    this.H = a;
                    return this;
                }
                
                @Override
                public int k() {
                    return this.l;
                }
                
                @Override
                public int C() {
                    return this.A;
                }
                
                @Override
                public int a() {
                    return this.G;
                }
                
                @Override
                public int b() {
                    return this.a;
                }
                
                @Override
                public String k() {
                    return this.J;
                }
                
                @Override
                public boolean k() {
                    return this.k;
                }
                
                @Override
                public int g() {
                    return this.H;
                }
            });
        }
        return l;
    }
    
    public ru.excalibur.launcher.p.f.L k(final Object a) {
        return this.l.get(a);
    }
}
