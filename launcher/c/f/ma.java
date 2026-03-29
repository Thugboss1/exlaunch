// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

final class ma
{
    static final int G = 128;
    static final int J = 8;
    private g[][] l;
    private int A;
    static final int H = 7;
    
    public int a() {
        return this.A;
    }
    
    public int k() {
        return this.l.length * 128;
    }
    
    public void k(final g a) {
        final int n = this.A >> 7;
        final int n2 = this.A & 0x7F;
        final int length = this.l.length;
        if (n >= length) {
            final g[][] l = new g[length + 8][];
            final g[][] i = this.l;
            final g[][] array = l;
            final int n3 = 0;
            System.arraycopy(i, n3, array, n3, length);
            this.l = l;
        }
        if (this.l[n] == null) {
            this.l[n] = new g[128];
        }
        this.l[n][n2] = a;
        ++this.A;
    }
    
    public ma() {
        final int n = 8;
        this.l = new g[n][];
        this.A = 0;
    }
    
    public g k(final int a) {
        if (a < 0 || this.A <= a) {
            return null;
        }
        return this.l[a >> 7][a & 0x7F];
    }
    
    public ma(final int a) {
        this.l = new g[(a >> 7 & 0xFFFFFFF8) + 8][];
        this.A = 0;
    }
}
