// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import ru.excalibur.launcher.f.c.h.j;
import java.awt.LayoutManager;
import javax.swing.plaf.PanelUI;
import ru.excalibur.launcher.f.f.f.K;
import java.awt.Component;
import ru.excalibur.launcher.f.f.f.I;
import java.awt.Dimension;
import ru.excalibur.launcher.f.f.B;
import ru.excalibur.launcher.f.f.c.L;
import javax.swing.JPanel;

public class N extends JPanel
{
    private final L H;
    
    public static N k(final B a, final Dimension a) {
        final N a2 = new N();
        a2.k().k(a).a(new I().k(a2));
        if (a != null) {
            final N n = a2;
            n.setSize(a);
            n.setPreferredSize(a);
        }
        return a2;
    }
    
    public static N k(final B a) {
        return k(a, null);
    }
    
    public N() {
        super(null);
        this.H = ru.excalibur.launcher.f.f.c.B.k();
    }
    
    @Override
    public void updateUI() {
        this.setUI(new j());
    }
    
    public j k() {
        return (j)super.getUI();
    }
    
    public L k() {
        return this.H;
    }
}
