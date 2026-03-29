// 
// Decompiled by Procyon v0.6.0
// 

package c.p.f;

import c.N;
import c.Z;
import c.La;
import java.lang.reflect.Method;
import c.f.h.m;
import c.f.Ja;
import ru.excalibur.launcher.f.c.f.B;
import c.p.h.L;
import c.g;
import c.M;
import c.ca;
import c.T;
import c.y;
import java.util.Hashtable;
import c.Da;
import c.f;
import c.i;

public class c implements i
{
    private f[] E;
    private static final String K = "objectId";
    private static final String D = "_getObjectId";
    private Da B;
    private static final String a = "importer";
    private static final String k = "c.p.f.K";
    private Hashtable G;
    private Da J;
    private y l;
    private f[] A;
    private f[] H;
    
    private /* synthetic */ void k(f a) throws M, ca {
        f f = a;
        f g;
        while ((g = f.g()) != null) {
            try {
                g.k((f[])null);
            }
            catch (final ca ca) {
                final f a2 = f = g;
                a2.k(T.k(a2));
                a = a2;
            }
        }
    }
    
    @Override
    public void k(final y a) throws ca {
        final String a2 = "c.p.f.K";
        this.l = a;
        final f b;
        this.B = (b = a.b(a2)).k(Ja.k(M.a(L.k(c.f.ca.Aa.a("c]wEd@a")))));
        this.J = b.k(c.p.f.g.g(ru.excalibur.launcher.f.c.f.B.g(m.b(g.a("\u0015}\u0001e\u0012`\u0017A\u0007s\u0007{\u0010")))));
        this.H = a.k(new String[] { "c.p.f.J", Ja.k(M.a(L.k(c.f.ca.Aa.a("l\\q")))) });
        this.A = a.k(new String[] { c.p.f.g.g(ru.excalibur.launcher.f.c.f.B.g(m.b(g.a("x\u0012d\u0012<\u001a}]A\u0016`\u001as\u001f{\ts\u0011~\u0016")))), "c.p.f.L" });
        this.E = new f[] { a.b("c.p.f.l") };
    }
    
    @Override
    public void k(final y a, final String a) {
    }
    
    private /* synthetic */ f k(f a2, final Class a) throws M, ca {
        final int k;
        if (La.a(k = a2.k()) || La.h(k) || !La.g(k)) {
            throw new M(new StringBuilder().insert(0, a2.k()).append(Ja.k(M.a(m.b(g.a("\u0006\u0010S\u000eR]D\u0018\u0006\rS\u001fJ\u0014EQ\u0006\u0013I\u0013\u000b\u0013G\tO\u000bCQ\u0006\u001cH\u0019\u0006\u0013I\u0013\u000b\u001cD\u000eR\u000fG\u001eRS"))))).toString());
        }
        final f a3 = a2 = this.l.k(a2.k(), a2.g());
        a3.k(this.A);
        final N n = new N(this.l.b("c.p.f.J"), "importer", a2);
        final int a4 = 0;
        final N a5 = n;
        a5.k(2);
        a3.k(a5, N.A.k(a4));
        final N a6 = new N(f.h, "objectId", a2);
        final int a7 = 1;
        final N a8 = a6;
        a8.k(2);
        a3.k(a8, N.A.k(a7));
        a3.k(Z.k("_getObjectId", a6));
        a3.k(T.k(a3));
        a2.k(T.k(this.H, null, a2));
        try {
            this.k(a2, a.getMethods());
            return a2;
        }
        catch (final SecurityException a2) {
            throw new M((Throwable)a2);
        }
    }
    
    public c() {
        this.G = new Hashtable();
    }
    
    public synchronized boolean k(Class a) throws M, ca {
        final String name = ((Class)a).getName();
        if (this.G.get(name) != null) {
            return false;
        }
        a = this.k(this.l.b(name), (Class)a);
        this.G.put(name, a);
        this.k(a);
        return true;
    }
    
    public boolean k(final String a) {
        return this.G.get(a) != null;
    }
}
