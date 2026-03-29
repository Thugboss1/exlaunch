// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import ru.excalibur.launcher.h.G;
import c.p.c.J;
import c.Da;
import ru.excalibur.launcher.k.f.B;
import java.util.ArrayList;

public class Ua implements L
{
    protected byte[] aB;
    protected int WC;
    private static final int[] KB;
    protected int Cc;
    protected ca S;
    protected int V;
    
    private static /* synthetic */ ArrayList k(final byte[] a, final int a, final ta a) throws La {
        final ArrayList list = new ArrayList();
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            final int k = k(a, n);
            final int n3 = a[n] & 0xFF;
            int n5;
            if ((153 <= n3 && n3 <= 168) || n3 == 198 || n3 == 199) {
                final int n4 = a[n + 1] << 8 | (a[n + 2] & 0xFF);
                ArrayList list2;
                D d;
                if (n3 == 167 || n3 == 168) {
                    final f f = new f(n, n4) {
                        @Override
                        int k() {
                            if (this.J == 2) {
                                return 2;
                            }
                            return 0;
                        }
                        
                        @Override
                        void k(final int a, final byte[] a, final int a, final byte[] a) {
                            a[a] = (byte)(((a[a] & 0xFF) == 0xA7) ? 200 : 201);
                            c.f.Za.k(this.a, a, a + 1);
                        }
                    };
                    list2 = list;
                    d = f;
                }
                else {
                    final f f2 = new f(n, n4) {
                        int k(final int a) {
                            if (a == 198) {
                                return 199;
                            }
                            if (a == 199) {
                                return 198;
                            }
                            if ((a - 153 & 0x1) == 0x0) {
                                return a + 1;
                            }
                            return a - 1;
                        }
                        
                        @Override
                        void k(final int a, final byte[] a, final int a, final byte[] a) {
                            final int n = 1;
                            a[a] = (byte)this.k(a[a] & 0xFF);
                            a[a + n] = 0;
                            a[a + 2] = 8;
                            a[a + 3] = -56;
                            c.f.Za.k(this.a - 3, a, a + 4);
                        }
                        
                        @Override
                        int k() {
                            if (this.J == 2) {
                                return 5;
                            }
                            return 0;
                        }
                    };
                    list2 = list;
                    d = f2;
                }
                list2.add(d);
                n5 = k;
            }
            else if (n3 == 200 || n3 == 201) {
                final int g = c.f.Za.g(a, n + 1);
                n5 = k;
                list.add(new D(n, g) {
                    int l = a;
                    
                    @Override
                    int k(final int a, final byte[] a, final int a, final byte[] a) {
                        final int n = 5;
                        a[a] = a[a];
                        c.f.Za.k(this.l, a, a + 1);
                        return n;
                    }
                    
                    @Override
                    void k(final int a, final int a, final boolean a) {
                        this.l = D.k(this.H, this.l, a, a, a);
                        super.k(a, a, a);
                    }
                });
            }
            else if (n3 == 170) {
                final int a2 = (n & 0xFFFFFFFC) + 4;
                final int g2 = c.f.Za.g(a, a2);
                final int g3 = c.f.Za.g(a, a2 + 4);
                final int g4 = c.f.Za.g(a, a2 + 8);
                int a3 = a2 + 12;
                final int n6;
                final int[] a4 = new int[n6 = g4 - g3 + 1];
                int n7;
                int j = n7 = 0;
                int n8 = n6;
                while (j < n8) {
                    final int[] array = a4;
                    final int n9 = n7++;
                    final int g5 = c.f.Za.g(a, a3);
                    a3 += 4;
                    array[n9] = g5;
                    j = n7;
                    n8 = n6;
                }
                list.add(new p(n, g2, g3, g4, a4) {
                    int k = a;
                    int G = a;
                    
                    @Override
                    int k(int a, final byte[] a) {
                        c.f.Za.k(this.G, a, a);
                        final int k = this.k;
                        final int n = a;
                        final int n2 = 4;
                        a += 8;
                        c.f.Za.k(k, a, n + n2);
                        final int length = this.k.length;
                        int n3;
                        int i = n3 = 0;
                        int n4 = length;
                        while (i < n4) {
                            final int a2 = this.k[n3];
                            final int a3 = a;
                            ++n3;
                            a += 4;
                            c.f.Za.k(a2, a, a3);
                            i = n3;
                            n4 = length;
                        }
                        return 8 + 4 * length;
                    }
                    
                    @Override
                    int g() {
                        return 8 + 4 * this.k.length;
                    }
                });
                n5 = k;
            }
            else {
                if (n3 == 171) {
                    final int a5 = (n & 0xFFFFFFFC) + 4;
                    final int g6 = c.f.Za.g(a, a5);
                    final int g7 = c.f.Za.g(a, a5 + 4);
                    int a6 = a5 + 8;
                    final int[] a7 = new int[g7];
                    final int[] a8 = new int[g7];
                    int n10;
                    int l = n10 = 0;
                    int n11 = g7;
                    while (l < n11) {
                        final int[] array2 = a8;
                        final int[] array3 = a7;
                        final int n12 = n10;
                        array3[n12] = c.f.Za.g(a, a6);
                        final int n13 = a6;
                        final int n14 = 4;
                        ++n10;
                        a6 += 8;
                        array2[n12] = c.f.Za.g(a, n13 + n14);
                        l = n10;
                        n11 = g7;
                    }
                    list.add(new p(n, g6, a7, a8) {
                        int[] H = a;
                        
                        @Override
                        int g() {
                            return 4 + 8 * this.H.length;
                        }
                        
                        @Override
                        int k(int a, final byte[] a) {
                            final int length;
                            c.f.Za.k(length = this.H.length, a, a);
                            a += 4;
                            int n;
                            int i = n = 0;
                            int n2 = length;
                            while (i < n2) {
                                c.f.Za.k(this.H[n], a, a);
                                final int a2 = this.k[n];
                                ++n;
                                final int n3 = a;
                                a += 8;
                                c.f.Za.k(a2, a, n3 + 4);
                                i = n;
                                n2 = length;
                            }
                            return 4 + 8 * length;
                        }
                    });
                }
                n5 = k;
            }
            n = (i = n5);
            n2 = a;
        }
        return list;
    }
    
    public int D(final int a) {
        return c.f.Za.k(this.aB, a);
    }
    
    public int I(final int a) {
        return this.aB[a] & 0xFF;
    }
    
    static int k(final byte[] a, int a) throws La {
        int a2;
        try {
            a2 = (a[a] & 0xFF);
        }
        catch (final IndexOutOfBoundsException ex) {
            throw new La(TA.k(c.p.c.J.k(c.Da.K.k(ru.excalibur.launcher.k.f.B.k("\u001aW\u0005X\u001fP\u0017\u0019\u001cI\u0010V\u0017\\SX\u0017]\u0001\\\u0000J")))));
        }
        try {
            final int n;
            if ((n = Ua.KB[a2]) > 0) {
                return a + n;
            }
            if (a2 == 196) {
                if (a[a + 1] == -124) {
                    return a + 6;
                }
                return a + 4;
            }
            else {
                a = (a & 0xFFFFFFFC) + 8;
                if (a2 == 171) {
                    return a + c.f.Za.g(a, a) * 8 + 4;
                }
                if (a2 == 170) {
                    return a + (c.f.Za.g(a, a + 4) - c.f.Za.g(a, a) + 1) * 4 + 8;
                }
            }
        }
        catch (final IndexOutOfBoundsException ex2) {}
        throw new La(a2);
    }
    
    private static /* synthetic */ byte[] k(final byte[] a, int a, final int a, boolean a, final ArrayList a, final ta a) throws La {
        final int size = a.size();
        if (a > 0) {
            final int i = 0;
            a.k(a, a, a);
            int n = i;
            int n2 = size;
            while (i < n2) {
                ((D)a.get(n++)).k(a, a, a);
                n2 = size;
            }
        }
        int n3 = 1;
        while (true) {
            if (n3 != 0) {
                n3 = 0;
                int j = (a = (0 != 0)) ? 1 : 0;
                int n4 = size;
                while (j < n4) {
                    final Object object;
                    if ((object = a.get(a ? 1 : 0)).k()) {
                        n3 = 1;
                        final Object object2 = object;
                        final int h = object2.H;
                        final int k = object2.k();
                        a.k(h, k, false);
                        int n5;
                        int l = n5 = 0;
                        int n6 = size;
                        while (l < n6) {
                            final Object object3 = a.get(n5);
                            final int a2 = h;
                            ++n5;
                            object3.k(a2, k, false);
                            l = n5;
                            n6 = size;
                        }
                    }
                    j = ((++a) ? 1 : 0);
                    n4 = size;
                }
            }
            else {
                int n7 = (a = (0 != 0)) ? 1 : 0;
                int n8 = size;
                while (n7 < n8) {
                    final Object object4;
                    final int a3;
                    if ((a3 = (object4 = a.get(a ? 1 : 0)).a()) > 0) {
                        n3 = 1;
                        final int h2;
                        a.k(h2 = object4.H, a3, false);
                        int n10;
                        int n9 = n10 = 0;
                        int n11 = size;
                        while (n9 < n11) {
                            final Object object5 = a.get(n10);
                            final int a4 = h2;
                            ++n10;
                            object5.k(a4, a3, false);
                            n9 = n10;
                            n11 = size;
                        }
                    }
                    n7 = ((++a) ? 1 : 0);
                    n8 = size;
                }
                if (n3 == 0) {
                    break;
                }
                continue;
            }
        }
        return k(a, a, a, a);
    }
    
    public int I() throws La {
        return this.l(-1);
    }
    
    public void g(final int a) {
        final byte[] ab;
        final int length;
        final byte[] a2 = new byte[(length = (ab = this.aB).length) + a];
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final byte[] array = a2;
            final byte[] array2 = ab;
            final int n3 = n++;
            array[n3] = array2[n3];
            i = n;
            n2 = length;
        }
        int n4;
        int j = n4 = length;
        int n5 = length;
        int n6 = a;
        while (j < n5 + n6) {
            a2[n4++] = 0;
            j = n4;
            n5 = length;
            n6 = a;
        }
        final byte[] ab2 = a2;
        this.S.a(a2);
        this.aB = ab2;
        this.V = this.a();
    }
    
    private /* synthetic */ int l(final int a) throws La {
        this.k();
        final la k = this.S.k();
        final String a2 = this.S.a();
        int n = 0;
    Label_0067:
        while (true) {
            int i;
            int j;
            int a3;
            do {
                Ua ua = this;
                while (ua.k()) {
                    if ((i = this.I(j = this.k())) != 187) {
                        continue Label_0067;
                    }
                    ua = this;
                    ++n;
                }
                this.k();
                return -1;
            } while (i != 183 || !k.k(a3 = c.f.Za.a(this.aB, j + 1)).equals("<init>") || --n >= 0);
            if (a < 0) {
                return j;
            }
            if (k.G(a3).equals(a2) == a > 0) {
                return j;
            }
            continue;
        }
    }
    
    static byte[] a(final byte[] a, final int a2, final int a, final boolean a, final Ja a, final ca a) throws La {
        if (a <= 0) {
            return a;
        }
        try {
            return k(a, a2, a, a, a, a);
        }
        catch (final Ha exception) {
            try {
                return k(a, a2, a + 3 & 0xFFFFFFFC, a, a, a);
            }
            catch (final Ha a2) {
                throw new RuntimeException(ru.excalibur.launcher.h.G.g(ru.excalibur.launcher.k.f.L.k(TA.o.k(c.f.A.q.a("\u0003Y\u0011Y\t\u0018\u0000J\u0017W\u0017\u0007")))));
            }
        }
    }
    
    public int C(final int a) {
        return this.aB[a];
    }
    
    public boolean k() {
        return this.WC < this.V;
    }
    
    private static /* synthetic */ void k(final ca.Fa a, final ArrayList a) {
        final int l = a.l;
        final D d = new D(l, a.H) {
            int l = a;
            boolean H = h;
            
            @Override
            int k(final int a, final byte[] a, final int a, final byte[] a) {
                final int n = 2;
                a[a] = 19;
                c.f.Za.a(this.l, a, a + 1);
                return n;
            }
            
            @Override
            boolean k() {
                if (this.H) {
                    final boolean h = false;
                    final boolean b = true;
                    this.H = h;
                    return b;
                }
                return false;
            }
            
            @Override
            int k() {
                return 1;
            }
        };
        final int size = a.size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            if (l < ((D)a.get(n)).A) {
                a.add(n, d);
                return;
            }
            i = ++n;
            n2 = size;
        }
        a.add(d);
    }
    
    public int a(final int a, final byte[] a) throws La {
        return this.k(a, a, true);
    }
    
    private static /* synthetic */ int k(final int a, int a, final int a, final int a, final boolean a) {
        final int n = a + a;
        if (a < a) {
            if (a < n || (a && a == n)) {
                return a += a;
            }
        }
        else if (a == a) {
            if (n < a) {
                return a -= a;
            }
        }
        else if (n < a || (!a && a == n)) {
            a -= a;
        }
        return a;
    }
    
    public int a(final int a, final int a) throws La {
        return this.k(a, a, false).A;
    }
    
    public void a(final Ja a, final int a) {
        final Ja k = this.S.k();
        k.k(k.k(), a, a);
    }
    
    public void b(final int a, final int a) {
        this.aB[a] = (byte)a;
    }
    
    private /* synthetic */ byte[] k(byte[] a, int a, final int a, final boolean a, Ja a, ca a, final RA a) throws La {
        if (a <= 0) {
            return a;
        }
        a = (Ja)new Object(this.WC, this.Cc, a, a, a) {
            ra D;
            int B;
            Yc a;
            Ja k;
            int G;
            int J;
            ja l;
            A A;
            ja H;
            
            void k(final int a, final int a) throws La {
                if (this.A != null) {
                    this.A.k(a, a);
                }
                if (this.a != null) {
                    this.a.k(a, a);
                }
            }
            
            void k(final int a, final int a, final boolean a) throws La {
                if (a < this.B || (a == this.B && a)) {
                    this.B += a;
                }
                if (a < this.J || (a == this.J && a)) {
                    this.J += a;
                }
                if (a < this.G || (a == this.G && a)) {
                    this.G += a;
                }
                this.k.k(a, a, a);
                if (this.D != null) {
                    this.D.k(a, a, a);
                }
                if (this.l != null) {
                    this.l.k(a, a, a);
                }
                if (this.H != null) {
                    this.H.k(a, a, a);
                }
                if (this.A != null) {
                    this.A.k(a, a, a);
                }
                if (this.a != null) {
                    this.a.k(a, a, a);
                }
            }
            
            {
                this.B = a;
                this.J = a;
                this.G = a;
                this.k = a;
                this.D = (ra)a.k(a2);
                this.l = (ja)a.k("LocalVariableTable");
                this.H = (ja)a.k("LocalVariableTypeTable");
                this.A = (A)a.k("StackMapTable");
                this.a = (Yc)a.k("StackMap");
            }
        };
        final byte[] a2 = a;
        a = (ca)k(a2, a2.length, (ta)a);
        a = k(a, a, a, a, (ArrayList)a, (ta)a);
        final Ja ja = a;
        this.WC = ((ta)a).B;
        this.Cc = ((ta)ja).J;
        if ((a = ((ta)ja).G) == this.WC && !a) {
            this.WC += a;
        }
        if (a) {
            a -= a;
        }
        a.H = a;
        a.A = a;
        return a;
    }
    
    protected void g(final int a, final int a) {
    }
    
    static byte[] k(final byte[] a, Ja a, ca a, ca.Fa a) throws La {
        final int a2 = 0;
        final int n = 0;
        a = (Ja)new Object(n, a2, n, a, a) {
            ra D = (ra)a.k(a2);
            int B = a;
            Yc a = (Yc)a.k("StackMap");
            Ja k = a;
            int G = a;
            int J = a;
            ja l = (ja)a.k("LocalVariableTable");
            A A = (A)a.k("StackMapTable");
            ja H = (ja)a.k("LocalVariableTypeTable");
            
            void k(final int a, final int a) throws La {
                if (this.A != null) {
                    this.A.k(a, a);
                }
                if (this.a != null) {
                    this.a.k(a, a);
                }
            }
            
            void k(final int a, final int a, final boolean a) throws La {
                if (a < this.B || (a == this.B && a)) {
                    this.B += a;
                }
                if (a < this.J || (a == this.J && a)) {
                    this.J += a;
                }
                if (a < this.G || (a == this.G && a)) {
                    this.G += a;
                }
                this.k.k(a, a, a);
                if (this.D != null) {
                    this.D.k(a, a, a);
                }
                if (this.l != null) {
                    this.l.k(a, a, a);
                }
                if (this.H != null) {
                    this.H.k(a, a, a);
                }
                if (this.A != null) {
                    this.A.k(a, a, a);
                }
                if (this.a != null) {
                    this.a.k(a, a, a);
                }
            }
        };
        a = (ca)k(a, a.length, (ta)a);
        Object object = a;
        while (object != null) {
            final Object a3 = a;
            k(a3, (ArrayList)a);
            object = (a = a3.A);
        }
        final int a4 = 0;
        final int n2 = 0;
        return k(a, n2, a4, (boolean)(n2 != 0), (ArrayList)a, (ta)a);
    }
    
    public int g(final byte[] a) {
        final int a2 = this.a();
        final int length;
        if ((length = a.length) <= 0) {
            return a2;
        }
        this.g(length);
        final byte[] ab = this.aB;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            ab[n + a2] = a[n++];
            i = n;
            n2 = length;
        }
        return a2;
    }
    
    public void a(final int a, final byte[] a) throws La {
        this.k(a, a, true);
    }
    
    public int l() throws La {
        return this.l(0);
    }
    
    public int a(final byte[] a) throws La {
        return this.k(this.WC, a, false);
    }
    
    private static /* synthetic */ byte[] k(final byte[] a, final int a, final int a, final boolean a, Ja a, final ca a) throws La, Ha {
        final int length;
        final byte[] a2 = new byte[(length = a.length) + a];
        final String a3 = "LineNumberTable";
        final Ja ja = a;
        k(a, a, a, length, a2, a);
        ja.k(a, a, a);
        if ((a = (Ja)a.k(a3)) != null) {
            ((ra)a).k(a, a, a);
        }
        if ((a = (Ja)a.k("LocalVariableTable")) != null) {
            ((ja)a).k(a, a, a);
        }
        if ((a = (Ja)a.k("LocalVariableTypeTable")) != null) {
            ((ja)a).k(a, a, a);
        }
        if ((a = (Ja)a.k("StackMapTable")) != null) {
            ((A)a).k(a, a, a);
        }
        if ((a = (Ja)a.k("StackMap")) != null) {
            ((Yc)a).k(a, a, a);
        }
        return a2;
    }
    
    public int C() {
        return this.WC;
    }
    
    public int b(final int a) {
        return c.f.Za.a(this.aB, a);
    }
    
    public void a(final int a) {
        this.Cc = a;
    }
    
    public void k(final int a, final byte[] a) throws La {
        this.k(a, a, false);
    }
    
    public void k() {
        final int n = 0;
        this.Cc = n;
        this.WC = n;
        this.V = this.a();
    }
    
    public RA k(int a, final int a, final boolean a) throws La {
        final Object a2 = new Object() {
            public int A;
            public int H;
            
            public static String a(final String a) {
                final int n = 5 << 3 ^ 0x2;
                final int n2 = 5 << 4;
                final int n3 = 1;
                final int n4 = n2 ^ n3 << n3;
                final int length = a.length();
                final char[] array = new char[length];
                int n5;
                int i = n5 = length - 1;
                final char[] array2 = array;
                final char c = (char)n4;
                final int n6 = n;
                while (i >= 0) {
                    final char[] array3 = array2;
                    final int n7 = n5;
                    final char char1 = a.charAt(n7);
                    --n5;
                    array3[n7] = (char)(char1 ^ n6);
                    if (n5 < 0) {
                        break;
                    }
                    final char[] array4 = array2;
                    final int n8 = n5--;
                    array4[n8] = (char)(a.charAt(n8) ^ c);
                    i = n5;
                }
                return new String(array2);
            }
            
            public static String k(final String a) {
                final int n = 3;
                final int n2 = n << n ^ (0x3 ^ 0x5);
                final int n3 = 2 << 3 ^ 0x5;
                final int length = a.length();
                final char[] array = new char[length];
                int n4;
                int i = n4 = length - 1;
                final char[] array2 = array;
                final int n5 = n3;
                final int n6 = n2;
                while (i >= 0) {
                    final char[] array3 = array2;
                    final int n7 = n4;
                    final char c = (char)(a.charAt(n7) ^ n6);
                    --n4;
                    array3[n7] = c;
                    if (n4 < 0) {
                        break;
                    }
                    final char[] array4 = array2;
                    final int n8 = n4;
                    final char char1 = a.charAt(n8);
                    final char c2 = (char)n5;
                    --n4;
                    array4[n8] = (char)(char1 ^ c2);
                    i = n4;
                }
                return new String(array2);
            }
        };
        if (a <= 0) {
            final int a3 = 0;
            final Object object = a2;
            object.H = a;
            object.A = a3;
            return object;
        }
        Ua ua;
        byte[] array;
        int a4;
        if (this.aB.length + a > 32767) {
            ua = this;
            array = this.k(this.aB, a, a, a, this.k().k(), this.S, a2);
            a = a2.H;
            a4 = a;
        }
        else {
            final int wc = this.WC;
            a4 = (array = a(this.aB, a, a, a, this.k().k(), this.S)).length - this.aB.length;
            final int n = wc;
            final int a5 = a4;
            final Object object2 = a2;
            object2.H = a;
            object2.A = a5;
            if (n >= a) {
                this.WC = wc + a4;
            }
            if (this.Cc > a || (this.Cc == a && a)) {
                this.Cc += a4;
            }
            ua = this;
        }
        ua.S.a(array);
        final Object object3 = a2;
        final int a6 = a;
        this.aB = array;
        this.V = this.a();
        this.g(a6, a4);
        return object3;
    }
    
    private /* synthetic */ int k(int a, final byte[] a, boolean a) throws La {
        final int length;
        if ((length = a.length) <= 0) {
            return a;
        }
        a = (a = this.k(a, length, (boolean)(a != 0)).H);
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final byte[] ab = this.aB;
            final int n3 = a;
            final byte b = a[n];
            ++a;
            ++n;
            ab[n3] = b;
            i = n;
            n2 = length;
        }
        return a;
    }
    
    public int k(final byte[] a) throws La {
        return this.k(this.WC, a, true);
    }
    
    static {
        final int[] kb = new int[202];
        kb[0] = 1;
        final int n = 1;
        kb[n] = n;
        kb[3] = (kb[2] = 1);
        kb[5] = (kb[4] = 1);
        kb[7] = (kb[6] = 1);
        kb[9] = (kb[8] = 1);
        kb[11] = (kb[10] = 1);
        kb[13] = (kb[12] = 1);
        kb[15] = (kb[14] = 1);
        kb[16] = 2;
        kb[17] = 3;
        kb[18] = 2;
        kb[20] = (kb[19] = 3);
        kb[21] = 2;
        kb[23] = (kb[22] = 2);
        kb[25] = (kb[24] = 2);
        kb[27] = (kb[26] = 1);
        kb[29] = (kb[28] = 1);
        kb[31] = (kb[30] = 1);
        kb[33] = (kb[32] = 1);
        kb[35] = (kb[34] = 1);
        kb[37] = (kb[36] = 1);
        kb[39] = (kb[38] = 1);
        kb[41] = (kb[40] = 1);
        kb[43] = (kb[42] = 1);
        kb[45] = (kb[44] = 1);
        kb[47] = (kb[46] = 1);
        kb[49] = (kb[48] = 1);
        kb[51] = (kb[50] = 1);
        kb[53] = (kb[52] = 1);
        kb[54] = 2;
        kb[56] = (kb[55] = 2);
        kb[58] = (kb[57] = 2);
        kb[59] = 1;
        kb[61] = (kb[60] = 1);
        kb[63] = (kb[62] = 1);
        kb[65] = (kb[64] = 1);
        kb[67] = (kb[66] = 1);
        kb[69] = (kb[68] = 1);
        kb[71] = (kb[70] = 1);
        kb[73] = (kb[72] = 1);
        kb[75] = (kb[74] = 1);
        kb[77] = (kb[76] = 1);
        kb[79] = (kb[78] = 1);
        kb[81] = (kb[80] = 1);
        kb[83] = (kb[82] = 1);
        kb[85] = (kb[84] = 1);
        kb[87] = (kb[86] = 1);
        kb[89] = (kb[88] = 1);
        kb[91] = (kb[90] = 1);
        kb[93] = (kb[92] = 1);
        kb[95] = (kb[94] = 1);
        kb[97] = (kb[96] = 1);
        kb[99] = (kb[98] = 1);
        kb[101] = (kb[100] = 1);
        kb[103] = (kb[102] = 1);
        kb[105] = (kb[104] = 1);
        kb[107] = (kb[106] = 1);
        kb[109] = (kb[108] = 1);
        kb[111] = (kb[110] = 1);
        kb[113] = (kb[112] = 1);
        kb[115] = (kb[114] = 1);
        kb[117] = (kb[116] = 1);
        kb[119] = (kb[118] = 1);
        kb[121] = (kb[120] = 1);
        kb[123] = (kb[122] = 1);
        kb[125] = (kb[124] = 1);
        kb[127] = (kb[126] = 1);
        kb[129] = (kb[128] = 1);
        kb[131] = (kb[130] = 1);
        kb[132] = 3;
        kb[134] = (kb[133] = 1);
        kb[136] = (kb[135] = 1);
        kb[138] = (kb[137] = 1);
        kb[140] = (kb[139] = 1);
        kb[142] = (kb[141] = 1);
        kb[144] = (kb[143] = 1);
        kb[146] = (kb[145] = 1);
        kb[148] = (kb[147] = 1);
        kb[150] = (kb[149] = 1);
        kb[152] = (kb[151] = 1);
        kb[154] = (kb[153] = 3);
        kb[156] = (kb[155] = 3);
        kb[158] = (kb[157] = 3);
        kb[160] = (kb[159] = 3);
        kb[162] = (kb[161] = 3);
        kb[164] = (kb[163] = 3);
        kb[166] = (kb[165] = 3);
        kb[168] = (kb[167] = 3);
        kb[169] = 2;
        kb[171] = (kb[170] = 0);
        kb[173] = (kb[172] = 1);
        kb[175] = (kb[174] = 1);
        kb[177] = (kb[176] = 1);
        kb[178] = 3;
        kb[180] = (kb[179] = 3);
        kb[182] = (kb[181] = 3);
        kb[184] = (kb[183] = 3);
        kb[186] = (kb[185] = 5);
        kb[187] = 3;
        kb[188] = 2;
        kb[189] = 3;
        kb[191] = (kb[190] = 1);
        kb[193] = (kb[192] = 3);
        kb[195] = (kb[194] = 1);
        kb[196] = 0;
        kb[197] = 4;
        kb[199] = (kb[198] = 3);
        kb[201] = (kb[200] = 5);
        KB = kb;
    }
    
    private static /* synthetic */ int k(final byte[] a, final int a, byte[] a, final int a, final int a) {
        switch (a - a) {
            case 4: {
                final int n = a;
                final int n2 = a;
                ++a;
                ++a;
                a[n] = a[n2];
            }
            case 3: {
                final int n3 = a;
                final int n4 = a;
                ++a;
                ++a;
                a[n3] = a[n4];
            }
            case 2: {
                final int n5 = a;
                final int n6 = a;
                ++a;
                ++a;
                a[n5] = a[n6];
            }
            case 1: {
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                final int n7 = a;
                final int n8 = a;
                ++a;
                ++a;
                a[n7] = a[n8];
                break;
            }
        }
        return a;
    }
    
    public void k(final Ja a, final int a) {
        this.S.k().k(0, a, a);
    }
    
    public int b() throws La {
        return this.l(1);
    }
    
    public void k(final int a) {
        this.WC = a;
    }
    
    public void a(final int a, final int a) {
        c.f.Za.a(a, this.aB, a);
    }
    
    public int k(final int a, final int a) throws La {
        return this.k(a, a, true).A;
    }
    
    private static /* synthetic */ void k(final byte[] a, final int a, final int a, final int a, final byte[] a, final boolean a) throws La, Ha {
        int n = 0;
        int n2 = 0;
        int i = n;
        int n3 = a;
        while (i < n3) {
            if (n == a) {
                final int n4 = n2 + a;
                int j = n2;
                int n5 = n4;
                while (j < n5) {
                    a[n2++] = 0;
                    j = n2;
                    n5 = n4;
                }
            }
            final int k = k(a, n);
            final int n6 = a[n] & 0xFF;
            int n10;
            if ((153 <= n6 && n6 <= 168) || n6 == 198 || n6 == 199) {
                final int l = k(n, a[n + 1] << 8 | (a[n + 2] & 0xFF), a, a, a);
                final int n7 = n2;
                final int n8 = n2;
                final int n9 = n;
                n2 += 3;
                a[n8] = a[n9];
                c.f.Za.a(l, a, n7 + 1);
                n10 = k;
            }
            else if (n6 == 200 || n6 == 201) {
                final int m = k(n, c.f.Za.g(a, n + 1), a, a, a);
                final int n11 = n2;
                final byte b = a[n];
                ++n2;
                a[n11] = b;
                c.f.Za.k(m, a, n2);
                n10 = k;
                n2 += 4;
            }
            else {
                if (n6 == 170) {
                    if (n != n2 && (a & 0x3) != 0x0) {
                        throw new Exception() {};
                    }
                    final int n12 = (n & 0xFFFFFFFC) + 4;
                    n2 = k(a, n2, a, n, n12);
                    c.f.Za.k(k(n, c.f.Za.g(a, n12), a, a, a), a, n2);
                    final int g;
                    c.f.Za.k(g = c.f.Za.g(a, n12 + 4), a, n2 + 4);
                    final int g2 = c.f.Za.g(a, n12 + 8);
                    final int n13 = n2;
                    n2 += 12;
                    c.f.Za.k(g2, a, n13 + 8);
                    int a2;
                    final int n14 = (a2 = n12 + 12) + (g2 - g + 1) * 4;
                    int n15 = a2;
                    int n16 = n14;
                    while (n15 < n16) {
                        final int k2 = k(n, c.f.Za.g(a, a2), a, a, a);
                        a2 += 4;
                        final int a3 = n2;
                        n2 += 4;
                        c.f.Za.k(k2, a, a3);
                        n15 = a2;
                        n16 = n14;
                    }
                }
                else if (n6 == 171) {
                    if (n != n2 && (a & 0x3) != 0x0) {
                        throw new Exception() {};
                    }
                    final int n17 = (n & 0xFFFFFFFC) + 4;
                    n2 = k(a, n2, a, n, n17);
                    c.f.Za.k(k(n, c.f.Za.g(a, n17), a, a, a), a, n2);
                    final int g3 = c.f.Za.g(a, n17 + 4);
                    final int n18 = n2;
                    n2 += 8;
                    c.f.Za.k(g3, a, n18 + 4);
                    int a4;
                    final int n19 = (a4 = n17 + 8) + g3 * 8;
                    int n20 = a4;
                    int n21 = n19;
                    while (n20 < n21) {
                        final int a5 = n;
                        final int n22 = a4;
                        c.f.Za.k(a, a4, a, n2);
                        final int k3 = k(a5, c.f.Za.g(a, n22 + 4), a, a, a);
                        a4 += 8;
                        final int n23 = n2;
                        n2 += 8;
                        c.f.Za.k(k3, a, n23 + 4);
                        n20 = a4;
                        n21 = n19;
                    }
                }
                else {
                    int n24 = n;
                    int n25 = k;
                    while (n24 < n25) {
                        final int n26 = n2;
                        final int n27 = n;
                        ++n2;
                        ++n;
                        a[n26] = a[n27];
                        n24 = n;
                        n25 = k;
                    }
                }
                n10 = k;
            }
            n = (i = n10);
            n3 = a;
        }
    }
    
    public void k(final int a, final int a) {
        c.f.Za.k(a, this.aB, a);
    }
    
    public int g() {
        return this.Cc;
    }
    
    public int a() {
        return this.aB.length;
    }
    
    public int k(final int a, final byte[] a) throws La {
        return this.k(a, a, false);
    }
    
    public ca k() {
        return this.S;
    }
    
    public void k(byte[] a, final int a) {
        final int length = a.length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final byte[] ab = this.aB;
            final int n3 = a;
            final byte b = a[n];
            ++a;
            ++n;
            ab[n3] = b;
            i = n;
            n2 = length;
        }
    }
    
    public int k() throws La {
        final int wc = this.WC;
        this.WC = k(this.aB, wc);
        return wc;
    }
    
    public int g(final int a) {
        return c.f.Za.g(this.aB, a);
    }
    
    public int a(final int a) throws La {
        return this.k(this.WC, a, true).H;
    }
    
    protected Ua(final ca a) {
        this.S = a;
        this.aB = a.a();
        this.k();
    }
    
    public int k(final int a) throws La {
        return this.k(this.WC, a, false).H;
    }
}
