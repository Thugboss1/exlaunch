// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.List;
import ru.excalibur.launcher.j.B;
import c.h.M;
import ru.excalibur.launcher.k.a;
import c.f.f.m;
import java.io.DataInputStream;
import java.util.Map;
import java.io.IOException;
import java.io.DataOutputStream;
import c.y;
import java.util.ArrayList;

public class U
{
    int D;
    int B;
    public static final String a = "<init>";
    public static final String k = "<clinit>";
    ArrayList G = g;
    int J;
    public static boolean l;
    String A;
    la H = a;
    
    public void g(final String a) {
        this.J = this.H.a(a);
        this.A = a;
    }
    
    public void k(final Q a) {
        this.a();
        if (this.G == null) {
            this.G = new ArrayList();
        }
        this.G.add(a);
    }
    
    public void k(final y a, final j a) throws La {
        if (a.b() >= 50) {
            this.k(a);
        }
        if (U.l) {
            this.a(a);
        }
    }
    
    public c a(final String a) {
        return c.a(this.G, a);
    }
    
    void k(final DataOutputStream a) throws IOException {
        a.writeShort(this.D);
        a.writeShort(this.J);
        a.writeShort(this.B);
        if (this.G == null) {
            a.writeShort(0);
            return;
        }
        a.writeShort(this.G.size());
        c.k(this.G, a);
    }
    
    public Q k() {
        return (Q)c.k(this.G, "Exceptions");
    }
    
    public String a() {
        return this.H.a(this.B);
    }
    
    public int k() {
        return this.D;
    }
    
    public U(final la a, final String a, final U a, final Map a) throws La {
        this(a);
        this.k(a, a, a);
    }
    
    public void a(String a) throws La {
        if (!this.g()) {
            return;
        }
        final ca k = this.k();
        final byte[] a2 = k.a();
        final int l;
        if ((l = k.k().l()) >= 0) {
            final la h = this.H;
            final String a3 = a;
            final la la = h;
            a = (String)Za.a(a2, l + 1);
            a = (String)la.G((int)a);
            Za.a(la.a(la.g(a3), (int)a), a2, l + 1);
        }
    }
    
    public boolean g() {
        return this.k().equals("<init>");
    }
    
    public la k() {
        return this.H;
    }
    
    public void a() {
        c.a(this.G, "Exceptions");
    }
    
    public void k() {
        c.a(this.G, "Code");
    }
    
    private /* synthetic */ void k(final DataInputStream a) throws IOException {
        this.D = a.readUnsignedShort();
        this.J = a.readUnsignedShort();
        this.B = a.readUnsignedShort();
        final int unsignedShort = a.readUnsignedShort();
        this.G = new ArrayList();
        int n;
        int i = n = 0;
        int n2 = unsignedShort;
        while (i < n2) {
            ++n;
            this.G.add(c.k(this.H, a));
            i = n;
            n2 = unsignedShort;
        }
    }
    
    private /* synthetic */ void k(U a, String a, final Map a) throws La {
        final la h = this.H;
        this.D = a.D;
        this.J = h.a(a);
        this.A = a;
        final U u = a;
        a = aa.k(u.H.a(u.B), a);
        this.B = h.a(a);
        this.G = new ArrayList();
        if ((a = (String)a.k()) != null) {
            this.G.add(((Q)a).k(h, a));
        }
        if ((a = (U)a.k()) != null) {
            this.G.add(((ca)a).k(h, a));
        }
    }
    
    public U(final la a, final String a, final String a) {
        final int d = 0;
        this(a);
        this.D = d;
        this.J = a.a(a);
        this.A = a;
        this.B = this.H.a(a);
    }
    
    public ca k() {
        return (ca)c.k(this.G, "Code");
    }
    
    void a(final la a) {
        final ArrayList g = new ArrayList();
        final c k;
        if ((k = this.k("RuntimeInvisibleAnnotations")) != null) {
            g.add(k.k(a, (Map)null));
        }
        final c i;
        if ((i = this.k("RuntimeVisibleAnnotations")) != null) {
            g.add(i.k(a, (Map)null));
        }
        final c j;
        if ((j = this.k("RuntimeInvisibleParameterAnnotations")) != null) {
            g.add(j.k(a, (Map)null));
        }
        final c l;
        if ((l = this.k("RuntimeVisibleParameterAnnotations")) != null) {
            g.add(l.k(a, (Map)null));
        }
        final J m;
        if ((m = (J)this.k("AnnotationDefault")) != null) {
            g.add(m);
        }
        final Q k2;
        if ((k2 = this.k()) != null) {
            g.add(k2);
        }
        final c k3;
        if ((k3 = this.k("Signature")) != null) {
            g.add(k3.k(a, (Map)null));
        }
        this.G = g;
        this.J = a.a(this.k());
        this.B = a.a(this.a());
        this.H = a;
    }
    
    public void a(y a) throws La {
        final ca k;
        if ((k = this.k()) != null) {
            a = (y)m.k(a, this);
            k.k((Yc)a);
        }
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, this.k()).append(ru.excalibur.launcher.k.a.b(ru.excalibur.launcher.j.B.a(M.k(ru.excalibur.launcher.k.a.k("Y"))))).append(this.a()).toString();
    }
    
    public int k(final int a) {
        final ca k;
        if ((k = this.k()) == null) {
            return -1;
        }
        final ra ra;
        if ((ra = (ra)k.k("LineNumberTable")) == null) {
            return -1;
        }
        return ra.a(a);
    }
    
    U(final la a, final DataInputStream a) throws IOException {
        this(a);
        this.k(a);
    }
    
    public void k(final String a) {
        if (!a.equals(this.a())) {
            this.B = this.H.a(a);
        }
    }
    
    void k(final la a) {
        this.J = a.a(this.k());
        this.B = a.a(this.a());
        this.G = c.k(this.G, a);
        this.H = a;
    }
    
    public void k(final ca a) {
        this.k();
        if (this.G == null) {
            this.G = new ArrayList();
        }
        this.G.add(a);
    }
    
    public String k() {
        if (this.A == null) {
            this.A = this.H.a(this.J);
        }
        return this.A;
    }
    
    public List k() {
        if (this.G == null) {
            this.G = new ArrayList();
        }
        return this.G;
    }
    
    public void k(final int a) {
        this.D = a;
    }
    
    public boolean a() {
        final String k;
        return !(k = this.k()).equals("<init>") && !k.equals("<clinit>");
    }
    
    static {
        U.l = false;
    }
    
    public void k(final c a) {
        if (this.G == null) {
            this.G = new ArrayList();
        }
        c.a(this.G, a.k());
        this.G.add(a);
    }
    
    public c k(final String a) {
        return c.k(this.G, a);
    }
    
    public void k(y a) throws La {
        final ca k;
        if ((k = this.k()) != null) {
            a = (y)m.k(a, this);
            k.k((A)a);
        }
    }
    
    public boolean k() {
        return this.k().equals("<clinit>");
    }
}
