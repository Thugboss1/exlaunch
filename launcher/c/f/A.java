// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import ru.excalibur.launcher.f.f.L;
import ru.excalibur.launcher.a.l;
import c.f.h.m;
import java.util.Map;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.io.PrintStream;
import java.io.DataInputStream;
import c.M;
import c.p.f.K;
import ru.excalibur.launcher.k.f.B;
import java.io.IOException;
import java.io.DataOutputStream;

public class A extends c
{
    public static final int K = 5;
    public static final int D = 2;
    public static final int B = 8;
    public static final String a = "StackMapTable";
    public static final int k = 0;
    public static final int G = 1;
    public static final int J = 7;
    public static final int l = 3;
    public static final int A = 4;
    public static final int H = 6;
    
    @Override
    void k(final DataOutputStream a) throws IOException {
        super.k(a);
    }
    
    public void k(int a2) throws M {
        try {
            a2 = (int)(Object)new C(this.k(), a2) {
                int H = a;
                
                @Override
                public void k(final int a, final int a, final int a, final int a) {
                    if (a == 8 && a == this.H) {
                        super.k(a, a);
                        return;
                    }
                    super.k(a, a, a, a);
                }
                
                @Override
                public void k(final int a, final int a, final int[] a, final int[] a, int[] a, int[] a) {
                    int n = a.length - 1;
                    int n2;
                    int i = n2 = 0;
                    int n3 = n;
                    while (true) {
                        while (i < n3) {
                            if (a[n2] == 8 && a[n2] == this.H && a[n2 + 1] == 8 && a[n2 + 1] == this.H) {
                                final int[] array = new int[++n - 2];
                                final int[] array2 = new int[n - 2];
                                int n4 = 0;
                                int n5;
                                int j = n5 = 0;
                                int n6 = n;
                                while (j < n6) {
                                    if (n5 == n2) {
                                        ++n5;
                                    }
                                    else {
                                        array[n4] = a[n5];
                                        final int[] array3 = array2;
                                        final int n7 = n4;
                                        final int n8 = a[n5];
                                        ++n4;
                                        array3[n7] = n8;
                                    }
                                    j = ++n5;
                                    n6 = n;
                                }
                                a = array;
                                a = array2;
                                final C c = this;
                                final int a2 = a;
                                final int a3 = a;
                                final int[] a4 = a;
                                c.k(a2, a3, a4, a, a, a);
                                return;
                            }
                            i = ++n2;
                            n3 = n;
                        }
                        final C c = this;
                        final int a2 = a;
                        final int a3 = a;
                        final int[] a4 = a;
                        continue;
                    }
                }
            }.k();
            this.k((byte[])(Object)a2);
        }
        catch (final La a2) {
            throw new M(c.p.h.B.k(c.p.f.K.g(TA.Ca.a(ru.excalibur.launcher.k.f.B.k("\u0017!\u0011`\u00064\u0014#\u001e`\u0018!\u0005`\u0001!\u0017,\u0010")))), (Throwable)a2);
        }
    }
    
    public void k(int a, final int a, final int a) throws La {
        a = (int)(Object)new C(this.k(), a, a, a) {
            private int J = a;
            private int l = a;
            private int H = a;
            
            @Override
            public void k(final int a, final int a, final int[] a, final int[] a, final int[] a, final int[] a) {
                final int length;
                if ((length = a.length) < this.J) {
                    super.k(a, a, a, a, a, a);
                    return;
                }
                final int n = (this.l == 4 || this.l == 3) ? 2 : 1;
                final int[] a2 = new int[length + n];
                final int[] a3 = new int[length + n];
                final int j = this.J;
                int n2 = 0;
                int n3;
                int i = n3 = 0;
                int n4 = length;
                while (i < n4) {
                    if (n2 == j) {
                        n2 += n;
                    }
                    a2[n2] = a[n3];
                    final int[] array = a3;
                    final int n5 = n2;
                    final int n6 = a[n3];
                    ++n2;
                    ++n3;
                    array[n5] = n6;
                    i = n3;
                    n4 = length;
                }
                a2[j] = this.l;
                final int n7 = n;
                final int n8 = 1;
                a3[j] = this.H;
                if (n7 > n8) {
                    final int[] array2 = a3;
                    final int[] array3 = a2;
                    final int n9 = j;
                    array2[n9 + 1] = (array3[n9 + 1] = 0);
                }
                super.k(a, a, a2, a3, a, a);
            }
        }.k();
        this.k((byte[])(Object)a);
    }
    
