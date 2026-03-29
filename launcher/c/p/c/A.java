// 
// Decompiled by Procyon v0.6.0
// 

package c.p.c;

import java.util.Iterator;
import c.f.U;
import c.f.j;
import c.N;
import c.Z;
import c.f.La;
import c.ca;
import c.f.Yc;
import c.f.aa;
import c.G;
import c.c.f.M;
import c.k.L;
import c.ea;
import c.f;
import c.y;
import c.Da;
import c.i;

public class A implements i
{
    protected Da C;
    static final String L = "_r_";
    protected y h;
    static final String M = "c.p.c.l";
    protected Da f;
    protected f[] E;
    static final String K = "_getClass";
    static final String D = "_w_";
    static final String B = "_metaobject";
    static final String a = "_classobject";
    static final String k = "c.p.c.B";
    protected Da G;
    static final String J = "_setMetaobject";
    static final String l = "_getMetaobject";
    protected ea A;
    protected Da H;
    
    @Override
    public void k(y a2) throws ca {
        final String k = c.G.k(c.c.f.M.b(c.k.L.a("\u001e7\u00027\u0007%\u001d%\u0000x\u00009\u001b:\u0007x\u00063\u0012:\u00115\u0000x'7\u0019&\u00183T?\u0007v\u001a9\u0000v\u00129\u00018\u0010v\u001b$T4\u00069\u001f3\u001ax")));
        this.h = a2;
        a2 = (y)aa.k(k);
        try {
            this.k(((f)(a2 = (y)this.h.b("c.p.c.K"))).a());
            this.G = ((f)a2).k(c.p.c.J.g(c.d.i.g(c.p.i.g(Yc.m.k("j@\u007fB")))));
            this.C = ((f)a2).k(aa.k(c.G.k(c.c.f.M.b(c.k.L.a("\u0000$\u0015&'\"\u0015\"\u001d5")))));
            this.H = ((f)a2).k(c.p.c.J.g(c.d.i.g(c.p.i.g(Yc.m.k("j@\u007fBLW\u007fV")))));
            this.f = ((f)a2).k(aa.k(c.G.k(c.c.f.M.b(c.k.L.a("\"\u00067\u0004\u0001\u0006?\u00003")))));
            this.E = new f[] { this.h.b("java.lang.Object") };
        }
        catch (final ca a2) {
            throw new RuntimeException(c.p.c.J.g(c.d.i.g(c.p.i.g(Yc.m.k("tShSmAwAj\u001cj]q^m\u001clWx^{Qj\u001cMSsBrW>[m\u0012p]j\u0012x]k\\z\u0012q@>Pl]uWp\u001c")))));
        }
        catch (final La a2) {
            throw new RuntimeException(aa.k(c.G.k(c.c.f.M.b(c.k.L.a("\u001e7\u00027\u0007%\u001d%\u0000x\u00009\u001b:\u0007x\u00063\u0012:\u00115\u0000x'7\u0019&\u00183T?\u0007v\u001a9\u0000v\u00129\u00018\u0010v\u001b$T4\u00069\u001f3\u001ax")))));
        }
    }
    
    public A() {
        final y h = null;
        this.h = h;
        this.A = new ea();
    }
    
    private /* synthetic */ void a(final f a) throws c.M, ca {
        final N[] a2 = a.a();
        int n;
        int i = n = 0;
        N[] array = a2;
        while (i < array.length) {
            final N n2;
            final int k;
            if (((k = (n2 = a2[n]).k()) & 0x1) != 0x0 && (k & 0x10) == 0x0) {
                final int n3 = k | 0x8;
                final N n4 = n2;
                final String a3 = n4.a();
                final f a4 = n4.a();
                final Da j = Z.k(a4, "_r_" + a3, this.E, null, this.H, Da.K.k(a3), a);
                final int n5 = 2;
                final Da a5 = j;
                a5.k(n3);
                a.k(a5);
                final f[] a6 = new f[n5];
                final int n6 = 1;
                final f[] array2 = a6;
                array2[0] = this.h.b("java.lang.Object");
                array2[n6] = a4;
                final Da l = Z.k(c.f.J, new StringBuilder().insert(0, "_w_").append(a3).toString(), a6, null, this.f, Da.K.k(a3), a);
                l.k(n3);
                a.k(l);
            }
            i = ++n;
            array = a2;
        }
    }
    
