// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.h.f;

import javax.swing.JPanel;
import java.awt.Component;
import ru.excalibur.launcher.f.f.f.G;
import ru.excalibur.launcher.f.f.f.K;
import ru.excalibur.launcher.f.f.f.I;
import c.h.E;
import ru.excalibur.launcher.f.p.a;
import c.f.TA;
import javax.swing.JLabel;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.Insets;
import c.h.f;
import c.p.c.b;
import javax.swing.JButton;
import ru.excalibur.launcher.f.c.A;
import java.awt.Dimension;
import ru.excalibur.launcher.f.f.i;
import c.f.h.m;
import ru.excalibur.launcher.p.g;
import ru.excalibur.launcher.f.c.p.J;
import javax.swing.JComponent;

public class B extends L
{
    public b a() {
        return (b)super.b();
    }
    
    @Override
    protected b k() {
        final J i;
        final J j = i = new J() {
            public b a() {
                this.k().k(A.k(ru.excalibur.launcher.f.f.B.k(ru.excalibur.launcher.f.f.L.k(ru.excalibur.launcher.f.f.i.k(m.b(g.a("TOQJ_A\u001fDDH\u001eG@V\u001eKYHYKY\\U\b@HW"))))), ru.excalibur.launcher.j.L.k(new Dimension(28, 28)), ru.excalibur.launcher.f.d.f.B.A));
                return this;
            }
            
            public b k() {
                this.k().k(A.k(ru.excalibur.launcher.f.f.B.k(f.g(c.p.c.b.g(c.k.i.a(c.p.c.J.a("RJWOYD\u0019ABM\u0018BFS\u0018@ZLEF\u0018SXD"))))), ru.excalibur.launcher.j.L.k(new Dimension(28, 28)), ru.excalibur.launcher.f.d.f.B.H));
                return this;
            }
        };
        final JLabel k = j.k();
        final int n = 5;
        final int n2 = 0;
        final int n3 = 0;
        k.setBorder(new EmptyBorder(ru.excalibur.launcher.j.L.k(new Insets(n, n3, n2, n3))));
        final J l = i;
        j.setMinimumSize(new Dimension(ru.excalibur.launcher.j.L.k(50), ru.excalibur.launcher.j.L.k(46)));
        j.setPreferredSize(l.getMinimumSize());
        return j;
    }
    
    public B(String a) {
        final boolean a2 = true;
        this.k(a2);
        this.a().k().setText(a);
        final int n = 100;
        final int n2 = 130;
        a = (String)ru.excalibur.launcher.j.L.k(new Insets(n2, n, n2, 100));
        final int n3 = 48;
        final int n4 = 56;
        final Insets k = ru.excalibur.launcher.j.L.k(new Insets(n4, n3, n4, 48));
        final String s = a;
        final int n5 = ((Insets)s).left + ((Insets)s).right;
        final String s2 = a;
        this.setMinimumSize(new Dimension(n5, ((Insets)s2).top + ((Insets)s2).bottom));
        this.setBorder(new EmptyBorder(k));
        this.k().k(ru.excalibur.launcher.f.f.B.k(E.g(a.k(TA.o.k(m.k("\u0015d\u0010a\u001ej^z\u0018c\u0015b\u0006#\u0015h\u0017l\u0004a\u0005#\u0001c\u0016")))))).a(new I().k(ru.excalibur.launcher.j.L.k(new Dimension(550, 450)))).a(new G().k((Insets)a).k(this));
    }
    
    @Override
    protected JPanel a() {
        final JPanel panel = new JPanel();
        panel.setOpaque(false);
        return panel;
    }
    
    public JPanel k() {
        return (JPanel)super.g();
    }
}
