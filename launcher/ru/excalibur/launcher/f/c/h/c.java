// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import ru.excalibur.launcher.f.f.f.K;
import c.p.c.l;
import c.f.h.J;
import javax.swing.Icon;
import java.awt.Component;
import javax.swing.JList;
import java.awt.Container;
import java.awt.Color;
import java.awt.Rectangle;
import javax.swing.ListCellRenderer;
import javax.swing.JLabel;

public class c extends JLabel implements ListCellRenderer
{
    @Override
    public void firePropertyChange(final String a, final char a, final char a) {
    }
    
    @Override
    public void validate() {
    }
    
    @Override
    public void firePropertyChange(final String a, final float a, final float a) {
    }
    
    @Override
    public void repaint() {
    }
    
    @Override
    public void firePropertyChange(final String a, final double a, final double a) {
    }
    
    @Override
    public void firePropertyChange(final String a, final int a, final int a) {
    }
    
    @Override
    public void repaint(final Rectangle a) {
    }
    
    @Override
    public void firePropertyChange(final String a, final short a, final short a) {
    }
    
    @Override
    public boolean isOpaque() {
        final Color background = this.getBackground();
        Container container;
        if ((container = this.getParent()) != null) {
            container = container.getParent();
        }
        return (background == null || container == null || !background.equals(container.getBackground()) || !container.isOpaque()) && super.isOpaque();
    }
    
    @Override
    public void invalidate() {
    }
    
    @Override
    public void firePropertyChange(final String a, final boolean a, final boolean a) {
    }
    
    @Override
    public void repaint(final long a, final int a, final int a, final int a, final int a) {
    }
    
    @Override
    public void firePropertyChange(final String a, final byte a, final byte a) {
    }
    
    @Override
    public Component getListCellRendererComponent(final JList a, final Object a, final int a, final boolean a, final boolean a) {
        this.setComponentOrientation(a.getComponentOrientation());
        Object o;
        if (a) {
            o = a;
            this.setBackground(a.getSelectionBackground());
            this.setForeground(a.getSelectionForeground());
        }
        else {
            this.setBackground(a.getBackground());
            this.setForeground(a.getForeground());
            o = a;
        }
        c c;
        JList list;
        if (o instanceof Icon) {
            this.setIcon((Icon)a);
            c = this;
            this.setText("");
            list = a;
        }
        else {
            this.setIcon(null);
            this.setText((a == null) ? "" : a.toString());
            c = this;
            list = a;
        }
        c.setEnabled(list.isEnabled());
        this.setFont(a.getFont());
        return this;
    }
    
    @Override
    public void firePropertyChange(final String a, final long a, final long a) {
    }
    
    @Override
    public void revalidate() {
    }
    
    public c() {
        final boolean opaque = true;
        this.setOpaque(opaque);
    }
    
    @Override
    protected void firePropertyChange(final String a, final Object a, final Object a) {
        if (a == "text" || ((a == "font" || a == "foreground") && a != a && this.getClientProperty(K.g(l.a(a.L.k(J.b(" }%e"))))) != null)) {
            super.firePropertyChange(a, a, a);
        }
    }
}
