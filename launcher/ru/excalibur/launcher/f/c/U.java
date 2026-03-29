// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import java.util.Collection;
import java.util.Arrays;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultComboBoxModel;
import java.util.Vector;
import ru.excalibur.launcher.f.f.c.a;
import ru.excalibur.launcher.f.f.c.B;
import c.n;
import ru.excalibur.launcher.c.k;
import c.p.c.K;
import ru.excalibur.launcher.p.c;
import ru.excalibur.launcher.f.c.f.i;
import javax.swing.plaf.ComboBoxUI;
import ru.excalibur.launcher.f.c.h.g;
import ru.excalibur.launcher.f.c.f.L;
import java.awt.Color;
import javax.swing.JComboBox;

public class U<E> extends JComboBox<E>
{
    private Color J;
    private A l;
    private Color A;
    protected L<ru.excalibur.launcher.f.f.c.L> H;
    
    @Override
    public void updateUI() {
        this.setUI(new g());
    }
    
    protected L<ru.excalibur.launcher.f.f.c.L> a() {
        final i i = new i();
        final String a = c.a(ru.excalibur.launcher.p.g.b(ru.excalibur.launcher.f.p.i.g("\u001cG\u001dM\u0019T\u0011S\u0010B")));
        i.put(n.b(k.k(K.g(c.k.g.a("|(}\"y;q<p-0'q;s(r")))), B.k());
        final i j = i;
        j.put(c.p.i.k(c.a(ru.excalibur.launcher.p.g.b(ru.excalibur.launcher.f.p.i.g("s\u0001r\u000bv\u0012~\u0015\u007f\u0004?\u0004x\u0013p\u0002}\u0005u")))), B.k());
        final String b = n.b(a);
        final int a2 = 1;
        final int a3 = 2;
        final ru.excalibur.launcher.f.f.c.L[] a4 = new ru.excalibur.launcher.f.f.c.L[a3];
        a4[0] = (ru.excalibur.launcher.f.f.c.L)i.get(c.p.i.k(k.k(K.g(c.k.g.a("K6J<N%F\"G3\u00079F%D6E")))));
        a4[1] = (ru.excalibur.launcher.f.f.c.L)i.get(n.b(c.a(ru.excalibur.launcher.p.g.b(ru.excalibur.launcher.f.p.i.g("D\u001fE\u0015A\fI\u000bH\u001a\b\u001aO\rG\u001cJ\u001bB")))));
        j.put(b, new a(a3, a2, a4));
        return i;
    }
    
    public g k() {
        return (g)super.getUI();
    }
    
    public U(final Vector<E> a) {
        super(new DefaultComboBoxModel(a));
        this.J = Color.LIGHT_GRAY;
        this.A = Color.GRAY;
    }
    
    public void b(final Color a) {
        this.k().k().getList().setSelectionForeground(a);
    }
    
    public U(final E[] a) {
        super(new Vector(Arrays.asList(a)));
        this.J = Color.LIGHT_GRAY;
        this.A = Color.GRAY;
    }
    
    public U(final ComboBoxModel<E> a) {
        super(a);
        this.J = Color.LIGHT_GRAY;
        this.A = Color.GRAY;
    }
    
    public void g(final Color a) {
        this.A = a;
    }
    
    public void a(final Color a) {
        this.J = a;
    }
    
    public void k(final Color a) {
        this.k().k().getList().setSelectionBackground(a);
    }
    
    public Color a() {
        return this.A;
    }
    
    public Color k() {
        return this.J;
    }
    
    public L<ru.excalibur.launcher.f.f.c.L> k() {
        if (this.H == null) {
            this.H = this.a();
        }
        return this.H;
    }
    
    public A k() {
        if (this.l == null) {
            this.l = new A();
        }
        return this.l;
    }
}
