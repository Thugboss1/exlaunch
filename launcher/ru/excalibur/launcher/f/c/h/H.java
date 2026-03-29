// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import java.awt.Dimension;
import ru.excalibur.launcher.f.f.B;
import java.awt.image.ImageObserver;
import java.awt.Image;
import ru.excalibur.launcher.f.c.p;
import java.awt.Graphics;
import javax.swing.JComponent;
import javax.swing.plaf.ComponentUI;

public class H extends ComponentUI
{
    @Override
    public void uninstallUI(final JComponent a) {
        final boolean opaque = true;
        super.uninstallUI(a);
        a.setOpaque(opaque);
    }
    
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
        if ((k = ((p)a).k().k()) != null) {
            a.drawImage(k.k(), 0, 0, a);
        }
    }
    
    @Override
    public Dimension getPreferredSize(final JComponent a) {
        final B k;
        if ((k = ((p)a).k().k()) != null) {
            return new Dimension(k.k(), k.a());
        }
        return super.getPreferredSize(a);
    }
}
