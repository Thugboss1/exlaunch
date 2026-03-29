// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import java.awt.event.FocusEvent;
import java.beans.PropertyChangeEvent;
import javax.swing.SwingUtilities;
import javax.swing.JViewport;
import java.awt.Point;
import javax.swing.plaf.ComponentUI;
import sun.swing.DefaultLookup;
import c.p.f.K;
import javax.swing.JList;
import javax.swing.JScrollPane;
import javax.swing.BoundedRangeModel;
import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.FocusListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseListener;
import ru.excalibur.launcher.f.h.c.I;
import ru.excalibur.launcher.f.f.c.L;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.Insets;
import javax.swing.UIManager;
import c.g;
import c.f.c.B;
import c.c.f.M;
import java.awt.Component;
import javax.swing.JScrollBar;
import java.awt.Container;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.plaf.UIResource;
import javax.swing.JComponent;
import java.beans.PropertyChangeListener;
import ru.excalibur.launcher.f.c.T;
import java.awt.Rectangle;
import java.awt.Dimension;
import javax.swing.Timer;
import java.awt.LayoutManager;
import javax.swing.plaf.ScrollBarUI;

public class a extends ScrollBarUI implements LayoutManager
{
    protected Timer F;
    protected L b;
    protected int m;
    private boolean e;
    private static final int d = 3;
    protected Dimension j;
    protected int g;
    protected l C;
    protected i L;
    private static final int h = -1;
    protected boolean M;
    protected Rectangle f;
    private static final int E = 2;
    private static final int K = 1;
    protected Dimension D;
    protected Rectangle B;
    protected T a;
    protected PropertyChangeListener k;
    private int G;
    private I J;
    protected int l;
    static final /* synthetic */ boolean A;
    private boolean H;
    
    protected void k(final boolean a) {
        if (this.e != a) {
            this.e = a;
            this.a.repaint(this.a());
        }
    }
    
    @Override
    public Dimension getMaximumSize(final JComponent a) {
        final int n = Integer.MAX_VALUE;
        return new Dimension(n, n);
    }
    
    protected void b() {
        final int n = 1;
        this.j = new Dimension(n, n);
        final int n2 = Integer.MAX_VALUE;
        this.D = new Dimension(n2, n2);
        if (this.a.getLayout() == null || this.a.getLayout() instanceof UIResource) {
            this.a.setLayout(this);
        }
        this.g = 15;
        this.G = this.a.getValue();
    }
    
    protected i k() {
        return new ChangeListener() {
            @Override
            public void stateChanged(final ChangeEvent a) {
                if (!a.this.H) {
                    a.this.G = a.this.a.getValue();
                }
                a.this.layoutContainer(a.this.a);
                a.this.H = false;
            }
        };
    }
    
    static void k(final JScrollBar a, final int a, final int a, final boolean a) {
        int n = -1;
        if (a) {
            if (a < 0) {
                n = a.getValue() - a.getBlockIncrement(a);
            }
            else {
                n = a.getValue() + a.getBlockIncrement(a);
            }
        }
        int n2;
        int i = n2 = 0;
        int n3 = a;
        while (i < n3) {
            JScrollBar scrollBar;
            int unitIncrement;
            if (a > 0) {
                scrollBar = a;
                unitIncrement = a.getUnitIncrement(a);
            }
            else {
                scrollBar = a;
                unitIncrement = -a.getUnitIncrement(a);
            }
            final int value2;
            int value = (value2 = scrollBar.getValue()) + unitIncrement;
            int n4;
            int n5;
            if (unitIncrement > 0 && value < value2) {
                value = a.getMaximum();
                n4 = value2;
                n5 = value;
            }
            else {
                if (unitIncrement < 0 && value > value2) {
                    value = a.getMinimum();
                }
                n4 = value2;
                n5 = value;
            }
            if (n4 == n5) {
                return;
            }
            if (a && n2 > 0) {
                if (!a.A && n == -1) {
                    throw new AssertionError();
                }
                if (a < 0 && value < n) {
                    break;
                }
                if (a > 0 && value > n) {
                    return;
                }
            }
            a.setValue(value);
            i = ++n2;
            n3 = a;
        }
    }
    
