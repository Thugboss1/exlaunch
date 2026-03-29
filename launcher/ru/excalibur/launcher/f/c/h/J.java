// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import java.awt.image.BufferedImage;
import java.awt.image.ImageObserver;
import java.awt.Image;
import c.q;
import ru.excalibur.launcher.j.B;
import ru.excalibur.launcher.f.f.c.L;
import java.awt.Insets;
import ru.excalibur.launcher.f.c.l;
import java.awt.Graphics2D;
import javax.swing.JComponent;
import java.awt.Graphics;
import javax.swing.plaf.basic.BasicProgressBarUI;

public class J extends BasicProgressBarUI
{
    @Override
    protected void paintIndeterminate(Graphics a, JComponent a) {
        if (!(a instanceof Graphics2D)) {
            return;
        }
        a = (JComponent)this.progressBar.getInsets();
        final int width = this.progressBar.getWidth();
        final JComponent component = a;
        final int n = width - (((Insets)component).right + ((Insets)component).left);
        final int height = this.progressBar.getHeight();
        final JComponent component2 = a;
        a = (JComponent)(height - (((Insets)component2).top + ((Insets)component2).bottom));
        if (n <= 0 || a <= 0) {
            return;
        }
        a = a;
        this.boxRect = this.getBox(this.boxRect);
        if (this.boxRect != null) {
            final Graphics graphics = a;
            graphics.setColor(this.progressBar.getForeground());
            graphics.fillRect(this.boxRect.x, this.boxRect.y, this.boxRect.width, this.boxRect.height);
        }
    }
    
    @Override
    protected void paintDeterminate(Graphics a, final JComponent a) {
        if (!(a instanceof Graphics2D)) {
            return;
        }
        final l l = (l)a;
        final int n = 0;
        final int n2 = 0;
        final Insets insets = new Insets(n2, n2, n, n2);
        final l i = l;
        final int width = i.getWidth();
        final Insets insets2 = insets;
        final int n3 = width - (insets2.right + insets2.left);
        final int height = i.getHeight();
        final Insets insets3 = insets;
        final int n4 = height - (insets3.top + insets3.bottom);
        if (n3 <= 0 || n4 <= 0) {
            return;
        }
        final int amountFull = this.getAmountFull(insets, n3, n4);
        a = a;
        final ru.excalibur.launcher.f.f.B k;
        if ((k = l.k().get(ru.excalibur.launcher.k.f.L.a(q.k(B.b(c.p.h.L.b(";N:D>]6Z7K"))))).k()) != null) {
            final Graphics graphics = a;
            final BufferedImage j = k.k();
            final int width2 = a.getWidth();
            final int height2 = a.getHeight();
            final int n5 = 0;
            graphics.drawImage(j, n5, n5, width2, height2, n5, 0, a.getWidth(), a.getHeight(), a);
        }
        final ru.excalibur.launcher.f.f.B m;
        if ((m = l.k().get("foreground").k()) != null) {
            final int orientation = l.getOrientation();
            final Graphics graphics2 = a;
            if (orientation == 0) {
                final BufferedImage k2 = m.k();
                final int n6 = amountFull;
                final int height3 = a.getHeight();
                final int n7 = 0;
                graphics2.drawImage(k2, n7, n7, n6, height3, n7, 0, amountFull, a.getHeight(), a);
                return;
            }
            final BufferedImage k3 = m.k();
            final int width3 = a.getWidth();
            final int n8 = amountFull;
            final int n9 = 0;
            graphics2.drawImage(k3, n9, n9, width3, n8, n9, 0, a.getWidth(), amountFull, a);
        }
    }
}
