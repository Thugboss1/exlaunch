// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.DataInputStream;
import c.a.H;
import ru.excalibur.launcher.d.G;
import c.ea;
import c.p.i;
import java.util.HashMap;
import c.f.h.m;
import c.f;
import c.p.c.K;
import ru.excalibur.launcher.p.g;
import c.T;
import ru.excalibur.launcher.d.c.L;
import c.h.M;
import c.f.h.J;
import java.util.ArrayList;
import java.util.Map;

public class dC extends c
{
    public static final String H = "Signature";
    
    static String k(final String a, final Map a) {
        if (a == null) {
            return a;
        }
        final StringBuilder sb = new StringBuilder();
        int n = 0;
        int n2 = 0;
        int n4 = 0;
    Label_0233:
        while (true) {
            String s = a;
            int index;
            while ((index = s.indexOf(76, n2)) >= 0) {
                final StringBuilder sb2 = new StringBuilder();
                int n3 = index;
                char char1;
                try {
                    while ((char1 = a.charAt(++n3)) != ';') {
                        final StringBuilder sb3 = sb2;
                        final char c = char1;
                        sb3.append(c);
                        if (c == '<') {
                            String s2 = a;
                            char char2;
                            while ((char2 = s2.charAt(++n3)) != '>') {
                                s2 = a;
                                sb2.append(char2);
                            }
                            sb2.append(char2);
                        }
                    }
                }
                catch (final IndexOutOfBoundsException ex) {
                    n4 = n;
                    break Label_0233;
                }
                n2 = n3 + 1;
                final String s3;
                if ((s3 = a.get(sb2.toString())) == null) {
                    continue Label_0233;
                }
                final StringBuilder sb4 = sb;
                s = a;
                sb4.append(a.substring(n, index));
                sb.append('L');
                sb.append(s3);
                sb.append(char1);
                n = n2;
            }
            n4 = n;
            break;
        }
        if (n4 == 0) {
            return a;
        }
        final int length = a.length();
        if (n < length) {
            sb.append(a.substring(n, length));
        }
        return sb.toString();
    }
    
    private static /* synthetic */ u a(final String a) throws La, IndexOutOfBoundsException {
        final Object object = new Object(null) {
            int H;
            
            int k(final String a, int a) throws La {
                if ((a = a.indexOf(a, this.H)) < 0) {
                    throw k(a);
                }
                this.H = a + 1;
                return a;
            }
            
            {
                this.H = h;
            }
        };
        final Object k = k(a, object);
        final e i = k(a, object);
        final int length = a.length();
        final ArrayList list = new ArrayList();
        Object object2 = object;
        while (object2.H < length && a.charAt(object.H) == 'L') {
            list.add(k(a, object2 = object));
        }
        final ArrayList list2 = list;
        return new Object(k, i, list2.toArray(new k[list2.size()])) {
            oc[] l = (a == null) ? new oc[0] : a;
            k A = (a == null) ? k.l : a;
            k[] H = (a == null) ? new k[0] : a;
            
            @Override
            public String toString() {
                final StringBuffer a = new StringBuffer();
                final String a2 = c.La.a(ca.Aa.k(J.b("_\u007f\u0007n\u001at\u001bi_")));
                final StringBuffer a3 = a;
                oc.k(a3, this.l);
                a3.append(M.a(a2)).append(this.A);
                if (this.H.length > 0) {
                    a.append(c.T.k(c.p.L.k(L.k(c.f.A.q.a("vj;s:f;f8w%#")))));
                    F.k(a, this.H);
                }
                return a.toString();
            }
            
            public k[] k() {
                return this.H;
            }
            
            public k k() {
                return this.A;
            }
            
            public String k() {
                final StringBuffer a = new StringBuffer();
                if (this.l.length > 0) {
                    a.append('<');
                    int i;
                    int n = i = 0;
                    Object object = this;
                    while (i < object.l.length) {
                        this.l[n].k(a);
                        i = ++n;
                        object = this;
                    }
                    a.append('>');
                }
                this.A.k(a);
                int n2;
                int j = n2 = 0;
                Object object2 = this;
                while (j < object2.H.length) {
                    this.H[n2].k(a);
                    j = ++n2;
                    object2 = this;
                }
                return a.toString();
            }
            
            public static String k(final String a) {
                final int n = (0x3 ^ 0x5) << 4;
                final int n2 = 2;
                final int n3 = n ^ (n2 << n2 ^ 0x3);
                final int n4 = (0x2 ^ 0x5) << 4 ^ (3 << 2 ^ 0x1);
                final int length = a.length();
                final char[] array = new char[length];
                int n5;
                int i = n5 = length - 1;
                final char[] array2 = array;
                final char c = (char)n4;
                final int n6 = n3;
                while (i >= 0) {
                    final char[] array3 = array2;
                    final int n7 = n5;
                    final char char1 = a.charAt(n7);
                    --n5;
                    array3[n7] = (char)(char1 ^ n6);
                    if (n5 < 0) {
                        break;
                    }
                    final char[] array4 = array2;
                    final int n8 = n5--;
                    array4[n8] = (char)(a.charAt(n8) ^ c);
                    i = n5;
                }
                return new String(array2);
            }
            
            public oc[] k() {
                return this.l;
            }
        };
    }
    
