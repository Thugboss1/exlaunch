// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.c.f.f;

import ru.excalibur.launcher.f.h.f.f.C;
import java.util.ArrayList;
import ru.excalibur.launcher.d.c.c;
import java.util.List;
import ru.excalibur.launcher.d.c.i;
import ru.excalibur.launcher.k.l;
import ru.excalibur.launcher.f.p.a;
import c.f.La;
import ru.excalibur.launcher.f.f.f.b;
import ru.excalibur.launcher.f.f.f.K;
import ru.excalibur.launcher.f.f.L;
import c.f.Za;
import ru.excalibur.launcher.Launcher;
import ru.excalibur.launcher.c.M;
import ru.excalibur.launcher.d.g;

public class J extends ru.excalibur.launcher.c.f.J
{
    private final ru.excalibur.launcher.d.g H;
    
    public ru.excalibur.launcher.d.g k() {
        return this.H;
    }
    
    @Override
    public Object k(M a) {
        a = (M)ru.excalibur.launcher.c.f.J.k(a);
        Launcher.k().info(K.g(c.g.b(L.a(Za.g("\u001b\u000b=\u00003\n6\u0004x\u00007\r,\u00066\u0017x\u00051\u000f=\u0010vMv")))));
        ((C.i)a).a(l.k(a.a(La.a(c.h.M.k(b.g.k("%h+3&t#q-zlq-|&x03!q+x,il~*x!v'oli+i.x")))))).k(l.k(K.g(c.g.b(L.a(Za.g("?\u00161M<\n9\u000f7\u0004v\u000f7\u0002<\u0006*M;\u000f1\u00066\u0017v\u00000\u0006;\b=\u0011v\u0007=\u0010;")))))).k();
        a = (M)new ru.excalibur.launcher.k.L<i>(null) {
            private boolean A = a;
            private List<c> H = new ArrayList<c>();
            
            public List<c> k() {
                return this.H;
            }
            
            public boolean a() {
                return this.A;
            }
            
            @Override
            public void k(final i a) {
                class E extends L<c>
                {
                    final /* synthetic */ J.j H;
                    
                    @Override
                    public void k(final c a) {
                        final boolean k;
                        if (!a.a() && (k = a.k()) != a.g()) {
                            this.H.A = true;
                            a.k(k);
                        }
                        if (!a.g()) {
                            this.H.H.add(a);
                        }
                    }
                    
                    E(final J.j a) {
                        this.H = a;
                    }
                }
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: invokevirtual   ru/excalibur/launcher/d/c/i.k:()Z
                //     4: ifne            14
                //     7: aload_1         /* a */
                //     8: invokevirtual   ru/excalibur/launcher/d/c/i.g:()Z
                //    11: ifeq            27
                //    14: aload_1         /* a */
                //    15: new             Lru/excalibur/launcher/c/f/f/E;
                //    18: dup            
                //    19: aload_0         /* a */
                //    20: invokespecial   ru/excalibur/launcher/c/f/f/E.<init>:(Lru/excalibur/launcher/c/f/f/j;)V
                //    23: invokevirtual   ru/excalibur/launcher/d/c/i.k:(Lru/excalibur/launcher/k/L;)Lru/excalibur/launcher/k/L;
                //    26: pop            
                //    27: return         
                //    StackMapTable: 00 02 0E 0C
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
                //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformCall(AstMethodBodyBuilder.java:1151)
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
        };
        if (!Launcher.k().k().k().k().k(a.a(La.a(c.h.M.k(b.g.k("y'kls-B7m&|6x")))))) {
            final ru.excalibur.launcher.d.c.L k = this.k().k();
            final M a2 = a;
            k.k((j)a2);
            if (((j)a2).k().isEmpty() && ((j)a).a()) {
                this.k().k().a();
            }
        }
        return ((j)a).k();
    }
    
    public J(final ru.excalibur.launcher.d.g a) {
        this.H = a;
    }
}