    protected void a(final int a) {
        k(this.a, a, 1, false);
    }
    
    protected Rectangle a() {
        return this.f;
    }
    
    @Override
    public void removeLayoutComponent(final Component a) {
    }
    
    protected Dimension a() {
        return this.j;
    }
    
    protected PropertyChangeListener k() {
        return this.k();
    }
    
    protected Rectangle k() {
        return this.B;
    }
    
    protected void a(JScrollBar a) {
        final JScrollBar scrollBar = a;
        final Dimension size = scrollBar.getSize();
        final Insets insets2;
        final Insets insets = insets2 = scrollBar.getInsets();
        final Dimension dimension = size;
        final int width = size.width;
        final int left = insets.left;
        final Insets insets3 = insets;
        final int a2 = width - (left + insets3.right);
        final int left2 = insets.left;
        JScrollBar scrollBar2 = (JScrollBar)0;
        final int top = insets3.top;
        final int n = 0;
        int n2 = dimension.height - (insets.bottom + n);
        final int n3 = insets2.top + insets.bottom;
        final int n4 = (int)(scrollBar2 + n);
        final float n5 = (float)(dimension.height - (n3 + n4) - (this.m + this.l));
        final float n6 = (float)scrollBar.getMinimum();
        final float n7 = (float)scrollBar.getVisibleAmount();
        final float n8 = scrollBar.getMaximum() - n6;
        final float n9 = (float)this.k(a);
        final int min = Math.min(Math.max((n8 <= 0.0f) ? this.k().height : ((int)(n5 * (n7 / n8))), this.a().height), this.k().height);
        int a3 = n2 - this.l - min;
        if (n9 < a.getMaximum() - a.getVisibleAmount()) {
            a = (JScrollBar)(n5 - min);
            a3 = (int)((int)(0.5f + a * ((n9 - n6) / (n8 - n7))) + (top + scrollBar2 + this.m));
        }
        if ((a = (JScrollBar)(size.height - n3)) < n4) {
            n2 = (int)(size.height - (insets.bottom + (scrollBar2 = (JScrollBar)(a / 2))));
        }
        a = (JScrollBar)(top + scrollBar2 + this.m);
        final JScrollBar scrollBar3 = (JScrollBar)(n2 - this.l - a);
        final int n10 = min;
        final float n11 = n5;
        this.k(left2, (int)a, a2, (int)scrollBar3);
        if (n10 < (int)n11) {
            if (a3 + min > n2 - this.l) {
                a3 = n2 - this.l - min;
            }
            if (a3 < top + scrollBar2 + this.m) {
                a3 = (int)(top + scrollBar2 + this.m + 1);
            }
            this.a(left2, a3, a2, min);
            return;
        }
        if (UIManager.getBoolean(c.g.g(c.h.f.B.k(c.f.c.B.b(c.c.f.M.a("$M\u0005A\u001bB5O\u0005\u0000\u0016B\u0000O\u000e]$F\u0018Y#F\u0002C\u0015")))))) {
            this.a(left2, (int)a, a2, (int)scrollBar3);
            return;
        }
        final int a4 = 0;
        final int n12 = 0;
        this.a(n12, n12, a4, n12);
    }
    
    @Override
    public void installUI(final JComponent a) {
        super.installUI(a);
        this.a = (T)a;
        final int n = 0;
        final int n2 = 0;
        this.f = new Rectangle(n2, n2, n, n2);
        final int n3 = 0;
        final int n4 = 0;
        this.B = new Rectangle(n4, n4, n3, n4);
        this.b();
        this.k();
    }
    
