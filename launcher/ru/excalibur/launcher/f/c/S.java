// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import java.awt.image.ImageObserver;
import java.awt.Image;
import ru.excalibur.launcher.f.f.c.B;
import c.f.TA;
import c.f.Za;
import ru.excalibur.launcher.k.a;
import c.M;
import ru.excalibur.launcher.f.f.f.b;
import ru.excalibur.launcher.f.c.f.i;
import ru.excalibur.launcher.p.f.c;
import java.awt.image.BufferedImage;
import java.awt.Graphics2D;
import java.awt.Dimension;
import ru.excalibur.launcher.f.c.f.L;
import ru.excalibur.launcher.p.g;
import javax.swing.JComponent;

public class S extends JComponent
{
    private final g A;
    private final L<ru.excalibur.launcher.f.f.c.L> H;
    
    public L<ru.excalibur.launcher.f.f.c.L> a() {
        return this.H;
    }
    
    public S(final g a) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: dup            
        //     2: aload_1         /* a */
        //     3: aload_0         /* a */
        //     4: dup            
        //     5: dup_x2         
        //     6: invokespecial   javax/swing/JComponent.<init>:()V
        //     9: invokestatic    ru/excalibur/launcher/f/c/S.k:()Lru/excalibur/launcher/f/c/f/L;
        //    12: putfield        ru/excalibur/launcher/f/c/S.H:Lru/excalibur/launcher/f/c/f/L;
        //    15: putfield        ru/excalibur/launcher/f/c/S.A:Lru/excalibur/launcher/p/g;
        //    18: new             Ljava/awt/Dimension;
        //    21: dup            
        //    22: bipush          48
        //    24: iconst_1       
        //    25: dup            
        //    26: pop2           
        //    27: bipush          48
        //    29: iconst_1       
        //    30: dup            
        //    31: pop2           
        //    32: invokespecial   java/awt/Dimension.<init>:(II)V
        //    35: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Dimension;)Ljava/awt/Dimension;
        //    38: dup            
        //    39: astore_1        /* a */
        //    40: invokevirtual   ru/excalibur/launcher/f/c/S.setPreferredSize:(Ljava/awt/Dimension;)V
        //    43: new             Lru/excalibur/launcher/f/c/r;
        //    46: aload_0         /* a */
        //    47: dup            
        //    48: pop2           
        //    49: dup            
        //    50: aload_0         /* a */
        //    51: dup_x2         
        //    52: invokespecial   ru/excalibur/launcher/f/c/r.<init>:(Lru/excalibur/launcher/f/c/S;)V
        //    55: invokevirtual   ru/excalibur/launcher/f/c/S.setUI:(Ljavax/swing/plaf/ComponentUI;)V
        //    58: invokevirtual   ru/excalibur/launcher/f/c/S.a:()Lru/excalibur/launcher/f/c/f/L;
        //    61: ldc             "7u#w"
        //    63: invokestatic    ru/excalibur/launcher/f/f/f/g.k:(Ljava/lang/String;)Ljava/lang/String;
        //    66: invokestatic    ru/excalibur/launcher/f/c/c/L.a:(Ljava/lang/String;)Ljava/lang/String;
        //    69: invokestatic    ru/excalibur/launcher/p/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //    72: invokestatic    c/f/TA.k:(Ljava/lang/String;)Ljava/lang/String;
        //    75: invokeinterface ru/excalibur/launcher/f/c/f/L.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    80: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //    83: ldc             "#D'KaM+D*@<\u000b>W!C'I+\u000b(J<H`U B"
        //    85: invokestatic    ru/excalibur/launcher/k/a.k:(Ljava/lang/String;)Ljava/lang/String;
        //    88: invokestatic    c/M.b:(Ljava/lang/String;)Ljava/lang/String;
        //    91: invokestatic    c/f/Za.k:(Ljava/lang/String;)Ljava/lang/String;
        //    94: invokestatic    ru/excalibur/launcher/k/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //    97: invokestatic    ru/excalibur/launcher/f/f/B.k:(Ljava/lang/String;)Lru/excalibur/launcher/f/f/B;
        //   100: invokeinterface ru/excalibur/launcher/f/f/c/L.k:(Lru/excalibur/launcher/f/f/B;)Lru/excalibur/launcher/f/f/c/L;
        //   105: new             Lru/excalibur/launcher/f/f/f/I;
        //   108: dup            
        //   109: invokespecial   ru/excalibur/launcher/f/f/f/I.<init>:()V
        //   112: aload_1         /* a */
        //   113: invokevirtual   ru/excalibur/launcher/f/f/f/I.k:(Ljava/awt/Dimension;)Lru/excalibur/launcher/f/f/f/I;
        //   116: invokeinterface ru/excalibur/launcher/f/f/c/L.a:(Lru/excalibur/launcher/f/f/f/K;)Lru/excalibur/launcher/f/f/c/L;
        //   121: pop            
        //   122: aload_0         /* a */
        //   123: invokevirtual   ru/excalibur/launcher/f/c/S.a:()Lru/excalibur/launcher/f/c/f/L;
        //   126: ldc             "$i4h"
        //   128: invokestatic    ru/excalibur/launcher/f/f/f/g.k:(Ljava/lang/String;)Ljava/lang/String;
        //   131: invokestatic    ru/excalibur/launcher/f/c/c/L.a:(Ljava/lang/String;)Ljava/lang/String;
        //   134: invokestatic    ru/excalibur/launcher/p/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //   137: invokestatic    c/f/TA.k:(Ljava/lang/String;)Ljava/lang/String;
        //   140: invokeinterface ru/excalibur/launcher/f/c/f/L.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   145: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   148: aload_0         /* a */
        //   149: getfield        ru/excalibur/launcher/f/c/S.A:Lru/excalibur/launcher/p/g;
        //   152: invokevirtual   ru/excalibur/launcher/p/g.k:()Lru/excalibur/launcher/p/c;
        //   155: invokestatic    ru/excalibur/launcher/f/c/S.k:(Lru/excalibur/launcher/p/c;)Lru/excalibur/launcher/f/f/B;
        //   158: invokeinterface ru/excalibur/launcher/f/f/c/L.k:(Lru/excalibur/launcher/f/f/B;)Lru/excalibur/launcher/f/f/c/L;
        //   163: new             Lru/excalibur/launcher/f/f/f/I;
        //   166: dup            
        //   167: invokespecial   ru/excalibur/launcher/f/f/f/I.<init>:()V
        //   170: getstatic       ru/excalibur/launcher/f/f/f/B.G:Lru/excalibur/launcher/f/f/f/B;
        //   173: invokevirtual   ru/excalibur/launcher/f/f/f/I.k:(Lru/excalibur/launcher/f/f/f/B;)Lru/excalibur/launcher/f/f/f/I;
        //   176: aload_1         /* a */
        //   177: invokevirtual   ru/excalibur/launcher/f/f/f/I.k:(Ljava/awt/Dimension;)Lru/excalibur/launcher/f/f/f/I;
        //   180: invokeinterface ru/excalibur/launcher/f/f/c/L.a:(Lru/excalibur/launcher/f/f/f/K;)Lru/excalibur/launcher/f/f/c/L;
        //   185: new             Lru/excalibur/launcher/f/f/f/A;
        //   188: dup            
        //   189: invokespecial   ru/excalibur/launcher/f/f/f/A.<init>:()V
        //   192: ldc             "H/L \n&@/A+W`U<J(L\"@`P=@<\u000b#D=N`U B"
        //   194: invokestatic    ru/excalibur/launcher/k/a.k:(Ljava/lang/String;)Ljava/lang/String;
        //   197: invokestatic    c/M.b:(Ljava/lang/String;)Ljava/lang/String;
        //   200: invokestatic    c/f/Za.k:(Ljava/lang/String;)Ljava/lang/String;
        //   203: invokestatic    ru/excalibur/launcher/k/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   206: invokestatic    ru/excalibur/launcher/f/f/B.k:(Ljava/lang/String;)Lru/excalibur/launcher/f/f/B;
        //   209: iconst_1       
        //   210: dup            
        //   211: dup            
        //   212: pop2           
        //   213: anewarray       Lru/excalibur/launcher/f/f/f/K;
        //   216: iconst_1       
        //   217: dup            
        //   218: iconst_1       
        //   219: dup            
        //   220: iconst_1       
        //   221: dup            
        //   222: iconst_1       
        //   223: dup            
        //   224: pop2           
        //   225: pop2           
        //   226: pop2           
        //   227: pop2           
        //   228: dup            
        //   229: iconst_0       
        //   230: iconst_1       
        //   231: dup            
        //   232: pop2           
        //   233: new             Lru/excalibur/launcher/f/f/f/I;
        //   236: dup            
        //   237: invokespecial   ru/excalibur/launcher/f/f/f/I.<init>:()V
        //   240: aload_1         /* a */
        //   241: invokevirtual   ru/excalibur/launcher/f/f/f/I.k:(Ljava/awt/Dimension;)Lru/excalibur/launcher/f/f/f/I;
        //   244: aastore        
        //   245: invokestatic    ru/excalibur/launcher/f/f/f/K.k:(Lru/excalibur/launcher/f/f/B;[Lru/excalibur/launcher/f/f/f/K;)Lru/excalibur/launcher/f/f/B;
        //   248: invokevirtual   ru/excalibur/launcher/f/f/f/A.k:(Lru/excalibur/launcher/f/f/B;)Lru/excalibur/launcher/f/f/f/A;
        //   251: invokeinterface ru/excalibur/launcher/f/f/c/L.a:(Lru/excalibur/launcher/f/f/f/K;)Lru/excalibur/launcher/f/f/c/L;
        //   256: pop            
        //   257: return         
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
    
    public g k() {
        return this.A;
    }
}
