// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import ru.excalibur.launcher.j.L;
import ru.excalibur.launcher.f.k.g;
import ru.excalibur.launcher.f.k.B;
import ru.excalibur.launcher.f.k.i;
import java.awt.Color;
import javax.swing.JTextField;
import javax.swing.JLabel;
import java.awt.Insets;

public class y extends N
{
    public Insets l;
    private final JLabel A;
    private final JTextField H;
    
    public Insets k() {
        return this.l;
    }
    
    protected void k(final JLabel a) {
        final boolean opaque = false;
        a.setBorder(this.H.getBorder());
        a.setOpaque(opaque);
        final Color foreground = this.H.getForeground();
        a.setForeground(new Color(foreground.getRed(), foreground.getGreen(), foreground.getBlue(), Math.round(foreground.getAlpha() * 0.5f)));
        a.setFont(this.H.getFont());
        a.setHorizontalAlignment(this.H.getHorizontalAlignment());
    }
    
    public void k(final Insets a) {
        Insets l;
        if (a == null) {
            final int n;
            final int n2;
            l = new Insets(n, n, n2, n);
            n2 = 0;
            n = 0;
        }
        else {
            l = a;
        }
        this.l = l;
    }
    
    public y(final int a, final boolean a) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* a */
        //     2: dup_x1         
        //     3: dup_x2         
        //     4: aload_0         /* a */
        //     5: invokespecial   ru/excalibur/launcher/f/c/N.<init>:()V
        //     8: new             Ljava/awt/Insets;
        //    11: aload_0         /* a */
        //    12: dup_x1         
        //    13: dup            
        //    14: pop2           
        //    15: dup            
        //    16: iconst_1       
        //    17: dup            
        //    18: iconst_1       
        //    19: dup            
        //    20: pop2           
        //    21: pop2           
        //    22: iconst_0       
        //    23: iconst_1       
        //    24: dup            
        //    25: pop2           
        //    26: iconst_0       
        //    27: dup_x1         
        //    28: dup_x2         
        //    29: iconst_1       
        //    30: dup            
        //    31: pop2           
        //    32: invokespecial   java/awt/Insets.<init>:(IIII)V
        //    35: putfield        ru/excalibur/launcher/f/c/y.l:Ljava/awt/Insets;
        //    38: new             Lru/excalibur/launcher/f/c/B;
        //    41: aload_0         /* a */
        //    42: dup            
        //    43: pop2           
        //    44: dup            
        //    45: aload_0         /* a */
        //    46: invokespecial   ru/excalibur/launcher/f/c/B.<init>:(Lru/excalibur/launcher/f/c/y;)V
        //    49: invokevirtual   ru/excalibur/launcher/f/c/y.setLayout:(Ljava/awt/LayoutManager;)V
        //    52: ifeq            70
        //    55: new             Ljavax/swing/JPasswordField;
        //    58: dup            
        //    59: iload_1         /* a */
        //    60: invokespecial   javax/swing/JPasswordField.<init>:(I)V
        //    63: goto            78
        //    66: nop            
        //    67: nop            
        //    68: nop            
        //    69: athrow         
        //    70: new             Ljavax/swing/JTextField;
        //    73: dup            
        //    74: iload_1         /* a */
        //    75: invokespecial   javax/swing/JTextField.<init>:(I)V
        //    78: dup_x1         
        //    79: putfield        ru/excalibur/launcher/f/c/y.H:Ljavax/swing/JTextField;
        //    82: invokevirtual   ru/excalibur/launcher/f/c/y.k:(Ljavax/swing/JTextField;)V
        //    85: aload_0         /* a */
        //    86: dup            
        //    87: dup_x1         
        //    88: getfield        ru/excalibur/launcher/f/c/y.H:Ljavax/swing/JTextField;
        //    91: invokevirtual   ru/excalibur/launcher/f/c/y.add:(Ljava/awt/Component;)Ljava/awt/Component;
        //    94: pop            
        //    95: new             Ljavax/swing/JLabel;
        //    98: aload_0         /* a */
        //    99: dup_x1         
        //   100: dup            
        //   101: pop2           
        //   102: dup            
        //   103: invokespecial   javax/swing/JLabel.<init>:()V
        //   106: dup_x1         
        //   107: putfield        ru/excalibur/launcher/f/c/y.A:Ljavax/swing/JLabel;
        //   110: invokevirtual   ru/excalibur/launcher/f/c/y.k:(Ljavax/swing/JLabel;)V
        //   113: aload_0         /* a */
        //   114: dup            
        //   115: getfield        ru/excalibur/launcher/f/c/y.A:Ljavax/swing/JLabel;
        //   118: invokevirtual   ru/excalibur/launcher/f/c/y.add:(Ljava/awt/Component;)Ljava/awt/Component;
        //   121: aload_0         /* a */
        //   122: dup            
        //   123: dup_x1         
        //   124: getfield        ru/excalibur/launcher/f/c/y.H:Ljavax/swing/JTextField;
        //   127: getstatic       java/awt/Color.GRAY:Ljava/awt/Color;
        //   130: invokevirtual   javax/swing/JTextField.setDisabledTextColor:(Ljava/awt/Color;)V
        //   133: getfield        ru/excalibur/launcher/f/c/y.H:Ljavax/swing/JTextField;
        //   136: new             Lru/excalibur/launcher/f/c/I;
        //   139: dup            
        //   140: aload_0         /* a */
        //   141: invokespecial   ru/excalibur/launcher/f/c/I.<init>:(Lru/excalibur/launcher/f/c/y;)V
        //   144: invokevirtual   javax/swing/JTextField.addFocusListener:(Ljava/awt/event/FocusListener;)V
        //   147: getfield        ru/excalibur/launcher/f/c/y.H:Ljavax/swing/JTextField;
        //   150: invokevirtual   javax/swing/JTextField.getDocument:()Ljavax/swing/text/Document;
        //   153: new             Lru/excalibur/launcher/f/c/V;
        //   156: dup            
        //   157: aload_0         /* a */
        //   158: invokespecial   ru/excalibur/launcher/f/c/V.<init>:(Lru/excalibur/launcher/f/c/y;)V
        //   161: invokeinterface javax/swing/text/Document.addDocumentListener:(Ljavax/swing/event/DocumentListener;)V
        //   166: pop            
        //   167: return         
        //    StackMapTable: 00 03 FF 00 42 00 00 00 01 07 00 64 FF 00 03 00 03 07 00 02 01 01 00 02 07 00 02 07 00 02 FF 00 07 00 03 07 00 02 01 01 00 03 07 00 02 07 00 02 07 00 1F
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
    
    public JLabel k() {
        return this.A;
    }
    
    @Override
    public void setEnabled(final boolean a) {
        super.setEnabled(a);
        this.H.setEnabled(a);
    }
    
    public y() {
        this(12);
    }
    
    public y(final int a) {
        this(a, false);
    }
    
    public JTextField k() {
        return this.H;
    }
    
    protected void k(final JTextField a) {
        a.setOpaque(false);
        a.setFont(L.k(i.H, B.J, g.G));
    }
}
