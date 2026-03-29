// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import javax.swing.JButton;
import javax.swing.plaf.basic.ComboPopup;
import java.awt.Component;
import javax.swing.ListCellRenderer;
import java.awt.Container;
import javax.swing.JPanel;
import javax.swing.UIManager;
import java.awt.image.ImageObserver;
import java.awt.Image;
import c.f.c;
import c.h.E;
import c.f.TA;
import ru.excalibur.launcher.f.p.a;
import ru.excalibur.launcher.k.f.B;
import c.f.c.M;
import ru.excalibur.launcher.f.c.U;
import ru.excalibur.launcher.f.f.c.L;
import javax.swing.JComponent;
import java.awt.Rectangle;
import java.awt.Graphics;
import javax.swing.plaf.basic.BasicComboBoxUI;

public class g extends BasicComboBoxUI
{
    @Override
    public void paintCurrentValueBackground(final Graphics a, final Rectangle a, final boolean a) {
    }
    
    @Override
    public void paint(final Graphics a, final JComponent a) {
        final ru.excalibur.launcher.f.c.f.L k;
        ru.excalibur.launcher.f.f.B b;
        if ((b = ((L)(k = ((U)a).k()).get(a.isEnabled() ? a.a(B.g(c.h.M.k(M.a("\u00126\u0013<\u0017%\u001f\"\u001e3^9\u001f%\u001d6\u001c")))) : c.a(ru.excalibur.launcher.j.B.a(E.a(TA.Ca.k("gmfgb~jykh+hl\u007fdniia")))))).k()) == null && !a.isEnabled()) {
            b = ((L)k.get(a.a(B.g(c.h.M.k(M.a("\u00126\u0013<\u0017%\u001f\"\u001e3^9\u001f%\u001d6\u001c")))))).k();
        }
        if (b != null) {
            a.drawImage(b.k(), 0, 0, a);
        }
        super.paint(a, a);
    }
    
    @Override
    public void paintCurrentValue(final Graphics a, final Rectangle a, boolean a) {
        final U u = (U)this.comboBox;
        final ListCellRenderer renderer = this.comboBox.getRenderer();
        Component listCellRendererComponent2;
        Component listCellRendererComponent;
        g g;
        if (a && !this.isPopupVisible(this.comboBox)) {
            listCellRendererComponent = (listCellRendererComponent2 = renderer.getListCellRendererComponent(this.listBox, this.comboBox.getSelectedItem(), -1, (boolean)(1 != 0), (boolean)(0 != 0)));
            g = this;
        }
        else {
            (listCellRendererComponent2 = (listCellRendererComponent = renderer.getListCellRendererComponent(this.listBox, this.comboBox.getSelectedItem(), -1, false, false))).setBackground(UIManager.getColor(c.a(ru.excalibur.launcher.j.B.a(E.a(TA.Ca.k("FchnjNjt+ndonkwcpba"))))));
            g = this;
        }
        listCellRendererComponent.setFont(g.comboBox.getFont());
        if (a && !this.isPopupVisible(this.comboBox)) {
            final Component component = listCellRendererComponent2;
            component.setForeground(this.listBox.getSelectionForeground());
            component.setBackground(this.listBox.getSelectionBackground());
        }
        else {
            final boolean enabled = this.comboBox.isEnabled();
            final Component component2 = listCellRendererComponent2;
            if (enabled) {
                component2.setForeground(this.comboBox.getForeground());
                listCellRendererComponent2.setBackground(this.comboBox.getBackground());
            }
            else {
                component2.setForeground(u.a());
                listCellRendererComponent2.setBackground(u.k());
            }
        }
        a = false;
        if (listCellRendererComponent2 instanceof JPanel) {
            a = true;
        }
        int x = a.x;
        int y = a.y;
        int width = a.width;
        int height = a.height;
        if (this.padding != null) {
            x = a.x + this.padding.left;
            y = a.y + this.padding.top;
            width = a.width - (this.padding.left + this.padding.right);
            height = a.height - (this.padding.top + this.padding.bottom);
        }
        this.currentValuePane.paintComponent(a, listCellRendererComponent2, this.comboBox, x, y, width, height, a);
    }
    
    @Override
    protected ListCellRenderer createRenderer() {
        return new ru.excalibur.launcher.f.c.h.c();
    }
    
    @Override
    public void installUI(final JComponent a) {
        final boolean opaque = false;
        super.installUI(a);
        a.setOpaque(opaque);
    }
    
    public ComboPopup k() {
        return this.popup;
    }
    
    @Override
    protected JButton createArrowButton() {
        return ((U)this.comboBox).k();
    }
}
