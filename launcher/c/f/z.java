// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import java.io.IOException;
import java.io.DataInputStream;

public class z extends c
{
    public static final String H = "InnerClasses";
    
    z(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    @Override
    public c k(final la a, final Map a) {
        final byte[] k;
        final byte[] a2 = new byte[(k = this.k()).length];
        final la i = this.k();
        final z z = new z(a, a2);
        final int a3;
        Za.a(a3 = Za.a(k, 0), a2, 0);
        int n = 2;
        int n2;
        int j = n2 = 0;
        int n3 = a3;
        while (j < n3) {
            final byte[] array = k;
            int n4 = Za.a(array, n);
            int n5 = Za.a(array, n + 2);
            int n6 = Za.a(array, n + 4);
            final int a4 = Za.a(array, n + 6);
            if (n4 != 0) {
                n4 = i.k(n4, a, a);
            }
            Za.a(n4, a2, n);
            if (n5 != 0) {
                n5 = i.k(n5, a, a);
            }
            Za.a(n5, a2, n + 2);
            if (n6 != 0) {
                n6 = i.k(n6, a, a);
            }
            Za.a(n6, a2, n + 4);
            final int a5 = a4;
            ++n2;
            final byte[] a6 = a2;
            final int n7 = n;
            n += 8;
            Za.a(a5, a6, n7 + 6);
            j = n2;
            n3 = a3;
        }
        return z;
    }
    
    public int C(final int a) {
        return Za.a(this.k(), a * 8 + 6);
    }
    
    public void k(String a, String a, String a, final int a) {
        a = (String)this.T.g(a);
        a = (String)this.T.g(a);
        a = (String)this.T.a(a);
        this.k((int)a, (int)a, (int)a, a);
    }
    
    public int b(final int a) {
        return Za.a(this.k(), a * 8 + 4);
    }
    
    public void b(final int a, final int a) {
        Za.a(a, this.k(), a * 8 + 6);
    }
    
    public String g(int a) {
        if ((a = this.b(a)) == 0) {
            return null;
        }
        return this.T.l(a);
    }
    
    public void g(final int a, final int a) {
        Za.a(a, this.k(), a * 8 + 4);
    }
    
    public void k(final int a, final int a, final int a, final int a) {
        final byte[] k;
        final int length;
        final byte[] array = new byte[(length = (k = this.k()).length) + 8];
        int n;
        int i = n = 2;
        int n2 = length;
        while (i < n2) {
            final byte[] array2 = array;
            final byte[] array3 = k;
            final int n3 = n++;
            array2[n3] = array3[n3];
            i = n;
            n2 = length;
        }
        Za.a(Za.a(k, 0) + 1, array, 0);
        Za.a(a, array, length);
        Za.a(a, array, length + 2);
        Za.a(a, array, length + 4);
        Za.a(a, array, length + 6);
        this.k(array);
    }
    
    public void a(final int a, final int a) {
        Za.a(a, this.k(), a * 8 + 8);
    }
    
    public void k(final int a, final int a) {
        Za.a(a, this.k(), a * 8 + 2);
    }
    
    public int g(int a) {
        final byte[] k;
        final int length;
        if ((length = (k = this.k()).length) < 10) {
            return 0;
        }
        final int a2 = Za.a(k, 0);
        final int n = 2 + a * 8;
        if (a2 <= a) {
            return a2;
        }
        a = (int)(Object)new byte[length - 8];
        Za.a(a2 - 1, (byte[])(Object)a, 0);
        int n2 = 2;
        int n3 = 2;
        int i = n2;
        int n4 = length;
        while (i < n4) {
            if (n2 == n) {
                n2 += 8;
                i = n2;
                n4 = length;
            }
            else {
                final int n5 = a;
                final int n6 = n3;
                final byte[] array = k;
                final int n7 = n2;
                ++n3;
                ++n2;
                n5[n6] = array[n7];
                i = n2;
                n4 = length;
            }
        }
        this.k((byte[])(Object)a);
        return a2 - 1;
    }
    
    public z(final la a) {
        super(a, "InnerClasses", new byte[2]);
        final byte[] k = this.k();
        final int n = 0;
        Za.a(n, k, n);
    }
    
    public int a(final int a) {
        return Za.a(this.k(), a * 8 + 8);
    }
    
    public int k(final int a) {
        return Za.a(this.k(), a * 8 + 2);
    }
    
    public int a() {
        return Za.a(this.k(), 0);
    }
    
    public String a(int a) {
        if ((a = this.k(a)) == 0) {
            return null;
        }
        return this.T.l(a);
    }
    
    public String k(int a) {
        if ((a = this.C(a)) == 0) {
            return null;
        }
        return this.T.a(a);
    }
}
