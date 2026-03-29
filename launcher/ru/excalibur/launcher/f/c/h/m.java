// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import java.awt.Insets;
import java.awt.Shape;
import javax.swing.Icon;
import javax.swing.SwingUtilities;
import ru.excalibur.launcher.f.c.A;
import java.awt.FontMetrics;
import java.awt.Color;
import sun.swing.SwingUtilities2;
import javax.swing.plaf.basic.BasicButtonListener;
import java.beans.PropertyChangeListener;
import javax.swing.event.ChangeListener;
import java.awt.event.FocusListener;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseListener;
import ru.excalibur.launcher.f.f.B;
import javax.swing.ButtonModel;
import java.awt.image.ImageObserver;
import java.awt.Image;
import java.awt.Graphics;
import javax.swing.text.View;
import java.awt.Dimension;
import java.awt.Component;
import java.awt.Cursor;
import javax.swing.LookAndFeel;
import ru.excalibur.launcher.f.d.f.g;
import c.f.dC;
import javax.swing.plaf.UIResource;
import javax.swing.UIManager;
import ru.excalibur.launcher.k.f.L;
import c.f.La;
import javax.swing.plaf.basic.BasicHTML;
import javax.swing.AbstractButton;
import javax.swing.JComponent;
import java.awt.Rectangle;
import javax.swing.plaf.ButtonUI;

public class m extends ButtonUI
{
    private static Rectangle k;
    protected int G;
    private static final String J = "Button.";
    private static Rectangle l;
    private static Rectangle A;
    private int H;
    
    @Override
    public void uninstallUI(final JComponent a) {
        a.setOpaque(true);
        this.k((AbstractButton)a);
        this.C((AbstractButton)a);
        this.g((AbstractButton)a);
        BasicHTML.updateRenderer(a, "");
    }
    
    protected void l(final AbstractButton a) {
        final String k = this.k();
        this.G = UIManager.getInt(k + c.k.L.k(L.k(La.g(c.f.h.m.k("q\u000b}\u001aV\u0006l\bq!c\bv\u000bq")))));
        if (a.getMargin() == null || a.getMargin() instanceof UIResource) {
            a.setMargin(UIManager.getInsets(new StringBuilder().insert(0, k).append(ru.excalibur.launcher.f.f.L.k(g.a(dC.F.k(c.h.f.L.g("[FD@_I"))))).toString()));
        }
        final int a2 = 4;
        final boolean rolloverEnabled = true;
        LookAndFeel.installColorsAndFont(a, new StringBuilder().insert(0, k).append(c.k.L.k(L.k(La.g(c.f.h.m.k("\fd\rn\tw\u0001p\u0000a"))))).toString(), new StringBuilder().insert(0, k).append("foreground").toString(), new StringBuilder().insert(0, k).append("font").toString());
        a.setRolloverEnabled(rolloverEnabled);
        a.setIconTextGap(ru.excalibur.launcher.j.L.k(a2));
    }
    
    @Override
    public void installUI(final JComponent a) {
        a.setOpaque(false);
        this.l((AbstractButton)a);
        this.a((AbstractButton)a);
        this.b((AbstractButton)a);
        BasicHTML.updateRenderer(a, ((AbstractButton)a).getText());
        a.setCursor(new Cursor(12));
    }
    
    @Override
    public Component.BaselineResizeBehavior getBaselineResizeBehavior(final JComponent a) {
        final String a2 = g.a(La.g(c.h.f.L.g("\u0010\u0017\u0015\u000f")));
        super.getBaselineResizeBehavior(a);
        if (a.getClientProperty(ru.excalibur.launcher.f.f.L.k(a2)) != null) {
            return Component.BaselineResizeBehavior.OTHER;
        }
        switch (((AbstractButton)a).getVerticalAlignment()) {
            case 1: {
                return Component.BaselineResizeBehavior.CONSTANT_ASCENT;
            }
            case 3: {
                return Component.BaselineResizeBehavior.CONSTANT_DESCENT;
            }
            case 0: {
                final Component.BaselineResizeBehavior center_OFFSET = Component.BaselineResizeBehavior.CENTER_OFFSET;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                return center_OFFSET;
            }
            default: {
                return Component.BaselineResizeBehavior.OTHER;
            }
        }
    }
    
