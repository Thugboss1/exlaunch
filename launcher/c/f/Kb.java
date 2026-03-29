// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.DataInputStream;
import java.util.Map;

public class Kb extends c
{
    public static final String H = "MethodParameters";
    
    public Kb(final la a, final String[] a, final int[] a) {
        super(a, "MethodParameters");
        final byte[] array;
        (array = new byte[a.length * 4 + 1])[0] = (byte)a.length;
        int n;
        int i = n = 0;
        String[] array2 = a;
        while (i < array2.length) {
            final int n2 = n;
            Za.a(a.a(a[n2]), array, n * 4 + 1);
            final int a2 = a[n2];
            final byte[] a3 = array;
            final int n3 = n * 4;
            ++n;
            Za.a(a2, a3, n3 + 3);
            i = n;
            array2 = a;
        }
        this.k(array);
    }
    
    public int a(final int a) {
        return Za.a(this.S, a * 4 + 1);
    }
    
    public int a() {
        return this.S[0] & 0xFF;
    }
    
    @Override
    public c k(final la a, Map a) {
        a = this.a();
        final la k = this.k();
        final String[] a2 = new String[a];
        final int[] a3 = new int[a];
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            final int[] array = a3;
            final String[] array2 = a2;
            final la la = k;
            final int a4 = n;
            array2[a4] = la.a(this.a(a4));
            final int a5 = n++;
            array[a5] = this.k(a5);
            i = n;
            n2 = a;
        }
        return new Kb(a, a2, a3);
    }
    
    Kb(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public int k(final int a) {
        return Za.a(this.S, a * 4 + 3);
    }
}
