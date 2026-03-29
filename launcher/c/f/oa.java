// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.f.h.J;
import c.h.a;
import c.p.f.g;
import c.h.D;
import ru.excalibur.launcher.f.f.f.K;

class oa implements L
{
    private ca A;
    private la H;
    
    public oa(final ca a) {
        this.A = a;
        this.H = a.k();
    }
    
    private /* synthetic */ void k(final Ua a, final int[] a, int a) throws La {
        final int length = a.length;
        final int a2 = a;
        a.k(a2);
        int k = -a[a2];
        final int[] a3 = { -1 };
    Label_0045:
        while (true) {
            Ua ua = a;
            while (ua.k()) {
                a[a = a.k()] = k;
                final int i;
                if ((k = this.k(i = a.I(a), a, a, k)) < 1) {
                    throw new La(new StringBuilder().insert(0, c.h.D.b(c.f.c.K.k(c.f.h.J.a(ru.excalibur.launcher.f.f.f.K.M.k(")\u001e;\t1J/\u0004>\u000f(\f6\u0005-J;\u001ez"))))).append(a).toString());
                }
                if (this.k(i, a, a, length, a, k, a3)) {
                    return;
                }
                if (k(i)) {
                    return;
                }
                if (i != 168 && i != 201) {
                    continue Label_0045;
                }
                --k;
                ua = a;
            }
        }
    }
    
    private /* synthetic */ void k(final int[] a, ca a) {
        final ca ca = a;
        a[0] = -1;
        if ((a = (ca)ca.k()) != null) {
            final int k = ((Ja)a).k();
            int a2;
            int i = a2 = 0;
            int n = k;
            while (i < n) {
                final int a3 = ((Ja)a).a(a2);
                ++a2;
                a[a3] = -2;
                i = a2;
                n = k;
            }
        }
    }
    
    public int k() throws La {
        final Ua k;
        final int a;
        final int[] array = new int[a = (k = this.A.k()).a()];
        this.H = this.A.k();
        this.k(array, this.A);
        boolean b;
        do {
            b = false;
            int a2;
            int i = a2 = 0;
            int n = a;
            while (i < n) {
                if (array[a2] < 0) {
                    b = true;
                    this.k(k, array, a2);
                }
                i = ++a2;
                n = a;
            }
        } while (b);
        int n2 = 1;
        int n3;
        int j = n3 = 0;
        int n4 = a;
        while (j < n4) {
            if (array[n3] > n2) {
                n2 = array[n3];
            }
            j = ++n3;
            n4 = a;
        }
        return n2 - 1;
    }
}
