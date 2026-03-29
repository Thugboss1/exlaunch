// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.p;

import java.util.Iterator;
import java.awt.Insets;
import java.awt.Dimension;
import java.awt.Container;
import java.util.ArrayList;
import ru.excalibur.launcher.f.c.c.L;
import java.awt.LayoutManager;
import java.awt.Component;
import javax.swing.JButton;
import javax.swing.JComponent;

public class g extends JComponent
{
    public int k() {
        return this.k().A;
    }
    
    public i k() {
        return (i)super.getLayout();
    }
    
    public g k(final JButton a) {
        this.add(a);
        return this;
    }
    
    public g() {
        final int a = 10;
        final boolean opaque = false;
        this.setOpaque(opaque);
        super.setLayout(new L((a)null) {
            private int A;
            private final ArrayList<Component> H = new ArrayList<Component>();
            
            @Override
            public Dimension preferredLayoutSize(final Container a) {
                final Object treeLock = a.getTreeLock();
                synchronized (treeLock) {
                    final Dimension dimension = new Dimension();
                    int n;
                    int i = n = 0;
                    while (i < this.H.size()) {
                        if (n > 0) {
                            final Dimension dimension2 = dimension;
                            dimension2.width += this.A;
                        }
                        final Dimension preferredSize = this.H.get(n).getPreferredSize();
                        final Dimension dimension3 = dimension;
                        ++n;
                        dimension3.height = Math.max(dimension3.height, preferredSize.height);
                        dimension3.width += preferredSize.width;
                        i = n;
                    }
                    final Insets insets = a.getInsets();
                    final Dimension dimension4 = dimension;
                    final int width = dimension4.width;
                    final Insets insets2 = insets;
                    dimension4.width = width + (insets2.left + insets2.right);
                    final int height = dimension4.height;
                    final Insets insets3 = insets;
                    dimension4.height = height + (insets3.top + insets3.bottom);
                    return dimension4;
                }
            }
            
            @Override
            public void layoutContainer(Container a) {
                synchronized (a.getTreeLock()) {
                    final Container container = a;
                    final Insets insets = (Insets)(a = (Container)container.getInsets());
                    int left = insets.left;
                    final int top = insets.top;
                    final int height = container.getHeight();
                    final Container container2 = a;
                    a = (Container)(height - (((Insets)container2).top + ((Insets)container2).bottom));
                    final Iterator<Component> iterator2;
                    Iterator<Component> iterator = iterator2 = this.H.iterator();
                    while (iterator.hasNext()) {
                        final Component component2;
                        final Component component = component2 = iterator2.next();
                        final Dimension preferredSize = component.getPreferredSize();
                        final int n = left;
                        final Container container3 = (Container)(top + (a - preferredSize.height) / 2);
                        final Dimension dimension = preferredSize;
                        component.setBounds(n, (int)container3, dimension.width, dimension.height);
                        left += component2.getWidth() + this.A;
                        iterator = iterator2;
                    }
                }
            }
            
            @Override
            public void removeLayoutComponent(final Component a) {
                this.H.remove(a);
            }
            
            @Override
            public void addLayoutComponent(final Component a, final Object a) {
                this.H.add(a);
            }
        });
        this.k(ru.excalibur.launcher.j.L.k(a));
    }
    
    @Override
    public void setLayout(final LayoutManager a) {
    }
    
    public void k(final int a) {
        this.k().A = a;
    }
}
