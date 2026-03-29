// 
// Decompiled by Procyon v0.6.0
// 

package c.f.f;

import c.f.TA;
import c.p.c.i;
import c.h.D;
import c.f.c.M;
import ru.excalibur.launcher.f.f.f.b;
import c.f.c;
import c.f.Ua;
import c.ea;
import c.f.la;
import c.Z;
import c.f.h.m;
import java.util.Iterator;
import c.f.aa;
import java.util.ArrayList;
import ru.excalibur.launcher.f.f.f.K;
import java.util.HashSet;
import c.f.La;
import c.p.f.l;
import ru.excalibur.launcher.j.B;
import ru.excalibur.launcher.d.G;
import c.a.H;
import c.y;
import c.ca;
import c.f;

public abstract class a
{
    public static String a(final String a) {
        final int n = 5 << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = 3;
        final int n3 = n2 << n2 ^ 0x3;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n;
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
    
    public boolean g() {
        return false;
    }
    
    public abstract h k();
    
    public static c.f a(final c.f a, c.f a) throws ca {
        c.f f = a;
        final c.f f2;
        a = (f2 = a);
        c.f g;
        c.f a2 = g = f;
        c.f a3 = a;
        while (!k(a2, a3) || f.g() == null) {
            final c.f g2 = f.g();
            final c.f g3;
            c.f f3;
            if ((g3 = a.g()) == null) {
                a = f2;
                f3 = f;
            }
            else {
                if (g2 != null) {
                    f = g2;
                    a = g3;
                    a2 = f;
                    a3 = a;
                    continue;
                }
                final c.f f4 = g;
                g = f2;
                final c.f f5 = f4;
                final c.f f6 = a;
                a = f5;
                f3 = f6;
            }
            c.f g4;
            while ((g4 = f3.g()) != null) {
                g = g.g();
                f3 = g4;
            }
            c.f a4;
            c.f g5 = a4 = g;
            c.f a5 = a;
            while (!k(a4, a5)) {
                g5 = g5.g();
                a = a.g();
                a4 = g5;
                a5 = a;
            }
            return g5;
        }
        return f;
    }
    
    static boolean k(final c.f a, final c.f a) {
        return a == a || (a != null && a != null && a.k().equals(a.k()));
    }
    
    public static void k(final a a, final a a, final y a) throws La {
        if (a instanceof l && !a.g()) {
            ((l)a).k(c.k(a));
        }
        if (a instanceof l) {
            if (a instanceof l) {
                K.k(a);
                return;
            }
            if (!(a instanceof H)) {
                throw new La(new StringBuilder().insert(0, c.p.f.l.k(B.a(ru.excalibur.launcher.d.G.g(c.a.H.b("\u000f\u001f\t^,?>*\",(DM"))))).append(a).toString());
            }
            if (!a.g()) {
                a.k(b(a.k()), a);
            }
        }
    }
    
    public boolean a() {
        return false;
    }
    
    public static a[] k(final int a) {
        final a[] array = new a[a];
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            array[n++] = L.H;
            i = n;
            n2 = a;
        }
        return array;
    }
    
    abstract String k(final HashSet p0);
    
    public static c.f k(final c.f a, final c.f a) throws ca {
        if (a == a) {
            return a;
        }
        if (a.g() && a.g()) {
            final c.f k = a.k();
            final c.f i = a.k();
            final c.f j;
            if ((j = k(k, i)) == k) {
                return a;
            }
            if (j == i) {
                return a;
            }
            return a.k().b((j == null) ? "java.lang.Object" : new StringBuilder().insert(0, j.k()).append(c.p.L.g(c.a.H.a(ru.excalibur.launcher.d.G.g(ru.excalibur.launcher.f.f.f.K.M.k("\u007f~"))))).toString());
        }
        else {
            if (a.k() || a.k()) {
                return null;
            }
            if (a.g() || a.g()) {
                return a.k().b("java.lang.Object");
            }
            return a(a, a);
        }
    }
    
    public abstract a k(final int p0) throws ca;
    
