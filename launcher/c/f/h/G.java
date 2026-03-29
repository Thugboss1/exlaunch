// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import ru.excalibur.launcher.d.K;
import c.n;
import ru.excalibur.launcher.p.f.c;
import c.p.f.g;
import c.ca;
import c.y;
import c.f;

public class G extends I
{
    private d A;
    private int H;
    
    public G(final d a, final int a) {
        super(null);
        this.A = a;
        this.H = a;
    }
    
    @Override
    public I k() {
        if (this.H == 1) {
            return this.A;
        }
        return new G(this.A, this.H - 1);
    }
    
    @Override
    public boolean b() {
        return true;
    }
    
    @Override
    public boolean g() {
        return true;
    }
    
    @Override
    boolean k() {
        return this.A.k();
    }
    
    @Override
    public f k() {
        final f k;
        if ((k = this.A.k()) == null) {
            return null;
        }
        y y;
        if ((y = k.k()) == null) {
            y = c.y.k();
        }
        final String i = this.k(k.k(), this.H);
        try {
            return y.b(i);
        }
        catch (final ca ca) {
            throw new RuntimeException(ca);
        }
    }
    
    @Override
    public int a() {
        return this.H;
    }
    
    @Override
    public int k() {
        return 1;
    }
    
    public boolean a(I a) {
        if (I.k(a.k(), I.H.k())) {
            return true;
        }
        if (I.k(a.k(), I.D.k())) {
            return true;
        }
        if (I.k(a.k(), I.G.k())) {
            return true;
        }
        if (!a.b()) {
            return false;
        }
        final I k = this.k(a);
        if ((a = (I)a.a()) > this.H) {
            return false;
        }
        if (a < this.H) {
            return I.k(k.k(), I.H.k()) || I.k(k.k(), I.D.k()) || I.k(k.k(), I.G.k());
        }
        return this.A.a(k);
    }
    
    @Override
    public boolean equals(Object a) {
        if (!(a instanceof G)) {
            return false;
        }
        a = a;
        return this.A.equals(((G)a).A) && this.H == ((G)a).H;
    }
    
    @Override
    public boolean k(final I a) {
        throw new UnsupportedOperationException(ru.excalibur.launcher.d.K.b(n.g(c.k(c.p.f.g.k("Do~ cmzlomon~en")))));
    }
    
    @Override
    public String toString() {
        return this.k(this.A.toString(), this.H);
    }
}
