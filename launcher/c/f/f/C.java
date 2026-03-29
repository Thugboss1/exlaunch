// 
// Decompiled by Procyon v0.6.0
// 

package c.f.f;

import c.k.i;
import c.f.aa;
import c.f.S;
import ru.excalibur.launcher.h.G;
import ru.excalibur.launcher.f.h.c.I;
import c.f.U;
import c.f.h.K;
import java.util.HashSet;
import c.ca;
import c.h.D;
import c.f.c.M;
import ru.excalibur.launcher.f.f.f.b;
import c.f.c;
import c.f.Ua;
import c.ea;
import c.f.la;
import c.f.La;
import c.y;

public class C extends B
{
    public a[] J;
    public int l;
    public int A;
    public a[] H;
    
    private static /* synthetic */ int k(final String a, final int a, final int a, a[] a) throws La {
        final int n = a;
        int n2 = 0;
        char a2;
        if ((a2 = a.charAt(a)) == ')') {
            return 0;
        }
        char c = a2;
        while (c == '[') {
            ++n2;
            c = (a2 = a.charAt(++a));
        }
        if (a2 == 'L') {
            int index = a.indexOf(59, ++a);
            if (n2 > 0) {
                ++index;
                a[a] = new a(a.substring(n, index)) {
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
                                s = new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("m"))))).append(s.replace('.', '/')).append(c.h.D.b(c.f.c.M.g(c.h.f.B.g(ru.excalibur.launcher.f.f.f.b.g.k("?"))))).toString();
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
                                throw new ca(new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("OC\u0001"))))).append(a).append(c.h.D.b(c.f.c.M.g(c.h.f.B.g(ru.excalibur.launcher.f.f.f.b.g.k("$$m-a.w)k.e,$!v2e9$4}0az$"))))).append(this.k()).toString());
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
                };
                return index;
            }
            ++index;
            a[a] = new a(a.substring(n + 1, index - 1).replace('/', '.')) {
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
                            s = new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("m"))))).append(s.replace('.', '/')).append(c.h.D.b(c.f.c.M.g(c.h.f.B.g(ru.excalibur.launcher.f.f.f.b.g.k("?"))))).toString();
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
                            throw new ca(new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("OC\u0001"))))).append(a).append(c.h.D.b(c.f.c.M.g(c.h.f.B.g(ru.excalibur.launcher.f.f.f.b.g.k("$$m-a.w)k.e,$!v2e9$4}0az$"))))).append(this.k()).toString());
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
            };
            return index;
        }
        else {
            if (n2 > 0) {
                ++a;
                a[a] = new a(a.substring(n, a)) {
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
                                s = new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("m"))))).append(s.replace('.', '/')).append(c.h.D.b(c.f.c.M.g(c.h.f.B.g(ru.excalibur.launcher.f.f.f.b.g.k("?"))))).toString();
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
                                throw new ca(new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("OC\u0001"))))).append(a).append(c.h.D.b(c.f.c.M.g(c.h.f.B.g(ru.excalibur.launcher.f.f.f.b.g.k("$$m-a.w)k.e,$!v2e9$4}0az$"))))).append(this.k()).toString());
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
                };
                return a;
            }
            final a k;
            if ((k = k(a2)) == null) {
                throw new La(new StringBuilder().insert(0, K.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.p.B.l.k(ea.a("1H7\t>L'A<MsM6Z0[:Y'F!\u0013s"))))).append(a).toString());
            }
            a[a] = k;
            return a + 1;
        }
    }
    
    public static C[] k(final U a, final c.f.ca a, boolean a) throws La {
        final C[] array = (C[])new i() {
            @Override
            protected B[] k(final int a) {
                return new C[a];
            }
            
            @Override
            protected B k(final int a) {
                return new C(a);
            }
        }.k(a);
        if (a && array.length < 2 && (array.length == 0 || array[0].H == 0)) {
            return null;
        }
        a = (boolean)a.k();
        final boolean a2 = (a.k() & 0x8) != 0x0;
        final C[] array2 = array;
        array2[0].k(a.a(), a.b(), ((la)a).k(), a.a(), a2, a.g());
        return array2;
    }
    
    private /* synthetic */ void k(final StringBuffer a, final int a, final a[] a) {
        if (a == null) {
            return;
        }
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            if (n > 0) {
                a.append(K.a(ru.excalibur.launcher.h.G.a(ru.excalibur.launcher.p.B.l.k(ru.excalibur.launcher.f.h.c.I.Z.S.a("+r")))));
            }
            final a a2 = a[n];
            a.append((a2 == null) ? ru.excalibur.launcher.k.f.B.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.f.L.a(ea.a("%\u0017")))) : a2.toString());
            i = ++n;
            n2 = a;
        }
    }
    
    public boolean k() {
        return this.H != null;
    }
    
    public static String b(final String a) {
        final int index;
        if ((index = a.indexOf(41)) < 0) {
            return "java.lang.Object";
        }
        final char char1;
        if ((char1 = a.charAt(index + 1)) == '[') {
            return a.substring(index + 1);
        }
        if (char1 == 'L') {
            return a.substring(index + 2, a.length() - 1).replace('/', '.');
        }
        return "java.lang.Object";
    }
    
    protected C(final int a) {
        final a[] h = null;
        super(a);
        this.H = h;
    }
    
    public void k() {
        if (this.H != null) {
            while (true) {
                int length;
                for (int n = length = this.H.length; n > 0 && this.H[length - 1].k() == L.H; n = --length) {
                    if (length > 1 && this.H[length - 2].k()) {
                        final C c = this;
                        final int a = length;
                        c.A = a;
                        return;
                    }
                }
                final C c = this;
                final int a = length;
                continue;
            }
        }
    }
    
    public void k(final int a, final a[] a, final int a, final a[] a) throws La {
        this.l = a;
        this.J = a;
        this.A = a;
        this.H = a;
    }
    
    void k(int a, int a, String a2, final String a, final boolean a, final boolean a) throws La {
        if (a.charAt(0) != '(') {
            throw new La(new StringBuilder().insert(0, ru.excalibur.launcher.k.f.B.a(ru.excalibur.launcher.h.G.a(ru.excalibur.launcher.p.B.l.k(ru.excalibur.launcher.f.h.c.I.Z.S.a("\u0012!\\#\u0019:\u0014!\u0018n\u0018+\u000f-\u000e'\f:\u0013<Fn"))))).append(a).toString());
        }
        final int a3 = a;
        this.l = 0;
        this.J = a.k(a3);
        a = (int)(Object)a.k(a);
        boolean b;
        if (a) {
            b = a;
            a[0] = new a.j(a2) {
                @Override
                public int k(final la a) {
                    return 0;
                }
                
                @Override
                String k(final HashSet a) {
                    return c.k.i.g(aa.l(ru.excalibur.launcher.f.c.h.Lru.excalibur.launcher.f.c.h.a.L.k(S.Ra.k(".h2h2rar3o("))));
                }
                
                @Override
                public int k() {
                    return 6;
                }
                
                @Override
                public j k() {
                    return new j(this.k()) {
                        @Override
                        public int k(final la a) {
                            return 0;
                        }
                        
                        @Override
                        String k(final HashSet a) {
                            return c.k.i.g(aa.l(ru.excalibur.launcher.f.c.h.Lru.excalibur.launcher.f.c.h.a.L.k(S.Ra.k(".h2h2rar3o("))));
                        }
                        
                        @Override
                        public int k() {
                            return 6;
                        }
                    };
                }
            };
        }
        else {
            if (!a) {
                a[0] = new a(a2) {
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
                                s = new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("m"))))).append(s.replace('.', '/')).append(c.h.D.b(c.f.c.M.g(c.h.f.B.g(ru.excalibur.launcher.f.f.f.b.g.k("?"))))).toString();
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
                                throw new ca(new StringBuilder().insert(0, ea.g(c.f.c.k(Ua.RA.k(ea.a("OC\u0001"))))).append(a).append(c.h.D.b(c.f.c.M.g(c.h.f.B.g(ru.excalibur.launcher.f.f.f.b.g.k("$$m-a.w)k.e,$!v2e9$4}0az$"))))).append(this.k()).toString());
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
                };
            }
            b = a;
        }
        a = (b ? -1 : 0);
        a2 = (String)1;
        try {
            while ((a2 = (String)k(a, (int)a2, ++a, (a[])(Object)a)) > 0) {
                if (a[a].k()) {
                    a[++a] = L.H;
                }
            }
        }
        catch (final StringIndexOutOfBoundsException a2) {
            throw new La(new StringBuilder().insert(0, K.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.f.L.a(ea.a("W\u0003QBX\u0007A\nZ\u0006\u0015\u0006P\u0011V\u0010\\\u0012A\rGX\u0015"))))).append(a).toString());
        }
        final int h = a;
        this.A = a;
        this.H = (a[])(Object)h;
    }
    
    @Override
    protected void k(final StringBuffer a) {
        final String a2 = ru.excalibur.launcher.h.G.a(ru.excalibur.launcher.p.B.l.k(ru.excalibur.launcher.f.h.c.I.Z.S.a("PD\\=\b/\u001f%A5")));
        super.k(a);
        a.append(ru.excalibur.launcher.k.f.B.a(a2));
        final String a3 = ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.f.L.a(ea.a("HN\u0015\u000eZ\u0001T\u000eF_N")));
        this.k(a, this.l, this.J);
        a.append(K.a(a3));
        final char c = '}';
        this.k(a, this.A, this.H);
        a.append(c);
    }
}
