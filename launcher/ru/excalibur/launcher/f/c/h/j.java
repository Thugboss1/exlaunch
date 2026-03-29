// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import ru.excalibur.launcher.f.f.B;
import java.awt.image.ImageObserver;
import java.awt.Image;
import ru.excalibur.launcher.f.c.N;
import java.awt.Graphics;
import javax.swing.JComponent;
import javax.swing.plaf.PanelUI;

public class j extends PanelUI
{
    @Override
    public void installUI(final JComponent a) {
        final boolean opaque = false;
        super.installUI(a);
        a.setOpaque(opaque);
    }
    
    @Override
    public void paint(final Graphics a, final JComponent a) {
        super.paint(a, a);
        final B k;
        if ((k = ((N)a).k().k()) != null) {
            a.drawImage(k.k(), 0, 0, a);
        }
    }
    
    @Override
    public void uninstallUI(final JComponent a) {
        final boolean opaque = true;
        super.uninstallUI(a);
        a.setOpaque(opaque);
    }
}