    public static Da a(final String a) throws La {
        try {
            return k(a);
        }
        catch (final IndexOutOfBoundsException ex) {
            throw k(a);
        }
    }
    
    private static /* synthetic */ e k(final String a, final s a) throws La {
        int a2 = 1;
        String s = a;
        Object object = a;
        Object object2 = a;
        while (true) {
            final int h = object2.H + 1;
            object.H = h;
            if (s.charAt(h) != '[') {
                break;
            }
            ++a2;
            s = a;
            object = a;
            object2 = a;
        }
        return new e(a2, k(a, a)) {
            int A = a;
            F H = a;
            
            @Override
            void k(final StringBuffer a) {
                int n;
                int i = n = 0;
                e e = this;
                while (i < e.A) {
                    i = ++n;
                    e = this;
                    a.append('[');
                }
                this.H.k(a);
            }
            
            public F k() {
                return this.H;
            }
            
            public int k() {
                return this.A;
            }
            
            @Override
            public String toString() {
                final StringBuffer sb = new StringBuffer(this.H.toString());
                int n;
                int i = n = 0;
                e e = this;
                while (i < e.A) {
                    ++n;
                    sb.append(K.a(K.k(Ua.RA.k(g.a("dt")))));
                    i = n;
                    e = this;
                }
                return sb.toString();
            }
        };
    }
    
    public static e k(final String a) throws La {
        try {
            return k(a, new Object((Xa)null) {
                int H;
                
                int k(final String a, int a) throws La {
                    if ((a = a.indexOf(a, this.H)) < 0) {
                        throw k(a);
                    }
                    this.H = a + 1;
                    return a;
                }
                
                {
                    this.H = h;
                }
            }, false);
        }
        catch (final IndexOutOfBoundsException ex) {
            throw k(a);
        }
    }
    
    @Override
    void k(final String a, final String a) {
        this.k(k(this.a(), a, a));
    }
    
    @Override
    public c k(final la a, final Map a) {
        return new dC(a, this.a());
    }
    
    private static /* synthetic */ F k(final String a, final s a) throws La {
        Object k;
        if ((k = k(a, a, true)) == null) {
            k = new F(a.charAt(a.H++)) {
                char H;
                
                @Override
                void k(final StringBuffer a) {
                    a.append(this.H);
                }
                
                @Override
                public String toString() {
                    return aa.I(Character.toString(this.H));
                }
                
                public f k() {
                    return aa.k(this.H);
                }
                
                {
                    this.H = a;
                }
                
                public char k() {
                    return this.H;
                }
            };
        }
        return k;
    }
    
