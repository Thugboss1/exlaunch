// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import java.util.Iterator;
import c.h.f.A;
import c.f.aa;
import c.f.Ja;
import c.N;
import c.k.g;
import c.p.f.K;
import ru.excalibur.launcher.f.c.c.L;
import java.util.List;
import c.f.j;
import c.ca;
import c.La;
import c.f.U;
import c.f;
import c.y;
import java.util.Hashtable;
import java.util.WeakHashMap;

public class a implements B
{
    private static WeakHashMap k;
    private static final int G = 0;
    private static final int J = -1;
    private Hashtable l;
    private y A;
    private static final String H = "<invalid>";
    
    private /* synthetic */ F k(final f a, final String a, final int[] a, final int[] a, final String[] a, final boolean a) throws M {
        Object object = null;
        final j k;
        if ((k = a.k()) != null) {
            final List i;
            final int size = (i = k.k()).size();
            int n;
            int j = n = 0;
            int n2 = size;
            while (j < n2) {
                final U a2;
                final int l;
                if ((a2 = i.get(n)).k().equals(a) && (a2.k() & 0x40) == 0x0 && (l = this.k(a2.a(), a, a, a)) != -1) {
                    final Object object2 = new Object(a, a2, l) {
                        public U l;
                        public int A;
                        public f H;
                        
                        public boolean k() {
                            return (this.l.k() & 0x8) != 0x0;
                        }
                        
                        {
                            this.H = a;
                            this.l = a;
                            this.A = a;
                        }
                        
                        public static String k(final String a) {
                            final int n = 0x3 ^ 0x5;
                            final char c = '\u0003';
                            final int n2 = n << c ^ 0x4;
                            final int length = a.length();
                            final char[] array = new char[length];
                            int n3;
                            int i = n3 = length - 1;
                            final char[] array2 = array;
                            final char c2 = (char)n2;
                            final char c3 = c;
                            while (i >= 0) {
                                final char[] array3 = array2;
                                final int n4 = n3;
                                final char char1 = a.charAt(n4);
                                --n3;
                                array3[n4] = (char)(char1 ^ c3);
                                if (n3 < 0) {
                                    break;
                                }
                                final char[] array4 = array2;
                                final int n5 = n3--;
                                array4[n5] = (char)(a.charAt(n5) ^ c2);
                                i = n3;
                            }
                            return new String(array2);
                        }
                    };
                    if (l == 0) {
                        return object2;
                    }
                    if (object == null || object.A > l) {
                        object = object2;
                    }
                }
                j = ++n;
                n2 = size;
            }
        }
        f f;
        if (a) {
            object = null;
            f = a;
        }
        else {
            if (object != null) {
                return object;
            }
            f = a;
        }
        final boolean b = La.b(f.k());
        try {
            final f g;
            final Object m;
            if (!b && (g = a.g()) != null && (m = this.k(g, a, a, a, a, a)) != null) {
                return m;
            }
        }
        catch (final ca ca) {}
        try {
            final f[] k2;
            final int length = (k2 = a.k()).length;
            int n4;
            int n3 = n4 = 0;
            int n5 = length;
            while (n3 < n5) {
                final Object k3;
                if ((k3 = this.k(k2[n4], a, a, a, a, a)) != null) {
                    return k3;
                }
                n3 = ++n4;
                n5 = length;
            }
            final f g2;
            final Object k4;
            if (b && (g2 = a.g()) != null && (k4 = this.k(g2, a, a, a, a, a)) != null) {
                return k4;
            }
        }
        catch (final ca ca2) {}
        return object;
    }
    
    public String g(final String a) throws M {
        if (a == null) {
            return null;
        }
        return k(this.k(a).k());
    }
    
    public static f k(final f a) throws M {
        try {
            final f g;
            if ((g = a.g()) != null) {
                return g;
            }
        }
        catch (final ca ca) {}
        throw new M(new StringBuilder().insert(0, g.k(c.f.h.f.g(K.a(L.k("c\u0019n\u0016o\f \u001ei\u0016dXt\u0010eXs\rp\u001drXc\u0014a\u000bsXo\u001e "))))).append(a.k()).toString());
    }
    
