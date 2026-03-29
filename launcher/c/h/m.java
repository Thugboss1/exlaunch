// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import c.f.ja;
import c.N;
import c.h.f.F;
import c.ba;
import c.h.f.I;
import c.h.f.b;
import c.h.f.K;
import c.h.f.D;
import c.l;
import c.Da;
import c.La;
import c.a;
import c.p.f.g;
import ru.excalibur.launcher.f.f.L;
import c.p.i;
import c.f.h.J;
import c.f;
import c.h.f.B;
import c.f.c;
import c.f.ca;
import c.f.mb;

public class m
{
    public static final String k = "$_";
    public static final String G = "$proceed";
    public static final String J = "$0";
    E l;
    private mb A;
    A H;
    
    public boolean a(ca a, final int a) throws M {
        if ((a = (ca)a.k("LocalVariableTable")) == null) {
            return false;
        }
        final int a2 = ((ja)a).a();
        int a3;
        int i = a3 = 0;
        int n = a2;
        while (i < n) {
            final int l;
            if ((l = ((ja)a).l(a3)) < a) {
                this.H.k(((ja)a).a(a3), ((ja)a).k(a3), l, this.l);
            }
            i = ++a3;
            n = a2;
        }
        return true;
    }
    
    public void k(final int a) {
        this.H.k(a);
    }
    
    public static B k(final String a, final E a) throws M {
        return new h(new H(a)).g(a);
    }
    
    public int k(final f[] a, final boolean a) throws M {
        return this.H.k(a, a, c.c.f.f.a(i.a(ru.excalibur.launcher.j.B.b(c.f.h.J.b("7")))), g.g(c.c.f.M.k(L.a(c.f.A.q.a("|\u000e*\b+")))), c.c.f.f.a(i.a(ru.excalibur.launcher.j.B.b(c.f.h.J.b("|7")))), this.l);
    }
    
    public mb k(final a a, String a) throws M {
        try {
            this.k(a.a(), La.l(a.k()));
            f a2;
            m m;
            f a3;
            if (a instanceof Da) {
                this.H.k((Da)a);
                a2 = ((Da)a).g();
                m = this;
                a3 = a2;
            }
            else {
                a2 = f.J;
                m = this;
                a3 = a2;
            }
            m.k(a3, false);
            final boolean a4 = a2 == f.J;
            m i;
            if (a == null) {
                i = this;
                k(this.A, a2);
            }
            else {
                a = (String)new h(new H(a));
                final E a5 = new E(this.l);
                final String s = a;
                a = (String)((h)s).B(a5);
                if (((h)s).k()) {
                    throw new M(g.g(c.p.i.a(L.a(c.f.A.q.a("4N%\u0006-C4N/BoE/H3R2S#R/T`D/B9\u0006-S3R`D%\u00063S2T/S.B%B`D9\u0006;[")))));
                }
                boolean a6 = false;
                if (a instanceof c.l) {
                    a6 = !((c.l)a).g();
                }
                i = this;
                this.H.k((D)a, a6, a4);
            }
            return i.A;
        }
        catch (final c.ca ca) {
            throw new M(ca.toString());
        }
    }
    
    public boolean k(ca a, final int a) throws M {
        if ((a = (ca)a.k("LocalVariableTable")) == null) {
            return false;
        }
        final int a2 = ((ja)a).a();
        int a3;
        int i = a3 = 0;
        int n = a2;
        while (i < n) {
            final ca ca = a;
            final int a4 = ((ja)ca).a(a3);
            final int k = ((ja)ca).k(a3);
            if (a4 <= a && a < a4 + k) {
                this.H.k(((ja)a).a(a3), ((ja)a).k(a3), ((ja)a).l(a3), this.l);
            }
            i = ++a3;
            n = a2;
        }
        return true;
    }
    
    public int k(final f a, final String a) throws M {
        return this.H.k(a, a, this.l);
    }
    