    private static /* synthetic */ oc[] k(final String a, final s a) throws La {
        final ArrayList list = new ArrayList();
        if (a.charAt(a.H) == '<') {
            String s = a;
            Object object = a;
            ++a.H;
            while (s.charAt(object.H) != '>') {
                String s2 = a;
                final int h = a.H;
                final int k = a.k(a, 58);
                final F i = k(a, a, true);
                final ArrayList<e> list2 = new ArrayList<e>();
                Object object2 = a;
                while (s2.charAt(object2.H) == ':') {
                    s2 = a;
                    final boolean a2 = false;
                    ++a.H;
                    final F j = k(a, a, a2);
                    object2 = a;
                    list2.add(j);
                }
                final int a3 = h;
                final int a4 = k;
                final F a5 = i;
                final ArrayList<e> list3 = list2;
                final Object object3 = new Object(a, a3, a4) {
                    e l = a;
                    e[] A = a;
                    String H = a.substring(a, a);
                    
                    public String k() {
                        return this.H;
                    }
                    
                    public e[] k() {
                        return this.A;
                    }
                    
                    public static String k(final String a) {
                        final int n = 2 << 3 ^ 0x5;
                        final int n2 = (0x3 ^ 0x5) << 4 ^ 0x5;
                        final int length = a.length();
                        final char[] array = new char[length];
                        int n3;
                        int i = n3 = length - 1;
                        final char[] array2 = array;
                        final int n4 = n2;
                        final int n5 = n;
                        while (i >= 0) {
                            final char[] array3 = array2;
                            final int n6 = n3;
                            final char c = (char)(a.charAt(n6) ^ n5);
                            --n3;
                            array3[n6] = c;
                            if (n3 < 0) {
                                break;
                            }
                            final char[] array4 = array2;
                            final int n7 = n3;
                            final char char1 = a.charAt(n7);
                            final char c2 = (char)n4;
                            --n3;
                            array4[n7] = (char)(char1 ^ c2);
                            i = n3;
                        }
                        return new String(array2);
                    }
                    
                    {
                        this.H = a;
                        this.l = a;
                        if (a == null) {
                            this.A = new e[0];
                            return;
                        }
                        this.A = a;
                    }
                    
                    void k(final StringBuffer a) {
                        a.append(this.H);
                        if (this.l == null) {
                            a.append(ru.excalibur.launcher.f.c.c.L.b(m.g(c.M.b(u.k("n\u0006>+\"+{&5$3e\u001b(>/7>o")))));
                        }
                        else {
                            a.append(':');
                            this.l.k(a);
                        }
                        int n;
                        int i = n = 0;
                        Object object = this;
                        while (i < object.A.length) {
                            a.append(':');
                            this.A[n].k(a);
                            i = ++n;
                            object = this;
                        }
                    }
                    
                    static void k(final StringBuffer a, final oc[] a) {
                        a.append('<');
                        int i;
                        int n = i = 0;
                        Object array = a;
                        while (i < array.length) {
                            if (n > 0) {
                                a.append(ru.excalibur.launcher.f.f.L.k(m.g(c.M.b(c.c.f.f.g("m{")))));
                            }
                            a.append(a[n]);
                            i = ++n;
                            array = a;
                        }
                        a.append('>');
                    }
                    
                    public e k() {
                        return this.l;
                    }
                    
                    @Override
                    public String toString() {
                        final StringBuffer sb = new StringBuffer(this.k());
                        if (this.l != null) {
                            sb.append(ru.excalibur.launcher.f.c.c.L.b(m.g(c.M.b(u.k("t/,>1$09t"))))).append(this.l.toString());
                        }
                        final int length;
                        if ((length = this.A.length) > 0) {
                            int n;
                            int i = n = 0;
                            int n2 = length;
                            while (i < n2) {
                                StringBuffer sb2;
                                Object object;
                                if (n > 0 || this.l != null) {
                                    (sb2 = sb).append(ru.excalibur.launcher.f.f.L.k(m.g(c.M.b(c.c.f.f.g("{g{")))));
                                    object = this;
                                }
                                else {
                                    (sb2 = sb).append(ru.excalibur.launcher.f.c.c.L.b(m.g(c.M.b(u.k("t/,>1$09t")))));
                                    object = this;
                                }
                                sb2.append(object.A[n].toString());
                                i = ++n;
                                n2 = length;
                            }
                        }
                        return sb.toString();
                    }
                };
                s = a;
                object = a;
                list.add(object3);
            }
            ++a.H;
        }
        final ArrayList list4 = list;
        return list4.toArray(new oc[list4.size()]);
    }
    
