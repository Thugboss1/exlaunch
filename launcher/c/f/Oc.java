// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.HashMap;
import c.ea;
import ru.excalibur.launcher.d.c.L;
import c.q;
import ru.excalibur.launcher.c.k;
import java.util.Map;
import c.f.c.h;
import c.f.c.a;
import c.f.c.l;
import c.f.c.G;
import c.f.c.f;
import c.f.c.i;
import c.f.c.C;
import c.f.c.g;
import c.f.c.j;
import c.f.c.J;
import c.f.c.H;
import c.f.c.b;
import c.f.c.B;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import c.f.c.M;
import java.io.ByteArrayOutputStream;
import c.f.c.K;

public class Oc extends c
{
    public static final String A = "RuntimeVisibleParameterAnnotations";
    public static final String H = "RuntimeInvisibleParameterAnnotations";
    
    public void k(final K[][] a) {
        final ByteArrayOutputStream a2 = new ByteArrayOutputStream();
        final M a3 = new M(a2, this.T);
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            final int length = a.length;
            final int i = 0;
            a3.C(length);
            int n = i;
            int n2 = length;
            while (i < n2) {
                final K[] array = a[n];
                a3.k(array.length);
                int n3;
                int j = n3 = 0;
                K[] array2 = array;
                while (j < array2.length) {
                    array[n3].k(a3);
                    j = ++n3;
                    array2 = array;
                }
                ++n;
                n2 = length;
            }
            a3.k();
            byteArrayOutputStream = a2;
        }
        catch (final IOException ex) {
            throw new RuntimeException(ex);
        }
        this.k(byteArrayOutputStream.toByteArray());
    }
    
    Oc(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public K[][] k() {
        try {
            return new Oa.n(this.S, this.T) {
                K G;
                B J;
                la l = a;
                K[][] A;
                K[] H;
                
                @Override
                void k(final int a, final int a, final int a) throws Exception {
                    this.J = new b(a, a, this.l);
                    super.k(a, a, a);
                }
                
                @Override
                int k(int a, final int a) throws Exception {
                    final H j = new H(this.l);
                    final B[] a2 = new B[a];
                    int n;
                    int i = n = 0;
                    int n2 = a;
                    while (i < n2) {
                        final B[] array = a2;
                        a = this.C(a);
                        array[n++] = this.J;
                        i = n;
                        n2 = a;
                    }
                    j.k(a2);
                    final int n3 = a;
                    this.J = j;
                    return n3;
                }
                
                K[] k() throws Exception {
                    this.a();
                    return this.H;
                }
                
                @Override
                int k(final int a, final int a, final int a) throws Exception {
                    this.G = new K(a, this.l);
                    return super.k(a, a, a);
                }
                
                @Override
                int b(int a) throws Exception {
                    final K g = this.G;
                    a = super.b(a);
                    this.J = new c.f.c.c(this.G, this.l);
                    this.G = g;
                    return a;
                }
                
                K[][] k() throws Exception {
                    this.k();
                    return this.A;
                }
                
                @Override
                void a(final int a, final int a) throws Exception {
                    final la l = this.l;
                    n n = null;
                    n.J = switch (a) {
                        case 66 -> {
                            final J j = new J(a, l);
                            n = this;
                            yield j;
                        }
                        case 67 -> {
                            final j k = new j(a, l);
                            n = this;
                            yield k;
                        }
                        case 68 -> {
                            final g g = new g(a, l);
                            n = this;
                            yield g;
                        }
                        case 70 -> {
                            final C c = new C(a, l);
                            n = this;
                            yield c;
                        }
                        case 73 -> {
                            final i m = new i(a, l);
                            n = this;
                            yield m;
                        }
                        case 74 -> {
                            final f f = new f(a, l);
                            n = this;
                            yield f;
                        }
                        case 83 -> {
                            final G g2 = new G(a, l);
                            n = this;
                            yield g2;
                        }
                        case 90 -> {
                            final l l2 = new l(a, l);
                            n = this;
                            yield l2;
                        }
                        case 115 -> {
                            final a a2 = new a(a, l);
                            n = this;
                            yield a2;
                        }
                        default -> throw new RuntimeException(new StringBuilder().insert(0, c.h.f.g(c.h.M.g(TA.Ca.a(Yc.b.k("\u000f|\u0011|\u0015e\u00142\u000es\u001d("))))).append(a).toString());
                    };
                    super.a(a, a);
                }
                
                @Override
                void k(final int a, final int a) throws Exception {
                    this.J = new h(a, this.l);
                    super.k(a, a);
                }
                
                @Override
                int a(int a, final int a) throws Exception {
                    final K[] h = new K[a];
                    int n;
                    int i = n = 0;
                    int n2 = a;
                    while (i < n2) {
                        final K[] array = h;
                        a = this.a(a);
                        array[n++] = this.G;
                        i = n;
                        n2 = a;
                    }
                    this.H = h;
                    return a;
                }
                
                B k() throws Exception {
                    this.C(0);
                    return this.J;
                }
                
                @Override
                void g(final int a, int a) throws Exception {
                    final K[][] a2 = new K[a][];
                    int n;
                    int i = n = 0;
                    int n2 = a;
                    while (i < n2) {
                        final K[][] array = a2;
                        a = this.g(a);
                        array[n++] = this.H;
                        i = n;
                        n2 = a;
                    }
                    this.A = a2;
                }
                
                @Override
                int g(int a, final int a) throws Exception {
                    a = super.g(a, a);
                    this.G.k(a, this.J);
                    return a;
                }
            }.k();
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex.toString());
        }
    }
    
    @Override
    public c k(final la a2, Map a) {
        a = new Oa.n(this.S, this.T, a2, (Map)a) {
            la G;
            ByteArrayOutputStream J = new ByteArrayOutputStream();
            Map l;
            M A;
            la H;
            
            byte[] k() throws IOException {
                this.A.k();
                return this.J.toByteArray();
            }
            
            @Override
            int a(final int a, final int a) throws Exception {
                this.A.k(a);
                return super.a(a, a);
            }
            
            @Override
            void g(final int a, final int a) throws Exception {
                this.A.C(a);
                super.g(a, a);
            }
            
            int I(final int a) {
                return this.H.k(a, this.G, this.l);
            }
            
            @Override
            void k(final int a, final int a, final int a) throws Exception {
                this.A.a(this.l(a), this.I(a));
                super.k(a, a, a);
            }
            
            @Override
            int g(final int a, final int a) throws Exception {
                this.A.b(this.I(a));
                return super.g(a, a);
            }
            
            @Override
            int k(final int a, final int a) throws Exception {
                this.A.g(a);
                return super.k(a, a);
            }
            
            @Override
            void a(final int a, final int a) throws Exception {
                this.A.g(a, this.I(a));
                super.a(a, a);
            }
            
            @Override
            int b(final int a) throws Exception {
                this.A.a();
                return super.b(a);
            }
            
            int l(int a) {
                a = (int)aa.k(this.H.a(a), this.l);
                return this.G.a((String)a);
            }
            
            @Override
            void k(final int a, final int a) throws Exception {
                this.A.a(this.l(a));
                super.k(a, a);
            }
            
            @Override
            int k(final int a, final int a, final int a) throws Exception {
                this.A.k(this.l(a), a);
                return super.k(a, a, a);
            }
            
            {
                if (a) {
                    this.A = new M(this.J, a);
                }
                this.H = a;
                this.G = a;
                this.l = a;
            }
        };
        try {
            a.k();
            return new Oc(a2, this.k(), a.k());
        }
        catch (final Exception a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
    }
    
    @Override
    void a(Map a2) {
        a2 = new Oa.n(this.S, this.k(), (Map)a2) {
            la A = a;
            Map H = a;
            
            @Override
            void k(final int a, final int a, final int a) throws Exception {
                this.b(a + 1, a);
                super.k(a, a, a);
            }
            
            @Override
            int k(final int a, final int a, final int a) throws Exception {
                this.b(a - 4, a);
                return super.k(a, a, a);
            }
            
            private /* synthetic */ void b(final int a, int a) {
                final String a2 = this.A.a(a);
                if (!a2.equals(a = (int)aa.k(a2, this.H))) {
                    Za.a(this.A.a((String)a), this.H, a);
                }
            }
            
            @Override
            void k(final int a, final int a) throws Exception {
                this.b(a + 1, a);
                super.k(a, a);
            }
        };
        try {
            a2.k();
        }
        catch (final Exception a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    public int a() {
        return this.S[0] & 0xFF;
    }
    
    @Override
    public String toString() {
        final K[][] k = this.k();
        final StringBuilder sb = new StringBuilder();
        int n = 0;
    Label_0018:
        while (true) {
            int i = n;
            K[][] array = k;
            while (i < array.length) {
                final K[] array2 = k[n++];
                int n2 = 0;
            Label_0038:
                while (true) {
                    int j = n2;
                    K[] array3 = array2;
                    while (j < array3.length) {
                        sb.append(array2[n2++].toString());
                        if (n2 == array2.length) {
                            continue Label_0038;
                        }
                        j = n2;
                        array3 = array2;
                        sb.append(ru.excalibur.launcher.c.k.a(ka.a(c.h.f.k(ru.excalibur.launcher.k.f.B.k(")")))));
                    }
                    break;
                }
                if (n == k.length) {
                    continue Label_0018;
                }
                i = n;
                array = k;
                sb.append(ea.g(L.g(q.g(ru.excalibur.launcher.p.c.k("P*")))));
            }
            break;
        }
        return sb.toString();
    }
    
    public Oc(final la a, final String a) {
        this(a, a, new byte[] { 0 });
    }
    
    public Oc(final la a, final String a, final byte[] a) {
        super(a, a, a);
    }
    
    @Override
    void k(final String a, final String a) {
        final HashMap a2;
        (a2 = new HashMap()).put(a, a);
        this.a(a2);
    }
    
    @Override
    void k(final Map a) {
        this.a(a);
    }
}
