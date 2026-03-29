// 
// Decompiled by Procyon v0.6.0
// 

package c.f.f;

import ru.excalibur.launcher.f.f.i;
import c.h.E;
import c.f.h.J;
import c.c.f.f;
import java.util.HashSet;
import c.h.D;
import c.f.c.M;
import ru.excalibur.launcher.f.f.f.b;
import c.f.c;
import c.f.Ua;
import c.ea;
import c.f.la;
import c.ca;
import c.f.La;
import ru.excalibur.launcher.c.k;
import c.f.TA;
import c.f.Ja;
import c.f.Yc;
import c.n;
import ru.excalibur.launcher.d.G;
import c.y;

public interface L
{
    public static final a.h k = new a(ru.excalibur.launcher.f.f.L.k(D.k(c.f.h.J.a(f.g("~DoIvN")))), 3, 'D') {
        private int l;
        private char A;
        private String H;
        
        @Override
        public h k() {
            return this;
        }
        
        {
            this.H = a;
            this.l = a;
            this.A = a;
        }
        
        @Override
        public int k() {
            return this.l;
        }
        
        @Override
        public String k() {
            return this.H;
        }
        
        @Override
        public void k(final String a, final y a) throws La {
            throw new La(new StringBuilder().insert(0, n.b(ru.excalibur.launcher.d.G.k(B.i.a(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\u001ab\u0017k\u0015d\u001ayC-"))))).append(this.H).append(ru.excalibur.launcher.c.k.a(TA.a(Ja.b(Yc.m.k("'PiU'"))))).append(a).toString());
        }
        
        @Override
        public a k(final int a) throws ca {
            if (this == L.H) {
                return this;
            }
            if (a < 0) {
                throw new ca(new StringBuilder().insert(0, ru.excalibur.launcher.c.k.a(ru.excalibur.launcher.d.G.k(Ja.b(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\r[CQ\u000fQ\u000eQ\r@C@\u001aD\u0006\u000eC"))))).append(this.H).toString());
            }
            if (a == 0) {
                return this;
            }
            final char[] array = new char[a + 1];
            int n;
            int i = n = 0;
            int n2 = a;
            while (i < n2) {
                array[n++] = '[';
                i = n;
                n2 = a;
            }
            array[a] = this.A;
            return new a(new String(array)) {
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
                    if (char1 == L.k.A) {
                        return L.k;
                    }
                    if (char1 == L.l.A) {
                        return L.l;
                    }
                    if (char1 == L.G.A) {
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
        }
        
        @Override
        public char k() {
            return this.A;
        }
        
        @Override
        public boolean k() {
            return this.l == 4 || this.l == 3;
        }
        
        @Override
        public a k() {
            if (this == L.H) {
                return this;
            }
            return super.k();
        }
        
        @Override
        public int k(final la a) {
            return 0;
        }
        
        @Override
        String k(final HashSet a) {
            return this.H;
        }
        
        @Override
        public boolean k(final a a) {
            return this == a;
        }
    };
    public static final a.h G = new a(M.k(i.k(E.a(c.p.L.a("wtu|")))), 4, 'J') {
        private int l = a;
        private char A = a;
        private String H = a;
        
        @Override
        public h k() {
            return this;
        }
        
        @Override
        public int k() {
            return this.l;
        }
        
        @Override
        public String k() {
            return this.H;
        }
        
        @Override
        public void k(final String a, final y a) throws La {
            throw new La(new StringBuilder().insert(0, n.b(ru.excalibur.launcher.d.G.k(B.i.a(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\u001ab\u0017k\u0015d\u001ayC-"))))).append(this.H).append(ru.excalibur.launcher.c.k.a(TA.a(Ja.b(Yc.m.k("'PiU'"))))).append(a).toString());
        }
        
        @Override
        public a k(final int a) throws ca {
            if (this == L.H) {
                return this;
            }
            if (a < 0) {
                throw new ca(new StringBuilder().insert(0, ru.excalibur.launcher.c.k.a(ru.excalibur.launcher.d.G.k(Ja.b(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\r[CQ\u000fQ\u000eQ\r@C@\u001aD\u0006\u000eC"))))).append(this.H).toString());
            }
            if (a == 0) {
                return this;
            }
            final char[] array = new char[a + 1];
            int n;
            int i = n = 0;
            int n2 = a;
            while (i < n2) {
                array[n++] = '[';
                i = n;
                n2 = a;
            }
            array[a] = this.A;
            return new a(new String(array)) {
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
                    if (char1 == L.k.A) {
                        return L.k;
                    }
                    if (char1 == L.l.A) {
                        return L.l;
                    }
                    if (char1 == L.G.A) {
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
        
        @Override
        public char k() {
            return this.A;
        }
        
        @Override
        public boolean k() {
            return this.l == 4 || this.l == 3;
        }
        
        @Override
        public a k() {
            if (this == L.H) {
                return this;
            }
            return super.k();
        }
        
        @Override
        public int k(final la a) {
            return 0;
        }
        
        @Override
        String k(final HashSet a) {
            return this.H;
        }
        
        @Override
        public boolean k(final a a) {
            return this == a;
        }
    };
    public static final String J = "*top*";
    public static final a.h l = new a(M.k(i.k(E.a(c.p.L.a("}wtzo")))), 2, 'F') {
        private int l;
        private char A;
        private String H;
        
        @Override
        public h k() {
            return this;
        }
        
        {
            this.H = a;
            this.l = a;
            this.A = a;
        }
        
        @Override
        public int k() {
            return this.l;
        }
        
        @Override
        public String k() {
            return this.H;
        }
        
        @Override
        public void k(final String a, final y a) throws La {
            throw new La(new StringBuilder().insert(0, n.b(ru.excalibur.launcher.d.G.k(B.i.a(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\u001ab\u0017k\u0015d\u001ayC-"))))).append(this.H).append(ru.excalibur.launcher.c.k.a(TA.a(Ja.b(Yc.m.k("'PiU'"))))).append(a).toString());
        }
        
        @Override
        public a k(final int a) throws ca {
            if (this == L.H) {
                return this;
            }
            if (a < 0) {
                throw new ca(new StringBuilder().insert(0, ru.excalibur.launcher.c.k.a(ru.excalibur.launcher.d.G.k(Ja.b(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\r[CQ\u000fQ\u000eQ\r@C@\u001aD\u0006\u000eC"))))).append(this.H).toString());
            }
            if (a == 0) {
                return this;
            }
            final char[] array = new char[a + 1];
            int n;
            int i = n = 0;
            int n2 = a;
            while (i < n2) {
                array[n++] = '[';
                i = n;
                n2 = a;
            }
            array[a] = this.A;
            return new a(new String(array)) {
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
                    if (char1 == L.k.A) {
                        return L.k;
                    }
                    if (char1 == L.l.A) {
                        return L.l;
                    }
                    if (char1 == L.G.A) {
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
        }
        
        @Override
        public char k() {
            return this.A;
        }
        
        @Override
        public boolean k() {
            return this.l == 4 || this.l == 3;
        }
        
        @Override
        public a k() {
            if (this == L.H) {
                return this;
            }
            return super.k();
        }
        
        @Override
        public int k(final la a) {
            return 0;
        }
        
        @Override
        String k(final HashSet a) {
            return this.H;
        }
        
        @Override
        public boolean k(final a a) {
            return this == a;
        }
    };
    public static final a.h A = new a(ru.excalibur.launcher.f.f.L.k(D.k(c.f.h.J.a(f.g("Bt_")))), 1, 'I') {
        private int l;
        private char A;
        private String H;
        
        @Override
        public h k() {
            return this;
        }
        
        {
            this.H = a;
            this.l = a;
            this.A = a;
        }
        
        @Override
        public int k() {
            return this.l;
        }
        
        @Override
        public String k() {
            return this.H;
        }
        
        @Override
        public void k(final String a, final y a) throws La {
            throw new La(new StringBuilder().insert(0, n.b(ru.excalibur.launcher.d.G.k(B.i.a(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\u001ab\u0017k\u0015d\u001ayC-"))))).append(this.H).append(ru.excalibur.launcher.c.k.a(TA.a(Ja.b(Yc.m.k("'PiU'"))))).append(a).toString());
        }
        
        @Override
        public a k(final int a) throws ca {
            if (this == L.H) {
                return this;
            }
            if (a < 0) {
                throw new ca(new StringBuilder().insert(0, ru.excalibur.launcher.c.k.a(ru.excalibur.launcher.d.G.k(Ja.b(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\r[CQ\u000fQ\u000eQ\r@C@\u001aD\u0006\u000eC"))))).append(this.H).toString());
            }
            if (a == 0) {
                return this;
            }
            final char[] array = new char[a + 1];
            int n;
            int i = n = 0;
            int n2 = a;
            while (i < n2) {
                array[n++] = '[';
                i = n;
                n2 = a;
            }
            array[a] = this.A;
            return new a(new String(array)) {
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
                    if (char1 == L.k.A) {
                        return L.k;
                    }
                    if (char1 == L.l.A) {
                        return L.l;
                    }
                    if (char1 == L.G.A) {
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
        }
        
        @Override
        public char k() {
            return this.A;
        }
        
        @Override
        public boolean k() {
            return this.l == 4 || this.l == 3;
        }
        
        @Override
        public a k() {
            if (this == L.H) {
                return this;
            }
            return super.k();
        }
        
        @Override
        public int k(final la a) {
            return 0;
        }
        
        @Override
        String k(final HashSet a) {
            return this.H;
        }
        
        @Override
        public boolean k(final a a) {
            return this == a;
        }
    };
    public static final a.h H = new a("*top*", 0, ' ') {
        private int l;
        private char A;
        private String H;
        
        @Override
        public h k() {
            return this;
        }
        
        {
            this.H = a;
            this.l = a;
            this.A = a;
        }
        
        @Override
        public int k() {
            return this.l;
        }
        
        @Override
        public String k() {
            return this.H;
        }
        
        @Override
        public void k(final String a, final y a) throws La {
            throw new La(new StringBuilder().insert(0, n.b(ru.excalibur.launcher.d.G.k(B.i.a(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\u001ab\u0017k\u0015d\u001ayC-"))))).append(this.H).append(ru.excalibur.launcher.c.k.a(TA.a(Ja.b(Yc.m.k("'PiU'"))))).append(a).toString());
        }
        
        @Override
        public a k(final int a) throws ca {
            if (this == L.H) {
                return this;
            }
            if (a < 0) {
                throw new ca(new StringBuilder().insert(0, ru.excalibur.launcher.c.k.a(ru.excalibur.launcher.d.G.k(Ja.b(ru.excalibur.launcher.f.c.h.lru.excalibur.launcher.f.c.h.a.l.k("\r[CQ\u000fQ\u000eQ\r@C@\u001aD\u0006\u000eC"))))).append(this.H).toString());
            }
            if (a == 0) {
                return this;
            }
            final char[] array = new char[a + 1];
            int n;
            int i = n = 0;
            int n2 = a;
            while (i < n2) {
                array[n++] = '[';
                i = n;
                n2 = a;
            }
            array[a] = this.A;
            return new a(new String(array)) {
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
                    if (char1 == L.k.A) {
                        return L.k;
                    }
                    if (char1 == L.l.A) {
                        return L.l;
                    }
                    if (char1 == L.G.A) {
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
        }
        
        @Override
        public char k() {
            return this.A;
        }
        
        @Override
        public boolean k() {
            return this.l == 4 || this.l == 3;
        }
        
        @Override
        public a k() {
            if (this == L.H) {
                return this;
            }
            return super.k();
        }
        
        @Override
        public int k(final la a) {
            return 0;
        }
        
        @Override
        String k(final HashSet a) {
            return this.H;
        }
        
        @Override
        public boolean k(final a a) {
            return this == a;
        }
    };
}
