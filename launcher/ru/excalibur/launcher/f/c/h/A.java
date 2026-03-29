// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import java.awt.Insets;
import java.awt.Rectangle;
import java.awt.Dimension;
import javax.swing.border.Border;
import javax.swing.JComponent;
import ru.excalibur.launcher.f.f.B;
import java.awt.Component;
import c.f.c;
import c.h.M;
import c.f.c.D;
import c.h.K;
import ru.excalibur.launcher.f.f.c.L;
import java.awt.Graphics;
import javax.swing.JSlider;
import ru.excalibur.launcher.f.c.i;
import javax.swing.plaf.basic.BasicSliderUI;

public class A extends BasicSliderUI
{
    protected i H;
    
    public A(final i a) {
        super(a);
        this.H = a;
    }
    
    @Override
    public void paintThumb(final Graphics a) {
        final B b = null;
        this.H.a().setBounds(this.thumbRect);
        B b2 = b;
        B b3;
        if (!this.H.isEnabled()) {
            b3 = (b2 = this.H.k().get(ru.excalibur.launcher.k.f.L.a(D.k(c.p.c.K.g(K.c.k("L1M4Zw\\0K8Z5]="))))).k());
        }
        else {
            if (this.isDragging()) {
                b2 = this.H.k().get(c.a(c.c.f.M.k(M.k(ru.excalibur.launcher.f.f.f.K.M.k("\u001d]\u001cX\u000b\u001b\u0019G\fF\u001aP\r"))))).k();
            }
            b3 = b2;
        }
        if (b3 == null) {
            b2 = this.H.k().get(ru.excalibur.launcher.k.f.L.a(D.k(c.p.c.K.g(K.c.k("L1M4ZwV6J4Y5"))))).k();
        }
        if (b2 != null) {
            b2.paintIcon(this.H, a, this.thumbRect.x, this.thumbRect.y);
        }
    }
    
    @Override
    public void installUI(final JComponent a) {
        super.installUI(a);
        a.setBorder(null);
        a.setOpaque(false);
    }
    
    @Override
    public void paint(final Graphics a, final JComponent a) {
        this.recalculateIfInsetsChanged();
        this.recalculateIfOrientationChanged();
        this.calculateGeometry();
        this.paintTrack(a);
        this.paintThumb(a);
    }
    
    @Override
    protected Dimension getThumbSize() {
        int n = (this.H.getOrientation() == 1) ? this.H.getWidth() : this.H.getHeight();
        if (n == 0) {
            n = 24;
        }
        final int n2 = n;
        return new Dimension(n2, n2);
    }
    
    @Override
    public void paintTrack(final Graphics a) {
        super.paintTrack(a);
        final Insets insets2;
        final Insets insets = insets2 = this.H.getInsets();
        final int left = insets2.left;
        final int top = insets2.top;
        final int width = this.H.getWidth();
        final Insets insets3 = insets;
        final int n = width - (insets3.left + insets3.right);
        final int height = this.H.getHeight();
        final Insets insets4 = insets;
        final Rectangle bounds = new Rectangle(left, top, n, height - (insets4.top + insets4.bottom));
        this.H.k().setBounds(bounds);
        B b = null;
        B b2;
        if (!this.H.isEnabled()) {
            b2 = (b = this.H.k().get(c.a(c.c.f.M.k(M.k(ru.excalibur.launcher.f.f.f.K.M.k("A\u001bT\n^GQ\u0000F\bW\u0005P\r"))))).k());
        }
        else {
            if (this.isDragging()) {
                b = this.H.k().get(ru.excalibur.launcher.k.f.L.a(D.k(c.p.c.K.g(K.c.k("-J8[2\u0016)J<K*]="))))).k();
            }
            b2 = b;
        }
        if (b2 == null) {
            b = this.H.k().get(c.a(c.c.f.M.k(M.k(ru.excalibur.launcher.f.f.f.K.M.k("A\u001bT\n^G[\u0006G\u0004T\u0005"))))).k();
        }
        if (b != null) {
            final B b3 = b;
            final i h = this.H;
            final Rectangle rectangle = bounds;
            b3.paintIcon(h, a, rectangle.x, rectangle.y);
        }
    }
}