    public void k(final B a) throws M {
        if (a != null) {
            this.H.g(a);
        }
    }
    
    private /* synthetic */ a k(h a2, c.h.f.J a) throws M {
        final int k = a.k(a.a());
        final f[] a3 = this.H.a(a);
        final f[] i = this.H.k(a);
        this.k(a3, La.l(k));
        a = a2.k(this.l, a);
        try {
            if (a.k()) {
                a2 = (h)new c.l(a3, this.H.k());
                final f[] a4 = i;
                final h h = a2;
                final c.h.f.J j = a;
                ((a)a2).k(k);
                j.k(this.H);
                ((a)h).a().k(this.A.k());
                ((a)h).k(a4);
                return (a)a2;
            }
            final c.h.f.J l = a;
            a2 = (h)l.k();
            final f m;
            this.k(m = this.H.H.k((c.h.f.E)a2), false);
            final Da a5 = new Da(m, ((c.h.f.E)a2).k().a(), a3, this.H.k());
            final c.h.f.J j2 = a;
            a5.k(k);
            this.H.k(a5);
            j2.k(this.H);
            Da da;
            f[] a6;
            if (l.k() != null) {
                (da = a5).a().k(this.A.k());
                a6 = i;
            }
            else {
                (da = a5).k(k | 0x400);
                a6 = i;
            }
            da.k(a6);
            return a5;
        }
        catch (final c.ca a2) {
            throw new M(((Throwable)a2).toString());
        }
    }
    
    public void a(final String a, final String a) throws M {
        class r implements L
        {
            final /* synthetic */ m l;
            final /* synthetic */ String A;
            final /* synthetic */ String H;
            
            @Override
            public void k(final A a, mb a, final c.h.f.g a) throws M {
                a = (mb)I.k((B)(a = (mb)c.h.f.a.k(35, new K(this.A), new b(this.H))), a);
                a.g((B)a);
                a.g();
            }
            
            r(final m a, final String a2, final String h) {
                this.l = a;
                this.A = a2;
                this.H = h;
            }
            
            @Override
            public void k(final c.h.g a, final c.h.f.g a) throws M {
                I.k((B)c.h.f.a.k(35, new K(this.A), new b(this.H)), a).k(a);
                a.a();
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: astore_1        /* a */
        //     2: aload_2         /* a */
        //     3: astore_2        /* a */
        //     4: new             Lc/h/r;
        //     7: dup            
        //     8: aload_0         /* a */
        //     9: aload_1         /* a */
        //    10: aload_2         /* a */
        //    11: invokespecial   c/h/r.<init>:(Lc/h/m;Ljava/lang/String;Ljava/lang/String;)V
        //    14: astore_1        /* a */
        //    15: aload_0         /* a */
        //    16: getfield        c/h/m.H:Lc/h/A;
        //    19: aload_1         /* a */
        //    20: ldc             "$proceed"
        //    22: invokevirtual   c/h/A.k:(Lc/h/L;Ljava/lang/String;)V
        //    25: return         
        //    Exceptions:
        //  throws c.h.M
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:419)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:207)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1106)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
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
    
    private static /* synthetic */ void k(final mb a, final f a) {
        int a2;
        int a3;
        int n;
        if (a instanceof ba) {
            n = (((a2 = ((ba)a).a()) == 175) ? (a3 = 14) : ((a2 == 174) ? (a3 = 11) : ((a2 == 173) ? (a3 = 9) : ((a2 == 177) ? (a3 = 0) : (a3 = 3)))));
        }
        else {
            a2 = 176;
            n = (a3 = 1);
        }
        if (n != 0) {
            a.E(a3);
        }
        a.E(a2);
    }
    
    public void k(final c.h.L a) {
        this.H.k(a, "$proceed");
    }
    
    public void a(String a) throws M {
        a = (String)k(a, this.l);
        this.k((B)a);
    }
    