    public static String k(final String a) {
        final int n = 0x2 ^ 0x5;
        final int n2 = (0x3 ^ 0x5) << 3 ^ 0x1;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c = (char)n2;
        final int n4 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n5 = n3;
            final char char1 = a.charAt(n5);
            --n3;
            array3[n5] = (char)(char1 ^ n4);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n6 = n3--;
            array4[n6] = (char)(a.charAt(n6) ^ c);
            i = n3;
        }
        return new String(array2);
    }
    
    public abstract boolean k(final a p0);
    
    public a k() {
        return new l(this) {
            protected String D;
            protected ArrayList B = new ArrayList(2);
            private boolean a = b;
            protected ArrayList k = new ArrayList(2);
            private int G = b;
            private boolean J;
            protected ArrayList l = l;
            private int A = n;
            private int H = n;
            
            private /* synthetic */ String k(final ArrayList a, HashSet a, final y a) throws ca {
                final HashSet set = (HashSet)a;
                final Iterator iterator = set.iterator();
                if (set.size() == 0) {
                    return null;
                }
                if (((HashSet)a).size() == 1) {
                    return (String)iterator.next();
                }
                a = a.b((String)iterator.next());
                Iterator iterator2 = iterator;
                while (iterator2.hasNext()) {
                    a = a.k(a, a.b((String)iterator.next()));
                    iterator2 = iterator;
                }
                if (a.g() == null || k(a)) {
                    a = this.k(a, a, new HashSet(), a);
                }
                if (a.g()) {
                    return aa.k(a);
                }
                return a.k();
            }
            
            @Override
            public boolean g() {
                return this.D == null && this.B.get(0).g();
            }
            
            @Override
            public a k(final int a) throws ca {
                if (a == 0) {
                    return this;
                }
                final a k;
                if ((k = this.k()) != null) {
                    return k.k(a);
                }
                if (this.g()) {
                    return new H() {
                        @Override
                        public boolean g() {
                            return true;
                        }
                        
                        @Override
                        public int k(final la a) {
                            return 0;
                        }
                        
                        @Override
                        public int k() {
                            return 5;
                        }
                        
                        @Override
                        public a k(final int a) {
                            return this;
                        }
                    };
                }
                return new a(this.k()) {
                    private String H;
                    
                    @Override
                    public void k(final String a, final y a) throws La {
                    }
                    
                    @Override
                    public int k(final la a) {
                        return a.g(this.k());
                    }
                    
                    @Override
                    public boolean k(final a a) {
                        return this.H.equals(a.k());
                    }
                    
                    @Override
                    public a k(final int a) throws ca {
                        if (a == 0) {
                            return this;
                        }
                        if (a > 0) {
                            final char[] array = new char[a];
                            int n;
                            int i = n = 0;
                            int n2 = a;
                            while (i < n2) {
                                array[n++] = '[';
                                i = n;
                                n2 = a;
                            }
                            String s;
                            if ((s = this.k()).charAt(0) != '[') {
                                s = new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("m"))))).append(s.replace('.', '/')).append(c.h.D.b(M.g(c.h.f.B.g(b.g.k("?"))))).toString();
                            }
                            return new a(new StringBuilder().insert(0, new String(array)).append(s).toString()) {
                                private String H;
                                
                                @Override
                                public void k(final String a, final y a) throws La {
                                }
                                
                                @Override
                                public int k(final la a) {
                                    return a.g(this.k());
                                }
                                
                                @Override
                                public boolean k(final a a) {
                                    return this.H.equals(a.k());
                                }
                            };
                        }
                        int n3;
                        int j = n3 = 0;
                        int n4 = a;
                        while (j < -n4) {
                            if (this.H.charAt(n3) != '[') {
                                throw new ca(new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("OC\u0001"))))).append(a).append(c.h.D.b(M.g(c.h.f.B.g(b.g.k("$$m-a.w)k.e,$!v2e9$4}0az$"))))).append(this.k()).toString());
                            }
                            j = ++n3;
                            n4 = a;
                        }
                        final char char1;
                        if ((char1 = this.H.charAt(-a)) == '[') {
                            return new a(this.H.substring(-a)) {
                                private String H;
                                
                                @Override
                                public void k(final String a, final y a) throws La {
                                }
                                
                                @Override
                                public int k(final la a) {
                                    return a.g(this.k());
                                }
                                
                                @Override
                                public boolean k(final a a) {
                                    return this.H.equals(a.k());
                                }
                            };
                        }
                        if (char1 == 'L') {
                            return new a(this.H.substring(-a + 1, this.H.length() - 1).replace('/', '.')) {
                                private String H;
                                
                                @Override
                                public void k(final String a, final y a) throws La {
                                }
                                
                                @Override
                                public int k(final la a) {
                                    return a.g(this.k());
                                }
                                
                                @Override
                                public boolean k(final a a) {
                                    return this.H.equals(a.k());
                                }
                            };
                        }
                        if (char1 == h.k(L.k)) {
                            return L.k;
                        }
                        if (char1 == h.k(L.l)) {
                            return L.l;
                        }
                        if (char1 == h.k(L.G)) {
                            return L.G;
                        }
                        return L.A;
                    }
                    
                    {
                        this.H = a;
                    }
                    
                    @Override
                    public int k() {
                        return 7;
                    }
                    
                    @Override
                    public String k() {
                        return this.H;
                    }
                    
                    @Override
                    String k(final HashSet a) {
                        return this.H;
                    }
                    
                    @Override
                    public h k() {
                        return null;
                    }
                    
                    @Override
                    public boolean k() {
                        return false;
                    }
                }.k(a);
            }
            
            @Override
            public boolean k() {
                return this.D == null && this.J;
            }
            
            @Override
            public boolean a() {
                return this.D == null && this.B.get(0).a();
            }
            
            {
                this.k(a);
                this.D = d;
                this.J = a.k();
            }
            
            @Override
            protected J k(final int a) {
                this.G = a;
                return this;
            }
            
            private /* synthetic */ void k(final ArrayList a, final a a) throws ca {
                final int size = a.size();
                int n;
                int i = n = 0;
                int n2 = size;
                while (i < n2) {
                    final l l = a.get(n);
                    final a k;
                    if ((k = a.k(-l.G)).k() == null) {
                        l.D = k.k();
                    }
                    else {
                        final l j = l;
                        j.B.clear();
                        j.B.add(k);
                        l.J = k.k();
                    }
                    i = ++n;
                    n2 = size;
                }
            }
            
            @Override
            public h k() {
                if (this.D == null) {
                    return this.B.get(0).k();
                }
                return null;
            }
            
            @Override
            String k(final HashSet a) {
                a.add(this);
                final a a2;
                if (this.B.size() > 0 && (a2 = this.B.get(0)) != null && !a.contains(a2)) {
                    return a2.k(a);
                }
                return c.h.m.k(ru.excalibur.launcher.f.c.f.B.g(TA.o.k(i.a("A"))));
            }
            
            @Override
            public int k(final ArrayList a, int a, final y a) throws ca {
                if (this.H > 0) {
                    return a;
                }
                final int n = ++a;
                this.A = n;
                this.H = n;
                a.add(this);
                this.a = true;
                final int size = this.B.size();
                int i;
                int n2 = i = 0;
                int n3 = size;
                while (i < n3) {
                    final l k;
                    if ((k = this.B.get(n2).k(this.G)) != null) {
                        if (k.H == 0) {
                            final l l = k;
                            a = l.k(a, a, a);
                            if (l.A < this.A) {
                                this.A = k.A;
                            }
                        }
                        else if (k.a && k.H < this.A) {
                            this.A = k.H;
                        }
                    }
                    i = ++n2;
                    n3 = size;
                }
                if (this.H == this.A) {
                    final ArrayList a2 = new ArrayList();
                    l j;
                    do {
                        final l m = a.remove(a.size() - 1);
                        final ArrayList list = a2;
                        j = m;
                        m.a = false;
                        list.add(j);
                    } while (j != this);
                    this.k(a2, a);
                }
                return a;
            }
            
            @Override
            public void k(final String a, final y a) throws La {
                if (this.l == null) {
                    this.l = new ArrayList();
                }
                this.l.add(a);
            }
            
            private /* synthetic */ void k(final ArrayList a, final y a) throws ca {
                final HashSet a2 = new HashSet();
                int n = 0;
                a h = null;
                final int size = a.size();
                int n2;
                int i = n2 = 0;
                int n3 = size;
                while (i < n3) {
                    final l l;
                    final ArrayList b;
                    final int size2 = (b = (l = (J)a.get(n2)).B).size();
                    int n4;
                    int j = n4 = 0;
                    int n5 = size2;
                    while (j < n5) {
                        final a m;
                        final a k = (m = b.get(n4).k(l.G)).k();
                        a a3 = null;
                        Label_0186: {
                            if (h == null) {
                                if (k != null) {
                                    n = 1;
                                    a3 = (h)(h = k);
                                    break Label_0186;
                                }
                                n = 0;
                                if ((h = m).a()) {
                                    break;
                                }
                            }
                            else if ((k == null && n != 0) || (k != null && h != k)) {
                                n = 1;
                                h = L.H;
                                break;
                            }
                            a3 = k;
                        }
                        if (a3 == null && !m.g()) {
                            a2.add(m.k());
                        }
                        j = ++n4;
                        n5 = size2;
                    }
                    i = ++n2;
                    n3 = size;
                }
                if (n != 0) {
                    this.J = h.k();
                    this.k(a, h);
                    return;
                }
                this.k(a, new a(this.k(a, a2, a)) {
                    private String H;
                    
                    @Override
                    public void k(final String a, final y a) throws La {
                    }
                    
                    @Override
                    public int k(final la a) {
                        return a.g(this.k());
                    }
                    
                    @Override
                    public boolean k(final a a) {
                        return this.H.equals(a.k());
                    }
                    
                    @Override
                    public a k(final int a) throws ca {
                        if (a == 0) {
                            return this;
                        }
                        if (a > 0) {
                            final char[] array = new char[a];
                            int n;
                            int i = n = 0;
                            int n2 = a;
                            while (i < n2) {
                                array[n++] = '[';
                                i = n;
                                n2 = a;
                            }
                            String s;
                            if ((s = this.k()).charAt(0) != '[') {
                                s = new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("m"))))).append(s.replace('.', '/')).append(c.h.D.b(M.g(c.h.f.B.g(b.g.k("?"))))).toString();
                            }
                            return new a(new StringBuilder().insert(0, new String(array)).append(s).toString()) {
                                private String H;
                                
                                @Override
                                public void k(final String a, final y a) throws La {
                                }
                                
                                @Override
                                public int k(final la a) {
                                    return a.g(this.k());
                                }
                                
                                @Override
                                public boolean k(final a a) {
                                    return this.H.equals(a.k());
                                }
                            };
                        }
                        int n3;
                        int j = n3 = 0;
                        int n4 = a;
                        while (j < -n4) {
                            if (this.H.charAt(n3) != '[') {
                                throw new ca(new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("OC\u0001"))))).append(a).append(c.h.D.b(M.g(c.h.f.B.g(b.g.k("$$m-a.w)k.e,$!v2e9$4}0az$"))))).append(this.k()).toString());
                            }
                            j = ++n3;
                            n4 = a;
                        }
                        final char char1;
                        if ((char1 = this.H.charAt(-a)) == '[') {
                            return new a(this.H.substring(-a)) {
                                private String H;
                                
                                @Override
                                public void k(final String a, final y a) throws La {
                                }
                                
                                @Override
                                public int k(final la a) {
                                    return a.g(this.k());
                                }
                                
                                @Override
                                public boolean k(final a a) {
                                    return this.H.equals(a.k());
                                }
                            };
                        }
                        if (char1 == 'L') {
                            return new a(this.H.substring(-a + 1, this.H.length() - 1).replace('/', '.')) {
                                private String H = a;
                                
                                @Override
                                public void k(final String a, final y a) throws La {
                                }
                                
                                @Override
                                public int k(final la a) {
                                    return a.g(this.k());
                                }
                                
                                @Override
                                public boolean k(final a a) {
                                    return this.H.equals(a.k());
                                }
                            };
                        }
                        if (char1 == h.k(L.k)) {
                            return L.k;
                        }
                        if (char1 == h.k(L.l)) {
                            return L.l;
                        }
                        if (char1 == h.k(L.G)) {
                            return L.G;
                        }
                        return L.A;
                    }
                    
                    @Override
                    public int k() {
                        return 7;
                    }
                    
                    @Override
                    public String k() {
                        return this.H;
                    }
                    
                    @Override
                    String k(final HashSet a) {
                        return this.H;
                    }
                    
                    @Override
                    public h k() {
                        return null;
                    }
                    
                    @Override
                    public boolean k() {
                        return false;
                    }
                });
            }
            
            @Override
            public int k(final la a) {
                if (this.D == null) {
                    return this.B.get(0).k(a);
                }
                return super.k(a);
            }
            
            @Override
            public String k() {
                if (this.D == null) {
                    return this.B.get(0).k();
                }
                return this.D;
            }
            
            @Override
            public int k() {
                if (this.D == null) {
                    return this.B.get(0).k();
                }
                return super.k();
            }
            
            @Override
            public void k(final a a) {
                this.B.add(a);
                if (a instanceof J) {
                    ((J)a).k.add(this);
                }
            }
        };
    }
    
    public abstract int k();
    
    public abstract int k(final la p0);
    
    public abstract boolean k();
    
    public int k(final ArrayList a, final int a, final y a) throws ca {
        return a;
    }
    
    public abstract String k();
    
    protected J k(final int a) {
        return null;
    }
    
    public void k(final int a) {
    }
    
    public abstract void k(final String p0, final y p1) throws La;
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, super.toString()).append(c.p.f.l.k(B.a(ru.excalibur.launcher.f.c.f.B.k(c.a.H.b("\u000b"))))).append(this.k(new HashSet())).append(c.p.L.g(c.a.H.a("J"))).toString();
    }
    
    protected a() {
    }
}
