// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import c.f.c;
import ru.excalibur.launcher.f.f.c.B;
import c.M;
import c.f.Ua;
import ru.excalibur.launcher.f.d.f.g;
import c.f.dC;
import ru.excalibur.launcher.f.c.f.i;
import ru.excalibur.launcher.f.c.h.a;
import javax.swing.plaf.ScrollBarUI;
import ru.excalibur.launcher.f.c.f.L;
import javax.swing.JComponent;
import javax.swing.JScrollBar;

public class T extends JScrollBar
{
    private JComponent l;
    private JComponent A;
    protected L<ru.excalibur.launcher.f.f.c.L> H;
    
    public T(final int a) {
        final int a2 = 10;
        final int n = 0;
        this(a, n, a2, n, 100);
    }
    
    public a k() {
        return (a)super.getUI();
    }
    
    public L<ru.excalibur.launcher.f.f.c.L> k() {
        return this.H;
    }
    
    protected static L<ru.excalibur.launcher.f.f.c.L> k(final boolean a) {
        final i i = new i();
        final int n = a ? 3 : 1;
        final int n2 = a ? 1 : 3;
        final String a2 = g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("\u001e\u0017\u000b\u0006\u0001")));
        i.put(c.h.f.L.a(ru.excalibur.launcher.d.g.k(M.b(Ua.RA.a("fQs@y\r|L`NsO")))), B.k());
        final i j = i;
        j.put(c.a(g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("\u001e\u0017\u000b\u0006\u0001K\u001a\u0017\u000f\u0016\u0019\u0000\u000e")))), B.k());
        i.put(c.h.f.L.a(ru.excalibur.launcher.d.g.k(M.b(Ua.RA.a("fQs@y\rvJaBpOwG")))), B.k());
        j.put(c.a(a2), new ru.excalibur.launcher.f.f.c.a(n, n2, new ru.excalibur.launcher.f.f.c.L[] { (ru.excalibur.launcher.f.f.c.L)i.get(c.h.f.L.a(g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("AyTh^%[dGfTg"))))), (ru.excalibur.launcher.f.f.c.L)i.get(c.a(ru.excalibur.launcher.d.g.k(M.b(Ua.RA.a("60#!)l20'11'&"))))), (ru.excalibur.launcher.f.f.c.L)i.get(c.h.f.L.a(g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("AyTh^%QbFjWgPo"))))) }));
        i.put(c.a(ru.excalibur.launcher.d.g.k(M.b(Ua.RA.a("6*7/ l,-0/#.")))), B.k());
        i.put(c.h.f.L.a(g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("\u007f]~Xi\u001b{GnFxPo")))), B.k());
        i.put(c.a(ru.excalibur.launcher.d.g.k(M.b(Ua.RA.a("6*7/ l&+1# .'&")))), B.k());
        i.put(c.h.f.L.a(g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("\u007f]~Xi")))), new ru.excalibur.launcher.f.f.c.a(n, n2, new ru.excalibur.launcher.f.f.c.L[] { (ru.excalibur.launcher.f.f.c.L)i.get(c.a(ru.excalibur.launcher.d.g.k(M.b(Ua.RA.a("6*7/ l,-0/#."))))), (ru.excalibur.launcher.f.f.c.L)i.get(c.h.f.L.a(g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("\u007f]~Xi\u001b{GnFxPo"))))), (ru.excalibur.launcher.f.f.c.L)i.get(c.a(ru.excalibur.launcher.d.g.k(M.b(Ua.RA.a("6*7/ l&+1# .'&"))))) }));
        final i k = i;
        final String a3 = c.h.f.L.a(g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("VdXfZe"))));
        int a4;
        boolean b;
        if (a) {
            a4 = 2;
            b = a;
        }
        else {
            a4 = 1;
            b = a;
        }
        k.put(a3, new ru.excalibur.launcher.f.f.c.a(a4, b ? 1 : 2, new ru.excalibur.launcher.f.f.c.L[] { (ru.excalibur.launcher.f.f.c.L)i.get(c.a(ru.excalibur.launcher.d.g.k(M.b(Ua.RA.a("60#!)"))))), (ru.excalibur.launcher.f.f.c.L)i.get(c.h.f.L.a(g.a(dC.Ga.k(ru.excalibur.launcher.f.p.i.g("\u007f]~Xi"))))) }));
        return i;
    }
    
    public T(final int a, final int a, final int a, final int a, final int a) {
        super(a, a, a, a, a);
        this.A = new K();
        this.l = new K();
        this.H = k(a == 0);
    }
    
    public JComponent a() {
        return this.A;
    }
    
    public T() {
        this(0);
    }
    
    public JComponent k() {
        return this.l;
    }
    
    @Override
    public void updateUI() {
        this.setUI(new a());
    }
}
