// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.h.f;

import ru.excalibur.launcher.f.k.i;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.Component;
import java.awt.Insets;
import ru.excalibur.launcher.f.f.f.K;
import java.awt.Dimension;
import ru.excalibur.launcher.f.f.f.I;
import ru.excalibur.launcher.h.G;
import c.q;
import c.g;
import java.awt.Color;
import ru.excalibur.launcher.f.c.f.B;
import ru.excalibur.launcher.f.c.A;
import ru.excalibur.launcher.f.c.p.c;

public abstract class L extends c
{
    public static A k(final String a) {
        final A a2;
        (a2 = new A(a)).g().get(c.G.a(G.a(q.g(g.a("\u0015\u0015\t\u0017\u001a\u0016"))))).k(new Color(-2239803));
        a2.g().get(ru.excalibur.launcher.p.c.g(B.g(c.f.f.B.i.a(c.p.f.g.k("a{\u007fx|bvf"))))).k(new Color(-557537));
        final ru.excalibur.launcher.f.f.c.L a3 = a2.a().get(c.G.a(G.a(q.g(g.a("\u0019\u001b\u0018\u0011\u001c\b\u0014\u000f\u0015\u001e"))))).k(ru.excalibur.launcher.f.f.B.k(ru.excalibur.launcher.p.c.g(B.g(c.f.f.B.i.a(c.p.f.g.k("w}rx|s<vgz=pvrra\u007f`=d}s")))))).a(new I().k(ru.excalibur.launcher.j.L.k(new Dimension(128, 64))));
        final ru.excalibur.launcher.f.f.f.G g = new ru.excalibur.launcher.f.f.f.G();
        final int n = 5;
        final int n2 = 5;
        a3.a(g.k(ru.excalibur.launcher.j.L.k(new Insets(n2, n2, n, n2))).k(a2));
        final A a4 = a2;
        final int n3 = 14;
        final int n4 = 10;
        final int n5 = 30;
        a4.setBorder(new EmptyBorder(ru.excalibur.launcher.j.L.k(new Insets(n3, n5, n4, n5))));
        a4.setFont(ru.excalibur.launcher.j.L.k(i.H, ru.excalibur.launcher.f.k.B.J, ru.excalibur.launcher.f.k.g.G));
        return a2;
    }
}