    static String k(final String a, final String a, final String a) {
        final HashMap a2 = new HashMap();
        a2.put(a, a);
        return k(a, a2);
    }
    
    public dC(la a, String a) {
        final la la = a;
        final String a2 = a;
        super(a, "Signature");
        a = (la)la.a(a2);
        a = (String)(Object)new byte[2];
        final int n = 1;
        final String a3 = a;
        a3[0] = (byte)(a >>> 8);
        a3[n] = (byte)a;
        this.k((byte[])(Object)a3);
    }
    
    private static /* synthetic */ Da k(final String a) throws La {
        final Object object = new Object(null) {
            int H;
            
            int k(final String a, int a) throws La {
                if ((a = a.indexOf(a, this.H)) < 0) {
                    throw k(a);
                }
                this.H = a + 1;
                return a;
            }
            
            {
                this.H = h;
            }
        };
        final Object k = k(a, object);
        if (a.charAt(object.H++) != '(') {
            throw k(a);
        }
        final ArrayList list = new ArrayList();
        String s = a;
        Object object2 = object;
        while (s.charAt(object2.H) != ')') {
            s = a;
            final Object i = k(a, object);
            object2 = object;
            list.add(i);
        }
        Object object3 = object;
        final Object a2 = object;
        ++a2.H;
        final Object j = k(a, a2);
        final int length = a.length();
        final ArrayList list2 = new ArrayList();
        while (object3.H < length && a.charAt(object.H) == '^') {
            final Object a3 = object;
            ++a3.H;
            final F l;
            if ((l = k(a, a3, false)) instanceof fa) {
                throw k(a);
            }
            list2.add(l);
            object3 = object;
        }
        final ArrayList list3 = list;
        final Object a4 = list3.toArray(new F[list3.size()]);
        final ArrayList list4 = list2;
        return new Object(k, a4, j, list4.toArray(new e[list4.size()])) {
            F[] J = (a == null) ? new F[0] : a;
            F l = (a == null) ? new F(c.a.H.g(G.k(G.g(Sa.b("#%<."))))) {
                char H = a;
                
                @Override
                void k(final StringBuffer a) {
                    a.append(this.H);
                }
                
                @Override
                public String toString() {
                    return aa.I(Character.toString(this.H));
                }
                
                public f k() {
                    return aa.k(this.H);
                }
                
                public char k() {
                    return this.H;
                }
            } : a;
            e[] A = (a == null) ? new e[0] : a;
            oc[] H = (a == null) ? new oc[0] : a;
            
            public String k() {
                final StringBuffer a = new StringBuffer();
                if (this.H.length > 0) {
                    a.append('<');
                    int i;
                    int n = i = 0;
                    Object object = this;
                    while (i < object.H.length) {
                        this.H[n].k(a);
                        i = ++n;
                        object = this;
                    }
                    a.append('>');
                }
                a.append('(');
                int j;
                int n2 = j = 0;
                Object object2 = this;
                while (j < object2.J.length) {
                    this.J[n2].k(a);
                    j = ++n2;
                    object2 = this;
                }
                a.append(')');
                this.l.k(a);
                if (this.A.length > 0) {
                    int n3;
                    int k = n3 = 0;
                    Object object3 = this;
                    while (k < object3.A.length) {
                        a.append('^');
                        this.A[n3].k(a);
                        k = ++n3;
                        object3 = this;
                    }
                }
                return a.toString();
            }
            
            public static String k(final String a) {
                final int n = 5 << 4;
                final int n2 = 1;
                final int n3 = n ^ n2 << n2;
                final int n4 = (0x3 ^ 0x5) << 3 ^ 0x3;
                final int length = a.length();
                final char[] array = new char[length];
                int n5;
                int i = n5 = length - 1;
                final char[] array2 = array;
                final int n6 = n4;
                final int n7 = n3;
                while (i >= 0) {
                    final char[] array3 = array2;
                    final int n8 = n5;
                    final char c = (char)(a.charAt(n8) ^ n7);
                    --n5;
                    array3[n8] = c;
                    if (n5 < 0) {
                        break;
                    }
                    final char[] array4 = array2;
                    final int n9 = n5;
                    final char char1 = a.charAt(n9);
                    final char c2 = (char)n6;
                    --n5;
                    array4[n9] = (char)(char1 ^ c2);
                    i = n5;
                }
                return new String(array2);
            }
            
            public F k() {
                return this.l;
            }
            
            public e[] k() {
                return this.A;
            }
            
            @Override
            public String toString() {
                final StringBuffer a = new StringBuffer();
                final String g = ru.excalibur.launcher.p.g.g(c.d.i.a(aa.D("\u0003!")));
                final StringBuffer a2 = a;
                oc.k(a2, this.H);
                a2.append(ru.excalibur.launcher.f.d.f.g.g(g));
                final String k = G.k(G.g(Sa.b("|j")));
                final StringBuffer a3 = a;
                F.k(a3, this.J);
                a3.append(c.a.H.g(k));
                a.append(this.l);
                if (this.A.length > 0) {
                    a.append(ru.excalibur.launcher.f.d.f.g.g(ru.excalibur.launcher.p.g.g(c.d.i.a(aa.D("\u0003}K{L~P)")))));
                    F.k(a, this.A);
                }
                return a.toString();
            }
            
            public F[] k() {
                return this.J;
            }
            
            public oc[] k() {
                return this.H;
            }
        };
    }
    