    protected l k() {
        return new ActionListener() {
            boolean A = a2;
            int H = n;
            
            public void k(final boolean a) {
                this.A = a;
            }
            
            {
                this.H = h;
                this.H = a;
                this.A = a;
            }
            
            public static String k(final String a) {
                final int n = 2 << 3 ^ (0x3 ^ 0x5);
                final int n2 = 5 << 4 ^ 0x1;
                final int length = a.length();
                final char[] array = new char[length];
                int n3;
                int i = n3 = length - 1;
                final char[] array2 = array;
                final char c = (char)n2;
                final int n4 = n;
                while (i >= 0) {
                    final char[] array3 = array2;
                    final int n5 = n3;
                    final char char1 = a.charAt(n5);
                    --n3;
                    array3[n5] = (char)(char1 ^ n4);
                    if (n3 < 0) {
                        break;
                    }
                    final char[] array4 = array2;
                    final int n6 = n3--;
                    array4[n6] = (char)(a.charAt(n6) ^ c);
                    i = n3;
                }
                return new String(array2);
            }
            
            @Override
            public void actionPerformed(final ActionEvent a) {
                ActionListener actionListener = null;
                Label_0196: {
                    if (this.A) {
                        a.this.k(this.H);
                        if (a.this.a.getOrientation() == 1) {
                            if (this.H > 0) {
                                if (a.this.a().y + a.this.a().height >= a.this.b.J) {
                                    ((Timer)a.getSource()).stop();
                                    actionListener = this;
                                    break Label_0196;
                                }
                            }
                            else if (a.this.a().y <= a.this.b.J) {
                                ((Timer)a.getSource()).stop();
                                actionListener = this;
                                break Label_0196;
                            }
                        }
                        else if ((this.H > 0 && !a.this.l()) || (this.H < 0 && !a.this.g())) {
                            ((Timer)a.getSource()).stop();
                            actionListener = this;
                            break Label_0196;
                        }
                    }
                    else {
                        a.this.a(this.H);
                    }
                    actionListener = this;
                }
                if (actionListener.H > 0 && a.this.a.getValue() + a.this.a.getVisibleAmount() >= a.this.a.getMaximum()) {
                    ((Timer)a.getSource()).stop();
                    return;
                }
                if (this.H < 0 && a.this.a.getValue() <= a.this.a.getMinimum()) {
                    ((Timer)a.getSource()).stop();
                }
            }
            
            {
                this.H = n;
            }
            
            public void k(final int a) {
                this.H = a;
            }
        };
    }
    
    @Override
    public Dimension getPreferredSize(final JComponent a) {
        if (this.a.getOrientation() == 1) {
            return new Dimension(this.g, 48);
        }
        return new Dimension(48, this.g);
    }
    
    private /* synthetic */ boolean l() {
        if (this.a.getComponentOrientation().isLeftToRight()) {
            return this.b();
        }
        return this.k();
    }
    
    static {
        A = !a.class.desiredAssertionStatus();
    }
    
    private /* synthetic */ int k(final JScrollBar a) {
        if (this.H) {
            return this.G;
        }
        return a.getValue();
    }
    
    protected void a(final Graphics a, final JComponent a, final Rectangle a) {
        ru.excalibur.launcher.f.f.B b = null;
        ru.excalibur.launcher.f.f.B b2;
        if (!a.isEnabled()) {
            b2 = (b = this.a.k().get(ru.excalibur.launcher.p.g.k(c.h.f.B.k(c.f.c.B.b(ru.excalibur.launcher.f.h.c.I.Z.S.a("\u000bg\u001ev\u0014;\u001b|\ft\u001dy\u001aq"))))).k());
        }
        else {
            if (this.M) {
                b = this.a.k().get(c.g.g(c.h.M.g(c.f.c.B.b(c.c.f.M.a("=\u0011(\u0000\"M9\u0011,\u0010:\u0006-"))))).k();
            }
            b2 = b;
        }
        if (b2 == null) {
            b = this.a.k().get(ru.excalibur.launcher.p.g.k(c.h.f.B.k(c.f.c.B.b(ru.excalibur.launcher.f.h.c.I.Z.S.a("\u000bg\u001ev\u0014;\u0011z\rx\u001ey"))))).k();
        }
        if (b != null) {
            b.paintIcon(a, a, a.x, a.y);
        }
    }
    
