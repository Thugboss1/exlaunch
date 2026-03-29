// 
// Decompiled by Procyon v0.6.0
// 

package c.j;

import c.f.ca;
import c.M;
import c.k.i;
import ru.excalibur.launcher.p.B;
import c.f.Ja;
import c.f.la;
import c.f.Ua;
import c.f;

public final class a extends L
{
    private String ab;
    private int aB;
    private int WC;
    private String KB;
    private int Cc;
    private int V;
    
    @Override
    public int k(f a, final int a, final Ua a, final la a) throws M {
        final int i;
        if ((i = a.I(a)) == 187) {
            if (a.l((int)(a = (f)a.b(a + 1))).equals(this.KB)) {
                if (a.I(a + 3) != 89) {
                    throw new M(c.k.i.g(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.p.B.l.k(c.f.Ja.a("\u0013 \nE;\n1\t2\u00128\u0001}\u0007$E3\n}!\b5}\u0012<\u0016}\u00032\u00103\u0001")))));
                }
                if (this.V == 0) {
                    this.V = a.g(this.ab);
                }
                a.a(this.V, a + 1);
                ++this.aB;
                return a;
            }
        }
        else if (i == 183) {
            a = (f)a.b(a + 1);
            if (a.k(this.KB, (int)a) != 0 && this.aB > 0) {
                a = (f)a.G((int)a);
                if (this.Cc != a) {
                    this.Cc = (int)a;
                    this.WC = a.a(this.V, (int)a);
                }
                a.a(this.WC, a + 1);
                --this.aB;
            }
        }
        return a;
    }
    
    public a(final L a, final String a, final String a) {
        super(a);
        this.KB = a;
        this.ab = a;
    }
    
    @Override
    public void k(final la a, final ca a) {
        final int v = 0;
        this.aB = 0;
        this.WC = v;
        this.Cc = v;
        this.V = v;
    }
}
