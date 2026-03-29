// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.f.la;
import c.f.Ja;
import c.y;
import c.ca;
import c.Da;
import c.f.U;
import java.util.Iterator;
import c.f.La;
import c.M;
import ru.excalibur.launcher.f.f.i;
import ru.excalibur.launcher.p.g;
import c.f.A;
import c.f.Ua;
import c.f;
import c.f.L;

public class B implements L
{
    private f G;
    private K[] J;
    private j[] l;
    private c.f.h.f[] A;
    private final H H;
    
    private /* synthetic */ void k(final U a, final Ua a, final c.f.h.g a, C a2) throws La {
        final int k;
        a.k(k = a.k());
        a.k();
        final K a3 = this.J[k].a();
        final c.f.h.f f = this.A[k];
        int a4;
        try {
            a2.k(a, k, a, a3, f);
            a4 = k;
        }
        catch (final RuntimeException a2) {
            throw new La(new StringBuilder().insert(0, ((Throwable)a2).getMessage()).append(ru.excalibur.launcher.p.g.k(ru.excalibur.launcher.j.B.a(ru.excalibur.launcher.j.B.b(c.f.A.q.a("3;\u00078HvH"))))).append(k).append(ru.excalibur.launcher.k.f.B.a(c.M.a(ru.excalibur.launcher.d.K.k(ru.excalibur.launcher.f.f.i.g("w"))))).toString(), (Throwable)a2);
        }
        B b;
        c.f.h.g a5;
        U a6;
        int a7;
        if ((a2 = (C)a.I(a4)) == 170) {
            b = this;
            this.a(a, k, a, a3);
            a5 = a;
            a6 = a;
            a7 = k;
        }
        else if (a2 == 171) {
            b = this;
            this.k(a, k, a, a3);
            a5 = a;
            a6 = a;
            a7 = k;
        }
        else if (a2 == 169) {
            b = this;
            this.k(a, a, k, a3, f);
            a5 = a;
            a6 = a;
            a7 = k;
        }
        else if (c.f.h.h.a((int)a2)) {
            final int i = c.f.h.h.k(k, a);
            B b2;
            c.f.h.g a10;
            K a11;
            int a12;
            if (c.f.h.h.b((int)a2)) {
                b2 = this;
                final K a8 = this.J[k];
                final c.f.h.f a9 = this.A[i];
                final int n = k;
                this.k(a, a8, a9, n, this.k(a, n));
                a10 = a;
                a11 = a3;
                a12 = i;
            }
            else {
                if (!c.f.h.h.k((int)a2)) {
                    this.k(a, a3, this.k(a, k));
                }
                b2 = this;
                a10 = a;
                a11 = a3;
                a12 = i;
            }
            b2.k(a10, a11, a12);
            b = this;
            a5 = a;
            a6 = a;
            a7 = k;
        }
        else {
            if (a2 != 191 && !c.f.h.h.g((int)a2)) {
                this.k(a, a3, this.k(a, k));
            }
            b = this;
            a5 = a;
            a6 = a;
            a7 = k;
        }
        b.k(a5, a6, a7, a3);
    }
    
    public K[] k(final Da a) throws La {
        return this.k(a.k(), a.k());
    }
    
    public B() {
        this.H = new H();
    }
    
    private /* synthetic */ j[] k(U a) {
        final U u = a;
        a = (U)u.k();
        final y k = this.G.k();
        final Ja i;
        final Object array = new j[(i = u.k().k()).k()];
        int n;
        int j = n = 0;
        Ja ja = i;
        while (j < ja.k()) {
            final int b = i.b(n);
            I a2;
            Object array2;
            int n2;
            try {
                a2 = ((b == 0) ? c.f.h.I.d : c.f.h.I.k(k.b(((la)a).l(b))));
                array2 = array;
                n2 = n;
            }
            catch (final ca ca) {
                throw new IllegalStateException(ca.getMessage());
            }
            final int l = i.k(n);
            final int g = i.g(n);
            final int a3 = i.a(n);
            ++n;
            array2[n2] = new Object(l, g, a3, a2, null) {
                private int J = a;
                private I l = a;
                private int A = a;
                private int H = a;
            };
            j = n;
            ja = i;
        }
        return array;
    }
    
