// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.net.URL;
import java.io.OutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.File;
import ru.excalibur.launcher.p.c;
import c.f.f.B;
import ru.excalibur.launcher.d.G;
import c.p.f.g;

final class F
{
    protected j H;
    
    private static /* synthetic */ L g(final String a) throws ca {
        final String lowerCase;
        if ((lowerCase = a.toLowerCase()).endsWith(B.a(G.k(c.g.k(g.k("\u0000yOa"))))) || lowerCase.endsWith(q.a(c.a(ru.excalibur.launcher.f.c.c.L.a(c.p.h.L.b("~A9K")))))) {
            return new u(a);
        }
        final int length;
        if ((length = a.length()) > 2 && a.charAt(length - 1) == '*' && (a.charAt(length - 2) == '/' || a.charAt(length - 2) == File.separatorChar)) {
            return new I(a.substring(0, length - 2));
        }
        return new o(a);
    }
    
    public static byte[] k(final InputStream a) throws IOException {
        final byte[][] array = new byte[8][];
        int n = 4096;
        int n2;
        int i = n2 = 0;
        while (i < 8) {
            final int n3 = 0;
            array[n2] = new byte[n];
            int n4 = n3;
            int read;
            do {
                final byte[] array2 = array[n2];
                final int n5 = n;
                final int n6 = n4;
                if ((read = a.read(array2, n6, n5 - n6)) >= 0) {
                    continue;
                }
                final byte[] array3 = new byte[n - 4096 + n4];
                int n7 = 0;
                int n8;
                int j = n8 = 0;
                int n9 = n2;
                while (j < n9) {
                    final int n10 = n7;
                    final byte[] array4 = array[n8];
                    final int n11 = 0;
                    final byte[] array5 = array3;
                    final int n12 = n7;
                    ++n8;
                    System.arraycopy(array4, n11, array5, n12, n12 + 4096);
                    n7 = n10 + n10 + 4096;
                    j = n8;
                    n9 = n2;
                }
                System.arraycopy(array[n2], 0, array3, n7, n4);
                return array3;
            } while ((n4 += read) < n);
            final int n13 = n;
            ++n2;
            n = n13 * 2;
            i = n2;
        }
        throw new IOException(q.a(G.k(c.g.k(g.k("\u000fH\u0014\u0007\u0016R\u0018O[C\u001aS\u001a")))));
    }
    
    InputStream k(final String a) throws ca {
        j j = this.H;
        InputStream inputStream = null;
        ca ca = null;
        j i = j;
        while (i != null) {
            InputStream k;
            try {
                inputStream = (k = j.A.k(a));
            }
            catch (final ca ca2) {
                if (ca == null) {
                    ca = ca2;
                }
                k = inputStream;
            }
            if (k != null) {
                return inputStream;
            }
            i = (j = j.H);
        }
        if (ca != null) {
            throw ca;
        }
        return null;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb;
        (sb = new StringBuffer()).append(q.a(c.a(c.g.k(c.p.h.L.b("ZDmFrT!W`Si\u001d!")))));
        j i;
        j j = i = this.H;
        while (i != null) {
            sb.append(j.A.toString());
            sb.append(File.pathSeparatorChar);
            j = (i = j.H);
        }
        final StringBuffer sb2 = sb;
        sb2.append(']');
        return sb2.toString();
    }
    
    public static void k(final InputStream a, final OutputStream a) throws IOException {
        int n = 4096;
        byte[] array = null;
        int n2;
        int i = n2 = 0;
        while (i < 64) {
            if (n2 < 8) {
                array = new byte[n *= 2];
            }
            int n3 = 0;
            int read;
            do {
                final byte[] array2 = array;
                final int n4 = n;
                final int n5 = n3;
                if ((read = a.read(array2, n5, n4 - n5)) >= 0) {
                    continue;
                }
                a.write(array, 0, n3);
                return;
            } while ((n3 += read) < n);
            i = ++n2;
            a.write(array);
        }
        throw new IOException(B.a(c.a(ru.excalibur.launcher.f.c.c.L.a(g.k("&Q=\u001e?K1VrZ3J3")))));
    }
    
    public F() {
        final j h = null;
        this.H = h;
    }
    
    public L a(final String a) throws ca {
        return this.k(g(a));
    }
    
    void k(final String a, final OutputStream a) throws ca, IOException, M {
        final InputStream k;
        if ((k = this.k(a)) == null) {
            throw new ca(a);
        }
        try {
            k(k, a);
            k.close();
        }
        finally {
            k.close();
        }
    }
    
    public L k() {
        return this.a(new v());
    }
    
    public synchronized L a(final L a) {
        final j j = new j(a, null);
        j i;
        if ((i = this.H) == null) {
            this.H = j;
            return a;
        }
        j k = i;
        while (k.H != null) {
            k = (i = i.H);
        }
        i.H = j;
        return a;
    }
    
    public synchronized void k(final L a) {
        L l = null;
        Label_0080: {
            j j;
            if ((j = this.H) != null) {
                if (j.A == a) {
                    l = a;
                    this.H = j.H;
                    break Label_0080;
                }
                j i = j;
                while (i.H != null) {
                    if (j.H.A == a) {
                        final j k = i = j;
                        k.H = k.H.H;
                    }
                    else {
                        i = (j = j.H);
                    }
                }
            }
            l = a;
        }
        l.k();
    }
    
    public URL k(final String a) {
        j h2;
        j h = h2 = this.H;
        while (h2 != null) {
            final URL k;
            if ((k = h.A.k(a)) != null) {
                return k;
            }
            h2 = (h = h.H);
        }
        return null;
    }
    
    public L k(final String a) throws ca {
        return this.a(g(a));
    }
    
    public synchronized L k(final L a) {
        this.H = new j(a, this.H);
        return a;
    }
}
