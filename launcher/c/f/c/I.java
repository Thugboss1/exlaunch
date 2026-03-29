// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import c.f.la;
import java.io.OutputStream;
import java.io.IOException;

public class I extends M
{
    public void I(final int a, final int a) throws IOException {
        this.A.write(a);
        this.A.write(a);
    }
    
    public void B(final int a) throws IOException {
        this.A.write(23);
        this.I(a);
    }
    
    public void H(final int a) throws IOException {
        this.A.write(66);
        this.I(a);
    }
    
    @Override
    public void k(final int a) throws IOException {
        super.k(a);
    }
    
    public void E(final int a) throws IOException {
        this.A.write(22);
        this.A.write(a);
    }
    
    public void g(final int a, final int a, final int a) throws IOException {
        this.A.write(a);
        this.I(a);
        this.A.write(a);
    }
    
    public void l(final int a, final int a) throws IOException {
        this.A.write(a);
        this.A.write(a);
    }
    
    public I(final OutputStream a, final la a) {
        super(a, a);
    }
    
    public void C(final int a, final int a) throws IOException {
        this.A.write(a);
        this.I(a);
    }
    
    public void a(final int a, final int a, final int a) throws IOException {
        this.I(a);
        this.I(a);
        this.I(a);
    }
    
    public void d(final int a) throws IOException {
        this.A.write(a);
    }
    
    public void k(final int a, final int a, final int a) throws IOException {
        this.A.write(a);
        this.A.write(a);
        this.A.write(a);
    }
    
    public void b(final int a, final int a) throws IOException {
        this.A.write(a);
        this.I(a);
    }
    
    public void G(final int a) throws IOException {
        this.A.write(a);
    }
    
    public void D(final int a) throws IOException {
        this.A.write(16);
        this.I(a);
    }
}
