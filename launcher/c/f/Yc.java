// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import c.M;
import c.k.i;
import c.Da;
import c.h.f.L;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.DataInputStream;

public class Yc extends c
{
    public static final int K = 8;
    public static final int D = 2;
    public static final String B = "StackMap";
    public static final int a = 6;
    public static final int k = 1;
    public static final int G = 7;
    public static final int J = 4;
    public static final int l = 3;
    public static final int A = 0;
    public static final int H = 5;
    
    Yc(final la a, final byte[] a) {
        super(a, "StackMap", a);
    }
    
    void k(final int a, final int a, final boolean a) throws La {
        new m(this, a, a, a) {
            private int l = a;
            private boolean A = a;
            private int H = a;
            
            @Override
            public int k(final int a, final int a, final int a) {
                int n;
                m m;
                if (this.A) {
                    if (this.H > a) {
                        return super.k(a, a, a);
                    }
                    n = a;
                    m = this;
                }
                else {
                    if (this.H >= a) {
                        return super.k(a, a, a);
                    }
                    n = a;
                    m = this;
                }
                Za.a(n + m.l, this.H, a - 4);
                return super.k(a, a, a);
            }
            
            @Override
            public void k(final int a, final int a) {
                if (this.H <= a) {
                    Za.a(a + this.l, this.H, a + 1);
                }
            }
        }.k();
    }
    
    Yc(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public void k(final PrintWriter a) {
        new m(this, a) {
            private PrintWriter H = a;
            
            @Override
            public int k(final int a, final int a, final int a) {
                this.H.println(new StringBuilder().insert(0, c.a(L.k(TA.Ca.a(Ja.a("s\u0015y\u0015<S5F6As"))))).append(a).toString());
                return super.k(a, a, a);
            }
            
            public void a() {
                this.H.println(Za.a(this.H, 0) + i.g(c.f.K.a(Da.K.k(c.k.L.a("\t\u007fGn[sLi")))));
                this.k();
            }
        }.a();
    }
    
    public int a() {
        return Za.a(this.S, 0);
    }
    
    public void k(int a, final int a, final int a) throws La {
        a = (int)(Object)new M(this, a, a, a) {
            private int l = a;
            private int A = a;
            private int H = a;
            
            private /* synthetic */ void a() {
                if (this.H == 7) {
                    this.H.k(7, this.l);
                    return;
                }
                if (this.H == 8) {
                    this.H.k(8, this.l);
                    return;
                }
                this.H.k(this.H, 0);
            }
            
            @Override
            public int k(int a, int a, final int a, final boolean a) {
                if (!a || a < this.A) {
                    return super.k(a, a, a, a);
                }
                this.H.k(a + 1);
                int i = a = 0;
                int n = a;
                while (i < n) {
                    if (a == this.A) {
                        this.a();
                    }
                    a = this.k(a, a);
                    i = ++a;
                    n = a;
                }
                if (a == this.A) {
                    this.a();
                }
                return a;
            }
        }.k();
        this.k((byte[])(Object)a);
    }
    
    public void k(int a) throws c.M {
        a = (int)(Object)new M(this, a) {
            int H = a;
            
            @Override
            public int a(final int a, final int a, final int a) {
                return this.g(a, a, a);
            }
            
            private /* synthetic */ int g(int a, int a, final int a) {
                a = a;
                int n = 0;
                int n2;
                int i = n2 = 0;
                int n3 = a;
                while (i < n3) {
                    final byte b;
                    if ((b = this.H[a]) == 7) {
                        a += 3;
                    }
                    else if (b == 8) {
                        if (Za.a(this.H, a + 1) == this.H) {
                            ++n;
                        }
                        a += 3;
                    }
                    else {
                        ++a;
                    }
                    i = ++n2;
                    n3 = a;
                }
                this.H.k(a - n);
                int n4;
                int j = n4 = 0;
                int n5 = a;
                while (j < n5) {
                    final byte a2;
                    if ((a2 = this.H[a]) == 7) {
                        this.a(a, Za.a(this.H, a + 1));
                        a += 3;
                    }
                    else if (a2 == 8) {
                        final int a3;
                        if ((a3 = Za.a(this.H, a + 1)) != this.H) {
                            this.k(a, a3);
                        }
                        a += 3;
                    }
                    else {
                        this.k(a, a2);
                        ++a;
                    }
                    j = ++n4;
                    n5 = a;
                }
                return a;
            }
        }.k();
        this.k((byte[])(Object)a);
    }
    
    @Override
    public c k(final la a, final Map a) {
        final m m = new m(this, a, a) {
            la G = a;
            la J = a.k();
            Map l = a;
            byte[] A = new byte[this.H.length];
            
            @Override
            public void k(final int a, final byte a) {
                this.A[a] = a;
            }
            
            public Yc k() {
                return new Yc(this.G, this.A);
            }
            
            @Override
            public void a(final int a, final int a) {
                this.A[a] = 7;
                Za.a(this.J.k(a, this.G, this.l), this.A, a + 1);
            }
            
            @Override
            public int k(final int a, final int a, final int a) {
                Za.a(a, this.A, a - 4);
                return super.k(a, a, a);
            }
            
            @Override
            public int k(final int a, final int a, final int a, final boolean a) {
                Za.a(a, this.A, a - 2);
                return super.k(a, a, a, a);
            }
            
            @Override
            public void k(final int a, final int a) {
                this.A[a] = 8;
                Za.a(a, this.A, a + 1);
            }
            
            @Override
            public void k() {
                Za.a(Za.a(this.H, 0), this.A, 0);
                super.k();
            }
        };
        m.k();
        return m.k();
    }
    
    void k(final int a, final int a) throws La {
        new m(this, a, a) {
            private int A = a;
            private int H = a;
            
            @Override
            public int k(final int a, final int a, final int a) {
                m m;
                int a2;
                int a3;
                int a4;
                if (this.H == a + a) {
                    Za.a(a - this.A, this.H, a - 4);
                    m = this;
                    a2 = a;
                    a3 = a;
                    a4 = a;
                }
                else {
                    if (this.H == a) {
                        Za.a(a + this.A, this.H, a - 4);
                    }
                    m = this;
                    a2 = a;
                    a3 = a;
                    a4 = a;
                }
                return m.k(a2, a3, a4);
            }
        }.k();
    }
}
