// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.a;
import c.f.mb;
import c.ca;
import c.h.m;
import c.M;
import ru.excalibur.launcher.d.G;
import ru.excalibur.launcher.f.f.f.b;
import c.f.U;
import c.f;
import c.f.Ua;
import c.f.Ja;

public class i extends B
{
    private static String aB;
    private Ja WC;
    private int KB;
    
    protected i(final Ja a, final int a, final Ua a, final f a, final U a) {
        super(a.a(a), a, a, a);
        this.WC = a;
        this.KB = a;
    }
    
    @Override
    public String k() {
        return super.k();
    }
    
    @Override
    public f[] k() {
        return super.k();
    }
    
    @Override
    public void k(final String a) throws M {
        throw new RuntimeException(c.p.c.i.k(ru.excalibur.launcher.d.G.k(ru.excalibur.launcher.p.B.l.k(ru.excalibur.launcher.f.f.f.b.g.k("-\u00067I*\u00043\u0005&\u0004&\u00077\f'I:\f7")))));
    }
    
    @Override
    public int k() {
        return super.k();
    }
    
    public void a(String a) throws M {
        this.KB = true;
        this.k();
        final c.f.ca k = this.WC.k();
        final m m;
        final mb i = (m = new m(this.ab)).k();
        final c.f.ca ca = k;
        final mb mb = i;
        mb.f(1);
        mb.g(ca.b());
        try {
            final f a2 = this.a();
            final m j = m;
            final int l = j.k(a2, c.a.i.aB);
            j.k(a2, false);
            final mb mb2 = i;
            final mb mb3 = i;
            final int a3 = l;
            final m m2 = m;
            final String a4 = a;
            i.l(l);
            m2.k(a4);
            mb3.h(a3);
            a = (String)this.WC.a(this.KB);
            mb2.E(167);
            mb2.d((int)(a - this.WC.a() - i.b() + 1));
            final mb mb4 = i;
            this.V = i.g();
            this.aB = mb4.l();
            a = (String)this.WC.g(i.a());
            this.WC.a(i.k(), (int)a);
            this.WC.k(this.KB, (int)a);
        }
        catch (final ca a5) {
            throw new M(a5);
        }
        catch (final c.h.M a6) {
            throw new M(a6);
        }
    }
    
    public boolean g() {
        return this.WC.b(this.KB) == 0;
    }
    
    @Override
    public a k() {
        return super.k();
    }
    
    static {
        i.aB = "$1";
    }
    
    public f a() throws ca {
        final int b;
        if ((b = this.WC.b(this.KB)) == 0) {
            return null;
        }
        return this.ab.k().d(this.k().l(b));
    }
}
