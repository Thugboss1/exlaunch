// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.f;

import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.awt.Insets;

public class G extends I
{
    private Insets H;
    
    public G k(final Insets a) {
        this.H = a;
        this.k();
        return this;
    }
    
    public Insets k() {
        if (this.H == null) {
            return null;
        }
        return new Insets(this.H.top, this.H.left, this.H.bottom, this.H.right);
    }
    
    @Override
    protected BufferedImage g(final BufferedImage a) {
        if (this.H != null) {
            final BufferedImage bufferedImage;
            final Graphics2D graphics = (bufferedImage = new BufferedImage(this.H.width, this.H.height, 2)).createGraphics();
            final int max = Math.max(0, this.H.top);
            final int max2 = Math.max(0, this.H.bottom);
            final int max3 = Math.max(0, this.H.left);
            final int max4 = Math.max(0, this.H.right);
            if (max3 > 0 && max > 0) {
                final Graphics2D a2 = graphics;
                final int a3 = 0;
                final int n = 0;
                k(a2, a, n, n, a3, n, max3, max);
            }
            if (max4 > 0 && max > 0) {
                k(graphics, a, bufferedImage.getWidth() - max4, 0, a.getWidth() - max4, 0, max4, max);
            }
            if (max3 > 0 && max2 > 0) {
                final Graphics2D a4 = graphics;
                final int a5 = bufferedImage.getHeight() - max2;
                final int n2 = 0;
                k(a4, a, n2, a5, n2, a.getHeight() - max2, max3, max2);
            }
            if (max4 > 0 && max2 > 0) {
                k(graphics, a, bufferedImage.getWidth() - max4, bufferedImage.getHeight() - max2, a.getWidth() - max4, a.getHeight() - max2, max4, max2);
            }
            final BufferedImage bufferedImage2 = bufferedImage;
            final int a6 = bufferedImage2.getWidth() - (max3 + max4);
            final int a7 = bufferedImage2.getHeight() - (max + max2);
            final int n3 = a.getWidth() - (max3 + max4);
            final int n4 = a.getHeight() - (max + max2);
            if (max > 0) {
                k(graphics, a, max3, 0, a6, max, max3, 0, n3, max);
            }
            if (max2 > 0) {
                final Graphics2D a8 = graphics;
                final int a9 = bufferedImage.getHeight() - max2;
                final int a10 = a6;
                final int n5 = max3;
                final int height = a.getHeight();
                final int a11 = max2;
                k(a8, a, n5, a9, a10, a11, n5, height - a11, n3, max2);
            }
            if (max3 > 0) {
                k(graphics, a, 0, max, max3, a7, 0, max, max3, n4);
            }
            if (max4 > 0) {
                final Graphics2D a12 = graphics;
                final int a13 = bufferedImage.getWidth() - max4;
                final int a14 = max;
                final int a15 = a7;
                final int width = a.getWidth();
                final int a16 = max4;
                k(a12, a, a13, a14, a16, a15, width - a16, max, max4, n4);
            }
            final Graphics2D a17 = graphics;
            final int a18 = max;
            final int width2 = bufferedImage.getWidth();
            final int a19 = max3;
            final int a20 = width2 - (a19 + max4);
            final int a21 = bufferedImage.getHeight() - (max + max2);
            final int a22 = max;
            final int width3 = a.getWidth();
            final int a23 = max3;
            k(a17, a, a19, a18, a20, a21, a23, a22, width3 - (a23 + max4), a.getHeight() - (max + max2));
            a17.dispose();
            return bufferedImage;
        }
        return super.g(a);
    }
    
    protected static void k(final Graphics2D a, final BufferedImage a, final int a, final int a, final int a, final int a, final int a, final int a, int a, int a) {
        if (a < a) {
            a = a;
        }
        if (a < a) {
            a = a;
        }
        a.drawImage(a, a, a, a + a, a + a, a, a, a + a, a + a, null);
    }
    
    protected static void k(final Graphics2D a, final BufferedImage a, final int a, final int a, final int a, final int a, final int a, final int a) {
        k(a, a, a, a, a, a, a, a, a, a);
    }
}
