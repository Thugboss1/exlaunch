// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import ru.excalibur.launcher.p.g;
import c.p.f.l;
import ru.excalibur.launcher.p.c;
import c.k.i;
import c.G;
import c.f.f.B;
import java.io.IOException;
import java.io.OutputStream;

final class Y extends OutputStream
{
    private int A;
    private byte[] H;
    
    public void k(final String a) {
        final int length = a.length();
        int a2 = this.A;
        this.k(length + 2);
        final byte[] h;
        final byte[] array = h = this.H;
        array[a2++] = (byte)(length >>> 8);
        array[a2] = (byte)length;
        final int i = 0;
        ++a2;
        int a3 = i;
        int n = length;
        while (i < n) {
            final char char1 = a.charAt(a3);
            if ('\u0001' > char1 || char1 > '\u007f') {
                this.k(a, length, a3);
                return;
            }
            h[a2++] = (byte)char1;
            ++a3;
            n = length;
        }
        this.A = a2;
    }
    
    public void b(final int a) {
        this.k(4);
        final int a2 = this.A;
        this.H[a2] = (byte)(a >>> 24);
        this.H[a2 + 1] = (byte)(a >>> 16);
        this.H[a2 + 2] = (byte)(a >>> 8);
        this.H[a2 + 3] = (byte)a;
        this.A = a2 + 4;
    }
    
    public void k(final OutputStream a) throws IOException {
        a.write(this.H, 0, this.A);
    }
    
    public Y(final int a) {
        final int a2 = 0;
        this.H = new byte[a];
        this.A = a2;
    }
    
    public void g(final int a, final int a) {
        this.H[a] = (byte)(a >>> 24);
        this.H[a + 1] = (byte)(a >>> 16);
        this.H[a + 2] = (byte)(a >>> 8);
        this.H[a + 3] = (byte)a;
    }
    
    public void g(final int a) {
        this.k(a);
        this.A += a;
    }
    
    @Override
    public void write(final int a) {
        this.k(1);
        final int a2 = this.A;
        this.H[a2] = (byte)a;
        this.A = a2 + 1;
    }
    
    public void k(final long a) {
        this.k(8);
        final int a2 = this.A;
        this.H[a2] = (byte)(a >>> 56);
        this.H[a2 + 1] = (byte)(a >>> 48);
        this.H[a2 + 2] = (byte)(a >>> 40);
        this.H[a2 + 3] = (byte)(a >>> 32);
        this.H[a2 + 4] = (byte)(a >>> 24);
        this.H[a2 + 5] = (byte)(a >>> 16);
        this.H[a2 + 6] = (byte)(a >>> 8);
        this.H[a2 + 7] = (byte)a;
        this.A = a2 + 8;
    }
    
    private /* synthetic */ void k(String a, final int a, int a) {
        int n = a;
        int n2;
        int i = n2 = a;
        int n3 = a;
        while (i < n3) {
            final char char1;
            if ((char1 = a.charAt(n2)) > '\u07ff') {
                n += 2;
            }
            else if (char1 == '\0' || char1 > '\u007f') {
                ++n;
            }
            i = ++n2;
            n3 = a;
        }
        if (n > 65535) {
            throw new RuntimeException(new StringBuilder().insert(0, c.k.i.g(G.k(B.b.k(Sa.b("\u0018\u0006\u001e\u0007\u0019\r\u0019H\u000e\u001c\u000f\u0001\u0013\u000f]\u001c\u0012\u0007]\u0004\u0012\u0006\u001aR]"))))).append(a).append(n).append(g.k(c.p.i.a(l.g(c.k("?\bf\u001ez\u0019"))))).toString());
        }
        this.k(n + 2);
        final int a2 = this.A;
        final byte[] h;
        final byte[] array = h = this.H;
        final int n4 = a2;
        final int n5 = 1;
        h[a2] = (byte)(n >>> 8);
        array[n4 + n5] = (byte)n;
        int a3 = n4 + (2 + a);
        int j = a = a;
        int n6 = a;
        while (j < n6) {
            final char char2 = a.charAt(a);
            if ('\u0001' <= char2 && char2 <= '\u007f') {
                h[a3++] = (byte)char2;
            }
            else if (char2 > '\u07ff') {
                final int n7 = a3;
                final byte[] array2 = h;
                final byte[] array3 = h;
                final int n8 = a3;
                array3[n8] = (byte)(0xE0 | (char2 >> 12 & 0xF));
                array2[n8 + 1] = (byte)(0x80 | (char2 >> 6 & 0x3F));
                final int n9 = n7 + 2;
                final int n10 = 128;
                a3 += 3;
                array2[n9] = (byte)(n10 | (char2 & '?'));
            }
            else {
                final byte[] array4 = h;
                final int n11 = a3;
                array4[n11] = (byte)(0xC0 | (char2 >> 6 & 0x1F));
                final int n12 = n11 + 1;
                final int n13 = 128;
                a3 += 2;
                array4[n12] = (byte)(n13 | (char2 & '?'));
            }
            j = ++a;
            n6 = a;
        }
        this.A = a3;
    }
    
    public void a(final int a) {
        this.k(2);
        final int a2 = this.A;
        this.H[a2] = (byte)(a >>> 8);
        this.H[a2 + 1] = (byte)a;
        this.A = a2 + 2;
    }
    
    @Override
    public void write(final byte[] a, final int a, final int a) {
        this.k(a);
        System.arraycopy(a, a, this.H, this.A, a);
        this.A += a;
    }
    
    public int a() {
        return this.A;
    }
    
    public int k() {
        return this.A;
    }
    
    public void k(int a) {
        if ((a += this.A) > this.H.length) {
            final int n;
            final byte[] h = (Object)(a = (int)(Object)new byte[((n = this.H.length << 1) > a) ? n : a]);
            final byte[] h2 = this.H;
            final int n2 = a;
            final int n3 = 0;
            System.arraycopy(h2, n3, n2, n3, this.A);
            this.H = h;
        }
    }
    
    public void k(final double a) {
        this.k(Double.doubleToLongBits(a));
    }
    
    public Y() {
        this(32);
    }
    
    public void a(final int a, final int a) {
        this.H[a] = (byte)a;
    }
    
    @Override
    public void write(final byte[] a) {
        this.write(a, 0, a.length);
    }
    
    public byte[] k() {
        final byte[] array = new byte[this.A];
        final byte[] h = this.H;
        final byte[] array2 = array;
        final int n = 0;
        System.arraycopy(h, n, array2, n, this.A);
        return array;
    }
    
    public void k(final int a, final int a) {
        this.H[a] = (byte)(a >>> 8);
        this.H[a + 1] = (byte)a;
    }
    
    public void k(final float a) {
        this.b(Float.floatToIntBits(a));
    }
}
