// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.DataInputStream;
import java.util.Map;

public class ja extends c
{
    public static final String A = "LocalVariableTable";
    public static final String H = "LocalVariableTypeTable";
    
    @Override
    void a(final Map a) {
        final la k = this.k();
        final int a2 = this.a();
        int n;
        int i = n = 0;
        int n2 = a2;
        while (i < n2) {
            final int n3 = n * 10 + 2;
            final int a3;
            if ((a3 = Za.a(this.S, n3 + 6)) != 0) {
                final la la = k;
                Za.a(la.a(this.k(la.a(a3), a)), this.S, n3 + 6);
            }
            i = ++n;
            n2 = a2;
        }
    }
    
    ja(final la a, final String a, final byte[] a) {
        super(a, a, a);
    }
    
    public void k(final int a, final int a, final int a, final int a, final int a) {
        final int length;
        final byte[] s = new byte[(length = this.S.length) + 10];
        final int i = 2;
        Za.a(this.a() + 1, s, 0);
        int n = i;
        int n2 = length;
        while (i < n2) {
            final byte[] array = s;
            final byte[] s2 = this.S;
            final int n3 = n++;
            array[n3] = s2[n3];
            n2 = length;
        }
        Za.a(a, s, length);
        Za.a(a, s, length + 2);
        Za.a(a, s, length + 4);
        Za.a(a, s, length + 6);
        Za.a(a, s, length + 8);
        this.S = s;
    }
    
    ja k(final la a, final byte[] a) {
        return new ja(a, "LocalVariableTable", a);
    }
    
    void k(final int a, final int a, final boolean a) {
        final int a2 = this.a();
        int n;
        int i = n = 0;
        int n2 = a2;
        while (i < n2) {
            final int n3 = n * 10 + 2;
            final int a3 = Za.a(this.S, n3);
            final int a4 = Za.a(this.S, n3 + 2);
            if (a3 > a || (a && a3 == a && a3 != 0)) {
                Za.a(a3 + a, this.S, n3);
            }
            else if (a3 + a4 > a || (a && a3 + a4 == a)) {
                Za.a(a4 + a, this.S, n3 + 2);
            }
            i = ++n;
            n2 = a2;
        }
    }
    
    public int l(final int a) {
        return Za.a(this.S, a * 10 + 10);
    }
    
    String k(final String a, final String a, final String a) {
        return aa.k(a, a, a);
    }
    
    @Override
    void k(final String a, final String a) {
        final la k = this.k();
        final int a2 = this.a();
        int n;
        int i = n = 0;
        int n2 = a2;
        while (i < n2) {
            final int n3 = n * 10 + 2;
            final int a3;
            if ((a3 = Za.a(this.S, n3 + 6)) != 0) {
                final la la = k;
                Za.a(la.a(this.k(la.a(a3), a, a)), this.S, n3 + 6);
            }
            i = ++n;
            n2 = a2;
        }
    }
    
    public ja(final la a) {
        super(a, "LocalVariableTable", new byte[2]);
        final byte[] s = this.S;
        final int n = 0;
        Za.a(n, s, n);
    }
    
    public int C(final int a) {
        return Za.a(this.S, a * 10 + 8);
    }
    
    public int b(final int a) {
        return this.C(a);
    }
    
    String k(final String a, final Map a) {
        return aa.k(a, a);
    }
    
    public String g(final int a) {
        return this.a(a);
    }
    
    public String a(final int a) {
        return this.k().a(this.C(a));
    }
    
    public String k(final int a) {
        return this.k().a(this.g(a));
    }
    
    public int g(final int a) {
        return Za.a(this.S, a * 10 + 6);
    }
    
    public int a() {
        return Za.a(this.S, 0);
    }
    
    public void k(final int a, final int a) {
        final int length = this.S.length;
        int n;
        int i = n = 2;
        int n2 = length;
        while (i < n2) {
            final int a2;
            if ((a2 = Za.a(this.S, n + 8)) >= a) {
                Za.a(a2 + a, this.S, n + 8);
            }
            n += 10;
            i = n;
            n2 = length;
        }
    }
    
    @Deprecated
    public ja(final la a, final String a) {
        super(a, a, new byte[2]);
        final byte[] s = this.S;
        final int n = 0;
        Za.a(n, s, n);
    }
    
    ja(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public int a(final int a) {
        return Za.a(this.S, a * 10 + 2);
    }
    
    @Override
    public c k(final la a, final Map a) {
        final byte[] k;
        final byte[] array = new byte[(k = this.k()).length];
        final la i = this.k();
        final ja j = this.k(a, array);
        final int a2;
        Za.a(a2 = Za.a(k, 0), array, 0);
        int n = 2;
        int n2;
        int l = n2 = 0;
        int n3 = a2;
        while (l < n3) {
            final byte[] a3 = k;
            final int a4 = Za.a(a3, n);
            final int a5 = Za.a(a3, n + 2);
            int n4 = Za.a(a3, n + 4);
            int n5 = Za.a(a3, n + 6);
            final int a6 = Za.a(a3, n + 8);
            Za.a(a4, array, n);
            Za.a(a5, array, n + 2);
            if (n4 != 0) {
                n4 = i.k(n4, a, null);
            }
            Za.a(n4, array, n + 4);
            if (n5 != 0) {
                n5 = a.a(aa.k(i.a(n5), a));
            }
            Za.a(n5, array, n + 6);
            final int a7 = a6;
            ++n2;
            final byte[] a8 = array;
            final int n6 = n;
            n += 10;
            Za.a(a7, a8, n6 + 8);
            l = n2;
            n3 = a2;
        }
        return j;
    }
    
    public int k(final int a) {
        return Za.a(this.S, a * 10 + 4);
    }
}