    public boolean C() {
        return false;
    }
    
    @Override
    public void uninstallUI(final JComponent a) {
        super.uninstallUI(a);
        this.a = (T)a;
        final T a2 = null;
        final Rectangle f = null;
        this.a();
        this.g();
        this.f = f;
        this.a = a2;
    }
    
    protected void a(final int a, final int a, final int a, final int a) {
        if (this.f.x == a && this.f.y == a && this.f.width == a && this.f.height == a) {
            return;
        }
        final int min = Math.min(a, this.f.x);
        final int min2 = Math.min(a, this.f.y);
        final int max = Math.max(a + a, this.f.x + this.f.width);
        final int max2 = Math.max(a + a, this.f.y + this.f.height);
        final boolean a2 = false;
        this.f.setBounds(a, a, a, a);
        this.a.k().setBounds(this.f);
        final T a3 = this.a;
        final int n = min2;
        final int n2 = max;
        final int n3 = min;
        a3.repaint(n3, n, n2 - n3, max2 - min2);
        this.k(a2);
    }
    
    @Override
    public void layoutContainer(Container a) {
        if (this.M) {
            return;
        }
        switch (((JScrollBar)(a = a)).getOrientation()) {
            case 1: {
                this.a((JScrollBar)a);
                return;
            }
            case 0: {
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                this.k((JScrollBar)a);
                break;
            }
        }
    }
    
    protected void g() {
        if (this.a.getLayout() == this) {
            this.a.setLayout(null);
        }
    }
    
    private /* synthetic */ boolean b() {
        final Rectangle a = this.a();
        final int a2 = this.b.A;
        final Rectangle rectangle = a;
        return a2 > rectangle.x + rectangle.width;
    }
    
    static void k(final JScrollBar a, int a) {
        final int value = a.getValue();
        a = a.getBlockIncrement(a) * ((a > 0) ? 1 : -1);
        int minimum = value + a;
        JScrollBar scrollBar;
        int maximum = 0;
        if (a > 0 && minimum < value) {
            scrollBar = a;
            maximum = a.getMaximum();
        }
        else {
            if (a < 0 && minimum > value) {
                minimum = a.getMinimum();
            }
            scrollBar = a;
        }
        scrollBar.setValue(maximum);
    }
    
    protected void a() {
        final FocusListener j = null;
        final Timer f = null;
        this.F.stop();
        this.F = f;
        this.a.getModel().removeChangeListener(this.L);
        this.a.removeMouseListener(this.b);
        this.a.removeMouseMotionListener(this.b);
        this.a.removePropertyChangeListener(this.k);
        this.a.removeFocusListener(this.k());
        this.J = j;
    }
    
    protected void k(final Graphics a, final JComponent a, final Rectangle a) {
        ru.excalibur.launcher.f.f.B b = null;
        ru.excalibur.launcher.f.f.B b2;
        if (!a.isEnabled()) {
            b2 = (b = this.a.k().get(ru.excalibur.launcher.p.g.k(c.h.M.g(c.f.c.B.b(c.c.f.M.a(".J/O8\f>K)C8N?F"))))).k());
        }
        else {
            if (this.M) {
                b = this.a.k().get(c.g.g(c.h.f.B.k(c.f.c.B.b(ru.excalibur.launcher.f.h.c.I.Z.S.a("\n.\u000b+\u001ch\u000e4\u001b5\r#\u001a"))))).k();
            }
            b2 = b;
        }
        if (b2 == null) {
            b = this.a.k().get(ru.excalibur.launcher.p.g.k(c.h.M.g(c.f.c.B.b(c.c.f.M.a(".J/O8\f4M(O;N"))))).k();
        }
        if (b != null) {
            b.paintIcon(a, a, a.x, a.y);
        }
    }
    
    protected void k(int a) {
        k(this.a, a);
        a = (int)this.k();
        final T a2 = this.a;
        final int n = a;
        final int x = ((Rectangle)n).x;
        final int y = ((Rectangle)n).y;
        final int n2 = a;
        a2.repaint(x, y, ((Rectangle)n2).width, ((Rectangle)n2).height);
    }
    
