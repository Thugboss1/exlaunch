// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.OutputStream;
import java.io.DataOutputStream;

public class TA
{
    private Ca k;
    int G;
    private xa J;
    private o l;
    private Y A;
    int H;
    
    public xa k() {
        return this.J;
    }
    
    static void k(final Y a, final i a2, int a) {
        if (a2 == null) {
            a.a(a);
            return;
        }
        a.a(a2.k() + a);
        a = (int)new DataOutputStream(a);
        try {
            a2.k((DataOutputStream)a);
            ((DataOutputStream)a).flush();
        }
        catch (final IOException a2) {}
    }
    
    public o k() {
        return this.l;
    }
    
    public static String a(final String a) {
        final int n = 0x2 ^ 0x5;
        final int n2 = (0x2 ^ 0x5) << 3 ^ 0x1;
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
    
    public Ca k() {
        return this.k;
    }
    
    public byte[] k(int a2, int a, final int a, final int[] a, final i a) {
        this.l.k();
        this.A.a(a2);
        this.A.a(a);
        this.A.a(a);
        TA ta;
        if (a == null) {
            ta = this;
            this.A.a(0);
        }
        else {
            a2 = a.length;
            final int i = 0;
            this.A.a(a2);
            a = i;
            int n = a2;
            while (i < n) {
                this.A.a(a[a]);
                ++a;
                n = a2;
            }
            ta = this;
        }
        ta.A.k(this.k.k() + this.J.g() + 6);
        TA ta2;
        try {
            this.A.a(this.k.a());
            this.k.k(this.A);
            this.A.a(this.J.a());
            this.J.k(this.A);
            ta2 = this;
        }
        catch (final IOException a2) {
            ta2 = this;
        }
        k(ta2.A, a, 0);
        return this.A.k();
    }
    
    public void k(DataOutputStream a, int a, int a, final int a, final int[] a, final i a) throws IOException {
        this.l.k();
        this.A.k(a);
        final int n = a;
        a.writeShort(a);
        a.writeShort(n);
        a.writeShort(a);
        DataOutputStream dataOutputStream;
        TA ta;
        if (a == null) {
            dataOutputStream = a;
            a.writeShort(0);
            ta = this;
        }
        else {
            a = a.length;
            final int i = 0;
            a.writeShort(a);
            a = i;
            int n2 = a;
            while (i < n2) {
                a.writeShort(a[a]);
                ++a;
                n2 = a;
            }
            dataOutputStream = a;
            ta = this;
        }
        dataOutputStream.writeShort(ta.k.a());
        this.k.k(a);
        a.writeShort(this.J.a());
        this.J.k(a);
        if (a == null) {
            a.writeShort(0);
            return;
        }
        a.writeShort(a.k());
        a.k(a);
    }
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 2 << 1;
        final int n3 = (0x2 ^ 0x5) << 4;
        final int n4 = 2;
        final int n5 = n3 ^ (n4 << n4 ^ 0x3);
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final int n7 = n5;
        final int n8 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n9 = n6;
            final char c = (char)(a.charAt(n9) ^ n8);
            --n6;
            array3[n9] = c;
            if (n6 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n10 = n6;
            final char char1 = a.charAt(n10);
            final char c2 = (char)n7;
            --n6;
            array4[n10] = (char)(char1 ^ c2);
            i = n6;
        }
        return new String(array2);
    }
    
