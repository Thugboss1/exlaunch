// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.f;

import java.awt.event.ComponentEvent;
import java.awt.event.ComponentListener;
import java.awt.event.ComponentAdapter;
import java.awt.Component;
import java.awt.image.AffineTransformOp;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.Dimension;

public class I extends K
{
    private i l;
    protected B A;
    protected Dimension H;
    
    public Dimension k() {
        if (this.H == null) {
            return null;
        }
        return new Dimension(this.H);
    }
    
    protected BufferedImage g(final BufferedImage a) {
        final AffineTransform affineTransform;
        (affineTransform = new AffineTransform()).scale(this.H.getWidth() / a.getWidth(), this.H.getHeight() / a.getHeight());
        return new AffineTransformOp(affineTransform, this.A.l).filter(a, new BufferedImage(this.H.width, this.H.height, 2));
    }
    
    public I k(final int a, final int a) {
        return this.k(new Dimension(a, a));
    }
    
    public I() {
        final Dimension h = null;
        this.H = h;
        this.A = B.G;
    }
    
    private /* synthetic */ void k(final Dimension a) {
        if (a != null) {
            if (a.getWidth() < 1.0) {
                a.setSize(1.0, a.getHeight());
            }
            if (a.getHeight() < 1.0) {
                a.setSize(a.getWidth(), 1.0);
            }
        }
        this.H = a;
        this.k();
    }
    
    public BufferedImage k(final BufferedImage a) {
        if (this.H.width != a.getWidth() || this.H.height != a.getHeight()) {
            return this.g(a);
        }
        return a;
    }
    
    public I k(B a) {
        if (a == null) {
            a = B.G;
        }
        this.A = a;
        return this;
    }
    
    @Override
    public boolean k() {
        return this.H != null;
    }
    
    public B k() {
        return this.A;
    }
    
    public I k(final Component a) {
        Dimension size = null;
        if (a != null) {
            if (this.l == null) {
                this.l = new ComponentAdapter() {
                    private Component A;
                    final /* synthetic */ I H = null;
                    
                    public Component k() {
                        return this.A;
                    }
                    
                    public void k(final Component a) {
                        if (this.A != null) {
                            this.A.removeComponentListener(this);
                        }
                        this.A = a;
                        if (this.A != null) {
                            this.A.addComponentListener(this);
                        }
                    }
                    
                    @Override
                    public void componentResized(final ComponentEvent a) {
                        super.componentResized(a);
                        if (a.getComponent() == this.A) {
                            I.this.k(this.A.getSize());
                            a.getComponent().repaint();
                        }
                    }
                };
            }
            this.l.k(a);
            size = a.getSize();
        }
        this.k(size);
        return this;
    }
    
    public I k(final Dimension a) {
        if (a == null && this.l != null && this.l.k() != null) {
            this.l.k(null);
        }
        this.k(a);
        return this;
    }
}
