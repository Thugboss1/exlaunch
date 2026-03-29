// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import java.io.IOException;
import java.io.DataInputStream;

public class Q extends c
{
    public static final String H = "Exceptions";
    
    Q(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public Q(la a) {
        final int n = 2;
        super(a, "Exceptions");
        a = (la)(Object)new byte[n];
        final int n2 = 0;
        final la la = a;
        la[n2] = (la[1] = false);
        this.S = (byte[])(Object)a;
    }
    
    public void k(final String[] a) {
        final int length;
        final byte[] array = new byte[(length = a.length) * 2 + 2];
        Za.a(length, array, 0);
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final int g = this.T.g(a[n]);
            final byte[] a2 = array;
            final int n3 = n * 2;
            ++n;
            Za.a(g, a2, n3 + 2);
            i = n;
            n2 = length;
        }
        this.S = array;
    }
    
    public String[] k() {
        final byte[] s;
        final int length;
        if ((length = (s = this.S).length) <= 2) {
            return null;
        }
        final String[] array = new String[length / 2 - 1];
        int n = 0;
        int n2;
        int i = n2 = 2;
        int n3 = length;
        while (i < n3) {
            final String[] array2 = array;
            final int n4 = (s[n2] & 0xFF) << 8 | (s[n2 + 1] & 0xFF);
            n2 += 2;
            final int a = n4;
            final int n5 = n;
            final String l = this.T.l(a);
            ++n;
            array2[n5] = l;
            i = n2;
            n3 = length;
        }
        return array;
    }
    
    public int k(int a) {
        a = a * 2 + 2;
        return (this.S[a] & 0xFF) << 8 | (this.S[a + 1] & 0xFF);
    }
    
    public int a() {
        return this.S.length / 2 - 1;
    }
    
    public int[] k() {
        final byte[] s;
        final int length;
        if ((length = (s = this.S).length) <= 2) {
            return null;
        }
        final int[] array = new int[length / 2 - 1];
        int n = 0;
        int n2;
        int i = n2 = 2;
        int n3 = length;
        while (i < n3) {
            final int[] array2 = array;
            final int n4 = n;
            final byte b = s[n2];
            final int n5 = 255;
            ++n;
            final int n6 = (b & n5) << 8;
            final byte[] array3 = s;
            final int n7 = n2 + 1;
            n2 += 2;
            array2[n4] = (n6 | (array3[n7] & 0xFF));
            i = n2;
            n3 = length;
        }
        return array;
    }
    
    @Override
    public c k(final la a, final Map a) {
        return new Q(a, this, a);
    }
    
    public void k(final int[] a) {
        final int length;
        final byte[] array = new byte[(length = a.length) * 2 + 2];
        Za.a(length, array, 0);
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final int a2 = a[n];
            final byte[] a3 = array;
            final int n3 = n * 2;
            ++n;
            Za.a(a2, a3, n3 + 2);
            i = n;
            n2 = length;
        }
        this.S = array;
    }
}