    public N a(String a2, final c.h.f.K a) throws M {
        a2 = (String)this.a(a2, false);
        try {
            return ((f)a2).k(a.a());
        }
        catch (final ca a2) {
            throw new M(new StringBuilder().insert(0, E.g(aa.l(Ja.b(c.f.c.B.C("\\k\u0012wGgZ$TmWhV>\u0012"))))).append(a.a()).toString());
        }
    }
    
    public static String a(final String a) {
        return a.replace('/', '.');
    }
    
    public static int k(c.h.f.g a) {
        int n = 0;
    Label_0005:
        while (true) {
            c.h.f.g g = a;
            while (g != null) {
                final A a2 = (A)a.g();
                a = a.k();
                switch (a2.k()) {
                    case 335: {
                        n |= 0x8;
                        g = a;
                        continue;
                    }
                    case 315: {
                        n |= 0x10;
                        g = a;
                        continue;
                    }
                    case 338: {
                        n |= 0x20;
                        g = a;
                        continue;
                    }
                    case 300: {
                        final int n2 = n;
                        while (false) {}
                        while (false) {}
                        while (false) {}
                        while (false) {}
                        n = (n2 | 0x400);
                        g = a;
                        continue;
                    }
                    case 332: {
                        n |= 0x1;
                        g = a;
                        continue;
                    }
                    case 331: {
                        n |= 0x4;
                        g = a;
                        continue;
                    }
                    case 330: {
                        n |= 0x2;
                        g = a;
                        continue;
                    }
                    case 345: {
                        n |= 0x40;
                        g = a;
                        continue;
                    }
                    case 342: {
                        n |= 0x80;
                        g = a;
                        continue;
                    }
                    case 347: {
                        n |= 0x800;
                        break;
                    }
                }
                continue Label_0005;
            }
            break;
        }
        return n;
    }
    
    static {
        a.k = new WeakHashMap();
    }
    
    public F k(final f a, f a, final U a, final String a, final int[] a, final int[] a, final String[] a) throws M {
        Object o = null;
        final int k;
        if (a != null && a == a && a.k().equals(a) && (k = this.k(a.a(), a, a, a)) != -1) {
            a = (f)new Object(a, a, k) {
                public U l = a;
                public int A = a;
                public f H = a;
                
                public boolean k() {
                    return (this.l.k() & 0x8) != 0x0;
                }
                
                public static String k(final String a) {
                    final int n = 0x3 ^ 0x5;
                    final char c = '\u0003';
                    final int n2 = n << c ^ 0x4;
                    final int length = a.length();
                    final char[] array = new char[length];
                    int n3;
                    int i = n3 = length - 1;
                    final char[] array2 = array;
                    final char c2 = (char)n2;
                    final char c3 = c;
                    while (i >= 0) {
                        final char[] array3 = array2;
                        final int n4 = n3;
                        final char char1 = a.charAt(n4);
                        --n3;
                        array3[n4] = (char)(char1 ^ c3);
                        if (n3 < 0) {
                            break;
                        }
                        final char[] array4 = array2;
                        final int n5 = n3--;
                        array4[n5] = (char)(a.charAt(n5) ^ c2);
                        i = n3;
                    }
                    return new String(array2);
                }
            };
            if (k == 0) {
                return (F)a;
            }
            o = a;
        }
        final Object i;
        if ((i = this.k(a, a, a, a, a, o != null)) != null) {
            return i;
        }
        return (F)o;
    }
    
    public static int k() {
        return a.k.size();
    }
    
    public f k(final c.h.f.E a) throws M {
        return this.k(a.g(), a.a(), a.a());
    }
    
    public f a(final String a, final boolean a2) throws M {
        final Hashtable k;
        final Object value;
        if ((value = (k = this.k()).get(a)) == "<invalid>") {
            throw new M(new StringBuilder().insert(0, E.g(aa.l(K.a(L.k("Z#\u0014?A/\\lW U?Gv\u0014"))))).append(a).toString());
        }
        if (value != null) {
            try {
                return this.A.b((String)value);
            }
            catch (final ca ca) {}
        }
        f f;
        Hashtable hashtable;
        String s;
        f f2;
        try {
            f = this.k(a, a2);
            hashtable = k;
            s = a;
            f2 = f;
        }
        catch (final ca a2) {
            f = this.a(a);
            hashtable = k;
            s = a;
            f2 = f;
        }
        hashtable.put(s, f2.k());
        return f;
    }
    
