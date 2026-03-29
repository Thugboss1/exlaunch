// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.Sa;
import ru.excalibur.launcher.f.c.c.L;
import c.c.f.M;
import ru.excalibur.launcher.c.k;
import c.f.A;

public abstract class g
{
    protected f A;
    g H;
    
    public abstract Object[] a();
    
    public static String b(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (0x3 ^ 0x5) << 1;
        final int n3 = 5 << 4 ^ 2 << 1;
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
    
    public abstract void k(final String p0, final byte[] p1);
    
    public abstract Object k(final Class p0) throws ClassNotFoundException;
    
    public abstract byte[] k(final String p0);
    
    public f k() {
        return this.A;
    }
    
    public abstract void k(final String p0);
    
    public abstract void k(final int p0);
    
    final g k() {
        return this.H;
    }
    
    public boolean k(final f a) {
        final int k;
        if (La.g(k = this.k())) {
            return true;
        }
        if (La.d(k)) {
            return a == this.A;
        }
        final String b = this.A.b();
        final String b2 = a.b();
        boolean b3;
        boolean equals;
        if (b == null) {
            equals = (b3 = (b2 == null));
        }
        else {
            b3 = (equals = b.equals(b2));
        }
        if (!b3 && La.D(k)) {
            return a.a(this.A);
        }
        return equals;
    }
    
    protected g(final f a) {
        final g h = null;
        this.A = a;
        this.H = h;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb;
        (sb = new StringBuffer(this.getClass().getName())).append(k.a(G.k(c.f.A.q.k(N.A.k("x")))));
        sb.append(Integer.toHexString(this.hashCode()));
        final StringBuffer sb2 = sb;
        sb2.append(Sa.a(L.g(M.b(M.a("\u0006")))));
        sb.append(La.k(this.k()));
        final String k = G.k(c.f.A.q.k(N.A.k("e")));
        final StringBuffer sb3 = sb;
        this.k(sb3);
        sb3.append(ru.excalibur.launcher.c.k.a(k));
        return sb2.toString();
    }
    
    public abstract String g();
    
    public abstract boolean k(final String p0);
    
    public abstract Object[] k() throws ClassNotFoundException;
    
    protected abstract void k(final StringBuffer p0);
    
    public abstract int k();
    
    public static String g(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x4;
        final int n3 = 5 << 4;
        final int n4 = 2;
        final int n5 = n3 ^ (n4 << n4 ^ 0x1);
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
    
    public static String a(final String a) {
        final int n = 1 << 3 ^ 0x3;
        final int n2 = (0x3 ^ 0x5) << 4 ^ 0x1;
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
    
    public boolean k(final Class a) {
        return this.k(a.getName());
    }
    
    public abstract String a();
    
    void k() {
    }
    
    public abstract String k();
    
    public static String k(final String a) {
        final int n = 1 << 3;
        final int n2 = 3;
        final int n3 = n2 << n2;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n4;
            final char c = (char)(a.charAt(n7) ^ n6);
            --n4;
            array3[n7] = c;
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n4;
            final char char1 = a.charAt(n8);
            final char c2 = (char)n5;
            --n4;
            array4[n8] = (char)(char1 ^ c2);
            i = n4;
        }
        return new String(array2);
    }
}
