// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import c.p.c.K;
import c.h.M;
import ru.excalibur.launcher.d.c.L;
import c.T;
import ru.excalibur.launcher.p.f.c;
import c.h.D;

public class B
{
    private final String[] A = a;
    private static final B H;
    
    public String k(final int a) {
        if (a < 0 || a >= this.A.length) {
            throw new IndexOutOfBoundsException(new StringBuilder().insert(0, L.a(T.a(c.k(D.a("\u0010\t9\u0007=\bt\u000f:\u00021\u001etZ"))))).append(a).append(c.f.c.a(K.k(c.h.f.B.g(M.b("\u0005QR\u0002\u001b\u001eN\u0005\u001b\u001e]QY\u001eN\u001f_\u0002\u001a"))))).toString());
        }
        return this.A[a];
    }
    
    static {
        H = new B(new String[0]);
    }
    
    public int k() {
        return this.A.length;
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, L.a(T.a(c.h.f.B.g(D.a("ILmEB"))))).append(this.k()).append(c.f.c.a(K.k(c.k(M.b("\u0019"))))).toString();
    }
    
    public String k() {
        final StringBuilder sb = new StringBuilder();
        int a;
        int i = a = 0;
        B b = this;
        while (i < b.k()) {
            if (a > 0) {
                sb.append(c.f.c.a(K.k(c.h.f.B.g(D.a("9")))));
            }
            sb.append(this.k(a));
            i = ++a;
            b = this;
        }
        return sb.toString();
    }
    
    private static /* synthetic */ B k(final String... a) {
        if (a == null || a.length == 0) {
            return k();
        }
        return new B(a);
    }
    
    public B a(final String a) {
        if (a == null || a.isEmpty()) {
            throw new IllegalArgumentException(c.f.c.a(T.a(c.h.f.B.g(M.b("`XJR\u000eTOY@XZ\u0017LR\u000eY[[B")))));
        }
        final String[] array = new String[this.k() + 1];
        final String[] a2 = this.A;
        final int n = 0;
        final String[] a3 = array;
        System.arraycopy(a2, n, a3, 0, this.k());
        a3[this.k()] = a.toUpperCase();
        return k(a3);
    }
    
    public boolean k() {
        return this.k() == 0;
    }
    
    public static B k() {
        return B.H;
    }
    
    public static B k(final String a) {
        if (a == null || a.isEmpty()) {
            return k();
        }
        return k(a.toUpperCase().split(L.a(T.a(c.k(D.a("\bH"))))));
    }
}