    public void k(final String a, final String a, final String a, final String a, final int a) throws M {
        class e implements L
        {
            final /* synthetic */ String k;
            final /* synthetic */ B G;
            final /* synthetic */ String J;
            final /* synthetic */ int l;
            final /* synthetic */ String A;
            final /* synthetic */ m H;
            
            e(final m a, final B g, final int l, final String a2, final String j, final String k) {
                this.H = a;
                this.G = g;
                this.l = l;
                this.A = a2;
                this.J = j;
                this.k = k;
            }
            
            @Override
            public void k(final c.h.g a, final c.h.f.g a) throws M {
                a.k(this.G, this.J, this.k, this.A, a);
            }
            
            @Override
            public void k(final A a, final mb a, final c.h.f.g a) throws M {
                a.k(this.G, this.l, this.A, a);
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: new             Lc/h/H;
        //     7: dup            
        //     8: aload_1         /* a */
        //     9: invokespecial   c/h/H.<init>:(Ljava/lang/String;)V
        //    12: invokespecial   c/h/h.<init>:(Lc/h/H;)V
        //    15: aload_0         /* a */
        //    16: getfield        c/h/m.l:Lc/h/E;
        //    19: invokevirtual   c/h/h.g:(Lc/h/E;)Lc/h/f/B;
        //    22: astore_1        /* a */
        //    23: new             Lc/h/e;
        //    26: dup            
        //    27: aload_0         /* a */
        //    28: aload_1         /* a */
        //    29: iload           a
        //    31: aload           a
        //    33: aload_2         /* a */
        //    34: aload_3         /* a */
        //    35: invokespecial   c/h/e.<init>:(Lc/h/m;Lc/h/f/B;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
        //    38: astore_1        /* a */
        //    39: aload_0         /* a */
        //    40: getfield        c/h/m.H:Lc/h/A;
        //    43: aload_1         /* a */
        //    44: ldc             "$proceed"
        //    46: invokevirtual   c/h/A.k:(Lc/h/L;Ljava/lang/String;)V
        //    49: return         
        //    Exceptions:
        //  throws c.h.M
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:419)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:207)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1106)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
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
    
    public int k(final String a, final f[] a, final boolean a, final int a, final boolean a) throws M {
        return this.H.k(a, a, c.c.f.f.a(c.c.f.M.k(ru.excalibur.launcher.j.B.b(c.f.h.J.b("I")))), g.g(i.a(L.a(c.f.A.q.a("\u0002!T'U")))), c.c.f.f.a(c.c.f.M.k(ru.excalibur.launcher.j.B.b(c.f.h.J.b("SI")))), a, a, a, this.l);
    }
    
    public void k(String a) throws M {
        a = (String)new h(new H(a));
        final E a2 = new E(this.l);
    Label_0028:
        while (true) {
            String s = a;
            while (((h)s).k()) {
                final D b;
                if ((b = ((h)a).B(a2)) == null) {
                    continue Label_0028;
                }
                s = a;
                b.k(this.H);
            }
            break;
        }
    }
    
    public mb k() {
        return this.A;
    }
    
    public void k(final f a) {
        this.H.a(a);
    }
    
    public m(final f a) {
        this(new mb(a.k().a(), 0, 0), a);
    }
    
    private /* synthetic */ N k(final F a) throws M, c.M {
        final c.h.f.E k = a.k();
        final N n;
        (n = new N(this.H.H.k(k), k.k().a(), this.H.k()) {
            private B H = h;
            
            protected void k(final B a) {
                this.H = a;
            }
            
            @Override
            protected B k() {
                return this.H;
            }
        }).k(a.k(a.a()));
        if (a.b() != null) {
            n.k(a.b());
        }
        return n;
    }
    
