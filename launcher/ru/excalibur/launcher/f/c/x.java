// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import javax.swing.plaf.PopupMenuUI;
import c.c.f.M;
import c.f.c.B;
import c.f.TA;
import ru.excalibur.launcher.p.c;
import ru.excalibur.launcher.f.c.f.i;
import ru.excalibur.launcher.f.c.h.K;
import ru.excalibur.launcher.f.c.f.L;
import javax.swing.JPopupMenu;

public class x extends JPopupMenu
{
    protected L<ru.excalibur.launcher.f.f.c.L> H;
    
    public L<ru.excalibur.launcher.f.f.c.L> a() {
        return this.H;
    }
    
    public K k() {
        return (K)super.getUI();
    }
    
    protected static L<ru.excalibur.launcher.f.f.c.L> k() {
        final i i = new i();
        i.put(M.g(B.k(TA.xa.k(c.k("p>q4u-}*|;")))), ru.excalibur.launcher.f.f.c.B.k());
        return i;
    }
    
    @Override
    public void updateUI() {
        this.setUI(new K());
    }
    
    public x() {
        this(null);
    }
    
    public x(final String a) {
        super(a);
        this.H = k();
    }
}
