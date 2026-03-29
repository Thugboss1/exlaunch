// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f;

import ru.excalibur.launcher.Launcher;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Graphics;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.image.BufferedImage;
import javax.swing.Icon;

public class B implements Icon
{
    private final BufferedImage H;
    
    public Dimension k() {
        return new Dimension(this.k(), this.a());
    }
    
    public B(BufferedImage a) {
        final BufferedImage bufferedImage = a;
        if (bufferedImage == null) {
            final int n = 2;
            final int n2 = 1;
            a = new BufferedImage(n2, n2, n);
        }
        this.H = a;
    }
    
    @Override
    public void paintIcon(final Component a, final Graphics a, final int a, final int a) {
        a.drawImage(this.k(), a, a, a);
    }
    
    public BufferedImage k() {
        return this.H;
    }
    
    @Override
    public int getIconWidth() {
        return this.k();
    }
    
    public int a() {
        return this.H.getHeight();
    }
    
    public int k() {
        return this.H.getWidth();
    }
    
    public static B k(final String a) {
        return Launcher.k().k().k().k(a);
    }
    
    @Override
    public int getIconHeight() {
        return this.a();
    }
    
    public static B k(final BufferedImage a) {
        return new B(a);
    }
}
