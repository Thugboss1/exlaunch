// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.c;

import ru.excalibur.launcher.h.j;

public abstract class a extends g
{
    public static final j.L<a> l;
    public static final j.L<K> A;
    private K H;
    
    public void k(final K a) {
        if (a != null) {
            this.H = a;
        }
    }
    
    static {
        l = new B();
        A = new l();
    }
    
    public a() {
        this.H = K.A;
    }
    
    @Override
    public L k() {
        return this.k().k(this.k());
    }
    
    @Override
    public c k() {
        return c.k(this.k(), this);
    }
    
    protected abstract boolean k();
    
    public K k() {
        return this.H;
    }
}
