// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

class Hc implements Cloneable
{
    private byte[] A;
    private int H;
    
    public int k(final int a) {
        if (a < 0 || this.H <= a) {
            throw new ArrayIndexOutOfBoundsException(a);
        }
        return this.A[a];
    }
    
    public Hc() {
        final int h = 0;
        final int n = 64;
        this.A = new byte[n];
        this.H = h;
    }
    
    public void k(final int a, final int a, final int a, final int a) {
        this.a(4);
        this.A[this.H - 4] = (byte)a;
        this.A[this.H - 3] = (byte)a;
        this.A[this.H - 2] = (byte)a;
        this.A[this.H - 1] = (byte)a;
    }
    
    public void a(final int a, final int a) {
        if (a < 0 || this.H <= a) {
            throw new ArrayIndexOutOfBoundsException(a);
        }
        this.A[a] = (byte)a;
    }
    
    public Object clone() throws CloneNotSupportedException {
        final Hc hc;
        (hc = (Hc)super.clone()).A = this.A.clone();
        return hc;
    }
    
    public void a(final int a) {
        if (this.H + a > this.A.length) {
            int n;
            if ((n = this.H << 1) < this.H + a) {
                n = this.H + a;
            }
            final byte[] a2 = new byte[n];
            final byte[] a3 = this.A;
            final byte[] array = a2;
            final int n2 = 0;
            System.arraycopy(a3, n2, array, n2, this.H);
            this.A = a2;
        }
        this.H += a;
    }
    
    public void k(final int a) {
        this.a(1);
        this.A[this.H - 1] = (byte)a;
    }
    
    public final byte[] k() {
        final byte[] array = new byte[this.H];
        final byte[] a = this.A;
        final byte[] array2 = array;
        final int n = 0;
        System.arraycopy(a, n, array2, n, this.H);
        return array;
    }
    
    public void k(final int a, final int a) {
        this.a(2);
        this.A[this.H - 2] = (byte)a;
        this.A[this.H - 1] = (byte)a;
    }
    
    public final int k() {
        return this.H;
    }
}
