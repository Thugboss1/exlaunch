// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.d;

import javax.swing.text.JTextComponent;
import javax.swing.text.BadLocationException;
import java.awt.Rectangle;
import java.awt.Graphics;
import javax.swing.text.DefaultCaret;

public class L extends DefaultCaret
{
    private int H;
    
    public int k() {
        return this.H;
    }
    
    public void k(final int a) {
        this.H = a;
    }
    
    public L() {
        final int blinkRate = 500;
        final int h = 1;
        this.H = h;
        this.setBlinkRate(blinkRate);
    }
    
    @Override
    public void paint(Graphics a) {
        if (this.isVisible()) {
            try {
                final JTextComponent component;
                if ((component = this.getComponent()) == null) {
                    return;
                }
                final Rectangle modelToView;
                if ((modelToView = component.getUI().modelToView(component, this.getDot(), this.getDotBias())) == null || (modelToView.width == 0 && modelToView.height == 0)) {
                    return;
                }
                final Rectangle clipBounds;
                if ((clipBounds = a.getClipBounds()) != null && !clipBounds.contains(this)) {
                    final Rectangle rectangle = modelToView;
                    this.repaint();
                    this.damage(rectangle);
                }
                final Graphics graphics = a;
                final Rectangle rectangle2 = clipBounds;
                a.setColor(component.getCaretColor());
                a = (Graphics)this.k();
                final int x = rectangle2.x;
                final Rectangle rectangle3 = clipBounds;
                graphics.fillRect(Math.max(x, Math.min((int)(rectangle3.x + rectangle3.width - a), (int)(modelToView.x - (a >> 1)))), modelToView.y, (int)a, modelToView.height);
            }
            catch (final BadLocationException ex) {}
        }
    }
}
