// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.K;
import ru.excalibur.launcher.d.c.L;
import ru.excalibur.launcher.f.f.i;
import c.f.z;

class E extends d
{
    E(final String a, final y a, final boolean a, final f a) {
        super(a, a, a, a);
    }
    
    @Override
    public void k(int a) {
        final int n;
        a = (n = (a & 0xFFFFFFF7));
        super.k(n);
        k(n, this.k(), this, true);
    }
    
    private static /* synthetic */ void k(final int a, final String a, final f a, final boolean a) {
        final z z;
        if ((z = (z)a.k().k("InnerClasses")) == null) {
            return;
        }
        final int a2 = z.a();
        int n;
        int i = n = 0;
        int n2 = a2;
        while (i < n2) {
            if (a.equals(z.a(n))) {
                final z z2 = z;
                z2.a(n, a | (z2.a(n) & 0x8));
                final String g;
                if ((g = z2.g(n)) == null || !a) {
                    break;
                }
                try {
                    k(a, a, a.k().b(g), false);
                    return;
                }
                catch (final ca ca) {
                    throw new RuntimeException(new StringBuilder().insert(0, c.f.K.k(ea.k(L.k(ru.excalibur.launcher.f.f.i.g("Vo[`Zz\u0015h\\`Q.AfP.QkVbT|\\`R.VbT}F4\u0015"))))).append(g).toString());
                }
            }
            i = ++n;
            n2 = a2;
        }
    }
}