    public boolean a(final f a, final f a, final f a) throws c.M, c, ca {
        if (a.C()) {
            throw new c(new StringBuilder().insert(0, aa.k(c.G.k(c.c.f.M.b(Yc.m.k("_0r?s%<#y7p4\u007f%<0rqu?h4n7}2yk<"))))).append(a.k()).toString());
        }
        if (a.a(this.h.b("c.p.c.B"))) {
            throw new c(new StringBuilder().insert(0, c.p.c.J.g(c.d.i.g(c.p.i.g(c.k.L.a("x\u0019U\u0016T\f\u001b\n^\u001eW\u001dX\f\u001b\u0019\u001b\u000bN\u001aX\u0014Z\u000bHXT\u001e\u001b;W\u0019H\u000bv\u001dO\u0019T\u001aQ\u001dX\f\u0001X"))))).append(a.k()).toString());
        }
        if (a.a(this.h.b("c.p.c.l"))) {
            throw new c(new StringBuilder().insert(0, aa.k(c.G.k(c.c.f.M.b(Yc.m.k("_0r?s%<#y7p4\u007f%<0<\"i3\u007f=}\"oqs7<\u001cy%}>~;y2hk<"))))).append(a.k()).toString());
        }
        this.k(a);
        return this.k(a, a, a);
    }
    
    private /* synthetic */ void k(final f a) {
        final N[] a2 = a.a();
        int n;
        int i = n = 0;
        N[] array = a2;
        while (i < array.length) {
            final N n2;
            final int k;
            if (((k = (n2 = a2[n]).k()) & 0x1) != 0x0 && (k & 0x10) == 0x0) {
                final String a3 = n2.a();
                this.A.k(n2, a, "_r_" + a3);
                this.A.a(n2, a, "_w_" + a3);
            }
            i = ++n;
            array = a2;
        }
    }
    
    public boolean k(final String a, final String a, final String a) throws c.M, ca {
        return this.a(this.h.b(a), this.h.b(a), this.h.b(a));
    }
    
    public void k(j a) throws La {
        if (j.C < 50) {
            return;
        }
        Object o = a = (j)a.k().iterator();
        while (((Iterator)o).hasNext()) {
            ((Iterator<U>)a).next().k(this.h);
            o = a;
        }
    }
    
    @Override
    public void k(final y a, final String a) throws c.M, ca {
        a.b(a).k(this.A);
    }
    
    public boolean k(final Class a, final Class a, final Class a) throws c.M, ca {
        return this.k(a.getName(), a.getName(), a.getName());
    }
    
    private /* synthetic */ boolean k(final f a, final f a, final f a) throws c.M, ca {
        if (a.k(aa.k(c.d.i.g(c.p.i.g(c.k.L.a("\t9=0>?/5-9"))))) != null) {
            return false;
        }
        a.k(c.p.c.J.g(c.G.k(c.c.f.M.b(Yc.m.k("c]WTT[EQG]")))), new byte[0]);
        final f b;
        final boolean a2 = !a.k(b = this.h.b("c.p.c.L"));
        if (a2) {
            a.k(b);
        }
        this.k(a, a2);
        this.a(a);
        if (a2) {
            final N a3;
            (a3 = new N(this.h.b("c.p.c.l"), "_metaobject", a)).k(4);
            final String a4 = "_getMetaobject";
            a.k(a3, N.A.k(a));
            a.k(Z.k(a4, a3));
            a.k(Z.a("_setMetaobject", a3));
        }
        final N a6;
        final N a5 = a6 = new N(this.h.b("c.p.c.B"), "_classobject", a);
        a6.k(10);
        a.k(a6, N.A.a(a, new String[] { a.k() }));
        final boolean b2 = true;
        a.k(Z.k("_getClass", a5));
        return b2;
    }
    
    private /* synthetic */ void k(int a, final f a, Da a, final int a, boolean a) throws c.M, ca {
        final String a2 = a.a();
        if (this.k(a2)) {
            return;
        }
        Da da2 = null;
        Label_0111: {
            Da da;
            if (a.k() == a) {
                if (c.La.h(a)) {
                    return;
                }
                da = a;
                if (c.La.k(a)) {
                    a &= 0xFFFFFFEF;
                    (da2 = da).k(a);
                    break Label_0111;
                }
            }
            else {
                if (c.La.k(a)) {
                    return;
                }
                a &= 0xFFFFFEFF;
                final Da a3;
                da = (a3 = Z.a(this.k(a, a), a));
                a3.k(a);
                a.k(a3);
            }
            da2 = da;
        }
        da2.l(new StringBuilder().insert(0, "_m_").append(a).append(c.p.c.J.g(c.d.i.g(c.p.i.g(c.k.L.a("'"))))).append(a2).toString());
        Da da3;
        if (c.La.l(a)) {
            a = (boolean)this.C;
            da3 = a;
        }
        else {
            a = (boolean)this.G;
            da3 = a;
        }
        final Da k;
        a = (k = Z.k(da3.g(), a2, a.a(), a.k(), (Da)a, Da.K.k(a), a));
        k.k(a);
        a.k(k);
    }
    
    private /* synthetic */ void k(final f a, final boolean a) throws c.M, ca {
        final Da[] a2 = a.a();
        int a3;
        int i = a3 = 0;
        Da[] array = a2;
        while (i < array.length) {
            final Da a4;
            final int k;
            if (c.La.g(k = (a4 = a2[a3]).k()) && !c.La.a(k)) {
                this.k(k, a, a4, a3, a);
            }
            i = ++a3;
            array = a2;
        }
    }
}