    private /* synthetic */ boolean g() {
        if (this.a.getComponentOrientation().isLeftToRight()) {
            return this.k();
        }
        return this.b();
    }
    
    @Override
    public void addLayoutComponent(final String a, final Component a) {
    }
    
    protected Dimension k() {
        return this.D;
    }
    
    private /* synthetic */ void k(final int a, final int a) {
        this.k(this.a().contains(a, a));
    }
    
    @Override
    public Dimension minimumLayoutSize(final Container a) {
        return this.getMinimumSize((JComponent)a);
    }
    
    @Override
    public Dimension preferredLayoutSize(final Container a) {
        return this.getPreferredSize((JComponent)a);
    }
    
    protected L k() {
        return new MouseMotionListener() {
            protected transient int G;
            protected transient int J;
            final /* synthetic */ a l;
            protected transient int A;
            private transient int H = h;
            
            private /* synthetic */ void k(MouseEvent a) {
                final boolean a2 = a.this.a();
                final BoundedRangeModel model = a.this.a.getModel();
                final Rectangle a3 = a.this.a();
                int n;
                int n3;
                int n2;
                int n5;
                int n6;
                if (a.this.a.getOrientation() == 1) {
                    n = a.this.B.y;
                    n2 = Math.min(n3 = a.this.B.y + a.this.B.height - a3.height, Math.max(n, a.getY() - this.G));
                    final a l = a.this;
                    final int x = a3.x;
                    final int a4 = n2;
                    final Rectangle rectangle = a3;
                    l.a(x, a4, rectangle.width, rectangle.height);
                    final float n4 = (float)a.this.k().height;
                    n5 = n2;
                    n6 = n3;
                }
                else {
                    n = a.this.B.x;
                    n2 = Math.min(n3 = a.this.B.x + a.this.B.width - a3.width, Math.max(n, a.getX() - this.G));
                    final a i = a.this;
                    final int a5 = n2;
                    final Rectangle rectangle2 = a3;
                    i.a(a5, rectangle2.y, rectangle2.width, a3.height);
                    final float n7 = (float)a.this.k().width;
                    n5 = n2;
                    n6 = n3;
                }
                MouseMotionListener mouseMotionListener;
                if (n5 == n6) {
                    if (a.this.a.getOrientation() == 1 || a.this.a.getComponentOrientation().isLeftToRight()) {
                        mouseMotionListener = this;
                        a.this.a.setValue(model.getMaximum() - model.getExtent());
                    }
                    else {
                        mouseMotionListener = this;
                        a.this.a.setValue(model.getMinimum());
                    }
                }
                else {
                    final float n8 = model.getMaximum() - model.getExtent() - (float)model.getMinimum();
                    final float n9 = (float)(n2 - n);
                    final float n10 = (float)(n3 - n);
                    MouseMotionListener mouseMotionListener2;
                    if (a.this.a.getOrientation() == 1 || a.this.a.getComponentOrientation().isLeftToRight()) {
                        a = (MouseEvent)(int)(0.5 + n9 / n10 * n8);
                        mouseMotionListener2 = this;
                    }
                    else {
                        a = (MouseEvent)(int)(0.5 + (n3 - n2) / n10 * n8);
                        mouseMotionListener2 = this;
                    }
                    mouseMotionListener2.l.H = true;
                    a.this.G = (int)(a + model.getMinimum());
                    a.this.a.setValue(this.k(a.this.G));
                    mouseMotionListener = this;
                }
                mouseMotionListener.l.k(a2);
            }
            
            private /* synthetic */ void k() {
                if (ru.excalibur.launcher.f.c.h.a.this.F.isRunning()) {
                    return;
                }
                final Rectangle a = ru.excalibur.launcher.f.c.h.a.this.a();
                switch (ru.excalibur.launcher.f.c.h.a.this.a.getOrientation()) {
                    case 1: {
                        if (this.H > 0) {
                            final Rectangle rectangle = a;
                            if (rectangle.y + rectangle.height < ru.excalibur.launcher.f.c.h.a.this.b.J) {
                                ru.excalibur.launcher.f.c.h.a.this.F.start();
                                return;
                            }
                            break;
                        }
                        else {
                            if (a.y > ru.excalibur.launcher.f.c.h.a.this.b.J) {
                                ru.excalibur.launcher.f.c.h.a.this.F.start();
                                return;
                            }
                            break;
                        }
                        break;
                    }
                    case 0: {
                        while (false) {}
                        while (false) {}
                        while (false) {}
                        while (false) {}
                        if ((this.H > 0 && ru.excalibur.launcher.f.c.h.a.this.l()) || (this.H < 0 && ru.excalibur.launcher.f.c.h.a.this.g())) {
                            ru.excalibur.launcher.f.c.h.a.this.F.start();
                            break;
                        }
                        break;
                    }
                }
            }
            
            @Override
            public void mouseExited(final MouseEvent a) {
                if (!a.this.M) {
                    a.this.k(false);
                }
            }
            
            @Override
            public void mouseReleased(MouseEvent a) {
                if (a.this.M) {
                    a.this.k(a.getX(), a.getY());
                }
                if (SwingUtilities.isRightMouseButton(a) || (!a.this.C() && SwingUtilities.isMiddleMouseButton(a))) {
                    return;
                }
                if (!a.this.a.isEnabled()) {
                    return;
                }
                a = (MouseEvent)a.this.k();
                final T a2 = a.this.a;
                final MouseEvent mouseEvent = a;
                final int x = ((Rectangle)mouseEvent).x;
                final int y = ((Rectangle)mouseEvent).y;
                final MouseEvent mouseEvent2 = a;
                a2.repaint(x, y, ((Rectangle)mouseEvent2).width, ((Rectangle)mouseEvent2).height);
                a.this.M = false;
                this.G = 0;
                a.this.F.stop();
                a.this.H = true;
                a.this.a.setValueIsAdjusting(false);
            }
            
            @Override
            public void mouseDragged(final MouseEvent a) {
                if (SwingUtilities.isRightMouseButton(a) || (!a.this.C() && SwingUtilities.isMiddleMouseButton(a))) {
                    return;
                }
                if (!a.this.a.isEnabled() || a.this.a().isEmpty()) {
                    return;
                }
                if (a.this.M) {
                    this.k(a);
                    return;
                }
                this.A = a.getX();
                this.J = a.getY();
                a.this.k(this.A, this.J);
                this.k();
            }
            
            @Override
            public void mouseMoved(final MouseEvent a) {
                if (!a.this.M) {
                    a.this.k(a.getX(), a.getY());
                }
            }
            
            public static String k(final String a) {
                final int n = 2 << 3 ^ 0x5;
                final int n2 = 4 << 3 ^ 0x2;
                final int length = a.length();
                final char[] array = new char[length];
                int n3;
                int i = n3 = length - 1;
                final char[] array2 = array;
                final int n4 = n2;
                final int n5 = n;
                while (i >= 0) {
                    final char[] array3 = array2;
                    final int n6 = n3;
                    final char c = (char)(a.charAt(n6) ^ n5);
                    --n3;
                    array3[n6] = c;
                    if (n3 < 0) {
                        break;
                    }
                    final char[] array4 = array2;
                    final int n7 = n3;
                    final char char1 = a.charAt(n7);
                    final char c2 = (char)n4;
                    --n3;
                    array4[n7] = (char)(char1 ^ c2);
                    i = n3;
                }
                return new String(array2);
            }
            
            @Override
            public void mousePressed(MouseEvent a) {
                if (SwingUtilities.isRightMouseButton(a) || (!a.this.C() && SwingUtilities.isMiddleMouseButton(a))) {
                    return;
                }
                if (!a.this.a.isEnabled()) {
                    return;
                }
                if (!a.this.a.hasFocus() && a.this.a.isRequestFocusEnabled()) {
                    a.this.a.requestFocus();
                }
                a.this.H = true;
                final MouseEvent mouseEvent = a;
                final MouseEvent mouseEvent2 = a;
                a.this.a.setValueIsAdjusting(true);
                this.A = mouseEvent2.getX();
                this.J = mouseEvent.getY();
                if (a.this.a().contains(this.A, this.J)) {
                    MouseMotionListener mouseMotionListener = null;
                    Label_0256: {
                        switch (a.this.a.getOrientation()) {
                            case 1: {
                                mouseMotionListener = this;
                                this.G = this.J - a.this.a().y;
                                break Label_0256;
                            }
                            case 0: {
                                while (false) {}
                                while (false) {}
                                while (false) {}
                                while (false) {}
                                this.G = this.A - a.this.a().x;
                                break;
                            }
                        }
                        mouseMotionListener = this;
                    }
                    mouseMotionListener.l.M = true;
                    a.this.a.repaint();
                    return;
                }
                if (a.this.C() && SwingUtilities.isMiddleMouseButton(a)) {
                    MouseMotionListener mouseMotionListener2 = null;
                    Label_0403: {
                        switch (a.this.a.getOrientation()) {
                            case 1: {
                                mouseMotionListener2 = this;
                                this.G = a.this.a().height / 2;
                                break Label_0403;
                            }
                            case 0: {
                                while (false) {}
                                while (false) {}
                                while (false) {}
                                while (false) {}
                                this.G = a.this.a().width / 2;
                                break;
                            }
                        }
                        mouseMotionListener2 = this;
                    }
                    mouseMotionListener2.l.M = true;
                    this.k(a);
                    a.this.a.repaint();
                    return;
                }
                a.this.M = false;
                a = (MouseEvent)a.this.a.getSize();
                this.H = 1;
                MouseMotionListener mouseMotionListener3 = null;
                Label_0722: {
                    switch (a.this.a.getOrientation()) {
                        case 1: {
                            if (a.this.a().isEmpty()) {
                                this.H = ((this.J < ((Dimension)a).height / 2) ? -1 : 1);
                                mouseMotionListener3 = this;
                                break Label_0722;
                            }
                            this.H = ((this.J < a.this.a().y) ? -1 : 1);
                            mouseMotionListener3 = this;
                            break Label_0722;
                        }
                        case 0: {
                            while (false) {}
                            while (false) {}
                            while (false) {}
                            while (false) {}
                            MouseMotionListener mouseMotionListener4;
                            if (a.this.a().isEmpty()) {
                                this.H = ((this.A < ((Dimension)a).width / 2) ? -1 : 1);
                                mouseMotionListener4 = this;
                            }
                            else {
                                this.H = ((this.A < a.this.a().x) ? -1 : 1);
                                mouseMotionListener4 = this;
                            }
                            if (!mouseMotionListener4.l.a.getComponentOrientation().isLeftToRight()) {
                                this.H = -this.H;
                                break;
                            }
                            break;
                        }
                    }
                    mouseMotionListener3 = this;
                }
                mouseMotionListener3.l.k(this.H);
                a.this.F.stop();
                a.this.C.k(this.H);
                a.this.C.k(true);
                this.k();
            }
        };
    }
    