    private static /* synthetic */ La k(final String a) {
        return new La(new StringBuilder().insert(0, ru.excalibur.launcher.f.c.c.L.b(La.a(Ga.k(Yc.m.k("c;ezr3f4`.t(d`!"))))).append(a).toString());
    }
    
    public static u k(final String a) throws La {
        try {
            return a(a);
        }
        catch (final IndexOutOfBoundsException ex) {
            throw k(a);
        }
    }
    
    private static /* synthetic */ k k(final String a, final s a, k a) throws La {
        final int n = ++a.H;
        char c;
        while ((c = a.charAt(a.H++)) != '$' && c != '<' && c != ';') {}
        final int n2 = a.H - 1;
        String a2;
        int a3;
        int a4;
        Object a5;
        if (c == '<') {
            final Object k = k(a, a);
            c = a.charAt(a.H++);
            a2 = a;
            a3 = n;
            a4 = n2;
            a5 = k;
        }
        else {
            final Object array = null;
            a2 = a;
            a3 = n;
            a4 = n2;
            a5 = array;
        }
        a = k.k(a2, a3, a4, a5, a);
        if (c == '$' || c == '.') {
            --a.H;
            return k(a, a, a);
        }
        return a;
    }
    
    @Override
    void a(final Map a) {
        this.k(k(this.a(), a));
    }
    
    dC(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public void k(final String a) {
        Za.a(this.k().a(a), this.S, 0);
    }
    
    private static /* synthetic */ e k(final String a, final s a, final boolean a) throws La {
        final int h;
        switch (a.charAt(h = a.H)) {
            case 'L': {
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                return k(a, a, null);
            }
            case 'T': {
                return new e(a, h + 1, a.k(a, 59)) {
                    String H = a;
                    
                    {
                        this.H = a.substring(a, a);
                    }
                    
                    @Override
                    public String toString() {
                        return this.H;
                    }
                    
                    public String g() {
                        return this.H;
                    }
                    
                    @Override
                    void k(final StringBuffer a) {
                        a.append('T').append(this.H).append(';');
                    }
                };
            }
            case '[': {
                return k(a, a);
            }
            default: {
                if (a) {
                    return null;
                }
                throw k(a);
            }
        }
    }
    
    public static F k(final String a) throws La {
        try {
            return k(a, new Object((Xa)null) {
                int H = h;
                
                int k(final String a, int a) throws La {
                    if ((a = a.indexOf(a, this.H)) < 0) {
                        throw k(a);
                    }
                    this.H = a + 1;
                    return a;
                }
            });
        }
        catch (final IndexOutOfBoundsException ex) {
            throw k(a);
        }
    }
    
    public String a() {
        return this.k().a(Za.a(this.k(), 0));
    }
}
