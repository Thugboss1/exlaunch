// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import java.io.IOException;
import java.io.DataInputStream;

public class S extends c
{
    public static final String H = "BootstrapMethods";
    
    S(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    @Override
    public c k(final la a, final Map a) {
        final Object k = this.k();
        final la i = this.k();
        int n;
        int j = n = 0;
        Object array = k;
        while (j < array.length) {
            final Object object = k[n];
            final int l = 0;
            final la la = i;
            final Object object2 = object;
            object2.H = la.k(object2.H, a, a);
            int n2 = l;
            Object object3 = object;
            while (l < object3.A.length) {
                final int[] a2 = object.A;
                final la la2 = i;
                final int[] a3 = object.A;
                final int n3 = n2;
                final int a4 = a3[n3];
                ++n2;
                a2[n3] = la2.k(a4, a, a);
                object3 = object;
            }
            j = ++n;
            array = k;
        }
        return new S(a, k);
    }
    
    public Ra[] k() {
        final byte[] k;
        final int a;
        final Object array = new Ra[a = Za.a(k = this.k(), 0)];
        int n = 2;
        int n2;
        int i = n2 = 0;
        int n3 = a;
        while (i < n3) {
            final byte[] array2 = k;
            final int a2 = Za.a(array2, n);
            final int a3 = n + 2;
            n += 4;
            final int a5;
            final int[] a4 = new int[a5 = Za.a(array2, a3)];
            int n4;
            int j = n4 = 0;
            int n5 = a5;
            while (j < n5) {
                final int[] array3 = a4;
                final int n6 = n4++;
                final int a6 = Za.a(k, n);
                n += 2;
                array3[n6] = a6;
                j = n4;
                n5 = a5;
            }
            array[n2++] = new Object(a2, a4) {
                public int[] A = a;
                public int H = a;
                
                public static String k(final String a) {
                    final int n = 3;
                    final int n2 = n << n ^ 0x4;
                    final int n3 = (0x3 ^ 0x5) << 4 ^ (2 << 2 ^ 0x3);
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
            };
            i = n2;
            n3 = a;
        }
        return array;
    }
    
    public S(la a, final Ra[] a) {
        final la la = (la)2;
        super(a, "BootstrapMethods");
        a = la;
        int n;
        int i = n = 0;
        Object array = a;
        while (i < array.length) {
            a += (la)(4 + a[n++].A.length * 2);
            i = n;
            array = a;
        }
        final byte[] a2 = new byte[a];
        Za.a(a.length, a2, 0);
        a = (la)2;
        int n2;
        int j = n2 = 0;
        Object array2 = a;
        while (j < array2.length) {
            final int n3 = n2;
            Za.a(a[n2].H, a2, (int)a);
            final int length = a[n3].A.length;
            final byte[] a3 = a2;
            final la a4 = (la)(a + 2);
            a += (la)4;
            Za.a(length, a3, (int)a4);
            final int[] a5 = a[n2].A;
            int n4;
            int k = n4 = 0;
            int[] array3 = a5;
            while (k < array3.length) {
                final int a6 = a5[n4];
                final byte[] a7 = a2;
                final la a8 = a;
                ++n4;
                a += (la)2;
                Za.a(a6, a7, (int)a8);
                k = n4;
                array3 = a5;
            }
            j = ++n2;
            array2 = a;
        }
        this.k(a2);
    }
}
