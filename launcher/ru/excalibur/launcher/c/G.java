// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.c;

import c.p.c.b;
import java.util.Iterator;
import ru.excalibur.launcher.Launcher;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public final class G
{
    private static final G A;
    private h H = h;
    
    public G g(final B a) {
        return this.k(a, true);
    }
    
    public synchronized G k(final boolean a) {
        this.k().A = a;
        return this;
    }
    
    public G k(final B a, final boolean a) {
        class I implements Predicate<M>
        {
            final /* synthetic */ G A;
            final /* synthetic */ boolean H;
            
            I(final G a, final boolean h) {
                this.A = a;
                this.H = h;
            }
            
            public boolean k(final M a) {
                return a.k().g() == this.H;
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_1         /* a */
        //     4: aload_0         /* a */
        //     5: dup_x2         
        //     6: dup            
        //     7: pop2           
        //     8: dup_x1         
        //     9: dup            
        //    10: pop2           
        //    11: dup            
        //    12: aload_0         /* a */
        //    13: iload_2         /* a */
        //    14: invokespecial   ru/excalibur/launcher/c/I.<init>:(Lru/excalibur/launcher/c/G;Z)V
        //    17: invokevirtual   ru/excalibur/launcher/c/G.k:(Lru/excalibur/launcher/c/B;Ljava/util/function/Predicate;)Lru/excalibur/launcher/c/G;
        //    20: areturn        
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
    
    public static G a() {
        return G.A;
    }
    
    public void k() {
        ((h)this.k()).start();
    }
    
    public G a(final B a) {
        return this.k(a, false);
    }
    
    static {
        A = k();
    }
    
    public synchronized G k(final g a) {
        this.k().G = a;
        return this;
    }
    
    public synchronized G k(final long a) {
        this.k().J = Math.max(0L, a);
        return this;
    }
    
    public static G k() {
        return new G();
    }
    
    public synchronized G k(final B a, final Predicate<M> a) {
        if (a != null) {
            this.k().H.add(new Object(a, a) {
                private final Predicate<M> A = a;
                private final B H = a;
                
                public B k() {
                    return this.H;
                }
                
                public boolean k() {
                    return this.A != null;
                }
                
                public Predicate<M> k() {
                    return this.A;
                }
            });
        }
        return this;
    }
    
    private synchronized /* synthetic */ h k() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        ru/excalibur/launcher/c/G.H:Lru/excalibur/launcher/c/h;
        //     4: ifnonnull       22
        //     7: new             Lru/excalibur/launcher/c/h;
        //    10: aload_0         /* a */
        //    11: dup_x1         
        //    12: dup            
        //    13: pop2           
        //    14: dup            
        //    15: aconst_null    
        //    16: invokespecial   ru/excalibur/launcher/c/h.<init>:(Lru/excalibur/launcher/c/I;)V
        //    19: putfield        ru/excalibur/launcher/c/G.H:Lru/excalibur/launcher/c/h;
        //    22: aload_0         /* a */
        //    23: getfield        ru/excalibur/launcher/c/G.H:Lru/excalibur/launcher/c/h;
        //    26: areturn        
        //    StackMapTable: 00 01 16
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:419)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:207)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createParameters(AstBuilder.java:215)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:797)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:993)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:425)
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
    
    public G k(final B a) {
        return this.k(a, null);
    }
    
    public synchronized G k(final l a) {
        this.k().k = a;
        return this;
    }
    
    public synchronized M k() {
        if (this.H != null && this.H.G != null) {
            final M h = this.H;
            this.H = null;
            return h;
        }
        throw new RuntimeException(c.h.f.B.a(ru.excalibur.launcher.p.g.g(b.b(c.f.c.M.a("\u0010k%a>fqa\"(?g%(5m7a?m5)")))));
    }
}
