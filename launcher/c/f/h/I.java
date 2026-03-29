// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.y;
import java.util.IdentityHashMap;
import java.util.HashMap;
import c.g;
import c.f.ka;
import c.M;
import c.f.S;
import c.p.h.B;
import c.p.c.b;
import c.p.c.K;
import c.f.aa;
import java.util.Iterator;
import c.ca;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Map;
import c.f;

public class I
{
    public static final I e;
    public static final I d;
    private final boolean j = a;
    public static final I g;
    public static final I C;
    public static final I L;
    public static final I h;
    public static final I M;
    public static final I f;
    public static final I E;
    public static final I K;
    public static final I D;
    public static final I B;
    public static final I a;
    private final f k = a;
    public static final I G;
    public static final I J;
    public static final I l;
    private static final Map A;
    public static final I H;
    
    I(final f a) {
        this(a, false);
    }
    
    public boolean b() {
        return this.k != null && this.k.g();
    }
    
    public boolean k(final I a2) {
        if (this == a2) {
            return true;
        }
        if ((a2 == I.C && this.g()) || (this == I.C && a2.g())) {
            return true;
        }
        if (a2 instanceof d) {
            return ((d)a2).a(this);
        }
        if (a2 instanceof G) {
            return ((G)a2).a(this);
        }
        if (this.k == null || this.k.k()) {
            return false;
        }
        try {
            return a2.k.k(this.k);
        }
        catch (final Exception a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    Map k(Map a, final Map a) {
        final Iterator iterator = a.keySet().iterator();
    Label_0012:
        while (true) {
            Iterator iterator2 = iterator;
            while (iterator2.hasNext()) {
                if (((Map)a).containsKey(iterator.next())) {
                    continue Label_0012;
                }
                (iterator2 = iterator).remove();
            }
            break;
        }
        final Iterator iterator3 = new ArrayList(a.values()).iterator();
        while (iterator3.hasNext()) {
            a = iterator3.next();
            try {
                a = ((f)a).k();
            }
            catch (final ca ca) {
                throw new RuntimeException(ca);
            }
            int n;
            int i = n = 0;
            f f = (f)a;
            while (i < f.length) {
                a.remove(a[n].k());
                i = ++n;
                f = (f)a;
            }
        }
        return a;
    }
    
    public int a() {
        if (!this.b()) {
            return 0;
        }
        String k;
        final String s;
        int n = (s = (k = this.k.k())).length() - 1;
        int n2 = 0;
        int n3 = n;
        while (k.charAt(n3) == ']') {
            n -= 2;
            k = s;
            n3 = n;
            ++n2;
        }
        return n2;
    }
    
    private /* synthetic */ I b(I a) {
        final I k = this.k(a);
        final I i = this.k(this);
        a = (I)a.a();
        final int a2 = this.a();
        if (a == a2) {
            final I a3;
            if ((a3 = i.a(k)) == I.e) {
                return I.H;
            }
            return this.k(a3, a2);
        }
        else {
            I a4;
            I j;
            if (a < a2) {
                a4 = k;
                j = a;
            }
            else {
                a4 = i;
                j = (I)a2;
            }
            if (k(I.D.k, a4.k) || k(I.G.k, a4.k)) {
                return this.k(a4, (int)j);
            }
            return this.k(I.H, (int)j);
        }
    }
    
    @Override
    public String toString() {
        if (this == I.e) {
            return c.p.h.B.k(b.g(c.p.c.K.g(aa.D("x\u001d}\u0007i"))));
        }
        if (this == I.C) {
            return c.g.g(ka.a(c.M.b(S.Ra.k("\u0000]\u001c]\u001cG"))));
        }
        if (this == I.l) {
            return c.p.h.B.k(b.g(c.p.c.K.g(aa.D("\u0000\u007f\u0006o\u0000tr{\u0016~\u0000\u007f\u0001i"))));
        }
        if (this == I.J) {
            return c.g.g(ka.a(c.M.b(S.Ra.k("G\u001aC"))));
        }
        if (this.k == null) {
            return c.p.h.B.k(b.g(c.p.c.K.g(aa.D("<O>V"))));
        }
        return this.k.k();
    }
    
    public static I k(final f a) {
        final I i;
        if ((i = I.A.get(a)) != null) {
            return i;
        }
        return new I(a);
    }
    
    public int k() {
        if (this.k == c.f.G || this.k == c.f.k || this == I.J) {
            return 2;
        }
        return 1;
    }
    
    private /* synthetic */ I g(final I a) throws ca {
        final f k;
        if ((k = k(this.k, a.k)).g() == null) {
            final Map i;
            if ((i = this.k(a)).size() == 1) {
                return new I(i.values().iterator().next());
            }
            if (i.size() > 1) {
                return new d(i);
            }
            return new I(k);
        }
        else {
            final Map j;
            if ((j = this.k(a, k)).size() > 0) {
                return new d(j, new I(k));
            }
            return new I(k);
        }
    }
    
    public I k() {
        if (this.k == null || !this.k.g()) {
            return null;
        }
        f k;
        try {
            k = this.k.k();
        }
        catch (final ca ca) {
            throw new RuntimeException(ca);
        }
        final I i;
        if ((i = I.A.get(k)) != null) {
            return i;
        }
        return new I(k);
    }
    
    public boolean g() {
        return !this.j && (this.k == null || !this.k.k());
    }
    
    Map a(f a, Map a) {
        if (a == null) {
            a = new HashMap();
        }
        if (a.C()) {
            a.put(a.k(), a);
        }
        try {
            a = (f)(Object)a.k();
        }
        catch (final ca ca) {
            throw new RuntimeException(ca);
        }
        int n;
        int i = n = 0;
        f f = a;
        while (i < f.length) {
            final f a2 = a[n++];
            i = n;
            a.put(a2.k(), a2);
            this.a(a2, a);
            f = a;
        }
        return a;
    }
    
    static {
        A = new IdentityHashMap();
        K = new I(c.f.G);
        E = new I(c.f.f);
        B = new I(c.f.k);
        g = new I(c.f.a);
        M = new I(c.f.A);
        a = new I(c.f.H);
        L = new I(c.f.h);
        h = new I(c.f.l);
        f = new I(c.f.J);
        C = new I(null);
        l = new I(null, true);
        J = new I(null, true);
        e = new I(null, true);
        H = k("java.lang.Object");
        G = k(c.g.g(ka.a(c.M.b(S.Ra.k("?r#r{z:=\u0006v'z4\u007f<i4q9v")))));
        D = k(c.p.h.B.k(b.g(c.p.c.K.g(aa.D("P3L3\u0014>[<]|y>U<_3X>_")))));
        d = k(c.g.g(ka.a(c.M.b(S.Ra.k("y4e4=9r;t{G=a:d4q9v")))));
        I.A.put(c.f.G, I.K);
        I.A.put(c.f.k, I.B);
        I.A.put(c.f.a, I.g);
        I.A.put(c.f.H, I.a);
        I.A.put(c.f.h, I.L);
        I.A.put(c.f.l, I.h);
        I.A.put(c.f.A, I.M);
        I.A.put(c.f.f, I.E);
        I.A.put(c.f.J, I.f);
    }
    
    public I a(final I a2) {
        if (a2 == this) {
            return this;
        }
        if (a2 == null) {
            return this;
        }
        if (a2 == I.C) {
            return this;
        }
        if (this == I.C) {
            return a2;
        }
        if (!a2.g() || !this.g()) {
            return I.e;
        }
        if (a2 instanceof d) {
            return a2.a(this);
        }
        if (a2.b() && this.b()) {
            return this.b(a2);
        }
        try {
            return this.g(a2);
        }
        catch (final ca a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    @Override
    public boolean equals(final Object a) {
        return a instanceof I && (a.getClass() == this.getClass() && k(this.k, ((I)a).k));
    }
    
    public boolean a() {
        return this.j;
    }
    
    I k(I a) {
        I i = a;
        while (i.b()) {
            i = (a = a.k());
        }
        return a;
    }
    
    private static /* synthetic */ I k(final String a) {
        try {
            return new I(y.k().b(a));
        }
        catch (final ca ca) {
            throw new RuntimeException(ca);
        }
    }
    
    Map k(f a, Map a) {
        if (a == null) {
            a = new HashMap();
        }
        if (a.C()) {
            a.put(a.k(), a);
        }
        f g;
        do {
            try {
                final f[] k = a.k();
                int n;
                int i = n = 0;
                f[] array = k;
                while (i < array.length) {
                    final f a2 = k[n++];
                    i = n;
                    a.put(a2.k(), a2);
                    this.k(a2, a);
                    array = k;
                }
                a = (g = a.g());
            }
            catch (final ca ca) {
                throw new RuntimeException(ca);
            }
        } while (g != null);
        return a;
    }
    
    public f k() {
        return this.k;
    }
    
    String k(String a, int a) {
        final String s = a;
        int length;
        final char[] array = new char[a = (length = s.length()) + a * 2];
        final int n = length;
        final char[] array2 = array;
        final int n2 = 0;
        s.getChars(n2, n, array2, n2);
        int i = length;
        int n3 = a;
        while (i < n3) {
            final char[] array3 = array;
            array3[length++] = '[';
            array3[length++] = ']';
            i = length;
            n3 = a;
        }
        return a = new String(array);
    }
    
    boolean k() {
        return false;
    }
    
    static boolean k(final f a, final f a) {
        return a == a || (a != null && a != null && a.k().equals(a.k()));
    }
}
