// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.h.M;

public class C extends B
{
    protected int A;
    protected long H;
    
    @Override
    public void k(final L a) throws M {
        a.k(this);
    }
    
    private /* synthetic */ c.h.f.M k(final int a, final c.h.f.M a) {
        final double n = (double)this.H;
        final double h = a.H;
        double a2 = 0.0;
        switch (a) {
            case 43: {
                a2 = n + h;
                break;
            }
            case 45: {
                a2 = n - h;
                break;
            }
            case 42: {
                a2 = n * h;
                break;
            }
            case 47: {
                a2 = n / h;
                break;
            }
            case 37: {
                final double n2 = n;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                a2 = n2 % h;
                break;
            }
            default: {
                return null;
            }
        }
        return new c.h.f.M(a2, a.A);
    }
    
    public C(final long a, final int a) {
        this.H = a;
        this.A = a;
    }
    
    public B k(final int a, final B a) {
        if (a instanceof C) {
            return this.k(a, (C)a);
        }
        if (a instanceof c.h.f.M) {
            return this.k(a, (c.h.f.M)a);
        }
        return null;
    }
    
    public int k() {
        return this.A;
    }
    
    public void k(final long a) {
        this.H = a;
    }
    
    public long k() {
        return this.H;
    }
    
    @Override
    public String toString() {
        return Long.toString(this.H);
    }
    
    private /* synthetic */ C k(final int a, final C a) {
        final int a2 = this.A;
        final int a3 = a.A;
        int a4;
        C c;
        if (a2 == 403 || a3 == 403) {
            a4 = 403;
            c = this;
        }
        else if (a2 == 401 && a3 == 401) {
            a4 = 401;
            c = this;
        }
        else {
            a4 = 402;
            c = this;
        }
        final long h = c.H;
        final long h2 = a.H;
        long a5 = 0L;
        switch (a) {
            case 43: {
                a5 = h + h2;
                break;
            }
            case 45: {
                a5 = h - h2;
                break;
            }
            case 42: {
                a5 = h * h2;
                break;
            }
            case 47: {
                a5 = h / h2;
                break;
            }
            case 37: {
                final long n = h;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                a5 = n % h2;
                break;
            }
            case 124: {
                a5 = (h | h2);
                break;
            }
            case 94: {
                a5 = (h ^ h2);
                break;
            }
            case 38: {
                a5 = (h & h2);
                break;
            }
            case 364: {
                a5 = this.H << (int)h2;
                a4 = a2;
                break;
            }
            case 366: {
                a5 = this.H >> (int)h2;
                a4 = a2;
                break;
            }
            case 370: {
                a5 = this.H >>> (int)h2;
                a4 = a2;
                break;
            }
            default: {
                return null;
            }
        }
        return new C(a5, a4);
    }
}