    public K[] k(f a, final U a) throws La {
        this.G = a;
        final c.f.ca k;
        if ((k = a.k()) == null) {
            return null;
        }
        final c.f.ca ca = k;
        final int b = ca.b();
        final int a2 = ca.a();
        final int g = ca.g();
        final Ua i = ca.k();
        final c.f.h.g a3 = new c.f.h.g();
        this.l = this.k(a);
        this.A = this.H.k(a);
        a = (f)new C(a.k(), a.k());
        this.J = new K[g];
        final c.f.h.g g2 = a3;
        final K[] j = this.J;
        final Ua ua = i;
        j[ua.C()] = this.k(a, b, a2);
        g2.k(ua.k());
        while (!g2.k()) {
            this.k(a, i, a3, (C)a);
        }
        return this.J;
    }
    
    private /* synthetic */ K k(final U a, final int a, final int a) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iconst_1       
        //     2: dup            
        //     3: pop2           
        //     4: istore          4
        //     6: new             Lc/f/h/K;
        //     9: dup            
        //    10: iload_2         /* a */
        //    11: iload_3         /* a */
        //    12: invokespecial   c/f/h/K.<init>:(II)V
        //    15: astore_2        /* a */
        //    16: aload_1         /* a */
        //    17: invokevirtual   c/f/U.k:()I
        //    20: bipush          8
        //    22: iconst_1       
        //    23: dup            
        //    24: pop2           
        //    25: iand           
        //    26: ifne            45
        //    29: aload_2         /* a */
        //    30: iload           4
        //    32: iinc            4, 1
        //    35: aload_0         /* a */
        //    36: getfield        c/f/h/B.G:Lc/f;
        //    39: invokestatic    c/f/h/I.k:(Lc/f;)Lc/f/h/I;
        //    42: invokevirtual   c/f/h/K.k:(ILc/f/h/I;)V
        //    45: aload_1         /* a */
        //    46: invokevirtual   c/f/U.a:()Ljava/lang/String;
        //    49: aload_0         /* a */
        //    50: getfield        c/f/h/B.G:Lc/f;
        //    53: invokevirtual   c/f.k:()Lc/y;
        //    56: invokestatic    c/f/aa.k:(Ljava/lang/String;Lc/y;)[Lc/f;
        //    59: astore_1        /* a */
        //    60: goto            77
        //    63: pop            
        //    64: pop            
        //    65: pop            
        //    66: pop            
        //    67: astore_3        /* a */
        //    68: new             Ljava/lang/RuntimeException;
        //    71: dup            
        //    72: aload_3         /* a */
        //    73: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/Throwable;)V
        //    76: athrow         
        //    77: iconst_0       
        //    78: iconst_1       
        //    79: dup            
        //    80: pop2           
        //    81: dup            
        //    82: istore_3        /* a */
        //    83: aload_1         /* a */
        //    84: arraylength    
        //    85: if_icmpge       146
        //    88: aload_0         /* a */
        //    89: aload_1         /* a */
        //    90: iload_3         /* a */
        //    91: aaload         
        //    92: invokestatic    c/f/h/I.k:(Lc/f;)Lc/f/h/I;
        //    95: invokespecial   c/f/h/B.k:(Lc/f/h/I;)Lc/f/h/I;
        //    98: astore          5
        //   100: aload_2         /* a */
        //   101: iload           4
        //   103: iinc            4, 1
        //   106: aload           5
        //   108: dup_x2         
        //   109: invokevirtual   c/f/h/K.k:(ILc/f/h/I;)V
        //   112: invokevirtual   c/f/h/I.k:()I
        //   115: iconst_2       
        //   116: iconst_1       
        //   117: dup            
        //   118: pop2           
        //   119: if_icmpne       134
        //   122: aload_2         /* a */
        //   123: iload           4
        //   125: iinc            4, 1
        //   128: getstatic       c/f/h/I.J:Lc/f/h/I;
        //   131: invokevirtual   c/f/h/K.k:(ILc/f/h/I;)V
        //   134: iinc            a, 1
        //   137: iload_3         /* a */
        //   138: aload_1         /* a */
        //   139: goto            84
        //   142: iconst_0       
        //   143: dup            
        //   144: dup            
        //   145: dup            
        //   146: aload_2         /* a */
        //   147: areturn        
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type  
        //  -----  -----  -----  -----  ------
        //  45     60     67     77     Lc/ca;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.assembler.ir.StackMappingVisitor.push(StackMappingVisitor.java:290)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:837)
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
}
