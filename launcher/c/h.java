// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.Oc;
import java.io.DataInputStream;
import java.io.InputStream;
import java.net.URL;
import c.f.c.A;
import java.util.Map;
import c.f.Oa;
import java.util.ArrayList;
import c.h.m;
import c.a.H;
import java.util.Set;
import java.util.HashMap;
import c.f.Ua;
import c.f.mb;
import c.f.la;
import c.f.U;
import c.f.h.J;
import c.p.f.i;
import ru.excalibur.launcher.h.G;
import c.f.Sa;
import c.f.aa;
import c.f.c;
import c.f.dC;
import java.io.IOException;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import c.f.va;
import c.f.z;
import java.util.List;
import c.f.K;
import c.f.j;
import c.h.D;
import java.util.Hashtable;
import java.lang.ref.WeakReference;

class h extends f
{
    private WeakReference L;
    private Hashtable h;
    y M;
    byte[] f;
    private static final int E = 2;
    boolean K;
    private D D;
    j B;
    boolean a;
    private int k;
    private O G;
    private boolean J;
    private int l;
    boolean A;
    private boolean H;
    
    h(final j a, final y a) {
        this((String)null, a);
        this.B = a;
        this.D = this.B.g();
    }
    
    private /* synthetic */ void a(final g.Fa a) {
        final List a2;
        final int size = (a2 = this.k((boolean)(0 != 0)).a()).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final N a3 = new N(a2.get(n++), this);
            i = n;
            n2 = size;
            a.b(a3);
        }
    }
    
    @Override
    public l[] a() {
        final g k = this.k();
        final g b = k.b();
        final g c = k.C();
        int n = 0;
        g i = b;
    Label_0021:
        while (true) {
            g g = i;
            g g2 = c;
            while (g != g2) {
                if (!k((l)(i = i.k()))) {
                    continue Label_0021;
                }
                ++n;
                g = i;
                g2 = c;
            }
            break;
        }
        final l[] array = new l[n];
        int n2 = 0;
        g j = b;
        Label_0083:
        while (true) {
            g g3 = j;
            g g4 = c;
            while (g3 != g4) {
                final l l;
                if (!k(l = (l)(j = j.k()))) {
                    continue Label_0083;
                }
                g3 = j;
                g4 = c;
                array[n2++] = l;
            }
            break;
        }
        return array;
    }
    
    @Override
    public f[] k() throws ca {
        final String[] k;
        final int length;
        final f[] array = new f[length = (k = this.k().k()).length];
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final f[] array2 = array;
            final y m = this.M;
            final String[] array3 = k;
            final int n3 = n++;
            array2[n3] = m.b(array3[n3]);
            i = n;
            n2 = length;
        }
        return array;
    }
    
    @Override
    public f a() throws ca {
        final j k;
        final z z;
        if ((z = (z)(k = this.k()).k("InnerClasses")) == null) {
            return null;
        }
        final String i = this.k();
        final int a = z.a();
        int n;
        int j = n = 0;
        int n2 = a;
        while (j < n2) {
            if (i.equals(z.a(n))) {
                final String g;
                if ((g = z.g(n)) != null) {
                    return this.M.b(g);
                }
                final va va;
                if ((va = (va)k.k("EnclosingMethod")) != null) {
                    return this.M.b(va.b());
                }
            }
            j = ++n;
            n2 = a;
        }
        return null;
    }
    
    @Override
    public boolean C() {
        return La.b(this.k());
    }
    
    private synchronized /* synthetic */ void B() {
        if (this.B == null || this.a() != null) {
            return;
        }
        final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        final DataOutputStream a = new DataOutputStream(byteArrayOutputStream);
        try {
            final j b = null;
            final ByteArrayOutputStream byteArrayOutputStream2 = byteArrayOutputStream;
            this.B.k(a);
            byteArrayOutputStream2.close();
            this.f = byteArrayOutputStream2.toByteArray();
            this.B = b;
        }
        catch (final IOException ex) {}
    }
    
    @Override
    public void d() {
        this.H = true;
    }
    
    @Override
    public void a(String a) {
        final j a2 = this.a();
        a = (String)new dC(a2.a(), a);
        a2.k((c)a);
    }
    
    @Override
    public Da k(final String a, f[] a) throws ca {
        a = (f[])(Object)aa.a(a);
        final g k = this.k();
        g g = k.a();
        while (g != k.l()) {
            if ((g = g.k()).a().equals(a) && ((Da)g).k().a().startsWith((String)(Object)a)) {
                return (Da)g;
            }
        }
        throw new ca(new StringBuilder().insert(0, a).append(i.a(ru.excalibur.launcher.h.G.a(Sa.k(c.M.k(".7(0&pu9hvr9`vswb9ow&"))))).append(this.k()).toString());
    }
    
    @Override
    public a[] k() {
        final g k = this.k();
        g a = k.b();
        final g c = k.C();
        final int i = g.Fa.k(a, c);
        g a2 = k.a();
        final g l = k.l();
        final a[] array = new a[i + g.Fa.k(a2, l)];
        int n = 0;
        g g = a;
        g g2 = c;
        while (g != g2) {
            a = a.k();
            array[n] = (a)a;
            g = a;
            g2 = c;
            ++n;
        }
        g g3 = a2;
        g g4 = l;
        while (g3 != g4) {
            a2 = a2.k();
            array[n] = (a)a2;
            g3 = a2;
            g4 = l;
            ++n;
        }
        return array;
    }
    
    @Override
    final void g() {
        ++this.k;
    }
    
    private /* synthetic */ void g(final j a) throws IOException {
        final DataOutputStream k = this.k(c.h.E);
        try {
            a.k(k);
            k.close();
        }
        finally {
            k.close();
        }
    }
    
    @Override
    public N k(final String a, final String a) throws ca {
        return this.k(this.g(a, a), a, a);
    }
    
    h(final String a, final y a) {
        final boolean b = false;
        super(a);
        this.J = y.E;
        this.M = a;
        this.K = b;
        this.a = b;
        this.H = b;
        this.A = b;
        final int k = 0;
        final int l = 0;
        final Hashtable h = null;
        final O o = null;
        final WeakReference weakReference = null;
        this.B = null;
        this.f = (byte[])(Object)weakReference;
        this.L = weakReference;
        this.D = (D)o;
        this.G = o;
        this.h = h;
        this.l = l;
        this.k = k;
    }
    
    private /* synthetic */ void C(final String a) {
        if (this.a) {
            throw new RuntimeException(new StringBuilder().insert(0, a).append(i.a(c.k.g.g(dC.Da.k(c.f.h.J.b("\u001eq\fx"))))).append(this.k()).append(La.k(ru.excalibur.launcher.h.G.a(Sa.k(c.M.k("Gs\u0006wGt\u0015q\ta\u0003*"))))).toString());
        }
    }
    
    @Override
    public j k() {
        return this.k(true);
    }
    
    @Override
    void I() throws RuntimeException {
        if (this.b()) {
            String s = new StringBuilder().insert(0, this.k()).append(i.a(c.k.g.g(dC.Da.k(c.f.h.J.b("\u0016;Z9E+\u00161ExP*Y\"S6"))))).toString();
            if (this.a) {
                s = new StringBuilder().insert(0, s).append(La.k(ru.excalibur.launcher.h.G.a(Sa.k(c.M.k("$\u0006j\u0003$\u0017v\u0012j\u0002`"))))).toString();
            }
            throw new RuntimeException(s);
        }
        this.A = true;
    }
    
    private /* synthetic */ void k(final g.Fa a) {
        final List k;
        final int size = (k = this.k((boolean)(0 != 0)).k()).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final U u;
            if ((u = k.get(n)).a()) {
                a.k(new Da(u, this));
            }
            else {
                a.g(new l(u, this));
            }
            i = ++n;
            n2 = size;
        }
    }
    
    @Override
    public void k(final ea a) throws M {
        this.I();
        final j k = this.k();
        final la a2 = k.a();
        final List i;
        final int size = (i = k.k()).size();
        int n;
        int j = n = 0;
        int n2 = size;
        while (j < n2) {
            final U a3 = i.get(n);
            j = ++n;
            n2 = size;
            a.k(this, a3, a2);
        }
    }
    
    private /* synthetic */ void k(final j a, mb a, final int a, final int a) throws M {
        Label_0238: {
            U k;
            if ((k = a.k()) == null) {
                final mb mb = a;
                a.k(177);
                mb.F(a);
                mb.g(a);
                k = new U(a.a(), "<clinit>", i.a(c.k.g.g(dC.Da.k(c.f.h.J.b("p\u001f\u000e")))));
                final mb mb2 = a;
                final U a2 = k;
                a2.k(8);
                a2.k(mb2.k());
                a.a(a2);
                final g a3;
                if ((a3 = this.a()) != null) {
                    a3.g(new l(k, this));
                    final U u = k;
                    final h h = this;
                    break Label_0238;
                }
            }
            else {
                final c.f.ca i;
                if ((i = k.k()) == null) {
                    throw new M(La.k(ru.excalibur.launcher.h.G.a(Sa.k(c.M.k("\u0002i\u0017p\u001e$[g\u000bm\tm\u0013:")))));
                }
                try {
                    final c.f.ca ca = i;
                    final Ua j = ca.k();
                    final mb mb3 = a;
                    final Ua ua = j;
                    a = (mb)ua.k(a.a());
                    ua.k(mb3.k(), (int)a);
                    if (ca.a() < a) {
                        i.a(a);
                    }
                    if (i.b() < a) {
                        i.k(a);
                        final U u = k;
                        final h h = this;
                        break Label_0238;
                    }
                }
                catch (final c.f.La a4) {
                    throw new M(a4);
                }
            }
            try {
                final U u = k;
                final h h = this;
                u.k(h.M, a);
            }
            catch (final c.f.La a5) {
                throw new M(a5);
            }
        }
    }
    
    @Override
    public String k(final String a) {
        final HashMap a2 = new HashMap();
        this.k(a2);
        final Set keySet;
        final String[] a3 = new String[(keySet = a2.keySet()).size()];
        final Set set = keySet;
        final String[] a4 = a3;
        set.toArray(a4);
        if (k(a, a4)) {
            return a;
        }
        int i = 100;
        while (i <= 999) {
            final String string;
            if (k(string = new StringBuilder().insert(0, a).append(i++).toString(), a3)) {
                return string;
            }
        }
        throw new RuntimeException(La.k(ru.excalibur.launcher.h.G.a(Sa.k(c.f.h.J.b("El^#\\b_z\u0011v_j@vT#_b\\f")))));
    }
    
    @Override
    public l a() throws M {
        final l k;
        if ((k = this.k()) != null) {
            return k;
        }
        this.I();
        final j i = this.k();
        this.k(i, new mb(i.a(), 0, 0), 0, 0);
        return this.k();
    }
    
    @Override
    public void k(final String a, final String a) throws RuntimeException {
        if (this.k().equals(a)) {
            this.b(a);
            return;
        }
        super.k(a, a);
        this.k().k(a, a);
        this.H();
    }
    
    @Override
    public void k(final H a) throws M {
        this.I();
        final List k;
        final int size = (k = this.k().k()).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final U a2 = k.get(n++);
            i = n;
            n2 = size;
            a.k(this, a2);
        }
    }
    
    @Override
    public N[] a() {
        final g k = this.k();
        g a = k.I();
        final g g = k.g();
        final N[] array = new N[c.g.Fa.k(a, g)];
        int n = 0;
        g g2 = a;
        g g3 = g;
        while (g2 != g3) {
            a = a.k();
            array[n] = (N)a;
            g2 = a;
            g3 = g;
            ++n;
        }
        return array;
    }
    
    @Override
    public N a(final String a) throws ca {
        return this.a(a, null);
    }
    
    Hashtable k() {
        if (this.h == null) {
            this.h = new Hashtable();
        }
        return this.h;
    }
    
    @Override
    public N a(final String a, final String a) throws ca {
        return this.k(this.b(a, a), a, a);
    }
    
    @Override
    public void k(final String a, final byte[] a) {
        this.I();
        final j k = this.k();
        k.k(new c(k.a(), a, a));
    }
    
    @Override
    public void a(final Da a) throws ca {
        this.I();
        if (this.k().k().remove(a.k())) {
            final boolean k = true;
            this.k().a(a);
            this.K = k;
            return;
        }
        throw new ca(a.toString());
    }
    
    @Override
    public D k() {
        if (this.D == null) {
            this.D = new D(this);
        }
        return this.D;
    }
    
    @Override
    public void k(final Da a) throws M {
        this.I();
        if (a.k() != this) {
            throw new M(La.k(c.k.g.g(dC.Da.k(c.M.k("?\u007f9>9{>r<l4p:>>r<m.")))));
        }
        final int k = a.k();
        if ((this.k() & 0x200) != 0x0) {
            if (La.D(k) || La.d(k)) {
                throw new M(new StringBuilder().insert(0, i.a(ru.excalibur.launcher.h.G.a(Sa.k(c.f.h.J.b(".ooh!u*s)`,dol*u'n+!\"t<uoc*!?t-m&bu!"))))).append(a.toString()).toString());
            }
            a.k(k | 0x1);
        }
        this.k().k(a);
        this.k().a(a.k());
        if ((k & 0x400) != 0x0) {
            this.k(this.k() | 0x400);
        }
    }
    
    @Override
    public N[] k() {
        final ArrayList a = new ArrayList();
        k(a, this);
        return (N[])a.toArray(new N[a.size()]);
    }
    
    @Override
    public void k(final N a, N.A a) throws M {
        this.I();
        if (a.k() != this) {
            throw new M(La.k(c.k.g.g(dC.Da.k(c.M.k("}<p3q)><z9")))));
        }
        if (a == null) {
            a = a.k();
        }
        h h = null;
        h h2 = null;
        Label_0131: {
            if (a != null) {
                a.k(a.g());
                final int k;
                if (La.l(k = a.k()) && La.k(k)) {
                    try {
                        final la a2 = this.k().a();
                        final int i;
                        if ((i = a.k(a2, a.a())) != 0) {
                            final Object object = null;
                            a.k().k(new c.f.y(a2, i));
                            a = object;
                            h = this;
                            h2 = this;
                            break Label_0131;
                        }
                    }
                    catch (final ca ca) {}
                }
            }
            h = this;
            h2 = this;
        }
        h2.k().b(a);
        h.k().k(a.k());
        if (a != null) {
            final O o = new O(a, a);
            O o2;
            if ((o2 = this.G) == null) {
                this.G = o;
                return;
            }
            O o3 = o2;
            while (o3.A != null) {
                o3 = (o2 = o2.A);
            }
            o2.A = o;
        }
    }
    
    private /* synthetic */ void H() {
        final g a;
        if ((a = this.a()) != null) {
            final g g = a;
            g a2 = g.a();
            final g l = g.l();
            g k = a2;
            g g2 = l;
            while (k != g2) {
                (a2 = (k = a2.k())).k();
                g2 = l;
            }
        }
    }
    
    @Override
    public l[] k() {
        final g k = this.k();
        final g b = k.b();
        final g c = k.C();
        int n = 0;
        g i = b;
    Label_0021:
        while (true) {
            g g = i;
            g g2 = c;
            while (g != g2) {
                if (!((l)(i = i.k())).a()) {
                    continue Label_0021;
                }
                g = i;
                g2 = c;
                ++n;
            }
            break;
        }
        final l[] array = new l[n];
        int n2 = 0;
        g j = b;
        Label_0086:
        while (true) {
            g g3 = j;
            g g4 = c;
            while (g3 != g4) {
                final l l;
                if (!(l = (l)(j = j.k())).a()) {
                    continue Label_0086;
                }
                g3 = j;
                g4 = c;
                array[n2++] = l;
            }
            break;
        }
        return array;
    }
    
    @Override
    public l k(final String a) throws ca {
        final g k = this.k();
        g g = k.b();
        while (g != k.C()) {
            final l l;
            if ((l = (l)(g = g.k())).k().a().equals(a) && l.a()) {
                return l;
            }
        }
        return super.k(a);
    }
    
    @Override
    public Object[] a() {
        try {
            return this.k(true);
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(La.k(ru.excalibur.launcher.h.G.a(dC.Da.k(c.f.h.J.b("\tF9P,M?\\9L|M$K9X(A3F|")))), ex);
        }
    }
    
    @Override
    public boolean I() {
        return La.I(this.k());
    }
    
    @Override
    public void G() {
        final boolean h = false;
        this.C(i.a(c.k.g.g(dC.Da.k(c.M.k(";\u00059\u00120\u0013+")))));
        this.H = h;
    }
    
    private static /* synthetic */ Da k(final f a, final String a, final String a) {
        if (a instanceof h) {
            final g k = ((h)a).k();
            g g = k.a();
            while (g != k.l()) {
                if ((g = g.k()).a().equals(a) && ((Da)g).k().a().equals(a)) {
                    return (Da)g;
                }
            }
        }
        try {
            final f g2;
            final Da i;
            if ((g2 = a.g()) != null && (i = k(g2, a, a)) != null) {
                return i;
            }
        }
        catch (final ca ca) {}
        try {
            f[] j;
            for (int length = (j = a.k()).length, l = 0; l < length; ++l) {
                final Da m;
                if ((m = k(j[l], a, a)) != null) {
                    return m;
                }
            }
            return null;
        }
        catch (final ca ca2) {}
        return null;
    }
    
    @Override
    public void b() {
        this.K = true;
    }
    
    @Override
    public void a(final l a) throws ca {
        this.I();
        if (this.k().k().remove(a.k())) {
            final boolean k = true;
            this.k().a(a);
            this.K = k;
            return;
        }
        throw new ca(a.toString());
    }
    
    static Object[] k(final boolean a, final y a, final Oa a, final Oa a) throws ClassNotFoundException {
        c.f.c.K[] k;
        int length;
        Oa oa;
        if (a == null) {
            k = null;
            length = 0;
            oa = a;
        }
        else {
            length = (k = a.k()).length;
            oa = a;
        }
        c.f.c.K[] i;
        int length2;
        boolean b;
        if (oa == null) {
            i = null;
            length2 = 0;
            b = a;
        }
        else {
            length2 = (i = a.k()).length;
            b = a;
        }
        if (!b) {
            final Object[] array = new Object[length + length2];
            int n;
            int j = n = 0;
            int n2 = length;
            while (j < n2) {
                final Object[] array2 = array;
                final c.f.c.K[] array3 = k;
                final int n3 = n++;
                array2[n3] = k(array3[n3], a);
                j = n;
                n2 = length;
            }
            int n4;
            int l = n4 = 0;
            int n5 = length2;
            while (l < n5) {
                array[n4 + length] = k(i[n4++], a);
                l = n4;
                n5 = length2;
            }
            return array;
        }
        final ArrayList<Object> list = new ArrayList<Object>();
        int n7;
        int n6 = n7 = 0;
        int n8 = length;
        while (n6 < n8) {
            try {
                list.add(k(k[n7], a));
            }
            catch (final ClassNotFoundException ex) {}
            n6 = ++n7;
            n8 = length;
        }
        int n10;
        int n9 = n10 = 0;
        int n11 = length2;
        while (n9 < n11) {
            try {
                list.add(k(i[n10], a));
            }
            catch (final ClassNotFoundException ex2) {}
            n9 = ++n10;
            n11 = length2;
        }
        return list.toArray();
    }
    
    private /* synthetic */ Object[] k(final boolean a) throws ClassNotFoundException {
        final j k = this.k();
        return k(a, this.k(), (Oa)k.k("RuntimeInvisibleAnnotations"), (Oa)k.k("RuntimeVisibleAnnotations"));
    }
    
    @Override
    public a k() throws ca {
        final va va;
        if ((va = (va)this.k().k("EnclosingMethod")) == null) {
            return null;
        }
        final f b = this.M.b(va.b());
        final String g = va.g();
        if ("<init>".equals(g)) {
            return b.k(va.a());
        }
        if ("<clinit>".equals(g)) {
            return b.k();
        }
        return b.k(g, va.a());
    }
    
    @Override
    public boolean k(final String a) {
        final j k = this.k();
        return k(a, this.k(), (Oa)k.k("RuntimeInvisibleAnnotations"), (Oa)k.k("RuntimeVisibleAnnotations"));
    }
    
    @Override
    public Da[] k() {
        final g k = this.k();
        g a = k.a();
        final g l = k.l();
        final Da[] array = new Da[g.Fa.k(a, l)];
        int n = 0;
        g g = a;
        g g2 = l;
        while (g != g2) {
            a = a.k();
            array[n] = (Da)a;
            g = a;
            g2 = l;
            ++n;
        }
        return array;
    }
    
    private /* synthetic */ void k(final HashMap a) {
        h h = null;
        Label_0117: {
            Label_0087: {
                final int k;
                if (!La.a(k = this.k())) {
                    if (!La.b(k)) {
                        break Label_0087;
                    }
                }
                try {
                    f[] i;
                    for (int length = (i = this.k()).length, j = 0; j < length; ++j) {
                        final f f;
                        if ((f = i[j]) != null && f instanceof h) {
                            ((h)f).k(a);
                        }
                    }
                }
                catch (final ca ca) {}
                try {
                    final f g;
                    if ((g = this.g()) != null && g instanceof h) {
                        ((h)g).k(a);
                        h = this;
                        break Label_0117;
                    }
                }
                catch (final ca ca2) {}
            }
            h = this;
        }
        final List l;
        final int size = (l = h.k().k()).size();
        int n2;
        int n = n2 = 0;
        int n3 = size;
        while (n < n3) {
            final U u = l.get(n2);
            n = ++n2;
            n3 = size;
            a.put(u.k(), this);
        }
        final List a2;
        final int size2 = (a2 = this.k().a()).size();
        int n5;
        int n4 = n5 = 0;
        int n6 = size2;
        while (n4 < n6) {
            final K m = a2.get(n5);
            n4 = ++n5;
            n6 = size2;
            a.put(m.k(), this);
        }
    }
    
    @Override
    public l k() {
        final g k = this.k();
        g g = k.b();
        while (g != k.C()) {
            final l l;
            if ((l = (l)(g = g.k())).g()) {
                return l;
            }
        }
        return null;
    }
    
    private static /* synthetic */ boolean k(final l a) {
        return !La.d(a.k()) && a.a();
    }
    
    @Override
    public Object k(final Class a) throws ClassNotFoundException {
        final j k = this.k();
        return k(a, this.k(), (Oa)k.k("RuntimeInvisibleAnnotations"), (Oa)k.k("RuntimeVisibleAnnotations"));
    }
    
    @Override
    public void k(final l a) throws M {
        this.I();
        if (a.k() != this) {
            throw new M(i.a(ru.excalibur.launcher.h.G.a(dC.Da.k(c.f.h.J.b("5?809*v?2:")))));
        }
        this.k().g(a);
        this.k().a(a.k());
    }
    
    @Override
    public void k(final f[] a) {
        this.I();
        String[] a2;
        h h;
        if (a == null) {
            a2 = new String[0];
            h = this;
        }
        else {
            final int length;
            a2 = new String[length = a.length];
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                final String[] array = a2;
                final int n3 = n++;
                array[n3] = a[n3].k();
                i = n;
                n2 = length;
            }
            h = this;
        }
        h.k().k(a2);
    }
    
    @Override
    public void k(final N a, final String a) throws M {
        this.k(a, N.A.k(a));
    }
    
    private static /* synthetic */ void k(final HashMap a, final f a) {
        try {
            f[] k;
            for (int length = (k = a.k()).length, i = 0; i < length; ++i) {
                k(a, k[i]);
            }
        }
        catch (final ca ca) {}
        f f = null;
        Label_0067: {
            try {
                final f g;
                if ((g = a.g()) != null) {
                    k(a, g);
                    f = a;
                    break Label_0067;
                }
            }
            catch (final ca ca2) {}
            f = a;
        }
        if (f instanceof h) {
            final g j = ((h)a).k();
            g g2 = j.a();
            final g l = j.l();
        Label_0092:
            while (true) {
                g g3 = g2;
                g g4 = l;
                while (g3 != g4) {
                    if (La.d((g2 = g2.k()).k())) {
                        continue Label_0092;
                    }
                    a.put(((Da)g2).C(), g2);
                    g3 = g2;
                    g4 = l;
                }
                break;
            }
        }
    }
    
    @Override
    public Da[] k(final String a) throws ca {
        final g k = this.k();
        g g = k.a();
        final g l = k.l();
        final ArrayList list = new ArrayList();
    Label_0022:
        while (true) {
            g g2 = g;
            g g3 = l;
            while (g2 != g3) {
                if (!(g = g.k()).a().equals(a)) {
                    continue Label_0022;
                }
                list.add(g);
                g2 = g;
                g3 = l;
            }
            break;
        }
        final ArrayList list2 = list;
        return list2.toArray(new Da[list2.size()]);
    }
    
    @Override
    N g(final String a, final String a) {
        final N b;
        if ((b = this.b(a, a)) != null) {
            return b;
        }
        try {
            final f[] k;
            final int length = (k = this.k()).length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                final N g;
                if ((g = k[n].g(a, a)) != null) {
                    return g;
                }
                i = ++n;
                n2 = length;
            }
            final f g2;
            if ((g2 = this.g()) != null) {
                return g2.g(a, a);
            }
        }
        catch (final ca ca) {}
        return null;
    }
    
    @Override
    public int k() {
        final j k = this.k();
        int i = Sa.k(k.g(), 32);
        final int j;
        if ((j = k.k()) != -1 && (j & 0x8) != 0x0) {
            i |= 0x8;
        }
        return Sa.l(i);
    }
    
    @Override
    public boolean a(f a) {
        if (a == null) {
            return false;
        }
        a = (f)a.k();
        f g = this;
        try {
            while (g != null) {
                if (g.k().equals(a)) {
                    return true;
                }
                g = g.g();
            }
            return false;
        }
        catch (final Exception ex) {}
        return false;
    }
    
    @Override
    public void k() {
        if (this.a) {
            return;
        }
        final boolean b = true;
        this.H = b;
        this.a = b;
        this.k().k();
    }
    
    @Override
    public void k(int a) {
        final j k = this.k();
        h h;
        if (La.l(a)) {
            final int i;
            if ((i = k.k()) == -1 || (i & 0x8) == 0x0) {
                throw new RuntimeException(new StringBuilder().insert(0, La.k(ru.excalibur.launcher.h.G.a(dC.Da.k(c.M.k("\u001d:\u00105\u0011/^8\u0016:\u0010<\u001b{"))))).append(this.k()).append(c.p.f.i.a(c.k.g.g(Sa.k(c.f.h.J.b("\u000fnAs@'N'\\sNsFd\u000fdCf\\t"))))).toString());
            }
            a &= 0xFFFFFFF7;
            h = this;
        }
        else {
            h = this;
        }
        h.I();
        k.a(Sa.k(a));
    }
    
    int a() {
        return this.l++;
    }
    
    private /* synthetic */ N b(final String a, final String a) {
        final g k = this.k();
        g g = k.I();
        while (g != k.g()) {
            if ((g = g.k()).a().equals(a) && (a == null || a.equals(g.g()))) {
                return (N)g;
            }
        }
        return null;
    }
    
    @Override
    public void k(final n a) throws RuntimeException {
        final String k = this.k();
        String g;
        if ((g = (String)a.get(aa.C(k))) != null) {
            g = aa.g(g);
            this.M.a(g);
        }
        super.k(a);
        this.k().k(a);
        this.H();
        if (g != null) {
            super.b(g);
            this.M.k(k, (f)this);
        }
    }
    
    protected g.Fa a() {
        final WeakReference l;
        if ((l = this.L) != null) {
            return (g.Fa)l.get();
        }
        return null;
    }
    
    @Override
    public void k(final f a) {
        this.I();
        if (a != null) {
            this.k().k(a.k());
        }
    }
    
    @Override
    public boolean k(final f a) throws ca {
        final String k = a.k();
        if (this == a || this.k().equals(k)) {
            return true;
        }
        final j i;
        final String a2;
        if ((a2 = (i = this.k()).a()) != null && a2.equals(k)) {
            return true;
        }
        final String[] j;
        final int length = (j = i.k()).length;
        int n;
        int l = n = 0;
        int n2 = length;
        while (l < n2) {
            if (j[n].equals(k)) {
                return true;
            }
            l = ++n;
            n2 = length;
        }
        if (a2 != null && this.M.b(a2).k(a)) {
            return true;
        }
        int n4;
        int n3 = n4 = 0;
        int n5 = length;
        while (n3 < n5) {
            if (this.M.b(j[n4]).k(a)) {
                return true;
            }
            n3 = ++n4;
            n5 = length;
        }
        return false;
    }
    
    private static /* synthetic */ Object k(final c.f.c.K a, final y a) throws ClassNotFoundException {
        try {
            return a.k(a.a(), a);
        }
        catch (final ClassNotFoundException ex) {
            final ClassLoader classLoader = a.getClass().getClassLoader();
            try {
                return a.k(classLoader, a);
            }
            catch (final ClassNotFoundException ex2) {
                try {
                    final Class k = a.b(a.k()).k();
                    return c.f.c.A.k(k.getClassLoader(), k, a, a);
                }
                catch (final Throwable t) {
                    throw new ClassNotFoundException(a.k());
                }
            }
        }
    }
    
    private static /* synthetic */ void k(final ArrayList a, f a) {
        if (a == null) {
            return;
        }
        f f;
        try {
            k(a, a.g());
            f = a;
        }
        catch (final ca ca) {
            f = a;
        }
        try {
            f[] k;
            for (int length = (k = f.k()).length, i = 0; i < length; ++i) {
                k(a, k[i]);
            }
        }
        catch (final ca ca2) {}
        final g j = ((h)a).k();
        a = (f)j.I();
        final g g = j.g();
    Label_0085:
        while (true) {
            f f2 = a;
            g g2 = g;
            while (f2 != g2) {
                if (La.d(((g)(a = (f)((g)a).k())).k())) {
                    continue Label_0085;
                }
                a.add(f2 = a);
                g2 = g;
            }
            break;
        }
    }
    
    private /* synthetic */ void a(final j a) throws M, ca {
        if (this.G == null) {
            return;
        }
        final la a2 = a.a();
        final List k;
        final int size = (k = a.k()).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final U u;
            final c.f.ca j;
            if ((u = k.get(n)).g() && (j = u.k()) != null) {
                try {
                    final mb mb = new mb(a2, 0, j.b());
                    final U u2 = u;
                    k(j, mb, this.k(mb, aa.k(u2.a(), this.M)));
                    u2.k(this.M, a);
                }
                catch (final c.f.La a3) {
                    throw new M(a3);
                }
            }
            i = ++n;
            n2 = size;
        }
    }
    
    @Override
    public f g() throws ca {
        final String a;
        if ((a = this.k().a()) == null) {
            return null;
        }
        return this.M.b(a);
    }
    
    private /* synthetic */ void k(final j a) throws M, ca {
        if (this.G == null) {
            return;
        }
        final mb mb = new mb(a.a(), 0, 0);
        final m m = new m(mb, this);
        int a2 = 0;
        boolean b = false;
        O o2;
        O o = o2 = this.G;
        while (o != null) {
            final N l;
            if (La.l((l = o2.l).k())) {
                b = true;
                final int k = o2.H.k(l.a(), l.a(), mb, m);
                if (a2 < k) {
                    a2 = k;
                }
            }
            o = (o2 = o2.A);
        }
        if (b) {
            this.k(a, mb, a2, 0);
        }
    }
    
    @Override
    public URL k() throws ca {
        final URL k;
        if ((k = this.M.k(this.k())) == null) {
            throw new ca(this.k());
        }
        return k;
    }
    
    @Override
    public f[] a() throws ca {
        final j k;
        final z z;
        if ((z = (z)(k = this.k()).k("InnerClasses")) == null) {
            return new f[0];
        }
        final String string = new StringBuilder().insert(0, k.g()).append(i.a(ru.excalibur.launcher.h.G.a(Sa.k(c.M.k("\""))))).toString();
        final int a = z.a();
        final ArrayList list = new ArrayList<f>(a);
        int a2;
        int i = a2 = 0;
        int n = a;
        while (i < n) {
            final String a3;
            if ((a3 = z.a(a2)) != null && a3.startsWith(string) && a3.lastIndexOf(36) < string.length()) {
                list.add(this.M.b(a3));
            }
            i = ++a2;
            n = a;
        }
        final ArrayList<f> list2 = (ArrayList<f>)list;
        return list2.toArray(new f[list2.size()]);
    }
    
    static Object k(final Class a, final y a, Oa a, Oa a) throws ClassNotFoundException {
        c.f.c.K[] k;
        Oa oa;
        if (a == null) {
            k = null;
            oa = a;
        }
        else {
            k = a.k();
            oa = a;
        }
        c.f.c.K[] i;
        Class clazz;
        if (oa == null) {
            i = null;
            clazz = a;
        }
        else {
            i = a.k();
            clazz = a;
        }
        a = (Oa)clazz.getName();
        if (k != null) {
            Oa oa2 = a = (Oa)0;
            c.f.c.K[] array = k;
            while (oa2 < array.length) {
                if (k[a].k().equals(a)) {
                    return k(k[a], a);
                }
                oa2 = ++a;
                array = k;
            }
        }
        if (i != null) {
            Oa oa3 = a = (Oa)0;
            c.f.c.K[] array2 = i;
            while (oa3 < array2.length) {
                if (i[a].k().equals(a)) {
                    return k(i[a], a);
                }
                oa3 = ++a;
                array2 = i;
            }
        }
        return null;
    }
    
    h(final InputStream a, final y a) throws IOException {
        this((String)null, a);
        this.B = new j(new DataInputStream(a));
        this.D = this.B.g();
    }
    
    @Override
    public void k(final DataOutputStream a) throws M, IOException {
        try {
            h h = null;
            h h2 = null;
            Label_0127: {
                if (this.a()) {
                    this.C(i.a(c.k.g.g(Sa.k(c.f.h.J.b("[hm~[bLhKb")))));
                    final j k = this.k();
                    if (this.K) {
                        final boolean i = false;
                        k.a();
                        this.K = i;
                    }
                    final j j = k;
                    this.k(j);
                    this.a(j);
                    if (c.h.E != null) {
                        this.g(k);
                    }
                    k.k(a);
                    final O g = null;
                    a.flush();
                    this.G = g;
                    if (this.J) {
                        h = this;
                        final boolean a2 = true;
                        k.k();
                        this.a = a2;
                        h2 = this;
                        break Label_0127;
                    }
                }
                else {
                    this.M.k(this.k(), a);
                }
                h = this;
                h2 = this;
            }
            final int l = 0;
            final boolean h3 = true;
            h2.k = l;
            h.H = h3;
        }
        catch (final ca a3) {
            throw new M(a3);
        }
        catch (final IOException a4) {
            throw new M(a4);
        }
    }
    
    private synchronized /* synthetic */ void E() {
        if (this.B != null && !this.a() && this.a() == null) {
            this.B = null;
        }
    }
    
    @Override
    public String g() {
        final dC dc;
        if ((dc = (dC)this.k().k("Signature")) == null) {
            return null;
        }
        return dc.a();
    }
    
    private /* synthetic */ N k(final N a, String a, final String a) throws ca {
        if (a == null) {
            a = new StringBuilder().insert(0, La.k(c.k.g.g(dC.Da.k(c.M.k(";w8r9$}"))))).append(a).toString();
            if (a != null) {
                a = new StringBuilder().insert(0, a).append(i.a(ru.excalibur.launcher.h.G.a(Sa.k(c.f.h.J.b("ou6q*!"))))).append(a).toString();
            }
            throw new ca(new StringBuilder().insert(0, a).append(La.k(c.k.g.g(dC.Da.k(c.M.k(">4p}"))))).append(this.k()).toString());
        }
        return a;
    }
    
    static boolean k(final String a, y a, final Oa a, final Oa a) {
        Oa oa;
        if (a == null) {
            a = null;
            oa = a;
        }
        else {
            a = (y)(Object)a.k();
            oa = a;
        }
        c.f.c.K[] k;
        y y;
        if (oa == null) {
            k = null;
            y = a;
        }
        else {
            k = a.k();
            y = a;
        }
        if (y != null) {
            int n;
            int i = n = 0;
            y y2 = a;
            while (i < y2.length) {
                if (a[n].k().equals(a)) {
                    return true;
                }
                i = ++n;
                y2 = a;
            }
        }
        if (k != null) {
            int n2;
            int j = n2 = 0;
            c.f.c.K[] array = k;
            while (j < array.length) {
                if (k[n2].k().equals(a)) {
                    return true;
                }
                j = ++n2;
                array = k;
            }
        }
        return false;
    }
    
    @Override
    public boolean a() {
        return this.A;
    }
    
    @Override
    public Da[] a() {
        final HashMap hashMap;
        final HashMap a = hashMap = new HashMap();
        k(a, this);
        return (Da[])a.values().toArray(new Da[hashMap.size()]);
    }
    
    void k(final y a) {
        this.M = a;
    }
    
    @Override
    public void b(final String a) throws RuntimeException {
        final String k = this.k();
        if (a.equals(k)) {
            return;
        }
        this.M.a(a);
        final j i = this.k();
        super.b(a);
        i.a(a);
        this.H();
        this.M.k(k, (f)this);
    }
    
    @Override
    public Da k(final String a) throws ca {
        final g k = this.k();
        g g = k.a();
        while (g != k.l()) {
            if ((g = g.k()).a().equals(a)) {
                return (Da)g;
            }
        }
        throw new ca(new StringBuilder().insert(0, a).append(La.k(c.k.g.g(Sa.k(c.f.h.J.b("-\u007f+x%8vqk>qqc>p?aql?%"))))).append(this.k()).toString());
    }
    
    @Override
    public byte[] k(String a) {
        if ((a = (String)this.k().k(a)) == null) {
            return null;
        }
        return ((c)a).k();
    }
    
    @Override
    public void a(final f a) throws M {
        this.I();
        if (this.C()) {
            this.k(a);
            return;
        }
        this.k().g(a.k());
    }
    
    @Deprecated
    static boolean k(final Class a, final y a, final Oa a, final Oa a) {
        return k(a.getName(), a, a, a);
    }
    
    @Override
    public boolean k(final boolean a) {
        final boolean b = !this.J;
        this.J = !a;
        return b;
    }
    
    @Override
    protected void k(final StringBuffer a) {
        if (this.A) {
            a.append(i.a(ru.excalibur.launcher.h.G.a(dC.Da.k(c.M.k("c1a7g<dy")))));
        }
        if (this.H) {
            a.append(La.k(c.k.g.g(Sa.k(c.f.h.J.b("c#j+`?%")))));
        }
        if (this.a) {
            a.append(i.a(ru.excalibur.launcher.h.G.a(dC.Da.k(c.M.k(")r,n<dy")))));
        }
        a.append(La.k(this.k()));
        a.append(La.k(c.k.g.g(Sa.k(c.f.h.J.b("%2i0v\"%")))));
        a.append(this.k());
        Label_0217: {
            try {
                final f g;
                if ((g = this.g()) != null && !g.k().equals("java.lang.Object")) {
                    a.append(i.a(ru.excalibur.launcher.h.G.a(dC.Da.k(c.M.k("ye!t<n=sy")))) + g.k());
                    final h h = this;
                    break Label_0217;
                }
            }
            catch (final ca ca) {
                a.append(La.k(c.k.g.g(Sa.k(c.f.h.J.b("%4}%`?a\"%n:")))));
            }
            try {
                final h h = this;
                final f[] k;
                if ((k = h.k()).length > 0) {
                    a.append(i.a(ru.excalibur.launcher.h.G.a(dC.Da.k(c.M.k(" 0m)l<m<n-sy")))));
                }
                int i = 0;
                while (i < k.length) {
                    a.append(k[i].k());
                    ++i;
                    a.append(La.k(c.k.g.g(Sa.k(c.f.h.J.b("}%")))));
                }
            }
            catch (final ca ca2) {
                a.append(i.a(ru.excalibur.launcher.h.G.a(dC.Da.k(c.M.k("ye!t<n=sy?f")))));
            }
        }
        final g j = this.k();
        this.k(a, La.k(c.k.g.g(Sa.k(c.f.h.J.b("qc8`=a\"8")))), j.I(), j.g());
        this.k(a, i.a(ru.excalibur.launcher.h.G.a(dC.Da.k(c.M.k(" :o7s-r,c-o+sd")))), j.b(), j.C());
        this.k(a, La.k(c.k.g.g(Sa.k(c.f.h.J.b("%<`%m>a\"8")))), j.a(), j.l());
    }
    
    @Override
    public void a(final N a) throws ca {
        this.I();
        if (this.k().a().remove(a.k())) {
            final boolean k = true;
            this.k().a(a);
            this.K = k;
            return;
        }
        throw new ca(a.toString());
    }
    
    @Override
    public Da k(final String a, String a) throws ca {
        if ((a = (String)k(this, a, a)) != null) {
            return (Da)a;
        }
        throw new ca(new StringBuilder().insert(0, a).append(i.a(c.k.g.g(Sa.k(c.M.k("(W.P \u0010sYn\u0016tYf\u0016u\u0017dYi\u0017 "))))).append(this.k()).toString());
    }
    
    @Override
    public y k() {
        return this.M;
    }
    
    public j k(final boolean a) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        c/h.B:Lc/f/j;
        //     4: dup            
        //     5: astore_2       
        //     6: ifnull          15
        //     9: aload_2        
        //    10: areturn        
        //    11: pop            
        //    12: pop            
        //    13: pop            
        //    14: pop            
        //    15: iload_1         /* a */
        //    16: ifeq            26
        //    19: aload_0         /* a */
        //    20: getfield        c/h.M:Lc/y;
        //    23: invokevirtual   c/y.k:()V
        //    26: aload_0         /* a */
        //    27: getfield        c/h.f:[B
        //    30: ifnull          96
        //    33: new             Lc/f/j;
        //    36: dup            
        //    37: new             Ljava/io/DataInputStream;
        //    40: dup            
        //    41: new             Ljava/io/ByteArrayInputStream;
        //    44: dup            
        //    45: aload_0         /* a */
        //    46: getfield        c/h.f:[B
        //    49: invokespecial   java/io/ByteArrayInputStream.<init>:([B)V
        //    52: invokespecial   java/io/DataInputStream.<init>:(Ljava/io/InputStream;)V
        //    55: invokespecial   c/f/j.<init>:(Ljava/io/DataInputStream;)V
        //    58: dup            
        //    59: astore_1        /* a */
        //    60: aload_0         /* a */
        //    61: dup_x1         
        //    62: iconst_2       
        //    63: iconst_1       
        //    64: aload_0         /* a */
        //    65: aconst_null    
        //    66: putfield        c/h.f:[B
        //    69: dup            
        //    70: pop2           
        //    71: putfield        c/h.k:I
        //    74: invokespecial   c/h.k:(Lc/f/j;)Lc/f/j;
        //    77: areturn        
        //    78: iconst_0       
        //    79: dup            
        //    80: dup            
        //    81: dup            
        //    82: astore_1        /* a */
        //    83: new             Ljava/lang/RuntimeException;
        //    86: dup            
        //    87: aload_1         /* a */
        //    88: invokevirtual   java/io/IOException.toString:()Ljava/lang/String;
        //    91: aload_1         /* a */
        //    92: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //    95: athrow         
        //    96: aconst_null    
        //    97: astore_1        /* a */
        //    98: aload_0         /* a */
        //    99: getfield        c/h.M:Lc/y;
        //   102: aload_0         /* a */
        //   103: invokevirtual   c/h.k:()Ljava/lang/String;
        //   106: invokevirtual   c/y.k:(Ljava/lang/String;)Ljava/io/InputStream;
        //   109: dup            
        //   110: astore_1        /* a */
        //   111: ifnonnull       126
        //   114: new             Lc/ca;
        //   117: dup            
        //   118: aload_0         /* a */
        //   119: invokevirtual   c/h.k:()Ljava/lang/String;
        //   122: invokespecial   c/ca.<init>:(Ljava/lang/String;)V
        //   125: athrow         
        //   126: new             Ljava/io/BufferedInputStream;
        //   129: dup            
        //   130: aload_1         /* a */
        //   131: invokespecial   java/io/BufferedInputStream.<init>:(Ljava/io/InputStream;)V
        //   134: astore_1        /* a */
        //   135: new             Lc/f/j;
        //   138: dup            
        //   139: new             Ljava/io/DataInputStream;
        //   142: dup            
        //   143: aload_1         /* a */
        //   144: invokespecial   java/io/DataInputStream.<init>:(Ljava/io/InputStream;)V
        //   147: invokespecial   c/f/j.<init>:(Ljava/io/DataInputStream;)V
        //   150: dup            
        //   151: astore_2       
        //   152: invokevirtual   c/f/j.g:()Ljava/lang/String;
        //   155: aload_0         /* a */
        //   156: getfield        c/h.D:Ljava/lang/String;
        //   159: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //   162: ifne            290
        //   165: new             Ljava/lang/RuntimeException;
        //   168: dup            
        //   169: new             Ljava/lang/StringBuilder;
        //   172: dup            
        //   173: invokespecial   java/lang/StringBuilder.<init>:()V
        //   176: iconst_0       
        //   177: ldc_w           "+;&4'.h<!4,z"
        //   180: invokestatic    c/f/h/J.b:(Ljava/lang/String;)Ljava/lang/String;
        //   183: invokestatic    c/f/Da.k:(Ljava/lang/String;)Ljava/lang/String;
        //   186: invokestatic    c/k/g.g:(Ljava/lang/String;)Ljava/lang/String;
        //   189: invokestatic    c/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   192: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   195: aload_0         /* a */
        //   196: getfield        c/h.D:Ljava/lang/String;
        //   199: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   202: ldc_w           "#&"
        //   205: invokestatic    c/M.k:(Ljava/lang/String;)Ljava/lang/String;
        //   208: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   211: invokestatic    ru/excalibur/launcher/h/G.a:(Ljava/lang/String;)Ljava/lang/String;
        //   214: invokestatic    c/p/f/i.a:(Ljava/lang/String;)Ljava/lang/String;
        //   217: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   220: aload_2        
        //   221: invokevirtual   c/f/j.g:()Ljava/lang/String;
        //   224: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   227: ldc_w           "h<'/&>h3&z"
        //   230: invokestatic    c/f/h/J.b:(Ljava/lang/String;)Ljava/lang/String;
        //   233: invokestatic    c/f/Da.k:(Ljava/lang/String;)Ljava/lang/String;
        //   236: invokestatic    c/k/g.g:(Ljava/lang/String;)Ljava/lang/String;
        //   239: invokestatic    c/La.k:(Ljava/lang/String;)Ljava/lang/String;
        //   242: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   245: aload_0         /* a */
        //   246: getfield        c/h.D:Ljava/lang/String;
        //   249: bipush          46
        //   251: iconst_1       
        //   252: dup            
        //   253: pop2           
        //   254: bipush          47
        //   256: iconst_1       
        //   257: dup            
        //   258: pop2           
        //   259: invokevirtual   java/lang/String.replace:(CC)Ljava/lang/String;
        //   262: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   265: ldc_w           "7eugju"
        //   268: invokestatic    c/M.k:(Ljava/lang/String;)Ljava/lang/String;
        //   271: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   274: invokestatic    ru/excalibur/launcher/h/G.a:(Ljava/lang/String;)Ljava/lang/String;
        //   277: invokestatic    c/p/f/i.a:(Ljava/lang/String;)Ljava/lang/String;
        //   280: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   283: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   286: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;)V
        //   289: athrow         
        //   290: aload_0         /* a */
        //   291: aload_2        
        //   292: invokespecial   c/h.k:(Lc/f/j;)Lc/f/j;
        //   295: astore_3       
        //   296: aload_1         /* a */
        //   297: ifnull          308
        //   300: aload_1         /* a */
        //   301: invokevirtual   java/io/InputStream.close:()V
        //   304: aload_3        
        //   305: areturn        
        //   306: astore          4
        //   308: aload_3        
        //   309: areturn        
        //   310: astore_2       
        //   311: new             Ljava/lang/RuntimeException;
        //   314: dup            
        //   315: aload_2        
        //   316: invokevirtual   c/ca.toString:()Ljava/lang/String;
        //   319: aload_2        
        //   320: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   323: athrow         
        //   324: astore_2       
        //   325: new             Ljava/lang/RuntimeException;
        //   328: dup            
        //   329: aload_2        
        //   330: invokevirtual   java/io/IOException.toString:()Ljava/lang/String;
        //   333: aload_2        
        //   334: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //   337: athrow         
        //   338: astore          5
        //   340: aload_1         /* a */
        //   341: ifnull          354
        //   344: aload_1         /* a */
        //   345: invokevirtual   java/io/InputStream.close:()V
        //   348: aload           5
        //   350: goto            356
        //   353: astore_1        /* a */
        //   354: aload           5
        //   356: athrow         
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  33     77     82     96     Ljava/io/IOException;
        //  300    304    306    308    Ljava/io/IOException;
        //  98     296    310    324    Lc/ca;
        //  98     296    324    338    Ljava/io/IOException;
        //  98     296    338    357    Any
        //  344    348    353    354    Ljava/io/IOException;
        //  310    340    338    357    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0356 (coming from #0350).
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:129)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    @Override
    public Object[] k() throws ClassNotFoundException {
        return this.k(false);
    }
    
    private static /* synthetic */ boolean k(final String a, final String[] a) {
        final int length = a.length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            if (a[n].startsWith(a)) {
                return false;
            }
            i = ++n;
            n2 = length;
        }
        return true;
    }
    
    @Override
    public boolean l() {
        return La.E(this.k());
    }
    
    static Object[][] k(final boolean a, final y a, final Oc a, final Oc a, final U a) throws ClassNotFoundException {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iconst_1       
        //     2: dup            
        //     3: pop2           
        //     4: istore          5
        //     6: aload_2         /* a */
        //     7: ifnull          24
        //    10: aload_2         /* a */
        //    11: invokevirtual   c/f/Oc.a:()I
        //    14: dup            
        //    15: istore          5
        //    17: goto            53
        //    20: pop            
        //    21: pop            
        //    22: pop            
        //    23: pop            
        //    24: aload_3         /* a */
        //    25: ifnull          42
        //    28: aload_3         /* a */
        //    29: invokevirtual   c/f/Oc.a:()I
        //    32: dup            
        //    33: istore          5
        //    35: goto            53
        //    38: iconst_0       
        //    39: dup            
        //    40: dup            
        //    41: dup            
        //    42: aload           a
        //    44: invokevirtual   c/f/U.a:()Ljava/lang/String;
        //    47: invokestatic    c/f/aa.a:(Ljava/lang/String;)I
        //    50: dup            
        //    51: istore          5
        //    53: anewarray       [Ljava/lang/Object;
        //    56: iconst_1       
        //    57: dup            
        //    58: iconst_1       
        //    59: dup            
        //    60: iconst_1       
        //    61: dup            
        //    62: iconst_1       
        //    63: dup            
        //    64: pop2           
        //    65: pop2           
        //    66: pop2           
        //    67: pop2           
        //    68: astore          a
        //    70: iconst_0       
        //    71: iconst_1       
        //    72: dup            
        //    73: pop2           
        //    74: dup            
        //    75: istore          6
        //    77: iload           5
        //    79: if_icmpge       367
        //    82: aload_2         /* a */
        //    83: ifnonnull       99
        //    86: aconst_null    
        //    87: astore          7
        //    89: iconst_0       
        //    90: iconst_1       
        //    91: dup            
        //    92: pop2           
        //    93: istore          9
        //    95: aload_3         /* a */
        //    96: goto            113
        //    99: aload_2         /* a */
        //   100: invokevirtual   c/f/Oc.k:()[[Lc/f/c/K;
        //   103: iload           6
        //   105: aaload         
        //   106: dup            
        //   107: astore          7
        //   109: arraylength    
        //   110: istore          9
        //   112: aload_3         /* a */
        //   113: ifnonnull       129
        //   116: aconst_null    
        //   117: astore          8
        //   119: iconst_0       
        //   120: iconst_1       
        //   121: dup            
        //   122: pop2           
        //   123: istore          10
        //   125: iload_0         /* a */
        //   126: goto            143
        //   129: aload_3         /* a */
        //   130: invokevirtual   c/f/Oc.k:()[[Lc/f/c/K;
        //   133: iload           6
        //   135: aaload         
        //   136: dup            
        //   137: astore          8
        //   139: arraylength    
        //   140: istore          10
        //   142: iload_0         /* a */
        //   143: ifne            254
        //   146: aload           a
        //   148: iload           6
        //   150: iload           9
        //   152: iload           10
        //   154: iadd           
        //   155: anewarray       Ljava/lang/Object;
        //   158: iconst_1       
        //   159: dup            
        //   160: iconst_1       
        //   161: dup            
        //   162: iconst_1       
        //   163: dup            
        //   164: iconst_1       
        //   165: dup            
        //   166: pop2           
        //   167: pop2           
        //   168: pop2           
        //   169: pop2           
        //   170: aastore        
        //   171: iconst_0       
        //   172: iconst_1       
        //   173: dup            
        //   174: pop2           
        //   175: dup            
        //   176: istore          11
        //   178: iload           9
        //   180: if_icmpge       209
        //   183: aload           a
        //   185: iload           6
        //   187: aaload         
        //   188: aload           7
        //   190: iload           11
        //   192: dup_x1         
        //   193: iinc            11, 1
        //   196: aaload         
        //   197: aload_1         /* a */
        //   198: invokestatic    c/h.k:(Lc/f/c/K;Lc/y;)Ljava/lang/Object;
        //   201: aastore        
        //   202: iload           11
        //   204: iload           9
        //   206: goto            180
        //   209: iconst_0       
        //   210: iconst_1       
        //   211: dup            
        //   212: pop2           
        //   213: dup            
        //   214: istore          11
        //   216: iload           10
        //   218: if_icmpge       357
        //   221: aload           a
        //   223: iload           6
        //   225: aaload         
        //   226: iload           11
        //   228: iload           9
        //   230: iadd           
        //   231: aload           8
        //   233: iload           11
        //   235: iinc            11, 1
        //   238: aaload         
        //   239: aload_1         /* a */
        //   240: invokestatic    c/h.k:(Lc/f/c/K;Lc/y;)Ljava/lang/Object;
        //   243: aastore        
        //   244: iload           11
        //   246: iload           10
        //   248: goto            218
        //   251: goto            357
        //   254: new             Ljava/util/ArrayList;
        //   257: dup            
        //   258: invokespecial   java/util/ArrayList.<init>:()V
        //   261: astore          11
        //   263: iconst_0       
        //   264: iconst_1       
        //   265: dup            
        //   266: pop2           
        //   267: dup            
        //   268: istore          12
        //   270: iload           9
        //   272: if_icmpge       305
        //   275: aload           11
        //   277: aload           7
        //   279: iload           12
        //   281: aaload         
        //   282: aload_1         /* a */
        //   283: invokestatic    c/h.k:(Lc/f/c/K;Lc/y;)Ljava/lang/Object;
        //   286: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   289: pop            
        //   290: goto            295
        //   293: astore          13
        //   295: iinc            12, 1
        //   298: iload           12
        //   300: iload           9
        //   302: goto            272
        //   305: iconst_0       
        //   306: iconst_1       
        //   307: dup            
        //   308: pop2           
        //   309: dup            
        //   310: istore          12
        //   312: iload           10
        //   314: if_icmpge       347
        //   317: aload           11
        //   319: aload           8
        //   321: iload           12
        //   323: aaload         
        //   324: aload_1         /* a */
        //   325: invokestatic    c/h.k:(Lc/f/c/K;Lc/y;)Ljava/lang/Object;
        //   328: invokevirtual   java/util/ArrayList.add:(Ljava/lang/Object;)Z
        //   331: pop            
        //   332: goto            337
        //   335: astore          13
        //   337: iinc            12, 1
        //   340: iload           12
        //   342: iload           10
        //   344: goto            314
        //   347: aload           a
        //   349: iload           6
        //   351: aload           11
        //   353: invokevirtual   java/util/ArrayList.toArray:()[Ljava/lang/Object;
        //   356: aastore        
        //   357: iinc            6, 1
        //   360: iload           6
        //   362: iload           5
        //   364: goto            79
        //   367: aload           a
        //   369: areturn        
        //    Exceptions:
        //  throws java.lang.ClassNotFoundException
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                              
        //  -----  -----  -----  -----  ----------------------------------
        //  275    290    293    295    Ljava/lang/ClassNotFoundException;
        //  317    332    335    337    Ljava/lang/ClassNotFoundException;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.assembler.ir.StackMappingVisitor.push(StackMappingVisitor.java:290)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:837)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:129)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    protected synchronized g.Fa k() {
        g a;
        if (this.L == null || (a = (g.Fa)this.L.get()) == null) {
            final g a2 = a = new g(this) {
                private g J = this;
                private g l = this;
                private g A = this;
                
                @Override
                public Object[] k() throws ClassNotFoundException {
                    return null;
                }
                
                {
                    this.l.H = this;
                }
                
                @Override
                public String a() {
                    return null;
                }
                
                void b(final g a) {
                    a.H = this;
                    this.l.H = a;
                    this.l = a;
                }
                
                static int k(g a, final g a) {
                    int n = 0;
                    g g = a;
                    g g2 = a;
                    while (g != g2) {
                        ++n;
                        g = (a = a.H);
                        g2 = a;
                    }
                    return n;
                }
                
                @Override
                protected void k(final StringBuffer a) {
                }
                
                void g(final g a) {
                    a.H = this.A.H;
                    this.A.H = a;
                    if (this.A == this.l) {
                        this.l = a;
                    }
                    this.A = a;
                }
                
                g I() {
                    return this.A;
                }
                
                @Override
                public void k(final String a, final byte[] a) {
                }
                
                g l() {
                    return this.J;
                }
                
                g C() {
                    return this.A;
                }
                
                @Override
                public void k(final String a) {
                }
                
                @Override
                public void k(final int a) {
                }
                
                void a(final g a) {
                    g g = this;
                    g h = this;
                    g h2;
                    while ((h2 = g.H) != this) {
                        if (h2 == a) {
                            final g g2 = h;
                            final g g3 = h2;
                            g2.H = g3.H;
                            if (g3 == this.J) {
                                this.J = h;
                            }
                            if (h2 == this.A) {
                                this.A = h;
                            }
                            if (h2 == this.l) {
                                this.l = h;
                                return;
                            }
                            break;
                        }
                        else {
                            g = (h = (Fa)h.H);
                        }
                    }
                }
                
                g b() {
                    return this.J;
                }
                
                g g() {
                    return this.l;
                }
                
                @Override
                public int k() {
                    return 0;
                }
                
                @Override
                public String g() {
                    return null;
                }
                
                @Override
                public Object k(final Class a) throws ClassNotFoundException {
                    return null;
                }
                
                @Override
                public Object[] a() {
                    return null;
                }
                
                @Override
                public boolean k(final String a) {
                    return false;
                }
                
                @Override
                public String k() {
                    return null;
                }
                
                @Override
                public byte[] k(final String a) {
                    return null;
                }
                
                void k(final g a) {
                    a.H = this.J.H;
                    this.J.H = a;
                    if (this.J == this.A) {
                        this.A = a;
                        if (this.J == this.l) {
                            this.l = a;
                        }
                    }
                    this.J = a;
                }
                
                g a() {
                    return this;
                }
            };
            this.a(a);
            this.k(a2);
            this.L = new WeakReference(a);
        }
        return a;
    }
    
    @Override
    public boolean b() {
        return this.H;
    }
    
    @Override
    void l() {
        h h = null;
        Label_0055: {
            if (this.k < 2) {
                if (!this.a() && y.K) {
                    h = this;
                    this.E();
                    break Label_0055;
                }
                if (this.b() && !this.a) {
                    this.B();
                }
            }
            h = this;
        }
        h.k = 0;
    }
    
    @Override
    public f k(final String a, boolean a) {
        if (!a) {
            throw new RuntimeException(La.k(c.k.g.g(dC.Da.k(c.f.h.J.b(";5:(1vh5&61z&?;.->h)<;<3+z+6));z!)h)=*85:.->")))));
        }
        this.I();
        a = (boolean)this.M.G(new StringBuilder().insert(0, this.k()).append(i.a(ru.excalibur.launcher.h.G.a(Sa.k(c.M.k("\""))))).append(a).toString());
        final j k = this.k();
        final j i = ((f)a).k();
        z a2;
        if ((a2 = (z)k.k("InnerClasses")) == null) {
            a2 = new z(k.a());
            k.k(a2);
        }
        a2.k(((f)a).k(), this.k(), a, (i.g() & 0xFFFFFFDF) | 0x8);
        final boolean b = a;
        final z z = a2;
        final j j = i;
        j.k(z.k(j.a(), (Map)null));
        return (f)b;
    }
    
    private /* synthetic */ void k(final StringBuffer a, final String a, g a, final g a) {
        g g = a;
        g g2 = a;
        a.append(a);
        while (g != g2) {
            a = a.k();
            a.append(g = a);
            a.append(La.k(ru.excalibur.launcher.h.G.a(dC.Da.k(c.f.h.J.b("\u0004|")))));
            g2 = a;
        }
    }
}
