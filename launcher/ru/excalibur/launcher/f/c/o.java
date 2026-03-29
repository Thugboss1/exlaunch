// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import java.awt.LayoutManager;
import java.awt.Insets;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.Container;
import ru.excalibur.launcher.f.c.c.L;
import java.awt.event.ActionListener;
import java.awt.Component;
import ru.excalibur.launcher.f.p.a;

public class o extends N
{
    private long a;
    private int k;
    private j G;
    private float J;
    private int l;
    private a A;
    private final Component[] H;
    
    public j k() {
        return this.G;
    }
    
    public long k() {
        return this.a;
    }
    
    public int g() {
        return this.k;
    }
    
    public void k(final int a, final j a, final long a) {
        this.J = 0.0f;
        if (this.k != -1) {
            this.remove(this.k(this.k));
        }
        if (this.l != -1) {
            this.remove(this.k(this.l));
        }
        int n;
        if (a == null || a <= 0L || this.l == -1) {
            final long a2 = 0L;
            final Enum<j> g = null;
            this.k = a;
            this.G = g;
            this.a = a2;
            if (this.k != -1) {
                this.add(this.k(this.k));
            }
            this.A.k();
            this.revalidate();
            this.repaint();
            n = a;
        }
        else {
            final float j = 0.0f;
            this.k = this.l;
            this.G = a;
            this.J = j;
            this.a = a;
            this.l = a;
            if (this.k != -1) {
                this.add(this.k(this.k));
            }
            if (this.l != -1) {
                this.add(this.k(this.l));
            }
            this.A.a();
            n = a;
        }
        if (n != -1) {
            this.l = a;
        }
    }
    
    public o(final Component... a) {
        final Enum<j> g = null;
        final float j = 0.0f;
        final int n = -1;
        this.A = new a(10L, new q(this));
        this.k = n;
        this.l = n;
        this.J = j;
        this.G = g;
        this.H = a;
        this.setLayout(new L() {
            final /* synthetic */ o H = null;
            
            @Override
            public void removeLayoutComponent(final Component a) {
            }
            
            @Override
            public void addLayoutComponent(final Component a, final Object a) {
            }
            
            @Override
            public void layoutContainer(Container a) {
                final Rectangle rectangle = new Rectangle(0, 0, a.getWidth(), a.getHeight());
                a = (Container)a.getInsets();
                final Container container = (Container)0;
                final Rectangle rectangle2 = rectangle;
                final Container container2 = a;
                final Rectangle rectangle3 = rectangle;
                rectangle3.x = ((Insets)a).left;
                rectangle2.y = ((Insets)container2).top;
                final int width = rectangle3.width;
                final Container container3 = a;
                rectangle3.width = width - (((Insets)container3).left + ((Insets)container3).right);
                final int height = rectangle2.height;
                final Container container4 = a;
                rectangle2.height = height - (((Insets)container4).top + ((Insets)container4).bottom);
                a = container;
                int round = 0;
                int width2 = 0;
                int height2 = 0;
                L l = null;
                Label_0305: {
                    if (this.H.G != null) {
                        switch (Y.H[this.H.G.ordinal()]) {
                            case 1: {
                                final Rectangle rectangle4 = rectangle;
                                while (false) {}
                                while (false) {}
                                while (false) {}
                                while (false) {}
                                a = (Container)Math.round(rectangle4.width * this.H.J);
                                width2 = -rectangle4.x;
                                l = this;
                                break Label_0305;
                            }
                            case 2: {
                                final Rectangle rectangle5 = rectangle;
                                a = (Container)(-Math.round(rectangle5.width * this.H.J));
                                width2 = rectangle5.width;
                                l = this;
                                break Label_0305;
                            }
                            case 3: {
                                final Rectangle rectangle6 = rectangle;
                                round = Math.round(rectangle6.height * this.H.J);
                                height2 = -rectangle6.height;
                                l = this;
                                break Label_0305;
                            }
                            case 4: {
                                final Rectangle rectangle7 = rectangle;
                                round = -Math.round(rectangle7.height * this.H.J);
                                height2 = rectangle7.height;
                                break;
                            }
                        }
                    }
                    l = this;
                }
                final Component component = (l.H.k == -1) ? null : this.H.k(this.H.k);
                final Component component2 = (this.H.l == -1) ? null : this.H.k(this.H.l);
                if (component != null) {
                    final Component component3 = component;
                    final Container container5 = (Container)(rectangle.x + a);
                    final int n = rectangle.y + round;
                    final Rectangle rectangle8 = rectangle;
                    component3.setBounds((int)container5, n, rectangle8.width, rectangle8.height);
                }
                if (component2 != null) {
                    final Component component4 = component2;
                    final Container container6 = (Container)(rectangle.x + a + width2);
                    final int n2 = rectangle.y + round + height2;
                    final Rectangle rectangle9 = rectangle;
                    component4.setBounds((int)container6, n2, rectangle9.width, rectangle9.height);
                }
            }
            
            @Override
            public Dimension preferredLayoutSize(final Container a) {
                final Dimension dimension = new Dimension();
                final Component[] k;
                final int length = (k = this.H.H).length;
                int n;
                int i = n = 0;
                int n2 = length;
                while (i < n2) {
                    final Component component = k[n];
                    ++n;
                    final int max = Math.max(dimension.width, component.getWidth());
                    final Dimension dimension2 = dimension;
                    dimension2.setSize(max, Math.max(dimension2.height, component.getHeight()));
                    i = n;
                    n2 = length;
                }
                final Insets insets = a.getInsets();
                final Dimension dimension3 = dimension;
                final int width = dimension3.width;
                final Insets insets2 = insets;
                dimension3.width = width + (insets2.left + insets2.right);
                final int height = dimension3.height;
                final Insets insets3 = insets;
                dimension3.height = height + (insets3.top + insets3.bottom);
                return dimension3;
            }
        });
    }
    
    public void k(final int a) {
        this.k(a, null, 0L);
    }
    
    public float k() {
        return this.J;
    }
    
    public boolean k() {
        return this.G == null;
    }
    
    public int a() {
        return this.l;
    }
    
    public int k() {
        return this.H.length;
    }
    
    public Component k(final int a) {
        return this.H[a];
    }
}
