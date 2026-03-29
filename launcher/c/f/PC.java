// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.OutputStream;
import c.f.c.I;
import java.util.HashMap;
import java.io.IOException;
import java.io.DataInputStream;
import c.h.M;
import ru.excalibur.launcher.f.c.h.a;
import java.util.Map;

public class PC extends c
{
    public static final String A = "RuntimeVisibleTypeAnnotations";
    public static final String H = "RuntimeInvisibleTypeAnnotations";
    
    @Override
    void a(Map a2) {
        a2 = new Oa.W(this.S, this.k(), (Map)a2) {
            w H = new Object(a) {
                byte[] H = a;
                
                void a(final int a, final int a, final int a, final int a) throws Exception {
                }
                
                void g(final int a, final int a, final int a) throws Exception {
                }
                
                final int a(final int a, final int a) throws Exception {
                    switch (a) {
                        case 0:
                        case 1: {
                            while (false) {}
                            while (false) {}
                            while (false) {}
                            while (false) {}
                            this.k(a, a, this.H[a] & 0xFF);
                            return a + 1;
                        }
                        case 16: {
                            this.a(a, Za.a(this.H, a));
                            return a + 2;
                        }
                        case 17:
                        case 18: {
                            this.k(a, a, this.H[a] & 0xFF, this.H[a + 1] & 0xFF);
                            return a + 2;
                        }
                        case 19:
                        case 20:
                        case 21: {
                            this.g(a, a);
                            return a;
                        }
                        case 22: {
                            this.k(a, this.H[a] & 0xFF);
                            return a + 1;
                        }
                        case 23: {
                            this.C(a, Za.a(this.H, a));
                            return a + 2;
                        }
                        case 64:
                        case 65: {
                            return this.k(a + 2, a, Za.a(this.H, a));
                        }
                        case 66: {
                            this.b(a, Za.a(this.H, a));
                            return a + 2;
                        }
                        case 67:
                        case 68:
                        case 69:
                        case 70: {
                            this.g(a, a, Za.a(this.H, a));
                            return a + 2;
                        }
                        case 71:
                        case 72:
                        case 73:
                        case 74:
                        case 75: {
                            this.a(a, a, Za.a(this.H, a), this.H[a + 2] & 0xFF);
                            return a + 3;
                        }
                        default: {
                            throw new RuntimeException(new StringBuilder().insert(0, TA.k(M.g(Ja.b(a.l.k("/<03*;\"r2345#&f&?\"#hf"))))).append(a).toString());
                        }
                    }
                }
                
                void a(final int a, final int a, final int a) throws Exception {
                }
                
                void C(final int a, final int a) throws Exception {
                }
                
                void k(final int a, final int a, final int a, final int a) throws Exception {
                }
                
                int k(int a, final int a, final int a) throws Exception {
                    int n;
                    int i = n = 0;
                    int n2 = a;
                    while (i < n2) {
                        final int a2 = Za.a(this.H, a);
                        final int a3 = Za.a(this.H, a + 2);
                        final byte[] h = this.H;
                        final int a4 = a + 4;
                        ++n;
                        this.k(a, a, a2, a3, Za.a(h, a4));
                        a += 6;
                        i = n;
                        n2 = a;
                    }
                    return a;
                }
                
                final int k(int a) throws Exception {
                    return this.k(a, this.H[a++] & 0xFF);
                }
                
                void b(final int a, final int a) throws Exception {
                }
                
                void g(final int a, final int a) throws Exception {
                }
                
                void k(final int a, final int a, final int a, final int a, final int a) throws Exception {
                }
                
                void a(final int a, final int a) throws Exception {
                }
                
                void k(final int a, final int a) throws Exception {
                }
                
                int k(int a, final int a) throws Exception {
                    int n;
                    int i = n = 0;
                    int n2 = a;
                    while (i < n2) {
                        final int a2 = this.H[a] & 0xFF;
                        final byte b = this.H[a + 1];
                        final int n3 = 255;
                        ++n;
                        this.a(a, a2, b & n3);
                        a += 2;
                        i = n;
                        n2 = a;
                    }
                    return a;
                }
                
                void k(final int a, final int a, final int a) throws Exception {
                }
            };
            
            @Override
            int a(int a, final int a) throws Exception {
                int n;
                int i = n = 0;
                int n2 = a;
                while (i < n2) {
                    final int a2 = this.H[a] & 0xFF;
                    final Object h = this.H;
                    final int n3 = a;
                    final int n4 = 1;
                    ++n;
                    a = h.a(n3 + n4, a2);
                    a = this.a(a = this.H.k(a));
                    i = n;
                    n2 = a;
                }
                return a;
            }
        };
        try {
            a2.a();
        }
        catch (final Exception a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    public PC(final la a, final String a, final byte[] a) {
        super(a, a, a);
    }
    
    PC(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    @Override
    void k(final String a, final String a) {
        final HashMap a2;
        (a2 = new HashMap()).put(a, a);
        this.a(a2);
    }
    
    @Override
    public c k(final la a2, Map a) {
        a = new Oa.ga(this.S, this.T, a2, (Map)a) {
            N H = new w(a, a, a, a, (I)(this.A = new I(this.J, a))) {
                Map J = a;
                I l = a;
                la A = a;
                la H = a;
                
                @Override
                void k(final int a, final int a, final int a) throws Exception {
                    this.l.I(a, a);
                }
                
                @Override
                void a(final int a, final int a) throws Exception {
                    this.l.D(a);
                }
                
                @Override
                void k(final int a, final int a) throws Exception {
                    this.l.E(a);
                }
                
                @Override
                int k(final int a, final int a, final int a) throws Exception {
                    this.l.C(a, a);
                    return super.k(a, a, a);
                }
                
                @Override
                void a(final int a, final int a, final int a, final int a) throws Exception {
                    this.l.g(a, a, a);
                }
                
                @Override
                void g(final int a, final int a) throws Exception {
                    this.l.G(a);
                }
                
                @Override
                void a(final int a, final int a, final int a) throws Exception {
                    this.l.l(a, a);
                }
                
                @Override
                void C(final int a, final int a) throws Exception {
                    this.l.B(a);
                }
                
                @Override
                void g(final int a, final int a, final int a) throws Exception {
                    this.l.b(a, a);
                }
                
                @Override
                void b(final int a, final int a) throws Exception {
                    this.l.H(a);
                }
                
                @Override
                void k(final int a, final int a, final int a, final int a, final int a) throws Exception {
                    this.l.a(a, a, a);
                }
                
                @Override
                void k(final int a, final int a, final int a, final int a) throws Exception {
                    this.l.k(a, a, a);
                }
                
                @Override
                int k(final int a, final int a) throws Exception {
                    this.l.d(a);
                    return super.k(a, a);
                }
            };
            
            @Override
            int a(int a, final int a) throws Exception {
                final int i = 0;
                this.A.k(a);
                int n = i;
                int n2 = a;
                while (i < n2) {
                    final int a2 = this.H[a] & 0xFF;
                    final w h = this.H;
                    final int n3 = a;
                    final int n4 = 1;
                    ++n;
                    a = h.a(n3 + n4, a2);
                    a = this.a(a = this.H.k(a));
                    n2 = a;
                }
                return a;
            }
        };
        try {
            a.a();
            return new PC(a2, this.k(), a.k());
        }
        catch (final Exception a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    @Override
    void k(final Map a) {
        this.a(a);
    }
    
    public int a() {
        return Za.a(this.S, 0);
    }
}
