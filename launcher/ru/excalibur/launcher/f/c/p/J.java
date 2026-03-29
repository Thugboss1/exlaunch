// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.p;

import ru.excalibur.launcher.f.k.B;
import ru.excalibur.launcher.f.k.i;
import java.awt.LayoutManager;
import java.awt.Insets;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Container;
import ru.excalibur.launcher.f.c.c.L;
import javax.swing.JLabel;
import ru.excalibur.launcher.f.c.N;

public class J extends N
{
    private final g A;
    private final JLabel H;
    
    public g k() {
        return this.A;
    }
    
    public J() {
        final boolean opaque = false;
        this.setOpaque(opaque);
        super.setLayout(new L() {
            final /* synthetic */ J H = null;
            
            @Override
            public void layoutContainer(final Container a) {
                synchronized (a.getTreeLock()) {
                    final Dimension preferredSize = this.H.H.getPreferredSize();
                    this.H.H.setBounds((a.getWidth() - preferredSize.width) / 2, 0, preferredSize.width, a.getHeight());
                    final Dimension preferredSize2 = this.H.A.getPreferredSize();
                    final int n = (a.getHeight() - preferredSize2.height) / 2;
                    final g k = this.H.A;
                    final int n2 = a.getWidth() - (preferredSize2.width + n);
                    final int n3 = n;
                    final Dimension dimension = preferredSize2;
                    k.setBounds(n2, n3, dimension.width, dimension.height);
                }
            }
            
            @Override
            public void addLayoutComponent(final Component a, final Object a) {
            }
            
            @Override
            public Dimension preferredLayoutSize(final Container a) {
                synchronized (a.getTreeLock()) {
                    final Dimension preferredSize = this.H.H.getPreferredSize();
                    final Dimension preferredSize2 = this.H.A.getPreferredSize();
                    final Dimension dimension = preferredSize;
                    final Dimension dimension2 = preferredSize;
                    final Dimension dimension3 = preferredSize;
                    dimension3.width += preferredSize2.width;
                    dimension2.height = Math.max(dimension3.height, preferredSize2.height);
                    final Insets insets = a.getInsets();
                    final int width = dimension.width;
                    final Insets insets2 = insets;
                    dimension.width = width + (insets2.left + insets2.right);
                    final int height = dimension2.height;
                    final Insets insets3 = insets;
                    dimension2.height = height + (insets3.top + insets3.bottom);
                    return dimension;
                }
            }
            
            @Override
            public void removeLayoutComponent(final Component a) {
            }
        });
        this.add(this.H = new JLabel());
        this.add(this.A = new g());
        this.H.setHorizontalAlignment(0);
        this.H.setFont(ru.excalibur.launcher.j.L.k(i.H, B.l, ru.excalibur.launcher.f.k.g.A));
    }
    
    public JLabel k() {
        return this.H;
    }
}