    @Override
    public Dimension getPreferredSize(JComponent a) {
        a = a;
        return this.k((AbstractButton)a);
    }
    
    protected void a() {
        this.H = 0;
    }
    
    @Override
    public Dimension getMinimumSize(JComponent a) {
        final Dimension preferredSize = this.getPreferredSize(a);
        if ((a = (JComponent)a.getClientProperty(ru.excalibur.launcher.f.f.L.k(g.a(dC.F.k(c.f.h.m.k("sJvR")))))) != null) {
            final Dimension dimension = preferredSize;
            dimension.width -= (int)(((View)a).getPreferredSpan(0) - ((View)a).getMinimumSpan(0));
        }
        return preferredSize;
    }
    
    static int k(final JComponent a, final int a, final int a, int a, final int a) {
        final View view;
        if ((view = (View)a.getClientProperty(c.k.L.k(L.k(dC.F.k(c.h.f.L.g("e,`4")))))) == null) {
            return a + a;
        }
        if ((a = BasicHTML.getHTMLBaseline(view, a, a)) < 0) {
            return a;
        }
        return a + a;
    }
    
    static {
        m.A = new Rectangle();
        m.k = new Rectangle();
        m.l = new Rectangle();
    }
    
    protected void k(final Graphics a, final AbstractButton a, final Rectangle a) {
        final ButtonModel model = a.getModel();
        final ru.excalibur.launcher.f.c.f.L<ru.excalibur.launcher.f.f.c.L> a2;
        B k = (a2 = this.a(a)).get(c.k.L.k(g.a(La.g(c.f.h.m.k("k{mv,|g~cmnl,vmjoyn"))))).k();
        B b = null;
        if (k == null) {
            return;
        }
        B i = null;
        if (model.isSelected() && (i = a2.get(ru.excalibur.launcher.f.f.L.k(L.k(dC.F.k(c.h.f.L.g(")C/NnS%L%C4E$\u000e.O2M!L"))))).k()) != null) {
            k = i;
        }
        B b2 = null;
        Label_0385: {
            if (!model.isEnabled()) {
                if (model.isSelected() && (b = a2.get(c.k.L.k(g.a(La.g(c.f.h.m.k("qawl6q}n}alg|,|kkczn}f"))))).k()) == null) {
                    b = i;
                }
                if (b == null) {
                    b2 = (b = a2.get(ru.excalibur.launcher.f.f.L.k(L.k(dC.F.k(c.h.f.L.g("I#O.\u000e$E&A5L4\u000e$I3A\"L%D"))))).k());
                    break Label_0385;
                }
            }
            else if (model.isPressed() && model.isArmed()) {
                if ((b = a2.get(c.k.L.k(g.a(La.g(c.f.h.m.k("qawl6f}dywtv6rjgkq}f"))))).k()) != null) {
                    b2 = b;
                    this.a();
                    break Label_0385;
                }
            }
            else if (a.isRolloverEnabled() && model.isRollover()) {
                if (model.isSelected() && (b = a2.get(ru.excalibur.launcher.f.f.L.k(L.k(dC.F.k(c.h.f.L.g(")C/NnS%L%C4E$\u000e2O,L/V%R"))))).k()) == null) {
                    b = i;
                }
                if (b == null) {
                    b = a2.get(c.k.L.k(g.a(La.g(c.f.h.m.k("k{mv,|g~cmnl,jmtnwt}p"))))).k();
                }
            }
            b2 = b;
        }
        if (b2 != null) {
            k = b;
        }
        a.drawImage(k.k(), a.x, a.y, a);
    }
    
