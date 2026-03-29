// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.f;

import java.awt.image.BufferedImage;
import c.h.f;
import ru.excalibur.launcher.f.c.h.a;
import ru.excalibur.launcher.f.f.i;
import c.h.m;
import c.g;
import c.h.D;

public class b extends K
{
    private L J;
    private float l;
    private l A;
    private float H;
    
    public float a() {
        return this.l;
    }
    
    @Override
    public boolean k() {
        return this.k() > 0.0f && this.a() > 0.0f;
    }
    
    public b k(final l a) {
        if (a == null) {
            throw new IllegalArgumentException(m.k(c.p.f.g.a(c.g.k(D.a("\u001dq\"~8v0?9p0zu")))));
        }
        if (a != this.A) {
            final Object j = null;
            this.A = a;
            this.J = j;
            this.k();
        }
        return this;
    }
    
    public b() {
        final Object j = null;
        final float h = 0.0f;
        final float l = 1.0f;
        this.l = l;
        this.H = h;
        this.A = b.l.H;
        this.J = j;
    }
    
    public l k() {
        return this.A;
    }
    
    public b a(final float a) {
        if (a < 0.0f) {
            throw new IllegalArgumentException(f.g(c.p.f.g.a(ru.excalibur.launcher.f.c.h.Lru.excalibur.launcher.f.c.h.a.L.k(i.g("k_TPNXF\u0011PPFXWB\u0002GC]WT\u0003")))));
        }
        if (a != this.H) {
            this.H = a;
            this.k();
        }
        return this;
    }
    
    public float k() {
        return this.H;
    }
    
    public b k(final float a) {
        if (a < 0.0f) {
            throw new IllegalArgumentException(m.k(c.f.c.K.k(ru.excalibur.launcher.f.c.h.Lru.excalibur.launcher.f.c.h.a.L.k(D.a("`i_fEnM'@sLuHs@hGt\tqHk\\b\b")))));
        }
        if (a != this.l) {
            this.l = a;
            this.k();
        }
        return this;
    }
    
    public BufferedImage k(final BufferedImage a) {
        if (this.J == null) {
            try {
                this.J = (L)this.k().k().newInstance();
                final b b = this;
                return b.J.k(a, this.l, this.H);
            }
            catch (final Exception ex) {
                ex.printStackTrace();
            }
        }
        final b b = this;
        return b.J.k(a, this.l, this.H);
    }
}
