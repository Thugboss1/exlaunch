// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.h.c;

import java.awt.Component;
import ru.excalibur.launcher.f.f.i;
import c.f.c;
import javax.swing.plaf.LayerUI;
import javax.swing.JLayer;
import ru.excalibur.launcher.f.c.h.B;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import ru.excalibur.launcher.f.c.N;
import javax.swing.JPanel;

public abstract class W extends JPanel
{
    private final N H;
    
    protected abstract void k(final N p0);
    
    public W() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: dup2           
        //     3: aconst_null    
        //     4: aload_0         /* a */
        //     5: dup_x1         
        //     6: new             Ljava/awt/BorderLayout;
        //     9: iconst_0       
        //    10: dup_x1         
        //    11: dup            
        //    12: pop2           
        //    13: aload_0         /* a */
        //    14: dup_x1         
        //    15: dup            
        //    16: pop2           
        //    17: dup            
        //    18: invokespecial   java/awt/BorderLayout.<init>:()V
        //    21: invokespecial   javax/swing/JPanel.<init>:(Ljava/awt/LayoutManager;)V
        //    24: iconst_1       
        //    25: dup            
        //    26: pop2           
        //    27: invokevirtual   ru/excalibur/launcher/f/h/c/W.setOpaque:(Z)V
        //    30: invokestatic    ru/excalibur/launcher/f/c/N.k:(Lru/excalibur/launcher/f/f/B;)Lru/excalibur/launcher/f/c/N;
        //    33: putfield        ru/excalibur/launcher/f/h/c/W.H:Lru/excalibur/launcher/f/c/N;
        //    36: new             Lru/excalibur/launcher/f/c/h/B;
        //    39: dup            
        //    40: invokespecial   ru/excalibur/launcher/f/c/h/B.<init>:()V
        //    43: astore_1       
        //    44: new             Ljavax/swing/JLayer;
        //    47: aload_0         /* a */
        //    48: dup_x2         
        //    49: dup            
        //    50: pop2           
        //    51: dup            
        //    52: aload_0         /* a */
        //    53: getfield        ru/excalibur/launcher/f/h/c/W.H:Lru/excalibur/launcher/f/c/N;
        //    56: aload_1        
        //    57: invokespecial   javax/swing/JLayer.<init>:(Ljava/awt/Component;Ljavax/swing/plaf/LayerUI;)V
        //    60: ldc             ".j\u0003{\b}"
        //    62: invokestatic    c/f/c.g:(Ljava/lang/String;)Ljava/lang/String;
        //    65: invokestatic    ru/excalibur/launcher/f/h/c/S.k:(Ljava/lang/String;)Ljava/lang/String;
        //    68: invokestatic    ru/excalibur/launcher/f/f/i.k:(Ljava/lang/String;)Ljava/lang/String;
        //    71: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //    74: iconst_0       
        //    75: iconst_1       
        //    76: dup            
        //    77: pop2           
        //    78: invokespecial   javax/swing/JPanel.addImpl:(Ljava/awt/Component;Ljava/lang/Object;I)V
        //    81: new             Lru/excalibur/launcher/f/h/c/r;
        //    84: dup            
        //    85: aload_0         /* a */
        //    86: invokespecial   ru/excalibur/launcher/f/h/c/r.<init>:(Lru/excalibur/launcher/f/h/c/W;)V
        //    89: dup            
        //    90: astore_1       
        //    91: invokevirtual   ru/excalibur/launcher/f/h/c/W.addMouseListener:(Ljava/awt/event/MouseListener;)V
        //    94: aload_1        
        //    95: invokevirtual   ru/excalibur/launcher/f/h/c/W.addMouseMotionListener:(Ljava/awt/event/MouseMotionListener;)V
        //    98: getfield        ru/excalibur/launcher/f/h/c/W.H:Lru/excalibur/launcher/f/c/N;
        //   101: invokevirtual   ru/excalibur/launcher/f/h/c/W.k:(Lru/excalibur/launcher/f/c/N;)V
        //   104: return         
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
    
    public N k() {
        return this.H;
    }
    
    @Override
    protected void addImpl(final Component a, final Object a, final int a) {
        this.k().add(a, a, a);
    }
    
    @Override
    public void remove(final Component a) {
        this.k().remove(a);
    }
}