    protected void k(final Graphics a, final AbstractButton a, final String a, Rectangle a) {
        a = (Rectangle)this.a(a);
        B b;
        if ((b = ((ru.excalibur.launcher.f.c.f.L<ru.excalibur.launcher.f.f.c.L>)a).get(c.k.L.k(L.k(dC.F.k(c.h.f.L.g(":l;f?\u007f7x6iv")))) + a).k()) == null && ru.excalibur.launcher.f.f.L.k(g.a(La.g(c.f.h.m.k("\n'\u001f&\t0\u001e")))).equals(a)) {
            b = ((ru.excalibur.launcher.f.c.f.L<ru.excalibur.launcher.f.f.c.L>)a).get(c.k.L.k(L.k(dC.F.k(c.h.f.L.g(":l;f?\u007f7x6iv\u007f7a4b.h*"))))).k();
        }
        if (b == null) {
            b = ((ru.excalibur.launcher.f.c.f.L<ru.excalibur.launcher.f.f.c.L>)a).get(ru.excalibur.launcher.f.f.L.k(g.a(La.g(c.f.h.m.k("\u00184\u0019>\u001d'\u0015 \u00141T;\u0015'\u00174\u0016"))))).k();
        }
        if (b != null) {
            a.drawImage(b.k(), 0, 0, a);
        }
    }
    
    protected void C(final AbstractButton a) {
        final BasicButtonListener a2;
        if ((a2 = this.a(a)) != null) {
            final BasicButtonListener basicButtonListener = a2;
            final BasicButtonListener basicButtonListener2 = a2;
            final BasicButtonListener basicButtonListener3 = a2;
            a.removeMouseListener(a2);
            a.removeMouseMotionListener(basicButtonListener3);
            a.removeFocusListener(basicButtonListener2);
            a.removeChangeListener(basicButtonListener2);
            a.removePropertyChangeListener(basicButtonListener);
        }
    }
    
    protected void b(final AbstractButton a) {
        final BasicButtonListener a2;
        if ((a2 = this.a(a)) != null) {
            a2.installKeyboardActions(a);
        }
    }
    
    @Override
    public Dimension getMaximumSize(JComponent a) {
        final Dimension preferredSize = this.getPreferredSize(a);
        if ((a = (JComponent)a.getClientProperty(ru.excalibur.launcher.f.f.L.k(L.k(La.g(c.h.f.L.g("f\u0010c\b")))))) != null) {
            final Dimension dimension = preferredSize;
            dimension.width += (int)(((View)a).getMaximumSpan(0) - ((View)a).getPreferredSpan(0));
        }
        return preferredSize;
    }
    
    protected void k(final Graphics a, final AbstractButton a, final String a, final Rectangle a, final String a) {
        final FontMetrics fontMetrics = SwingUtilities2.getFontMetrics(a, a);
        final int displayedMnemonicIndex = a.getDisplayedMnemonicIndex();
        final ru.excalibur.launcher.f.c.f.L<ru.excalibur.launcher.f.c.f.B<Color>> k;
        Color color;
        if ((color = (k = this.k(a)).get(a).k()) == null && ru.excalibur.launcher.f.f.L.k(L.k(dC.F.k(c.f.h.m.k("I\u001f\\\u001eJ\b]")))).equals(a)) {
            color = k.get(c.k.L.k(g.a(La.g(c.h.f.L.g("GtYwZmPi"))))).k();
        }
        if (color == null) {
            color = k.get(ru.excalibur.launcher.f.f.L.k(L.k(dC.F.k(c.f.h.m.k("\u0003V\u001fT\fU"))))).k();
        }
        if (color != null) {
            a.setColor(color);
            SwingUtilities2.drawStringUnderlineCharAt(a, a, a, displayedMnemonicIndex, a.x + this.k(), a.y + fontMetrics.getAscent() + this.k());
        }
    }
    