    public N k(String a, c.h.f.K a, final c.h.f.B a) throws I {
        a = (c.h.f.K)a.a();
        f a2;
        c.h.f.K a3;
        try {
            a2 = this.a(a(a), true);
            a3 = a;
        }
        catch (final M m) {
            throw new I(new StringBuilder().insert(0, a).append(g.k(aa.l(K.a(c.f.c.B.C("W"))))).append((String)a).toString(), a);
        }
        try {
            return a2.k((String)a3);
        }
        catch (final ca ca) {
            a = k(a2.k());
            throw new I(new StringBuilder().insert(0, a).append(E.g(c.f.h.f.g(Ja.b(L.k("n"))))).append((String)a).toString(), a);
        }
    }
    
    public String k(final c.h.f.g a) throws M {
        if (a == null) {
            return null;
        }
        return k(this.k(a).k());
    }
    
    public static f k(final f a, final String a) throws M {
        try {
            final f[] k = a.k();
            for (int i = 0; i < k.length; ++i) {
                if (k[i].k().equals(a)) {
                    return k[i];
                }
            }
            throw new M(new StringBuilder().insert(0, g.k(aa.l(Ja.b(c.f.c.B.C("*U'Z&@iR Z-\u0014=\\,\u0014:A9Q;\u0014 Z,@;R(W,\u0014"))))).append(a).append(E.g(c.f.h.f.g(K.a(L.k("\u0015iS&"))))).append(a.k()).toString());
        }
        catch (final ca ca) {}
        throw new M(new StringBuilder().insert(0, g.k(aa.l(Ja.b(c.f.c.B.C("*U'Z&@iR Z-\u0014=\\,\u0014:A9Q;\u0014 Z,@;R(W,\u0014"))))).append(a).append(E.g(c.f.h.f.g(K.a(L.k("\u0015iS&"))))).append(a.k()).toString());
    }
    
    private /* synthetic */ f a(final String a) throws M {
        if (a.indexOf(46) < 0) {
            final Iterator k = this.A.k();
        Label_0020:
            while (true) {
                Iterator iterator = k;
                while (iterator.hasNext()) {
                    final String s = k.next();
                    final String string = new StringBuilder().insert(0, s).append('.').append(a).toString();
                    try {
                        return this.A.b(string);
                    }
                    catch (final ca ca) {
                        final String s2 = s;
                        final StringBuilder sb = new StringBuilder();
                        final int n = 0;
                        final String s3 = "V";
                        final String s4 = c.f.c.B.C(s3);
                        final String s5 = K.a(s4);
                        final String s6 = aa.l(s5);
                        final String s7 = g.k(s6);
                        final StringBuilder sb2 = sb.insert(n, s7);
                        final String s8 = a;
                        final StringBuilder sb3 = sb2.append(s8);
                        final String s9 = sb3.toString();
                        final boolean b = s2.endsWith(s9);
                        if (b) {
                            final a a2 = this;
                            final y y = a2.A;
                            final String s10 = s;
                            return y.b(s10);
                        }
                        continue Label_0020;
                    }
                    try {
                        final String s2 = s;
                        final StringBuilder sb = new StringBuilder();
                        final int n = 0;
                        final String s3 = "V";
                        final String s4 = c.f.c.B.C(s3);
                        final String s5 = K.a(s4);
                        final String s6 = aa.l(s5);
                        final String s7 = g.k(s6);
                        final StringBuilder sb2 = sb.insert(n, s7);
                        final String s8 = a;
                        final StringBuilder sb3 = sb2.append(s8);
                        final String s9 = sb3.toString();
                        final boolean b = s2.endsWith(s9);
                        if (b) {
                            final a a2 = this;
                            final y y = a2.A;
                            final String s10 = s;
                            return y.b(s10);
                        }
                        continue Label_0020;
                    }
                    catch (final ca ca2) {
                        iterator = k;
                        continue;
                    }
                    break;
                }
                break;
            }
        }
        this.k().put(a, "<invalid>");
        throw new M(new StringBuilder().insert(0, E.g(c.f.h.f.g(Ja.b(L.k("$\u0003j\u001f?\u000f\"L)\u0000+\u001f9Vj"))))).append(a).toString());
    }
    