    public TA(final int a, final int a) {
        (this.A = new Y(512)).b(-889275714);
        this.A.a(a);
        this.A.a(a);
        this.l = new Object(this.A) {
            Y l = a;
            protected int A = a2;
            protected int H = a.a();
            
            public int g(String a) {
                a = (String)this.a(a);
                this.l.write(7);
                this.l.a((int)a);
                return this.A++;
            }
            
            public int k(final String a, final String a) {
                return this.a(this.a(a), this.a(a));
            }
            
            public int l(final int a, final int a) {
                this.l.write(18);
                this.l.a(a);
                this.l.a(a);
                return this.A++;
            }
            
            void k() {
                this.l.k(this.H, this.A);
            }
            
            public int a(final String a) {
                this.l.write(1);
                this.l.k(a);
                return this.A++;
            }
            
            public int g(final int a) {
                this.l.write(3);
                this.l.b(a);
                return this.A++;
            }
            
            public int a(final int a) {
                this.l.write(16);
                this.l.a(a);
                return this.A++;
            }
            
            public int k(double a) {
                this.l.write(6);
                this.l.k(a);
                a = this.A;
                this.A += 2;
                return (int)a;
            }
            
            public int k(String a) {
                a = (String)this.a(a);
                this.l.write(8);
                this.l.a((int)a);
                return this.A++;
            }
            
            public int k(final float a) {
                this.l.write(4);
                this.l.k(a);
                return this.A++;
            }
            
            public int C(final int a, final int a) {
                this.l.write(11);
                this.l.a(a);
                this.l.a(a);
                return this.A++;
            }
            
            public int b(final int a, final int a) {
                this.l.write(15);
                this.l.write(a);
                this.l.a(a);
                return this.A++;
            }
            
            public int[] k(final String[] a) {
                final int length;
                final int[] array = new int[length = a.length];
                int n;
                int i = n = 0;
                int n2 = length;
                while (i < n2) {
                    final int[] array2 = array;
                    final int n3 = n++;
                    array2[n3] = this.g(a[n3]);
                    i = n;
                    n2 = length;
                }
                return array;
            }
            
            {
                this.l.a(1);
            }
            
            public int k(final int a) {
                this.l.write(7);
                this.l.a(a);
                return this.A++;
            }
            
            public int g(final int a, final int a) {
                this.l.write(9);
                this.l.a(a);
                this.l.a(a);
                return this.A++;
            }
            
            public static String k(final String a) {
                final int n = 2 << 3;
                final int n2 = 5 << 4 ^ 4 << 1;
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
            
            public int k(long a) {
                this.l.write(5);
                this.l.k(a);
                a = this.A;
                this.A += 2;
                return (int)a;
            }
            
            public int a(final int a, final int a) {
                this.l.write(12);
                this.l.a(a);
                this.l.a(a);
                return this.A++;
            }
            
            public int k(final int a, final int a) {
                this.l.write(10);
                this.l.a(a);
                this.l.a(a);
                return this.A++;
            }
        };
        this.k = new Object() {
            protected Y l = new Y(128);
            protected o A = a;
            private int H = h;
            
            public static String a(final String a) {
                final int n = 4 << 3 ^ 0x4;
                final int n2 = 5 << 4 ^ 0x3;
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
            
            public void k(final int a, String a, String a, final i a) {
                a = (String)this.A.a(a);
                a = (String)this.A.a(a);
                this.k(a, (int)a, (int)a, a);
            }
            
            int a() {
                return this.H;
            }
            
            public static String k(final String a) {
                final int n = 3;
                final int n2 = n << n;
                final int n3 = (0x2 ^ 0x5) << 3 ^ 0x2;
                final int length = a.length();
                final char[] array = new char[length];
                int n4;
                int i = n4 = length - 1;
                final char[] array2 = array;
                final char c = (char)n3;
                final int n5 = n2;
                while (i >= 0) {
                    final char[] array3 = array2;
                    final int n6 = n4;
                    final char char1 = a.charAt(n6);
                    --n4;
                    array3[n6] = (char)(char1 ^ n5);
                    if (n4 < 0) {
                        break;
                    }
                    final char[] array4 = array2;
                    final int n7 = n4--;
                    array4[n7] = (char)(a.charAt(n7) ^ c);
                    i = n4;
                }
                return new String(array2);
            }
            
            int k() {
                return this.l.k();
            }
            
            void k(final OutputStream a) throws IOException {
                this.l.k(a);
            }
            
            public void k(final int a, final int a, final int a, final i a) {
                ++this.H;
                this.l.a(a);
                this.l.a(a);
                this.l.a(a);
                TA.k(this.l, a, 0);
            }
        };
        this.J = new Object() {
            private int K;
            protected int D = d;
            protected Y B = new Y(256);
            protected o a = a;
            protected int k = n;
            private int G;
            private int J = j;
            protected int l = n;
            private int A;
            private boolean H;
            
            public void g(final int a) {
                this.B.write(a);
            }
            
            int g() {
                return this.B.k();
            }
            
            int a() {
                return this.J;
            }
            
            public void k(int a, int a, final int a, final int[] a, final i a) {
                ++this.J;
                this.B.a(a);
                this.B.a(a);
                this.B.a(a);
                this.H = ((a & 0x400) != 0x0);
                a = (this.H ? 0 : 1);
                if (a != null) {
                    ++a;
                }
                TA.k(this.B, a, a);
                if (a != null) {
                    this.k(a);
                }
                if (!this.H) {
                    if (this.l == 0) {
                        this.l = this.a.a("Code");
                    }
                    this.G = this.B.a();
                    this.B.a(this.l);
                    this.B.g(12);
                }
                final int a2 = 0;
                this.K = -1;
                this.A = a2;
            }
            
            public void k(final int a, final int a) {
                if (!this.H) {
                    final int a2 = 0;
                    this.B.k(this.G + 6, a);
                    this.B.k(this.G + 8, a);
                    this.B.g(this.G + 10, this.B.a() - this.G - 14);
                    this.K = this.B.a();
                    this.A = a2;
                    this.B.a(0);
                }
            }
            
            public void a(final int a) {
                this.B.b(a);
            }
            
            public static String k(final String a) {
                final int n = 1 << 3 ^ 0x5;
                final int n2 = 5 << 4 ^ 4 << 1;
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
            
            private /* synthetic */ void k(final int[] a) {
                if (this.k == 0) {
                    this.k = this.a.a("Exceptions");
                }
                this.B.a(this.k);
                this.B.b(a.length * 2 + 2);
                this.B.a(a.length);
                int n;
                int i = n = 0;
                int[] array = a;
                while (i < array.length) {
                    this.B.a(a[n]);
                    i = ++n;
                    array = a;
                }
            }
            
            void k(final OutputStream a) throws IOException {
                this.B.k(a);
            }
            
            public void k(final int a, final int a, final int a, final int a) {
                ++this.A;
                this.B.a(a);
                this.B.a(a);
                this.B.a(a);
                this.B.a(a);
            }
            
            public void k(final int a, String a, String a, final String a) {
                a = (String)this.a.g(a);
                a = (String)this.a.k(a, a);
                a = (String)this.a.k((int)a, (int)a);
                this.g(a);
                this.k((int)a);
            }
            
            public void k(final int a) {
                this.B.a(a);
            }
            
            public void k(final int a, String a, String a, final String[] a, final i a) {
                a = (String)this.a.a(a);
                a = (String)this.a.a(a);
                int[] k;
                Object object;
                int a2;
                String a3;
                String a4;
                if (a == null) {
                    k = null;
                    object = this;
                    a2 = a;
                    a3 = a;
                    a4 = a;
                }
                else {
                    object = this;
                    k = this.a.k(a);
                    a2 = a;
                    a3 = a;
                    a4 = a;
                }
                object.k(a2, (int)a3, (int)a4, k, a);
            }
            
            public void k(final A.Qa a, i a) {
                if (this.H) {
                    return;
                }
                this.B.k(this.K, this.A);
                TA.k(this.B, a, (a != null) ? 1 : 0);
                if (a != null) {
                    if (this.D == 0) {
                        this.D = this.a.a("StackMapTable");
                    }
                    this.B.a(this.D);
                    a = (i)(Object)a.k();
                    this.B.b(a.length);
                    this.B.write((byte[])(Object)a);
                }
                this.B.g(this.G + 2, this.B.a() - this.G - 6);
            }
            
            public int k() {
                return this.B.a() - this.G - 14;
            }
        };
    }
}