    protected void g(final AbstractButton a) {
    }
    
    protected void k() {
        this.H = this.G;
    }
    
    protected void a(final AbstractButton a) {
        final BasicButtonListener k;
        if ((k = this.k(a)) != null) {
            final BasicButtonListener basicButtonListener = k;
            final BasicButtonListener basicButtonListener2 = k;
            final BasicButtonListener basicButtonListener3 = k;
            a.addMouseListener(k);
            a.addMouseMotionListener(basicButtonListener3);
            a.addFocusListener(basicButtonListener2);
            a.addPropertyChangeListener(basicButtonListener2);
            a.addChangeListener(basicButtonListener);
        }
    }
    
    protected void k(final AbstractButton a) {
        final BasicButtonListener a2;
        if ((a2 = this.a(a)) != null) {
            a2.uninstallKeyboardActions(a);
        }
    }
    
    protected ru.excalibur.launcher.f.c.f.L<ru.excalibur.launcher.f.f.c.L> a(final AbstractButton a) {
        return ((A)a).a();
    }
    
    protected String k() {
        return "Button.";
    }
    
    public Dimension k(AbstractButton a) {
        if (a.getComponentCount() > 0) {
            return null;
        }
        final B k = this.a(a).get(c.k.L.k(L.k(dC.F.k(c.h.f.L.g("1n7cvi=k9x4yvc7\u007f5l4"))))).k();
        final AbstractButton abstractButton = a;
        final String text = abstractButton.getText();
        final FontMetrics fontMetrics = abstractButton.getFontMetrics(abstractButton.getFont());
        final Rectangle rectangle = new Rectangle();
        final Rectangle rectangle2 = new Rectangle();
        SwingUtilities.layoutCompoundLabel(abstractButton, fontMetrics, text, k, a.getVerticalAlignment(), a.getHorizontalAlignment(), a.getVerticalTextPosition(), a.getHorizontalTextPosition(), new Rectangle(32767, 32767), rectangle, rectangle2, (text == null) ? 0 : a.getIconTextGap());
        final Rectangle union = rectangle.union(rectangle2);
        a = (AbstractButton)a.getInsets();
        final Rectangle rectangle3 = union;
        final int width = rectangle3.width;
        final AbstractButton abstractButton2 = a;
        rectangle3.width = width + (((Insets)abstractButton2).left + ((Insets)abstractButton2).right);
        final int height = rectangle3.height;
        final AbstractButton abstractButton3 = a;
        rectangle3.height = height + (((Insets)abstractButton3).top + ((Insets)abstractButton3).bottom);
        return union.getSize();
    }
    
    protected int k() {
        return this.H;
    }
    
