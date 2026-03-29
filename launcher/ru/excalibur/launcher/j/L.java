// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.j;

import java.awt.Point;
import java.awt.Insets;
import java.awt.Toolkit;
import ru.excalibur.launcher.f.k.g;
import ru.excalibur.launcher.f.k.B;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.Rectangle;

public class L
{
    private static int l;
    private static int A;
    private static int H;
    
    public static int k(final int a) {
        return a * L.A;
    }
    
    public static int g() {
        return L.H;
    }
    
    public static Rectangle k(final Rectangle a) {
        a.setBounds(k(a.x), k(a.y), k(a.width), k(a.height));
        return a;
    }
    
    public static Dimension k(final Dimension a) {
        a.setSize(k(a.width), k(a.height));
        return a;
    }
    
    public static Font k(final Font a, final B a, final g a) {
        return k(a, a, a.k());
    }
    
    static {
        L.H = 0;
        L.l = 0;
        L.A = 1;
        final Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
        final int a = 1;
        final Dimension dimension = screenSize;
        L.H = (int)dimension.getWidth();
        L.l = (int)dimension.getHeight();
        L.A = a;
    }
    
    public static int a() {
        return L.l;
    }
    
    public static Font k(final Font a, final B a, final int a) {
        return a.deriveFont(a.k(), (float)k(a));
    }
    
    public static Insets k(final Insets a) {
        a.set(k(a.top), k(a.left), k(a.bottom), k(a.right));
        return a;
    }
    
    public static void k(final int a) {
        L.A = a;
    }
    
    public static Point k(final Point a) {
        a.setLocation(k(a.x), k(a.y));
        return a;
    }
    
    public static int k() {
        return L.A;
    }
}
