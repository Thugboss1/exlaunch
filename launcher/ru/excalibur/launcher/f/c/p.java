// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import ru.excalibur.launcher.f.f.f.K;
import java.awt.Component;
import ru.excalibur.launcher.f.f.f.I;
import java.awt.Dimension;
import javax.swing.plaf.ComponentUI;
import ru.excalibur.launcher.f.c.h.H;
import ru.excalibur.launcher.f.f.c.B;
import ru.excalibur.launcher.f.f.c.L;
import javax.swing.JComponent;

public class p extends JComponent
{
    private final L H;
    
    public p() {
        this.H = B.k();
        this.updateUI();
    }
    
    public H k() {
        return (H)this.ui;
    }
    
    @Override
    public void updateUI() {
        this.setUI(new H());
    }
    
    public static p k(final ru.excalibur.launcher.f.f.B a) {
        return k(a, null);
    }
    
    public L k() {
        return this.H;
    }
    
    public static p k(final ru.excalibur.launcher.f.f.B a, final Dimension a) {
        final p a2 = new p();
        a2.k().k(a).a(new I().k(a2));
        if (a != null) {
            final p p = a2;
            p.setPreferredSize(a);
            p.setSize(a);
        }
        return a2;
    }
}
