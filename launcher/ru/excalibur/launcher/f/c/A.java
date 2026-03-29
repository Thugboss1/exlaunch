// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import ru.excalibur.launcher.f.f.c.a;
import ru.excalibur.launcher.f.f.f.K;
import java.awt.Component;
import ru.excalibur.launcher.f.f.f.I;
import ru.excalibur.launcher.f.d.f.g;
import c.p.f.l;
import c.f.Sa;
import c.h.M;
import c.f.h.f;
import c.Z;
import ru.excalibur.launcher.f.c.f.i;
import javax.swing.plaf.ButtonUI;
import java.awt.event.ActionListener;
import java.awt.Dimension;
import ru.excalibur.launcher.f.c.h.m;
import javax.swing.Icon;
import java.awt.Color;
import ru.excalibur.launcher.f.c.f.B;
import ru.excalibur.launcher.f.c.f.L;
import javax.swing.JButton;

public class A extends JButton
{
    protected L<B<Color>> A;
    protected L<ru.excalibur.launcher.f.f.c.L> H;
    
    @Override
    protected void init(final String a, final Icon a) {
        super.init(a, a);
        this.H = k();
        this.A = b();
    }
    
    public m k() {
        return (m)super.getUI();
    }
    
    public static A k(final ru.excalibur.launcher.f.f.B a, final Dimension a) {
        return k(a, a, null);
    }
    
    public A() {
    }
    
    public static A k(final String a, final ru.excalibur.launcher.f.f.B a, final Dimension a) {
        return k(a, a, a, null);
    }
    
    protected static L<B<Color>> b() {
        final i i;
        (i = new i()).put(f.a(c.h.m.a(Z.b(c.f.f.B.i.k("7\f+\u000e8\u000f")))), B.k(Color.BLACK));
        i.put(g.g(l.a(Sa.k(M.b("rjliosew")))), B.k());
        final i j = i;
        j.put(f.a(c.h.m.a(Z.b(c.f.f.B.i.k("\u0013+\u0006*\u0010<\u0007")))), B.k());
        i.put(g.g(l.a(Sa.k(M.b("dlsdbiea")))), B.k());
        return j;
    }
    
    @Override
    public void updateUI() {
        this.setUI(new m());
    }
    
    public L<B<Color>> g() {
        return this.A;
    }
    
    public static A k(final String a, final ru.excalibur.launcher.f.f.B a, final Dimension a, final ActionListener a) {
        final A a2;
        (a2 = new A(a)).a().get(f.a(c.h.m.a(Z.b(c.f.f.B.i.k(";\u0002:\b>\u00116\u00167\u0007"))))).k(a).a(new I().k(a2));
        if (a != null) {
            final A a3 = a2;
            a3.setSize(a);
            a3.setPreferredSize(a);
        }
        final A a4 = a2;
        a4.addActionListener(a);
        return a4;
    }
    
    public A(final String a) {
        super(a);
    }
    
    public L<ru.excalibur.launcher.f.f.c.L> a() {
        return this.H;
    }
    
