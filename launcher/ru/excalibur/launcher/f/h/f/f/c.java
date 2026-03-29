// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.h.f.f;

import ru.excalibur.launcher.j.L;
import java.awt.Graphics2D;
import java.awt.Color;

class c extends K.M.l
{
    private int l;
    private Color A;
    final /* synthetic */ K.M A;
    private int H;
    
    @Override
    protected void k(final int a, final int a, final int a, final int a) {
        this.k(a, a);
    }
    
    private /* synthetic */ void k(final int a, final int a, final int a, final Color a) {
        final Graphics2D k = this.k();
        k.setColor(a);
        k.fillOval(a - a, a - a, a * 2, a * 2);
    }
    
    @Override
    public void k(final K.M.g a) {
        this.A = a.k();
        this.H = this.A.k();
        this.l = this.A.k() + ru.excalibur.launcher.j.L.k(1);
        super.k(a);
    }
    
    @Override
    protected void k(final int a, final int a) {
        this.k(a, a, this.l, this.A);
        this.k(a, a, this.H, Color.BLACK);
    }
    
    c(final K.M a) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     2: aload_0         /* a */
        //     3: dup_x2         
        //     4: aload_1         /* a */
        //     5: putfield        ru/excalibur/launcher/f/h/f/f/c.A:Lru/excalibur/launcher/f/h/f/f/M;
        //     8: invokespecial   ru/excalibur/launcher/f/h/f/f/l.<init>:(Lru/excalibur/launcher/f/h/f/f/M;Lru/excalibur/launcher/f/h/f/f/A;)V
        //    11: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:419)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:207)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.declareVariables(AstMethodBodyBuilder.java:300)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:217)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
