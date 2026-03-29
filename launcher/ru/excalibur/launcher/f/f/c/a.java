// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.c;

import java.awt.image.BufferedImage;
import c.h.D;
import c.f.Za;
import c.f.dC;
import c.f.Yc;
import ru.excalibur.launcher.f.h.c.I;
import c.Z;
import ru.excalibur.launcher.Launcher;
import ru.excalibur.launcher.f.f.f.K;
import ru.excalibur.launcher.f.f.f.m;
import java.awt.Rectangle;
import ru.excalibur.launcher.f.f.B;

public class a extends g
{
    private final int A;
    private final int H;
    
    @Override
    public L k(final B a) {
        final B[] array = new B[this.k()];
        if (a != null) {
            final BufferedImage k;
            if ((k = a.k()).getWidth() % this.g() == 0 && k.getHeight() % this.a() == 0) {
                final Rectangle a2;
                (a2 = new Rectangle()).setSize(k.getWidth() / this.g(), k.getHeight() / this.a());
                final m m = new m();
                final int i = 0;
                m.k(a2);
                int n = i;
                B[] array2 = array;
                while (i < array2.length) {
                    final B[] array3 = array;
                    final int n2 = n % this.g();
                    final Rectangle rectangle = a2;
                    final int n3 = n2 * rectangle.width;
                    final int n4 = n;
                    rectangle.setLocation(n3, n4 / this.g() * a2.height);
                    final K[] a3 = { null };
                    ++n;
                    a3[0] = m;
                    array3[n4] = K.k(a, a3);
                    array2 = array;
                }
            }
            else {
                Launcher.k().warn(new StringBuilder().insert(0, ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.f.p.B.a(I.Z.S.k(Z.a("bIMDAL\u0004\\K\bWXHAP\bE\\HIW\bPM\\\\QZA\b\fZK_W\u0012\u0004"))))).append(this.a()).append(D.b(Za.k(dC.Da.k(Yc.b.k("\u0019fV)Y5\u000ff"))))).append(this.g()).append(ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.f.p.B.a(I.Z.S.k(Z.a("\u0001\u0005"))))).toString());
            }
        }
        int a4;
        int j = a4 = 0;
        a a5 = this;
        while (j < a5.k()) {
            this.k(a4).k(array[a4]);
            j = ++a4;
            a5 = this;
        }
        return this;
    }
    
    public a(final int a, final int a, final L... a) {
        super(a);
        this.A = a;
        this.H = a;
    }
    
    public int g() {
        return this.H;
    }
    
    public int a() {
        return this.A;
    }
}
