// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.c;

import ru.excalibur.launcher.f.f.f.K;
import ru.excalibur.launcher.f.f.B;

public class g implements L
{
    private final L[] H;
    
    public int k() {
        return this.H.length;
    }
    
    @Override
    public B k() {
        return null;
    }
    
    @Override
    public L a(final K a) {
        int a2;
        int i = a2 = 0;
        g g = this;
        while (i < g.k()) {
            this.k(a2).a(a);
            i = ++a2;
            g = this;
        }
        return this;
    }
    
    @Override
    public L k(final K a) {
        int a2;
        int i = a2 = 0;
        g g = this;
        while (i < g.k()) {
            this.k(a2).k(a);
            i = ++a2;
            g = this;
        }
        return this;
    }
    
    @Override
    public boolean a() {
        return true;
    }
    
    @Override
    public L k(final B a) {
        return this;
    }
    
    @Override
    public B a() {
        return null;
    }
    
    public L k(final int a) {
        return this.H[a];
    }
    
    @Override
    public boolean k() {
        return false;
    }
    
    public g(final L... a) {
        this.H = a;
    }
}
