// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import c.Da;
import c.f.Sa;
import c.y;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;
import c.f.aa;
import c.ca;
import c.h.f.L;
import c.f.dC;
import c.f;
import c.f.la;
import java.util.LinkedHashMap;

public class K
{
    LinkedHashMap l;
    int A;
    la H;
    
    public static String g(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (3 << 2 ^ 0x1);
        final int n3 = 0x2 ^ 0x5;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n4;
            final char c = (char)(a.charAt(n7) ^ n6);
            --n4;
            array3[n7] = c;
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n4;
            final char char1 = a.charAt(n8);
            final char c2 = (char)n5;
            --n4;
            array4[n8] = (char)(char1 ^ c2);
            i = n4;
        }
        return new String(array2);
    }
    
    @Override
    public boolean equals(Object a) {
        if (a == this) {
            return true;
        }
        if (a == null || !(a instanceof K)) {
            return false;
        }
        a = a;
        if (!this.k().equals(((K)a).k())) {
            return false;
        }
        a = ((K)a).l;
        if (this.l == a) {
            return true;
        }
        if (this.l == null) {
            return a == null;
        }
        return a != null && this.l.equals(a);
    }
    
    public static B k(final la a, final f a) throws ca {
        if (a == f.f) {
            return new l(a);
        }
        if (a == f.A) {
            return new J(a);
        }
        if (a == f.a) {
            return new j(a);
        }
        if (a == f.H) {
            return new G(a);
        }
        if (a == f.h) {
            return new i(a);
        }
        if (a == f.k) {
            return new c.f.c.f(a);
        }
        if (a == f.l) {
            return new C(a);
        }
        if (a == f.G) {
            return new g(a);
        }
        if (a.k().equals(L.a(c.k.g.g(dC.Ga.k(c.f.f.B.g("{ygy?tpvv6Rtpkb")))))) {
            return new h(a);
        }
        if (a.k().equals("java.lang.String")) {
            return new a(a);
        }
        if (a.g()) {
            return new H(k(a, a.k()), a);
        }
        if (a.C()) {
            return new c(new K(a, a), a);
        }
        final b b = new b(a);
        b.k(a.k());
        return b;
    }
    
    public static String a(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x3;
        final int n3 = 5 << 3 ^ 0x4;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n4;
            final char c = (char)(a.charAt(n7) ^ n6);
            --n4;
            array3[n7] = c;
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n4;
            final char char1 = a.charAt(n8);
            final char c2 = (char)n5;
            --n4;
            array4[n8] = (char)(char1 ^ c2);
            i = n4;
        }
        return new String(array2);
    }
    
    public String k() {
        return aa.I(this.H.a(this.A));
    }
    
    public K(final la a, f a) throws ca {
        final f f = a;
        this(a.a(aa.G(f.k())), a);
        if (!f.C()) {
            throw new RuntimeException(ru.excalibur.launcher.f.f.f.K.g(c.k.g.g(dC.Ga.k(c.p.f.g.k("^\\}K1[\u007fFt@wSrWb\u0012p@t\u0012p^}]fWu\u0012w]c\u0012P\\\u007f]eSe[~\\1QcWpFx]\u007f\u001c")))));
        }
        if (((Da[])(Object)(a = (f)(Object)a.k())).length > 0) {
            this.l = new LinkedHashMap();
        }
        int n;
        int i = n = 0;
        f f2 = a;
        while (i < f2.length) {
            this.k(a[n++].a(), k(a, a[n].g()));
            i = n;
            f2 = a;
        }
    }
    
    public static String k(final String a) {
        final int n = 5 << 4 ^ 0x5;
        final int n2 = 4;
        final int n3 = n2 << n2 ^ 0x3;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n4;
            final char char1 = a.charAt(n6);
            --n4;
            array3[n6] = (char)(char1 ^ n5);
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n4--;
            array4[n7] = (char)(a.charAt(n7) ^ c);
            i = n4;
        }
        return new String(array2);
    }
    
    public void k(final String a, final B a) {
        final Object object2;
        final Object object = object2 = new Object() {
            B A;
            int H;
        };
        object2.H = this.H.a(a);
        object2.A = a;
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        this.l.put(a, object);
    }
    
    public Set k() {
        if (this.l == null) {
            return null;
        }
        return this.l.keySet();
    }
    
    public void k(final M a) throws IOException {
        final String a2 = this.H.a(this.A);
        if (this.l == null) {
            a.k(a2, 0);
            return;
        }
        a.k(a2, this.l.size());
        final Iterator iterator2;
        Iterator iterator = iterator2 = this.l.values().iterator();
        while (iterator.hasNext()) {
            final Object object = (m)iterator2.next();
            iterator = iterator2;
            final Object object2 = object;
            a.b(object2.H);
            object2.A.k(a);
        }
    }
    
    private /* synthetic */ void k(final m a) {
        final String a2 = this.H.a(a.H);
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        this.l.put(a2, a);
    }
    
    public Object k(final ClassLoader a, final y a) throws ClassNotFoundException, D {
        return c.f.c.A.k(a, B.k(a, this.k()), a, this);
    }
    
    public B k(String a) {
        if (this.l == null) {
            return null;
        }
        if ((a = (String)this.l.get(a)) == null) {
            return null;
        }
        return ((m)a).A;
    }
    
    public K(final int a, final la a) {
        final LinkedHashMap l = null;
        this.H = a;
        this.A = a;
        this.l = l;
    }
    
    public K(final String a, final la a) {
        this(a.a(aa.G(a)), a);
    }
    
    @Override
    public String toString() {
        final StringBuffer sb;
        (sb = new StringBuffer(L.a(Sa.g(c.p.c.b.b(c.f.f.B.g("\u0015")))))).append(this.k());
        if (this.l != null) {
            sb.append(ru.excalibur.launcher.f.f.f.K.g(c.k.g.g(dC.Ga.k(c.p.f.g.k("\u001a")))));
            final Iterator iterator = this.l.keySet().iterator();
        Label_0070:
            while (true) {
                Iterator iterator2 = iterator;
                while (iterator2.hasNext()) {
                    final String a = (String)iterator.next();
                    final Iterator iterator3 = iterator;
                    sb.append(a).append(L.a(Sa.g(c.p.c.b.b(c.f.f.B.g("h"))))).append(this.k(a));
                    if (!iterator3.hasNext()) {
                        continue Label_0070;
                    }
                    iterator2 = iterator;
                    sb.append(ru.excalibur.launcher.f.f.f.K.g(c.k.g.g(dC.Ga.k(c.p.f.g.k("=\u0012")))));
                }
                break;
            }
            sb.append(L.a(Sa.g(c.p.c.b.b(c.f.f.B.g("|")))));
        }
        return sb.toString();
    }
    
    public void k(final int a, final B a) {
        final Object a2 = new Object() {
            B A;
            int H;
        };
        a2.H = a;
        a2.A = a;
        this.k(a2);
    }
}