    private /* synthetic */ BasicButtonListener a(AbstractButton a) {
        if ((a = (AbstractButton)(Object)a.getMouseMotionListeners()) != null) {
            final int length = (a = a).length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                final BasicButtonListener basicButtonListener;
                if ((basicButtonListener = a[n]) instanceof BasicButtonListener) {
                    return basicButtonListener;
                }
                i = ++n;
                n2 = length;
            }
        }
        return null;
    }
    
    @Override
    public int getBaseline(JComponent a, final int a, final int a) {
        final JComponent component = a;
        super.getBaseline(component, a, a);
        final String text;
        if ((text = ((AbstractButton)(a = component)).getText()) == null || "".equals(text)) {
            return -1;
        }
        final JComponent a2 = a;
        final FontMetrics fontMetrics = a2.getFontMetrics(a2.getFont());
        this.k((AbstractButton)a, fontMetrics, a, a);
        return k(a2, m.k.y, fontMetrics.getAscent(), m.k.width, m.k.height);
    }
    
    protected ru.excalibur.launcher.f.c.f.L<ru.excalibur.launcher.f.c.f.B<Color>> k(final AbstractButton a) {
        return ((A)a).g();
    }
    
    @Override
    public void paint(final Graphics a, JComponent a) {
        final AbstractButton a2;
        final ButtonModel model = (a2 = (AbstractButton)a).getModel();
        String a3 = ru.excalibur.launcher.f.f.L.k(g.a(dC.F.k(c.f.h.m.k("uQiSzR"))));
        m m;
        AbstractButton abstractButton;
        AbstractButton a4;
        if (!model.isEnabled()) {
            a3 = c.k.L.k(L.k(La.g(c.h.f.L.g("'u0}!p&x"))));
            m = this;
            a4 = (abstractButton = a2);
        }
        else if (model.isPressed() && model.isArmed()) {
            a3 = ru.excalibur.launcher.f.f.L.k(g.a(dC.F.k(c.f.h.m.k("Ni[hM~Z"))));
            m = this;
            a4 = (abstractButton = a2);
        }
        else {
            if (model.isRollover()) {
                a3 = c.k.L.k(L.k(La.g(c.h.f.L.g("1s/p,j&n"))));
            }
            m = this;
            a4 = (abstractButton = a2);
        }
        final String k;
        final String s = k = m.k(a4, SwingUtilities2.getFontMetrics(abstractButton, a), a2.getWidth(), a2.getHeight());
        final AbstractButton a5 = a2;
        final AbstractButton a6 = a2;
        final String a7 = a3;
        this.a();
        this.k(a, a6, a7, ru.excalibur.launcher.f.c.h.m.A);
        this.k(a, a5, ru.excalibur.launcher.f.c.h.m.l);
        if (s != null && !k.equals("")) {
            if ((a = (JComponent)a.getClientProperty(ru.excalibur.launcher.f.f.L.k(g.a(dC.F.k(c.f.h.m.k("sJvR")))))) != null) {
                ((View)a).paint(a, ru.excalibur.launcher.f.c.h.m.k);
                return;
            }
            this.k(a, a2, a3, ru.excalibur.launcher.f.c.h.m.k, k);
        }
    }
    
    public m() {
        final int h = 0;
        this.H = h;
    }
    
    private /* synthetic */ String k(final AbstractButton a, final FontMetrics a, final int a, final int a) {
        final Insets insets = a.getInsets();
        m.A.x = insets.left;
        m.A.y = insets.top;
        m.A.width = a - (insets.right + m.A.x);
        m.A.height = a - (insets.bottom + m.A.y);
        final Rectangle k = m.k;
        final Rectangle i = m.k;
        final Rectangle j = m.k;
        final Rectangle l = m.k;
        final int n = 0;
        l.height = n;
        j.width = n;
        i.y = n;
        k.x = n;
        final Rectangle m = ru.excalibur.launcher.f.c.h.m.l;
        final Rectangle l2 = ru.excalibur.launcher.f.c.h.m.l;
        final Rectangle l3 = ru.excalibur.launcher.f.c.h.m.l;
        final Rectangle l4 = ru.excalibur.launcher.f.c.h.m.l;
        final int n2 = 0;
        l4.height = n2;
        l3.width = n2;
        l2.y = n2;
        m.x = n2;
        return SwingUtilities.layoutCompoundLabel(a, a, a.getText(), this.a(a).get(c.k.L.k(g.a(La.g(c.h.f.L.g("rVt[5Q~Sz@wA5[tGvTw"))))).k(), a.getVerticalAlignment(), a.getHorizontalAlignment(), a.getVerticalTextPosition(), a.getHorizontalTextPosition(), ru.excalibur.launcher.f.c.h.m.A, ru.excalibur.launcher.f.c.h.m.l, ru.excalibur.launcher.f.c.h.m.k, (a.getText() == null) ? 0 : a.getIconTextGap());
    }
    
    protected BasicButtonListener k(final AbstractButton a) {
        return new BasicButtonListener(a);
    }
}