    public static String a(final String a) {
        final int n = 4;
        final int n2 = n << n;
        final int n3 = 1;
        final int n4 = n2 ^ n3 << n3;
        final int n5 = 5 << 3 ^ 0x3;
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final char c = (char)n5;
        final int n7 = n4;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n8 = n6;
            final char char1 = a.charAt(n8);
            --n6;
            array3[n8] = (char)(char1 ^ n7);
            if (n6 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n9 = n6--;
            array4[n9] = (char)(a.charAt(n9) ^ c);
            i = n6;
        }
        return new String(array2);
    }
    
    public m(final mb a, final f a) {
        this.H = new A(a, a, a.k());
        this.l = new E();
        this.A = a;
    }
    
    public void k(final String a, final String a) throws M {
        class d implements L
        {
            final /* synthetic */ B l;
            final /* synthetic */ String A;
            final /* synthetic */ m H;
            
            @Override
            public void k(final c.h.g a, final c.h.f.g a) throws M {
                B k = new b(this.A);
                if (this.l != null) {
                    k = c.h.f.a.k(46, this.l, k);
                }
                I.k(k, a).k(a);
                a.a();
            }
            
            d(final m a, final String a2, final B l) {
                this.H = a;
                this.A = a2;
                this.l = l;
            }
            
            @Override
            public void k(final A a, mb a, final c.h.f.g a) throws M {
                a = (mb)new b(this.A);
                if (this.l != null) {
                    a = (mb)c.h.f.a.k(46, this.l, (B)a);
                }
                a = (mb)I.k((B)a, a);
                a.g((B)a);
                a.g();
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: new             Lc/h/H;
        //     7: dup            
        //     8: aload_1         /* a */
        //     9: invokespecial   c/h/H.<init>:(Ljava/lang/String;)V
        //    12: invokespecial   c/h/h.<init>:(Lc/h/H;)V
        //    15: aload_0         /* a */
        //    16: getfield        c/h/m.l:Lc/h/E;
        //    19: invokevirtual   c/h/h.g:(Lc/h/E;)Lc/h/f/B;
        //    22: astore_1        /* a */
        //    23: aload_2         /* a */
        //    24: astore_2        /* a */
        //    25: new             Lc/h/d;
        //    28: dup            
        //    29: aload_0         /* a */
        //    30: aload_2         /* a */
        //    31: aload_1         /* a */
        //    32: invokespecial   c/h/d.<init>:(Lc/h/m;Ljava/lang/String;Lc/h/f/B;)V
        //    35: astore_1        /* a */
        //    36: aload_0         /* a */
        //    37: getfield        c/h/m.H:Lc/h/A;
        //    40: aload_1         /* a */
        //    41: ldc             "$proceed"
        //    43: invokevirtual   c/h/A.k:(Lc/h/L;Ljava/lang/String;)V
        //    46: return         
        //    Exceptions:
        //  throws c.h.M
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:419)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:207)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1106)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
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
    
    public c.g k(String a2) throws M {
        final c.h.f.g b = ((h)(a2 = (String)new h(new H(a2)))).b(this.l);
        try {
            if (b instanceof F) {
                return this.k((F)b);
            }
            final a a3 = (a)(a2 = (String)this.k((h)a2, (c.h.f.J)b));
            final f k = a3.k();
            a3.k().k(k.k(), k.k());
            return (c.g)a2;
        }
        catch (final c.f.La a2) {
            throw new M(((Throwable)a2).getMessage());
        }
        catch (final c.M a2) {
            throw new M(((Throwable)a2).getMessage());
        }
    }
    
    public static String k(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ (3 << 2 ^ 0x1);
        final int n2 = (0x3 ^ 0x5) << 3 ^ 0x2;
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
    
    public int k(final f a, final boolean a) throws M {
        this.H.a(a);
        final A h = this.H;
        final String g = c.p.f.g.g(c.c.f.M.k(L.a(c.f.A.q.a("K*"))));
        String a2;
        m m;
        if (a) {
            a2 = "$_";
            m = this;
        }
        else {
            a2 = null;
            m = this;
        }
        return h.k(a, g, a2, m.l);
    }
}
