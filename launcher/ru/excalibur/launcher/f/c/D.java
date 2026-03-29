// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import java.awt.Color;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import javax.swing.JFrame;

public class D extends JFrame
{
    private static final boolean H;
    
    static {
        H = GraphicsEnvironment.getLocalGraphicsEnvironment().getDefaultScreenDevice().isWindowTranslucencySupported(GraphicsDevice.WindowTranslucency.TRANSLUCENT);
    }
    
    public D() {
        final boolean undecorated = true;
        final boolean resizable = false;
        this.setResizable(resizable);
        this.setUndecorated(undecorated);
        final int n = 0;
        final int n2 = 0;
        this.setBackground(new Color(n2, n2, n, n2));
    }
    
    public static boolean k() {
        return D.H;
    }
}
