// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.Z;
import c.f.c.M;
import java.util.Iterator;
import c.f;
import java.util.HashMap;
import ru.excalibur.launcher.f.d.f.g;
import c.p.i;
import c.f.aa;
import java.util.Map;

public class d extends I
{
    private d B;
    private boolean a;
    private I k;
    private I A;
    private Map H;
    
    private /* synthetic */ boolean k(d a) {
        d d = a;
        while (d != null) {
            if (a == this) {
                return true;
            }
            d = (a = a.B);
        }
        return false;
    }
    
    private /* synthetic */ void a() {
        d d2;
        d d = d2 = this.B;
        while (d != null) {
            final d d3 = d2;
            d3.H = this.H;
            d3.A = this.A;
            d = (d2 = d3.B);
        }
    }
    
    @Override
    public int k() {
        return 1;
    }
    
    @Override
    public boolean k(final I a) {
        throw new UnsupportedOperationException(c.p.c.i.k(ru.excalibur.launcher.f.d.f.g.a(i.g(aa.D(",j\u0016%\u000bh\u0012i\u0007h\u0007k\u0016`\u0006")))));
    }
    
    public d(final Map a) {
        this(a, null);
    }
    
    private /* synthetic */ Map k(d a, I a) {
        a = (d)this.k(a);
        a = (I)this.k(a.k(), (Map)null);
        return this.k((Map)a, (Map)a);
    }
    
    private /* synthetic */ Map k(d a) {
        final HashMap a2 = new HashMap();
        Object o = a = (d)a.H.values().iterator();
        while (((Iterator)o).hasNext()) {
            final f a3 = ((Iterator<f>)a).next();
            o = a;
            a2.put(a3.k(), a3);
            this.k(a3, a2);
        }
        return a2;
    }
    
    @Override
    public I a(final I a) {
        if (this == a) {
            return this;
        }
        if (a == d.C) {
            return this;
        }
        if (a == d.e) {
            return d.e;
        }
        if (a == null) {
            return this;
        }
        if (this.k != null) {
            return this.k.a(a);
        }
        final I a2;
        if (this.A != null && (!(a2 = this.A.a(a)).equals(this.A) || a2.k())) {
            this.A = (I.H.equals(a2) ? null : a2);
            this.a = true;
        }
        Map map2 = null;
        Map map = null;
        Label_0183: {
            if (a instanceof d) {
                final d b;
                if ((b = (d)a).k != null) {
                    map = (map2 = this.k(this, b.k));
                    break Label_0183;
                }
                map2 = this.k(b, this);
                if (!this.k(b)) {
                    map = map2;
                    this.B = b;
                    break Label_0183;
                }
            }
            else {
                map2 = this.k(this, a);
            }
            map = map2;
        }
        if (map.size() > 1 || (map2.size() == 1 && this.A != null)) {
            d d;
            Map h;
            if (map2.size() != this.H.size()) {
                d = this;
                this.a = true;
                h = map2;
            }
            else {
                if (!this.a) {
                    final Iterator iterator = map2.keySet().iterator();
                Label_0265:
                    while (true) {
                        Iterator iterator2 = iterator;
                        while (iterator2.hasNext()) {
                            if (this.H.containsKey(iterator.next())) {
                                continue Label_0265;
                            }
                            iterator2 = iterator;
                            this.a = true;
                        }
                        break;
                    }
                }
                d = this;
                h = map2;
            }
            d.H = h;
            this.a();
            return this;
        }
        d d2;
        if (map2.size() == 1) {
            this.k = I.k(map2.values().iterator().next());
            d2 = this;
        }
        else if (this.A != null) {
            this.k = this.A;
            d2 = this;
        }
        else {
            this.k = d.H;
            d2 = this;
        }
        d2.k();
        return this.k;
    }
    
    @Override
    public boolean b() {
        return false;
    }
    
    @Override
    public I k() {
        return null;
    }
    
    @Override
    public String toString() {
        if (this.k != null) {
            return this.k.toString();
        }
        final StringBuffer sb = new StringBuffer(aa.k(ru.excalibur.launcher.f.d.f.g.a(Z.b(c.f.c.M.a("e")))));
        final Iterator iterator2;
        Iterator iterator = iterator2 = this.H.keySet().iterator();
        while (iterator.hasNext()) {
            sb.append((iterator = iterator2).next());
            sb.append(c.p.c.i.k(ru.excalibur.launcher.p.i.g(i.g(aa.D("-J")))));
        }
        final StringBuffer sb2 = sb;
        sb2.setLength(sb2.length() - 2);
        if (this.A != null) {
            sb.append(aa.k(ru.excalibur.launcher.f.d.f.g.a(Z.b(c.f.c.M.a("2M4"))))).append(this.A.toString());
        }
        final StringBuffer sb3 = sb;
        sb3.append(c.p.c.i.k(ru.excalibur.launcher.p.i.g(i.g(aa.D("\u0017")))));
        return sb3.toString();
    }
    
    @Override
    public boolean equals(Object a) {
        if (!(a instanceof d)) {
            return false;
        }
        a = a;
        if (this.k != null) {
            return this.k.equals(((d)a).k);
        }
        return ((d)a).k == null && this.H.keySet().equals(((d)a).H.keySet());
    }
    
    private /* synthetic */ void k() {
        d d2;
        d d = d2 = this.B;
        while (d != null) {
            final d d3 = d2;
            d3.k = this.k;
            d = (d2 = d3.B);
        }
    }
    
    private /* synthetic */ Map k(d a, d a) {
        a = (d)this.k(a);
        a = (d)this.k(a);
        return this.k((Map)a, (Map)a);
    }
    
    @Override
    public f k() {
        if (this.k != null) {
            return this.k.k();
        }
        return I.H.k();
    }
    
    @Override
    boolean k() {
        final boolean a = this.a;
        this.a = false;
        return a;
    }
    
    public boolean a(I a) {
        if (this.k != null) {
            return a.k(this.k);
        }
        if (I.H.equals(a)) {
            return true;
        }
        if (this.A != null && !a.k(this.A)) {
            this.A = null;
        }
        if (((Map)(a = (I)this.k(this, a))).size() == 1 && this.A == null) {
            this.k = I.k(((Map<K, f>)a).values().iterator().next());
            final boolean b = true;
            this.k();
            return b;
        }
        if (((Map)a).size() >= 1) {
            final boolean b2 = true;
            this.H = (Map)a;
            this.a();
            return b2;
        }
        if (this.A != null) {
            final boolean b3 = true;
            this.k = this.A;
            this.k();
            return b3;
        }
        return false;
    }
    
    @Override
    public boolean g() {
        return true;
    }
    
    public d(final Map a, final I a) {
        final boolean a2 = false;
        super(null);
        this.a = a2;
        this.H = a;
        this.A = a;
    }
}