    protected static L<ru.excalibur.launcher.f.f.c.L> k() {
        final i i = new i();
        final String a = c.h.m.a(Z.b(M.b("\u0005-\u0004'\u0000>\b9\t(")));
        i.put(f.a(l.a(Sa.k(c.f.f.B.i.k("eedo`vhqi`)jhvjek")))), ru.excalibur.launcher.f.f.c.B.k());
        final i j = i;
        j.put(g.g(c.h.m.a(Z.b(M.b("\u0003<\u00026\u0006/\u000e(\u000f9O/\u000e1\r2\u00178\u0013")))), ru.excalibur.launcher.f.f.c.B.k());
        i.put(f.a(l.a(Sa.k(c.f.f.B.i.k("ffglcukrjc*wvbwtac")))), ru.excalibur.launcher.f.f.c.B.k());
        i.put(g.g(c.h.m.a(Z.b(M.b("\u0003<\u00026\u0006/\u000e(\u000f9O9\b.\u0000?\r8\u0005")))), ru.excalibur.launcher.f.f.c.B.k());
        final String a2 = f.a(a);
        final int a3 = 1;
        final int a4 = 4;
        final ru.excalibur.launcher.f.f.c.L[] a5 = new ru.excalibur.launcher.f.f.c.L[a4];
        a5[0] = (ru.excalibur.launcher.f.f.c.L)i.get(g.g(l.a(Sa.k(c.f.f.B.i.k("H_IUMLEKDZ\u0004PELG_F")))));
        a5[1] = (ru.excalibur.launcher.f.f.c.L)i.get(f.a(c.h.m.a(Z.b(M.b(".\u0006/\f+\u0015#\u0012\"\u0003b\u0015#\u000b \b:\u0002>")))));
        a5[2] = (ru.excalibur.launcher.f.f.c.L)i.get(g.g(l.a(Sa.k(c.f.f.B.i.k("\\K]AYXQ_PN\u0010ZLOMY[N")))));
        a5[3] = (ru.excalibur.launcher.f.f.c.L)i.get(f.a(c.h.m.a(Z.b(M.b(".\u0006/\f+\u0015#\u0012\"\u0003b\u0003%\u0014-\u0005 \u0002(")))));
        j.put(a2, new a(a4, a3, a5));
        i.put(g.g(l.a(Sa.k(c.f.f.B.i.k("C]EP\u0004ZOXKKFJ\u0004PELG_F")))), ru.excalibur.launcher.f.f.c.B.k());
        i.put(f.a(c.h.m.a(Z.b(M.b("%\u0004#\tb\u0003)\u0001-\u0012 \u0013b\u0015#\u000b \b:\u0002>")))), ru.excalibur.launcher.f.f.c.B.k());
        i.put(g.g(l.a(Sa.k(c.f.f.B.i.k("WIQD\u0010N[L__R^\u0010ZLOMY[N")))), ru.excalibur.launcher.f.f.c.B.k());
        i.put(f.a(c.h.m.a(Z.b(M.b("%\u0004#\tb\u0003)\u0001-\u0012 \u0013b\u0003%\u0014-\u0005 \u0002(")))), ru.excalibur.launcher.f.f.c.B.k());
        final i k = i;
        final String g = ru.excalibur.launcher.f.d.f.g.g(l.a(Sa.k(c.f.f.B.i.k("WIQD\u0010N[L__R^"))));
        final int a6 = 1;
        final int a7 = 4;
        final ru.excalibur.launcher.f.f.c.L[] a8 = new ru.excalibur.launcher.f.f.c.L[a7];
        a8[0] = (ru.excalibur.launcher.f.f.c.L)i.get(f.a(c.h.m.a(Z.b(M.b("%\u0004#\tb\u0003)\u0001-\u0012 \u0013b\t#\u0015!\u0006 ")))));
        a8[1] = (ru.excalibur.launcher.f.f.c.L)i.get(ru.excalibur.launcher.f.d.f.g.g(l.a(Sa.k(c.f.f.B.i.k("C]EP\u0004ZOXKKFJ\u0004LERFQ\\[X")))));
        a8[2] = (ru.excalibur.launcher.f.f.c.L)i.get(f.a(c.h.m.a(Z.b(M.b("\u000e/\b\"I(\u0002*\u00069\u000b8I<\u0015)\u0014?\u0002(")))));
        a8[3] = (ru.excalibur.launcher.f.f.c.L)i.get(ru.excalibur.launcher.f.d.f.g.g(l.a(Sa.k(c.f.f.B.i.k("C]EP\u0004ZOXKKFJ\u0004ZCMK\\F[N")))));
        k.put(g, new a(a7, a6, a8));
        i.put(f.a(c.h.m.a(Z.b(M.b("\u000e/\b\"I?\u0002 \u0002/\u0013)\u0003b\t#\u0015!\u0006 ")))), ru.excalibur.launcher.f.f.c.B.k());
        i.put(ru.excalibur.launcher.f.d.f.g.g(l.a(Sa.k(c.f.f.B.i.k("WIQD\u0010Y[F[IJOZ\u0004LERFQ\\[X")))), ru.excalibur.launcher.f.f.c.B.k());
        i.put(f.a(c.h.m.a(Z.b(M.b("%\u0004#\tb\u0014)\u000b)\u00048\u0002(I<\u0015)\u0014?\u0002(")))), ru.excalibur.launcher.f.f.c.B.k());
        i.put(ru.excalibur.launcher.f.d.f.g.g(l.a(Sa.k(c.f.f.B.i.k("WIQD\u0010Y[F[IJOZ\u0004ZCMK\\F[N")))), ru.excalibur.launcher.f.f.c.B.k());
        final i l = i;
        final String a9 = f.a(c.h.m.a(Z.b(M.b("%\u0004#\tb\u0014)\u000b)\u00048\u0002("))));
        final int a10 = 1;
        final int a11 = 4;
        final ru.excalibur.launcher.f.f.c.L[] a12 = new ru.excalibur.launcher.f.f.c.L[a11];
        a12[0] = (ru.excalibur.launcher.f.f.c.L)i.get(ru.excalibur.launcher.f.d.f.g.g(c.p.f.l.a(Sa.k(c.f.f.B.i.k("WIQD\u0010Y[F[IJOZ\u0004PELG_F")))));
        a12[1] = (ru.excalibur.launcher.f.f.c.L)i.get(f.a(c.h.m.a(Z.b(M.b("\u000e/\b\"I?\u0002 \u0002/\u0013)\u0003b\u0015#\u000b \b:\u0002>")))));
        a12[2] = (ru.excalibur.launcher.f.f.c.L)i.get(ru.excalibur.launcher.f.d.f.g.g(c.p.f.l.a(Sa.k(c.f.f.B.i.k("C]EP\u0004MORO]^[N\u0010ZLOMY[N")))));
        a12[3] = (ru.excalibur.launcher.f.f.c.L)i.get(f.a(c.h.m.a(Z.b(M.b("\u000e/\b\"I?\u0002 \u0002/\u0013)\u0003b\u0003%\u0014-\u0005 \u0002(")))));
        l.put(a9, new a(a11, a10, a12));
        final i m = i;
        final String g2 = ru.excalibur.launcher.f.d.f.g.g(c.p.f.l.a(Sa.k(c.f.f.B.i.k("WIQD"))));
        final int a13 = 2;
        final int n = 2;
        final int a14 = 1;
        final ru.excalibur.launcher.f.f.c.L[] a15 = new ru.excalibur.launcher.f.f.c.L[n];
        a15[0] = (ru.excalibur.launcher.f.f.c.L)i.get(f.a(c.h.m.a(Z.b(M.b("\u000e/\b\"I(\u0002*\u00069\u000b8")))));
        a15[1] = (ru.excalibur.launcher.f.f.c.L)i.get(ru.excalibur.launcher.f.d.f.g.g(c.p.f.l.a(Sa.k(c.f.f.B.i.k("C]EP\u0004MORO]^[N")))));
        m.put(g2, new a(a14, a13, a15));
        return i;
    }
    
    public static A k(final ru.excalibur.launcher.f.f.B a, final Dimension a, final ActionListener a) {
        return k(null, a, a, a);
    }
}
