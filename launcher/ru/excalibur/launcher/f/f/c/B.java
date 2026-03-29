// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.c;

import javax.swing.event.ChangeEvent;
import ru.excalibur.launcher.d.I;
import c.h.M;
import c.f.aa;
import c.h.m;
import ru.excalibur.launcher.p.g;
import c.a.H;
import ru.excalibur.launcher.Launcher;
import javax.swing.event.ChangeListener;
import java.awt.image.BufferedImage;
import ru.excalibur.launcher.f.f.f.K;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public final class B implements L
{
    private final List<i> J = new ArrayList<i>();
    private boolean l = l;
    private ru.excalibur.launcher.f.f.B A;
    private ru.excalibur.launcher.f.f.B H;
    
    @Override
    public boolean k() {
        return this.a() != null;
    }
    
    public static B a(final ru.excalibur.launcher.f.f.B a) {
        return k().k(a);
    }
    
    @Override
    public boolean a() {
        final Iterator<i> iterator = this.J.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().k().k()) {
                return true;
            }
        }
        return false;
    }
    
    public static B k() {
        return new B();
    }
    
    public static B k(final ru.excalibur.launcher.f.f.B a, K... a) {
        final B a2 = a(a);
        final int length = (a = a).length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final K a3;
            if ((a3 = a[n]) != null) {
                a2.a(a3);
            }
            i = ++n;
            n2 = length;
        }
        return a2;
    }
    
    @Override
    public ru.excalibur.launcher.f.f.B k() {
        if (this.k() && (this.A == null || !this.l)) {
            BufferedImage bufferedImage = this.a().k();
            boolean a = this.A == null;
            final Iterator<i> iterator2;
            Iterator<i> iterator = iterator2 = this.J.iterator();
            while (iterator.hasNext()) {
                final ChangeListener a2 = iterator2.next();
                a |= (a2.A == null);
                bufferedImage = a2.k(bufferedImage, a);
                iterator = iterator2;
            }
            final boolean l = true;
            this.A = ru.excalibur.launcher.f.f.B.k(bufferedImage);
            this.l = l;
        }
        return this.A;
    }
    
    @Override
    public <T extends K> T k(final Class<T> a) {
        K k = null;
        if (a != null) {
            try {
                this.a(k = a.newInstance());
                return (T)k;
            }
            catch (final Exception ex) {
                Launcher.k().warn(new StringBuilder().insert(0, aa.k(m.a(g.b(c.a.H.b("`7O:C2\u0006\"IvE$C7R3\u00068C!\u0006?H%R7H5CvI0\u00060O:R3Tv\u001a"))))).append(a).append(I.a(c.h.f.B.k(M.k(c.g.a("\u007f"))))).toString());
            }
        }
        return (T)k;
    }
    
    @Override
    public B a(final K a) {
        if (a != null) {
            final ChangeListener a2 = new ChangeListener(a) {
                private final K l = a;
                private BufferedImage A = a2;
                
                public BufferedImage k(final BufferedImage a, final boolean a) {
                    if (this.A == null || a) {
                        if (this.A != null) {
                            this.A = null;
                        }
                        this.A = this.l.a(a);
                    }
                    return this.A;
                }
                
                public void k() {
                    this.A = null;
                    B.this.l = false;
                }
                
                public K k() {
                    return this.l;
                }
                
                @Override
                public void stateChanged(final ChangeEvent a) {
                    this.k();
                }
            };
            a.k(a2);
            this.J.add(a2);
            this.l = false;
        }
        return this;
    }
    
    @Override
    public B k(final K a) {
        Label_0098: {
            if (a != null) {
                final Iterator<i> iterator = this.J.iterator();
                while (iterator.hasNext()) {
                    final ChangeListener a2;
                    if ((a2 = iterator.next()).k() == a) {
                        final Iterator<i> iterator2 = iterator;
                        a.a(a2);
                        iterator2.remove();
                    Label_0054:
                        while (true) {
                            Iterator<i> iterator3 = iterator;
                            while (iterator3.hasNext()) {
                                iterator.next().k();
                                if (!this.l) {
                                    continue Label_0054;
                                }
                                iterator3 = iterator;
                                this.l = false;
                            }
                            break Label_0098;
                        }
                    }
                }
            }
        }
        return this;
    }
    
    @Override
    public B k(final ru.excalibur.launcher.f.f.B a) {
        final ru.excalibur.launcher.f.f.B a2 = null;
        this.H = a;
        this.A = a2;
        return this;
    }
    
    @Override
    public ru.excalibur.launcher.f.f.B a() {
        return this.H;
    }
}
