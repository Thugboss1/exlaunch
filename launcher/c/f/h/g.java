// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import java.util.NoSuchElementException;

class g
{
    private c A;
    private c H;
    
    void k(int a) {
        a = (int)new Object(a, null) {
            private c A;
            private int H = a;
        };
        if (this.A != null) {
            this.A.A = (c)a;
        }
        this.A = (c)a;
        if (this.H == null) {
            this.H = (c)a;
        }
    }
    
    int k() {
        if (this.H == null) {
            throw new NoSuchElementException();
        }
        final int k = this.H.H;
        this.H = this.H.A;
        if (this.H == null) {
            this.A = null;
        }
        return k;
    }
    
    boolean k() {
        return this.H == null;
    }
}
