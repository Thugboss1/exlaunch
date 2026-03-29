// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.T;
import ru.excalibur.launcher.p.i;
import c.k.L;
import c.f.aa;
import c.f.ca;

public class K
{
    private boolean G;
    private I[] J;
    private int l;
    private I[] A;
    private boolean H;
    
    public I a(final int a) {
        return this.J[a];
    }
    
    boolean a() {
        return this.G;
    }
    
    public K(final int a, final int a) {
        this.A = new I[a];
        this.J = new I[a];
    }
    
    public static String a(final String a) {
        final int n = 1 << 3 ^ 0x1;
        final int n2 = 4 << 3 ^ 0x5;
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
    
    void a(final boolean a) {
        this.G = a;
    }
    
    public K a() {
        final K k = new K(this.A.length, this.J.length);
        final I[] a = this.A;
        final I[] a2 = k.A;
        final int n = 0;
        System.arraycopy(a, n, a2, n, this.A.length);
        final I[] j = this.J;
        final I[] i = k.J;
        final int n2 = 0;
        System.arraycopy(j, n2, i, n2, this.J.length);
        final K l = k;
        l.l = this.l;
        return l;
    }
    
    public void a(final int a, final I a) {
        this.J[a] = a;
    }
    
    boolean k() {
        return this.H;
    }
    
    public int a() {
        return this.l - 1;
    }
    
    public void k() {
        this.l = 0;
    }
    
    void k(final boolean a) {
        this.H = a;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb;
        (sb = new StringBuffer()).append(i.k(L.g(aa.a(ca.Aa.a("\u001c&\u0013(\u001c:PtP\u0012")))));
        int i;
        int n = i = 0;
        K k = this;
        while (i < k.A.length) {
            sb.append((this.A[n] == null) ? T.k(c.p.c.K.k(c.d.i.a(c.p.c.i.a("2l'u.")))) : this.A[n].toString());
            if (n < this.A.length - 1) {
                sb.append(ru.excalibur.launcher.p.i.k(L.g(aa.a(ca.Aa.a("\\i")))));
            }
            i = ++n;
            k = this;
        }
        sb.append(T.k(c.p.c.K.k(c.d.i.a(c.p.c.i.a("\n!$u6b<!j!\f")))));
        int j;
        int n2 = j = 0;
        K l = this;
        while (j < l.l) {
            final StringBuffer sb2 = sb;
            final I[] m = this.J;
            final int n3 = n2;
            sb2.append(m[n3]);
            if (n3 < this.l - 1) {
                sb.append(ru.excalibur.launcher.p.i.k(L.g(aa.a(ca.Aa.a("\\i")))));
            }
            j = ++n2;
            l = this;
        }
        final StringBuffer sb3 = sb;
        sb3.append(T.k(c.p.c.K.k(c.d.i.a(c.p.c.i.a("\n")))));
        return sb3.toString();
    }
    
    public boolean a(final K a) {
        boolean b = false;
        int n;
        int i = n = 0;
        K k = this;
        while (i < k.A.length) {
            if (this.A[n] != null) {
                final I a3;
                final I a2 = (a3 = this.A[n]).a(a.A[n]);
                this.A[n] = a2;
                if (!a2.equals(a3) || a2.k()) {
                    b = true;
                }
            }
            else if (a.A[n] != null) {
                final boolean b2 = true;
                final I[] a4 = this.A;
                final I[] a5 = a.A;
                final int n2 = n;
                a4[n2] = a5[n2];
                b = b2;
            }
            i = ++n;
            k = this;
        }
        return b | this.k(a);
    }
    
    public I k(final int a) {
        return this.A[a];
    }
    
    public int k() {
        return this.A.length;
    }
    
    public void k(final int a, final I a) {
        this.A[a] = a;
    }
    
    public boolean k(final K a) {
        boolean b = false;
        if (this.l != a.l) {
            throw new RuntimeException(i.k(c.p.c.K.k(aa.a(ca.Aa.a("\u0019y3{7g2)%}7j=zvj9|:mvg9}vk3);l$n3mz)\"a3pvh$lvm?o0l$l8}vz?s3zw")))));
        }
        int n;
        int i = n = 0;
        K k = this;
        while (i < k.l) {
            if (this.J[n] != null) {
                final I a3;
                final I a2;
                if ((a2 = (a3 = this.J[n]).a(a.J[n])) == I.e) {
                    throw new RuntimeException(new StringBuilder().insert(0, T.k(L.g(c.d.i.a(c.p.c.i.a("\u0007\b-\n)\u0016,X;\f)\u001b#\u000bh\u001b'\r$\u001ch\u0016'\fh\u001a-X%\u001d:\u001f-\u001ch\u001c=\u001dh\f'X,\u0011.\u001e-\n!\u0016/X8\n!\u0015!\f!\u000e-X<\u00018\u001d;Bh\b'\u000bhEh"))))).append(n).toString());
                }
                this.J[n] = a2;
                if (!a2.equals(a3) || a2.k()) {
                    b = true;
                }
            }
            i = ++n;
            k = this;
        }
        return b;
    }
    
    public static String k(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 0x1;
        final int n2 = 5 << 4 ^ 4 << 1;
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
    
    public K k() {
        final K k = new K(this.A.length, this.J.length);
        final I[] j = this.J;
        final I[] i = k.J;
        final int n = 0;
        System.arraycopy(j, n, i, n, this.J.length);
        final K l = k;
        l.l = this.l;
        return l;
    }
    
    public I a() {
        if (this.l < 1) {
            throw new IndexOutOfBoundsException(i.k(c.p.c.K.k(c.d.i.a(ca.Aa.a("*M\u0018Z\u0012\u0019\u0010JY\\\u0014I\r@")))));
        }
        final I[] j = this.J;
        final int l = this.l - 1;
        this.l = l;
        return j[l];
    }
    
    public I k() {
        if (this.l < 1) {
            throw new IndexOutOfBoundsException(T.k(L.g(aa.a(c.p.c.i.a("[SiDc\u0007aT(BeW|^")))));
        }
        return this.J[this.l - 1];
    }
    
    public void k(final I a) {
        this.J[this.l++] = a;
    }
}
