// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import javax.swing.plaf.ButtonUI;
import ru.excalibur.launcher.f.c.h.M;
import javax.swing.Icon;
import ru.excalibur.launcher.h.G;
import c.f.h.f;
import c.f.dC;
import java.awt.Color;
import ru.excalibur.launcher.f.c.f.B;
import ru.excalibur.launcher.f.c.f.L;
import javax.swing.JCheckBox;

public class O extends JCheckBox
{
    protected L<ru.excalibur.launcher.f.f.c.L> A;
    protected L<B<Color>> H;
    
    public static O k(final ru.excalibur.launcher.f.f.B a, String a) {
        ((O)(a = (String)new O(a))).a().get(G.g(f.g(dC.Da.k(c.f.f.B.g("&H E"))))).k(a);
        return (O)a;
    }
    
    @Override
    protected void init(final String a, final Icon a) {
        super.init(a, a);
        this.A = ru.excalibur.launcher.f.c.A.k();
        this.H = ru.excalibur.launcher.f.c.A.b();
    }
    
    public M k() {
        return (M)super.getUI();
    }
    
    public O() {
    }
    
    public O(final String a, final boolean a) {
        super(a, a);
    }
    
    @Override
    public void updateUI() {
        this.setUI(new M());
    }
    
    public L<ru.excalibur.launcher.f.f.c.L> a() {
        return this.A;
    }
    
    public L<B<Color>> k() {
        return this.H;
    }
    
    public O(final String a) {
        super(a);
    }
}
