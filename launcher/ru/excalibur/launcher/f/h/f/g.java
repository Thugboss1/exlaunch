// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.h.f;

import java.awt.Component;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import c.f.Ja;
import c.f.K;
import c.f.dC;
import java.awt.Cursor;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import ru.excalibur.launcher.j.L;
import java.awt.Insets;
import javax.swing.text.AttributeSet;
import javax.swing.text.MutableAttributeSet;
import javax.swing.text.StyleConstants;
import javax.swing.text.SimpleAttributeSet;
import ru.excalibur.launcher.d.I;
import c.f.La;
import c.ea;
import java.awt.Container;
import ru.excalibur.launcher.f.c.t;
import ru.excalibur.launcher.k.l;
import c.k.i;
import c.M;
import java.awt.Window;
import javax.swing.JFrame;
import javax.swing.JTextPane;
import javax.swing.JPanel;

public class g extends B
{
    protected JPanel A;
    protected JTextPane H;
    
    @Override
    public JPanel g() {
        return this.A;
    }
    
    public static Window a(final Object a, JFrame a, final String a) {
        final t k;
        a = (JFrame)(k = t.k(a, new J(a) {}));
        t.k(a, k);
        return k;
    }
    
    public static Window k(final Object a, JFrame a, final String a) {
        final t k;
        a = (JFrame)(k = t.k(a, new J(a) {}));
        t.k(a, k);
        return k;
    }
    
    public JTextPane k() {
        return this.H;
    }
    
    public g(String a, final String a) {
        super(a);
        this.H = new JTextPane();
        StyleConstants.setAlignment((MutableAttributeSet)(a = (String)new SimpleAttributeSet()), 1);
        this.H.setParagraphAttributes((AttributeSet)a, false);
        final JTextPane h = this.H;
        final int n = 30;
        final int n2 = 10;
        final int n3 = 50;
        h.setBorder(new EmptyBorder(ru.excalibur.launcher.j.L.k(new Insets(n, n3, n2, n3))));
        this.H.setEditable(false);
        this.H.setCursor(null);
        this.H.setFocusable(false);
        this.H.setFont(ru.excalibur.launcher.j.L.k(ru.excalibur.launcher.f.k.i.H, ru.excalibur.launcher.f.k.B.J, ru.excalibur.launcher.f.k.g.G));
        this.H.setOpaque(false);
        this.H.setText(a.replaceAll(c.f.K.k(c.d.i.g(dC.oc.k(ru.excalibur.launcher.f.f.i.g("V[d")))), Ja.k(ru.excalibur.launcher.f.d.f.g.a(ru.excalibur.launcher.f.c.c.L.a(c.f.f.B.i.k("7"))))));
        this.k().setLayout(new BorderLayout());
        this.k().add(this.H, c.f.K.k(c.d.i.g(dC.oc.k(ru.excalibur.launcher.f.f.i.g("Doi~bx")))));
        (this.A = new JPanel(new BorderLayout())).setOpaque(false);
        this.k().add(this.A, Ja.k(ru.excalibur.launcher.f.d.f.g.a(ru.excalibur.launcher.f.c.c.L.a(c.f.f.B.i.k("nNHUU")))));
    }
}
