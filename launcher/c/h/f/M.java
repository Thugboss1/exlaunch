// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

public class M extends B
{
    protected int A;
    protected double H;
    
    public M(final double a, final int a) {
        this.H = a;
        this.A = a;
    }
    
    private static /* synthetic */ M k(final int a, final double a, final double a, final int a) {
        double a2 = 0.0;
        switch (a) {
            case 43: {
                a2 = a + a;
                break;
            }
            case 45: {
                a2 = a - a;
                break;
            }
            case 42: {
                a2 = a * a;
                break;
            }
            case 47: {
                a2 = a / a;
                break;
            }
            case 37: {
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                a2 = a % a;
                break;
            }
            default: {
                return null;
            }
        }
        return new M(a2, a);
    }
    
    public int k() {
        return this.A;
    }
    
    private /* synthetic */ M k(final int a, final C a) {
        return k(a, this.H, (double)a.H, this.A);
    }
    
    @Override
    public String toString() {
        return Double.toString(this.H);
    }
    
    public B k(final int a, final B a) {
        if (a instanceof C) {
            return this.k(a, (C)a);
        }
        if (a instanceof M) {
            return this.k(a, (M)a);
        }
        return null;
    }
    
    private /* synthetic */ M k(final int a, final M a) {
        int a2;
        int a3;
        M m;
        if (this.A == 405 || a.A == 405) {
            a2 = 405;
            a3 = a;
            m = this;
        }
        else {
            a2 = 404;
            a3 = a;
            m = this;
        }
        return k(a3, m.H, a.H, a2);
    }
    
    public double k() {
        return this.H;
    }
    
    @Override
    public void k(final L a) throws c.h.M {
        a.k(this);
    }
    
    public void k(final double a) {
        this.H = a;
    }
}