    public f k(final String a) throws M {
        return this.a(a(a), false);
    }
    
    public f k(final c.h.f.g a) throws M {
        return this.a(c.h.f.E.k(a, '.'), false);
    }
    
    private /* synthetic */ Hashtable k() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        c/h/a.l:Ljava/util/Hashtable;
        //     4: dup            
        //     5: astore_1       
        //     6: ifnonnull       94
        //     9: ldc             Lc/h/a;.class
        //    11: dup            
        //    12: astore_2       
        //    13: monitorenter   
        //    14: getstatic       c/h/a.k:Ljava/util/WeakHashMap;
        //    17: aload_0         /* a */
        //    18: getfield        c/h/a.A:Lc/y;
        //    21: invokevirtual   java/util/WeakHashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    24: checkcast       Ljava/lang/ref/WeakReference;
        //    27: dup            
        //    28: astore_3       
        //    29: ifnull          40
        //    32: aload_3        
        //    33: invokevirtual   java/lang/ref/WeakReference.get:()Ljava/lang/Object;
        //    36: checkcast       Ljava/util/Hashtable;
        //    39: astore_1       
        //    40: aload_1        
        //    41: ifnonnull       71
        //    44: new             Ljava/util/Hashtable;
        //    47: dup            
        //    48: invokespecial   java/util/Hashtable.<init>:()V
        //    51: astore_1       
        //    52: getstatic       c/h/a.k:Ljava/util/WeakHashMap;
        //    55: aload_0         /* a */
        //    56: getfield        c/h/a.A:Lc/y;
        //    59: new             Ljava/lang/ref/WeakReference;
        //    62: dup            
        //    63: aload_1        
        //    64: invokespecial   java/lang/ref/WeakReference.<init>:(Ljava/lang/Object;)V
        //    67: invokevirtual   java/util/WeakHashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    70: pop            
        //    71: aload_2        
        //    72: monitorexit    
        //    73: aload_0         /* a */
        //    74: aload_1        
        //    75: goto            91
        //    78: pop            
        //    79: pop            
        //    80: pop            
        //    81: pop            
        //    82: astore          4
        //    84: aload_2        
        //    85: monitorexit    
        //    86: aload           4
        //    88: athrow         
        //    89: aload_0         /* a */
        //    90: aload_1        
        //    91: putfield        c/h/a.l:Ljava/util/Hashtable;
        //    94: aload_1        
        //    95: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  14     73     82     89     Any
        //  82     86     82     89     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:563)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:129)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    private static /* synthetic */ void k() throws M {
        throw new M(E.g(c.f.h.f.g(Ja.b(c.f.c.B.C("f\u001ct\u001cl")))));
    }
    
    static String k(final int a) throws M {
        final String s = "";
        switch (a) {
            case 301: {
                final String a2 = ".N#M)@\"";
                while (false) {}
                final String k = L.k(a2);
                while (false) {}
                final String b = Ja.b(k);
                while (false) {}
                final String g = c.f.h.f.g(b);
                while (false) {}
                return c.k.g.k(g);
            }
            case 306: {
                return E.g(aa.l(K.a(c.f.c.B.C(">\u0016<\f"))));
            }
            case 303: {
                return g.k(c.f.h.f.g(Ja.b(L.k("C5U)"))));
            }
            case 334: {
                return E.g(aa.l(K.a(c.f.c.B.C("\r5\u0011/\n"))));
            }
            case 324: {
                return g.k(c.f.h.f.g(Ja.b(L.k("%O8"))));
            }
            case 326: {
                return E.g(aa.l(K.a(c.f.c.B.C("1\u00113\u0019"))));
            }
            case 317: {
                return g.k(c.f.h.f.g(Ja.b(L.k("*M#@8"))));
            }
            case 312: {
                return E.g(aa.l(K.a(c.f.c.B.C("9\u0011(\u001c1\u001b"))));
            }
            case 344: {
                return g.k(c.f.h.f.g(Ja.b(L.k("W#H("))));
            }
            default: {
                k();
                return s;
            }
        }
    }
    
    public static int k(final char a) throws M {
        switch (a) {
            case 'Z': {
                return 301;
            }
            case 'C': {
                return 306;
            }
            case 'B': {
                final int n = 303;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                return n;
            }
            case 'S': {
                return 334;
            }
            case 'I': {
                return 324;
            }
            case 'J': {
                return 326;
            }
            case 'F': {
                return 317;
            }
            case 'D': {
                return 312;
            }
            case 'V': {
                return 344;
            }
            case 'L':
            case '[': {
                return 307;
            }
            default: {
                k();
                return 344;
            }
        }
    }
    
    public a(final y a) {
        final Hashtable l = null;
        this.l = l;
        this.A = a;
    }
    
    public y k() {
        return this.A;
    }
    
    private /* synthetic */ f k(String a, final boolean a) throws ca {
        f f = null;
        f b;
        do {
            try {
                f = (b = this.A.b(a));
            }
            catch (final ca ca) {
                final int lastIndex = a.lastIndexOf(46);
                if (a || lastIndex < 0) {
                    throw ca;
                }
                final StringBuffer sb = new StringBuffer(a);
                sb.setCharAt(lastIndex, '$');
                a = sb.toString();
                b = f;
            }
        } while (b == null);
        return f;
    }
    
    public f k(int a, final int a, String a) throws M {
        String a2;
        int n;
        if (a == 307) {
            a = (String)this.k(a);
            if (a <= 0) {
                return (f)a;
            }
            a2 = ((f)a).k();
            n = a;
        }
        else {
            a2 = k(a);
            n = a;
        }
        while (true) {
            --a;
            if (n <= 0) {
                break;
            }
            a2 = new StringBuilder().insert(0, a2).append(E.g(c.f.h.f.g(Ja.b(c.f.c.B.C("&]"))))).toString();
            n = a;
        }
        return this.a(a2, false);
    }
    
    public N k(final String a, final c.h.f.K a) throws M {
        return this.a(a(a), a);
    }
    
    private /* synthetic */ int k(final String a, final int[] a, final int[] a, final String[] a) throws M {
        int n = 0;
        int n2 = 1;
        final int length;
        if ((length = a.length) != aa.a(a)) {
            return -1;
        }
        final int length2 = a.length();
        int n3 = 0;
        int i = n2;
        int n4 = length2;
        while (i < n4) {
            char char1;
            if ((char1 = a.charAt(n2++)) == ')') {
                if (n3 == length) {
                    return n;
                }
                return -1;
            }
            else {
                if (n3 >= length) {
                    return -1;
                }
                int n5 = 0;
                char char2 = '\0';
                while (char2 == '[') {
                    char2 = a.charAt(n2++);
                    ++n5;
                    char1 = char2;
                }
                if (a[n3] == 412) {
                    if (n5 == 0 && char1 != 'L') {
                        return -1;
                    }
                    if (char1 == 'L') {
                        n2 = a.indexOf(59, n2) + 1;
                    }
                }
                else if (a[n3] != n5) {
                    if (n5 != 0 || char1 != 'L' || !a.startsWith(g.k(aa.l(K.a(L.k("X`D`\u001dmSoU.}cXdQu\t")))), n2)) {
                        return -1;
                    }
                    ++n;
                    if ((n2 = a.indexOf(59, n2) + 1) <= 0) {
                        return -1;
                    }
                }
                else if (char1 == 'L') {
                    final int index;
                    if ((index = a.indexOf(59, n2)) < 0 || a[n3] != 307) {
                        return -1;
                    }
                    int n6 = 0;
                    Label_0401: {
                        final String substring;
                        if (!(substring = a.substring(n2, index)).equals(a[n3])) {
                            final f k = this.k(a[n3]);
                            try {
                                if (k.k(this.k(substring))) {
                                    n6 = index;
                                    ++n;
                                    break Label_0401;
                                }
                                return -1;
                            }
                            catch (final ca ca) {
                                ++n;
                            }
                        }
                        n6 = index;
                    }
                    n2 = n6 + 1;
                }
                else {
                    final int j = k(char1);
                    final int n7 = a[n3];
                    if (j != n7) {
                        if (j != 324 || (n7 != 334 && n7 != 303 && n7 != 306)) {
                            return -1;
                        }
                        ++n;
                    }
                }
                ++n3;
                i = n2;
                n4 = length2;
            }
        }
        return -1;
    }
    
    public static String k(final String a) {
        return a.replace('.', '/');
    }
}