    public boolean a() {
        return this.e;
    }
    
    protected void k() {
        this.b = this.k();
        this.L = this.k();
        this.k = this.k();
        this.a.addMouseListener(this.b);
        this.a.addMouseMotionListener(this.b);
        this.a.getModel().addChangeListener(this.L);
        this.a.addPropertyChangeListener(this.k);
        this.a.addFocusListener(this.k());
        this.C = this.k();
        (this.F = new Timer(90, this.C)).setInitialDelay(300);
    }
    
    public a() {
        final boolean h = false;
        this.H = h;
    }
    
    private /* synthetic */ boolean k() {
        return this.b.A < this.a().x;
    }
    
    private /* synthetic */ I k() {
        if (this.J == null) {
            this.J = new FocusListener() {
                final /* synthetic */ a H = null;
                
                @Override
                public void propertyChange(final PropertyChangeEvent a) {
                    if ("model" == a.getPropertyName()) {
                        final BoundedRangeModel boundedRangeModel = (BoundedRangeModel)a.getOldValue();
                        final BoundedRangeModel boundedRangeModel2 = (BoundedRangeModel)a.getNewValue();
                        boundedRangeModel.removeChangeListener(this.H.L);
                        boundedRangeModel2.addChangeListener(this.H.L);
                        this.H.G = this.H.a.getValue();
                        this.H.a.repaint();
                        this.H.a.revalidate();
                    }
                }
                
                @Override
                public void focusGained(final FocusEvent a) {
                    this.H.a.repaint();
                }
                
                @Override
                public void focusLost(final FocusEvent a) {
                    this.H.a.repaint();
                }
            };
        }
        return this.J;
    }
    