    A(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public void k(final PrintStream a) {
        Ia.k(this, new PrintWriter(a, true));
    }
    
    public static int k(final char a) {
        switch (a) {
            case 'D': {
                final int n = 3;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                return n;
            }
            case 'F': {
                return 2;
            }
            case 'J': {
                return 4;
            }
            case 'L':
            case '[': {
                return 7;
            }
            default: {
                return 1;
            }
        }
    }
    
    void k(final int a, final int a, final boolean a) throws La {
        new G(this, a, a) {
            int l = a;
            int H = a;
            
            @Override
            public void k(final int a, final int a, final int a) {
                if (a == 8 && this.l <= a) {
                    Za.a(a + this.H, this.H, a);
                }
            }
        }.k();
        new G(this, a, a, a) {
            boolean k = a;
            int G = a;
            private A J = a;
            int l = l;
            byte[] A = a2;
            int H = a;
            
            @Override
            public void k(final int a, final int a, final int[] a, final int[] a) {
                this.a(a, a);
            }
            
            @Override
            public void k(final int a, final int a, final int a, final int a) {
                this.a(a, a, 64, 247);
            }
            
            public void a() throws La {
                this.k();
                if (this.A != null) {
                    this.J.k(this.A);
                }
            }
            
            void a(final int a, final int a) {
                final int l;
                this.l = (l = this.l) + a + ((l != 0) ? 1 : 0);
                if (this.k ? (l < this.G && this.G <= this.l) : (l <= this.G && this.G < this.l)) {
                    Za.a(a + this.H, this.H, a + 1);
                    this.l += this.H;
                }
            }
            
            static byte[] k(final byte[] a, final int a, final int a) {
                final int length;
                final byte[] array = new byte[(length = a.length) + a];
                int n;
                int i = n = 0;
                int n2 = length;
                while (i < n2) {
                    final byte[] array2 = array;
                    final int n3 = n;
                    array2[n3 + ((n3 < a) ? 0 : a)] = a[n++];
                    i = n;
                    n2 = length;
                }
                return array;
            }
            
            void a(final int a, int a, final int a, final int a) {
                final int l;
                this.l = (l = this.l) + a + ((l != 0) ? 1 : 0);
                if (this.k ? (l < this.G && this.G <= this.l) : (l <= this.G && this.G < this.l)) {
                    final int a2;
                    final int n = a2 = a + this.H;
                    final int n2 = 64;
                    this.l += this.H;
                    if (n < n2) {
                        this.H[a] = (byte)(a2 + a);
                        return;
                    }
                    if (a < 64) {
                        a = (int)(Object)k(this.H, a, 2);
                        final int a3 = a2;
                        final int n3 = a;
                        n3[a] = (byte)a;
                        Za.a(a3, (byte[])(Object)n3, a + 1);
                        this.A = (byte[])(Object)n3;
                        return;
                    }
                    Za.a(a2, this.H, a + 1);
                }
            }
            
            @Override
            public void k(final int a, final int a, final int[] a, final int[] a, final int[] a, final int[] a) {
                this.a(a, a);
            }
            
            @Override
            public void k(final int a, final int a) {
                this.a(a, a, 0, 251);
            }
            
            @Override
            public void a(final int a, final int a, final int a) {
                this.a(a, a);
            }
        }.a();
    }
    
    public void k(final PrintWriter a) {
        Ia.k(this, a);
    }
    
    void k(final int a, final int a) throws La {
        new qa(this, a, a) {
            static byte[] a(final byte[] a, int a, final int a) {
                a += a;
                final int length;
                final byte[] array = new byte[(length = a.length) - a];
                int n;
                int i = n = 0;
                int n2 = length;
                while (i < n2) {
                    final byte[] array2 = array;
                    final int n3 = n;
                    array2[n3 - ((n3 < a) ? 0 : a)] = a[n++];
                    i = n;
                    n2 = length;
                }
                return array;
            }
            
            @Override
            void a(final int a, final int a) {
                final int l;
                this.l = (l = this.l) + a + ((l != 0) ? 1 : 0);
                int a2 = 0;
                qa qa;
                if (this.G == this.l) {
                    a2 = a - this.H;
                    qa = this;
                }
                else {
                    if (this.G != l) {
                        return;
                    }
                    final int n = a + this.H;
                    qa = this;
                }
                Za.a(a2, qa.H, a + 1);
            }
            
            @Override
            void a(final int a, int a, final int a, final int a) {
                final int l;
                this.l = (l = this.l) + a + ((l != 0) ? 1 : 0);
                int a2;
                int n;
                if (this.G == this.l) {
                    a2 = a - this.H;
                    n = a;
                }
                else {
                    if (this.G != l) {
                        return;
                    }
                    a2 = a + this.H;
                    n = a;
                }
                if (n < 64) {
                    if (a2 < 64) {
                        this.H[a] = (byte)(a2 + a);
                        return;
                    }
                    a = (int)(Object)qa.k(this.H, a, 2);
                    final int a3 = a2;
                    final int n2 = a;
                    n2[a] = (byte)a;
                    Za.a(a3, (byte[])(Object)n2, a + 1);
                    this.A = (byte[])(Object)n2;
                }
                else {
                    if (a2 < 64) {
                        final int a4 = a = (int)(Object)a(this.H, a, 2);
                        a4[a] = (byte)(a2 + a);
                        this.A = (byte[])(Object)a4;
                        return;
                    }
                    Za.a(a2, this.H, a + 1);
                }
            }
        }.a();
    }
    
    A(final la a, final byte[] a) {
        super(a, "StackMapTable", a);
    }
    
    @Override
    public c k(final la a2, final Map a) throws q {
        try {
            return new A(a2, new C(this.T, this.S, a2, a) {
                private Map l = a;
                private la A = a;
                private la H = a;
                
                @Override
                protected int k(final int a, final int a) {
                    if (a == 7) {
                        return this.A.k(a, this.H, this.l);
                    }
                    return a;
                }
                
                @Override
                protected int[] k(final int[] a, final int[] a) {
                    final int[] array = new int[a.length];
                    int n;
                    int i = n = 0;
                    int[] array2 = a;
                    while (i < array2.length) {
                        if (a[n] == 7) {
                            final int[] array3 = array;
                            final la a2 = this.A;
                            final int n2 = n;
                            array3[n2] = a2.k(a[n2], this.H, this.l);
                        }
                        else {
                            final int[] array4 = array;
                            final int n3 = n;
                            array4[n3] = a[n3];
                        }
                        i = ++n;
                        array2 = a;
                    }
                    return array;
                }
            }.k());
        }
        catch (final La a2) {
            throw new RuntimeException(L.k(ru.excalibur.launcher.a.l.a(TA.Ca.a(m.E.k("\u000b6\rw\u000b.\u001d2\n8\r2Gw\u000f6\u001d6\u0005h"))))) {
                public static String a(final String a) {
                    final int n = 4 << 3;
                    final int n2 = (0x3 ^ 0x5) << 4 ^ (3 << 2 ^ 0x1);
                    final int length = a.length();
                    final char[] array = new char[length];
                    int n3;
                    int i = n3 = length - 1;
                    final char[] array2 = array;
                    final char c = (char)n2;
                    final int n4 = n;
                    while (i >= 0) {
                        final char[] array3 = array2;
                        final int n5 = n3;
                        final char char1 = a.charAt(n5);
                        --n3;
                        array3[n5] = (char)(char1 ^ n4);
                        if (n3 < 0) {
                            break;
                        }
                        final char[] array4 = array2;
                        final int n6 = n3--;
                        array4[n6] = (char)(a.charAt(n6) ^ c);
                        i = n3;
                    }
                    return new String(array2);
                }
                
                public static String k(final String a) {
                    final int n = (0x3 ^ 0x5) << 4 ^ (3 << 2 ^ 0x3);
                    final int n2 = 1 << 3 ^ 0x3;
                    final int length = a.length();
                    final char[] array = new char[length];
                    int n3;
                    int i = n3 = length - 1;
                    final char[] array2 = array;
                    final int n4 = n2;
                    final int n5 = n;
                    while (i >= 0) {
                        final char[] array3 = array2;
                        final int n6 = n3;
                        final char c = (char)(a.charAt(n6) ^ n5);
                        --n3;
                        array3[n6] = c;
                        if (n3 < 0) {
                            break;
                        }
                        final char[] array4 = array2;
                        final int n7 = n3;
                        final char char1 = a.charAt(n7);
                        final char c2 = (char)n4;
                        --n3;
                        array4[n7] = (char)(char1 ^ c2);
                        i = n3;
                    }
                    return new String(array2);
                }
            };
        }
    }
}
