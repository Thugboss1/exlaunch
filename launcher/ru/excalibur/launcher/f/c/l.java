// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import ru.excalibur.launcher.f.c.h.J;
import javax.swing.BoundedRangeModel;
import ru.excalibur.launcher.f.f.c.a;
import ru.excalibur.launcher.f.f.c.B;
import ru.excalibur.launcher.d.K;
import ru.excalibur.launcher.p.f.c;
import c.M;
import ru.excalibur.launcher.f.c.f.i;
import javax.swing.plaf.ProgressBarUI;
import ru.excalibur.launcher.f.c.f.L;
import javax.swing.JProgressBar;

public class l extends JProgressBar
{
    protected L<ru.excalibur.launcher.f.f.c.L> H;
    
    public l(final int a, final int a, final int a) {
        super(a, a, a);
    }
    
    public l(final int a) {
        super(a);
    }
    
    public l(final int a, final int a) {
        super(a, a);
    }
    
    protected static L<ru.excalibur.launcher.f.f.c.L> a() {
        final i i = new i();
        final String g = c.g(M.b(M.k("\f{\u0002y\u0000z")));
        i.put(c.f.h.K.a(K.a(ru.excalibur.launcher.d.c.L.k(ru.excalibur.launcher.f.c.c.L.k("819;=\"5%44")))), B.k());
        final i j = i;
        j.put("foreground", B.k());
        final String a = c.f.f.B.a(g);
        final int a2 = 1;
        final int a3 = 2;
        final ru.excalibur.launcher.f.f.c.L[] a4 = new ru.excalibur.launcher.f.f.c.L[a3];
        a4[0] = (ru.excalibur.launcher.f.f.c.L)i.get(c.f.h.K.a(c.g(M.b(M.k("\u001dt\u001c~\u0018g\u0010`\u0011q")))));
        a4[1] = (ru.excalibur.launcher.f.f.c.L)i.get("foreground");
        j.put(a, new a(a3, a2, a4));
        return i;
    }
    
    public l(final BoundedRangeModel a) {
        super(a);
    }
    
    public L<ru.excalibur.launcher.f.f.c.L> k() {
        return this.H;
    }
    
    public l() {
        final boolean opaque = false;
        this.H = a();
        this.setOpaque(opaque);
    }
    
    @Override
    public void updateUI() {
        this.setUI(new J());
    }
    
    public J k() {
        return (J)super.getUI();
    }
}
