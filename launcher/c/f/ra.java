// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import java.io.IOException;
import java.io.DataInputStream;

public class ra extends c
{
    public static final String H = "LineNumberTable";
    
    public int a() {
        return Za.a(this.S, 0);
    }
    
    public int b(final int a) {
        return Za.a(this.S, a * 4 + 2);
    }
    
    ra(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public int g(final int a) {
        final int a2 = this.a();
        int n;
        int i = n = 0;
        int n2 = a2;
        while (i < n2) {
            if (a == this.k(n)) {
                return this.b(n);
            }
            i = ++n;
            n2 = a2;
        }
        return -1;
    }
    
    public O k(final int a) {
        final int a2 = this.a();
        int a3 = 0;
        int n = 0;
        if (a2 > 0) {
            n = this.k(0) - a;
            a3 = this.b(0);
        }
        int n2;
        int i = n2 = 1;
        int n3 = a2;
        while (i < n3) {
            final int n4;
            if (((n4 = this.k(n2) - a) < 0 && n4 > n) || (n4 >= 0 && (n4 < n || n < 0))) {
                n = n4;
                a3 = this.b(n2);
            }
            i = ++n2;
            n3 = a2;
        }
        final Object object = new Object() {
            public int A;
            public int H;
        };
        object.A = a3;
        object.H = a + n;
        return object;
    }
    
    void k(final int a, final int a, final boolean a) {
        final int a2 = this.a();
        int n;
        int i = n = 0;
        int n2 = a2;
        while (i < n2) {
            final int n3 = n * 4 + 2;
            final int a3;
            if ((a3 = Za.a(this.S, n3)) > a || (a && a3 == a)) {
                Za.a(a3 + a, this.S, n3);
            }
            i = ++n;
            n2 = a2;
        }
    }
    
    public int a(final int a) {
        final int a2 = this.a();
        int a3;
        int i = a3 = 0;
        int n = a2;
        while (i < n) {
            if (a < this.b(a3)) {
                if (a3 == 0) {
                    return this.k(0);
                }
                break;
            }
            else {
                i = ++a3;
                n = a2;
            }
        }
        return this.k(a3 - 1);
    }
    
    public int k(final int a) {
        return Za.a(this.S, a * 4 + 4);
    }
    
    @Override
    public c k(final la a, Map a) {
        final int length;
        final byte[] a2 = new byte[length = (a = this.S).length];
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final byte[] array = a2;
            final byte[] array2 = a;
            final int n3 = n++;
            array[n3] = array2[n3];
            i = n;
            n2 = length;
        }
        return new ra(a, a2);
    }
}
