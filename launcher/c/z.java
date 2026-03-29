// 
// Decompiled by Procyon v0.6.0
// 

package c;

final class z extends f
{
    private f[] A;
    protected y H;
    
    @Override
    public int k() {
        int n = 16;
        try {
            n |= (this.k().k() & 0x7);
            return n;
        }
        catch (final ca ca) {
            return n;
        }
    }
    
    @Override
    public Da[] a() {
        try {
            return this.g().a();
        }
        catch (final ca ca) {
            return super.a();
        }
    }
    
    z(final String a, final y a) {
        final f[] a2 = null;
        super(a);
        this.A = a2;
        this.H = a;
    }
    
    @Override
    public f[] k() throws ca {
        if (this.A == null) {
            final Class<?>[] interfaces = Object[].class.getInterfaces();
            this.A = new f[interfaces.length];
            int n;
            int i = n = 0;
            Class<?>[] array = interfaces;
            while (i < array.length) {
                final f[] a = this.A;
                final y h = this.H;
                final Class<?>[] array2 = interfaces;
                final int n2 = n++;
                a[n2] = h.b(array2[n2].getName());
                i = n;
                array = interfaces;
            }
        }
        return this.A;
    }
    
    @Override
    public Da k(final String a, final String a) throws ca {
        return this.g().k(a, a);
    }
    
    @Override
    public f g() throws ca {
        return this.H.b("java.lang.Object");
    }
    
    @Override
    public y k() {
        return this.H;
    }
    
    @Override
    public l[] a() {
        try {
            return this.g().a();
        }
        catch (final ca ca) {
            return super.a();
        }
    }
    
    @Override
    public boolean k(final f a) throws ca {
        if (super.k(a)) {
            return true;
        }
        if (a.k().equals("java.lang.Object")) {
            return true;
        }
        final f[] k = this.k();
        int n;
        int i = n = 0;
        f[] array = k;
        while (i < array.length) {
            if (k[n].k(a)) {
                return true;
            }
            i = ++n;
            array = k;
        }
        return a.g() && this.k().k(a.k());
    }
    
    @Override
    public f k() throws ca {
        final String k = this.k();
        final y h = this.H;
        final int n = 0;
        final String s = k;
        return h.b(s.substring(n, s.length() - 2));
    }
    
    @Override
    public boolean g() {
        return true;
    }
}
