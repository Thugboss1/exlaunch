// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import java.awt.Graphics2D;
import java.awt.Component;
import javax.swing.JLayer;
import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.awt.Image;
import javax.swing.JComponent;
import java.awt.Graphics;
import ru.excalibur.launcher.f.f.c.L;
import javax.swing.plaf.LayerUI;

public class B extends LayerUI
{
    private final L H;
    
    @Override
    public void paint(final Graphics a, final JComponent a) {
        final BufferedImage k;
        if (this.H.a() && (k = this.k(a, a)) != null) {
            this.H.k(ru.excalibur.launcher.f.f.B.k(k));
            a.drawImage(this.H.k().k(), 0, 0, null);
            return;
        }
        super.paint(a, a);
    }
    
    public L k() {
        return this.H;
    }
    
    @Override
    public void paintImmediately(final int a, final int a, final int a, final int a, final JLayer a) {
        super.paintImmediately(a, a, a, a, a);
    }
    
    private /* synthetic */ BufferedImage k(final Graphics a, final JComponent a) {
        final int width = a.getWidth();
        final int height = a.getHeight();
        if (width > 0 && height > 0) {
            final BufferedImage bufferedImage = new BufferedImage(width, height, 2);
            final Graphics2D graphics = bufferedImage.createGraphics();
            graphics.setClip(a.getClip());
            super.paint(graphics, a);
            graphics.dispose();
            return bufferedImage;
        }
        return null;
    }
    
    public B() {
        this.H = ru.excalibur.launcher.f.f.c.B.k();
    }
}
