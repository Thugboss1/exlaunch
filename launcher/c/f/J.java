// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.f.c.h;
import c.f.c.a;
import c.f.c.l;
import c.f.c.G;
import c.f.c.f;
import c.f.c.i;
import c.f.c.C;
import c.f.c.g;
import c.f.c.j;
import c.f.c.H;
import c.f.c.b;
import c.f.c.K;
import java.util.Map;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.OutputStream;
import c.f.c.M;
import java.io.ByteArrayOutputStream;
import c.f.c.B;

public class J extends c
{
    public static final String H = "AnnotationDefault";
    
    public void k(final B a2) {
        final ByteArrayOutputStream a3 = new ByteArrayOutputStream();
        final M m = new M(a3, this.T);
        ByteArrayOutputStream byteArrayOutputStream;
        try {
            a2.k(m);
            m.k();
            byteArrayOutputStream = a3;
        }
        catch (final IOException a2) {
            throw new RuntimeException((Throwable)a2);
        }
        this.k(byteArrayOutputStream.toByteArray());
    }
    
    J(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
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
            a.C(0);
            return new J(a2, a.k());
        }
        catch (final Exception a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
    }
    
    public J(final la a) {
        this(a, new byte[] { 0, 0 });
    }
    
    @Override
    public String toString() {
        return this.k().toString();
    }
    
    public B k() {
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
                            final c.f.c.J j = new c.f.c.J(a, l);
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
    
    public J(final la a, final byte[] a) {
        super(a, "AnnotationDefault", a);
    }
}