    @Override
    public void paint(final Graphics a, final JComponent a) {
        this.a(a, a, this.k());
        final Rectangle a2;
        if ((a2 = this.a()).intersects(a.getClipBounds())) {
            this.k(a, a, a2);
        }
    }
    
    protected void k(final int a, final int a, final int a, final int a) {
        this.B.setBounds(a, a, a, a);
        this.a.a().setBounds(a, a, a, a);
    }
    
    protected void k(JScrollBar a) {
        final JScrollBar scrollBar = a;
        final Dimension size = scrollBar.getSize();
        final Insets insets2;
        final Insets insets = insets2 = scrollBar.getInsets();
        final Dimension dimension = size;
        final int height = size.height;
        final int top = insets2.top;
        final Insets insets3 = insets2;
        final int a2 = height - (top + insets3.bottom);
        final int top2 = insets2.top;
        final int left = insets3.left;
        int n = dimension.width - insets2.right;
        final int m = this.m;
        final int l = this.l;
        JScrollBar scrollBar2 = (JScrollBar)0;
        final int n2 = 0;
        final int n3 = insets.left + insets2.right;
        final int n4 = (int)(scrollBar2 + n2);
        final float n5 = (float)(dimension.width - (n3 + n4) - (m + l));
        final float n6 = (float)scrollBar.getMinimum();
        final float n7 = (float)scrollBar.getMaximum();
        final float n8 = (float)scrollBar.getVisibleAmount();
        final float n9 = n7 - n6;
        final float n10 = (float)this.k(a);
        final int min = Math.min(Math.max((n9 <= 0.0f) ? this.k().width : ((int)(n5 * (n8 / n9))), this.a().width), this.k().width);
        int a3 = n - l - min;
        if (n10 < n7 - a.getVisibleAmount()) {
            a = (JScrollBar)(n5 - min);
            a3 = (int)((int)(0.5f + a * ((n10 - n6) / (n9 - n8))) + (left + scrollBar2 + m));
        }
        if ((a = (JScrollBar)(size.width - n3)) < n4) {
            n = (int)(size.width - (insets2.right + (scrollBar2 = (JScrollBar)(a / 2)) + l));
        }
        a = (JScrollBar)(left + scrollBar2 + m);
        final JScrollBar scrollBar3 = (JScrollBar)(n - l - a);
        final int n11 = min;
        final float n12 = n5;
        this.k((int)a, top2, (int)scrollBar3, a2);
        if (n11 < (int)n12) {
            if (a3 + min > n - l) {
                a3 = n - l - min;
            }
            if (a3 < left + scrollBar2 + m) {
                a3 = (int)(left + scrollBar2 + m + 1);
            }
            this.a(a3, top2, min, a2);
            return;
        }
        if (UIManager.getBoolean(c.g.g(c.h.M.g(c.f.c.B.b(ru.excalibur.launcher.f.h.c.I.Z.S.a("\u0013h2d,g\u0002j2%!g7j9x\u0013c/|\u0014c5f\"")))))) {
            this.a((int)a, top2, (int)scrollBar3, a2);
            return;
        }
        final int a4 = 0;
        final int n13 = 0;
        this.a(n13, n13, a4, n13);
    }
}
