// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.f;

import java.awt.image.BufferedImage;
import java.awt.Rectangle;

public class m extends K
{
    private Rectangle H;
    
    public m() {
        final Rectangle h = null;
        this.H = h;
    }
    
    public Rectangle k() {
        if (this.k()) {
            return new Rectangle(this.H);
        }
        return null;
    }
    
    @Override
    public boolean k() {
        return this.H != null;
    }
    
    public void k(final Rectangle a) {
        if ((this.H == null && a != null) || (this.H != null && !this.H.equals(a))) {
            this.H = a;
            this.k();
        }
    }
    
    public BufferedImage k(final BufferedImage a) {
        final int max = Math.max(0, (int)this.H.getX());
        final int max2 = Math.max(0, (int)this.H.getY());
        final int min = Math.min(a.getWidth(), (int)this.H.getX() + (int)this.H.getWidth());
        final int min2 = Math.min(a.getHeight(), (int)this.H.getY() + (int)this.H.getHeight());
        if (max != 0 || max2 != 0 || min != a.getWidth() || min2 != a.getHeight()) {
            final int n = max2;
            final int n2 = min;
            final int n3 = max;
            return a.getSubimage(n3, n, n2 - n3, min2 - max2);
        }
        return a;
    }
}
