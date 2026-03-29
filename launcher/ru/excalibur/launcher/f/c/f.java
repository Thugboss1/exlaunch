// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import java.awt.FlowLayout;
import ru.excalibur.launcher.f.p.i;
import c.f.c;
import java.awt.Dimension;
import ru.excalibur.launcher.f.h.f.g;
import ru.excalibur.launcher.k.l;
import java.awt.Image;
import c.p.c.J;
import c.f.Sa;
import c.f.Yc;
import ru.excalibur.launcher.h.j;
import c.f.aa;
import c.f.Ja;
import c.f.c.K;
import java.awt.event.WindowEvent;
import java.io.File;
import ru.excalibur.launcher.Launcher;
import java.awt.event.WindowListener;
import ru.excalibur.launcher.j.L;
import java.awt.event.ActionListener;
import javax.swing.plaf.LayerUI;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import ru.excalibur.launcher.f.f.f.b;
import ru.excalibur.launcher.f.f.f.C;
import ru.excalibur.launcher.f.c.h.B;
import ru.excalibur.launcher.f.p.a;
import javax.swing.JLayer;
import javax.swing.JPanel;
import java.awt.Rectangle;
import java.awt.Window;
import java.awt.Component;
import java.awt.Container;

public class f extends D
{
    private final g A;
    private Container H;
    
    public static void k(final Component a, final Window a) {
        final Rectangle k = k(a.getBounds(), a.getBounds());
        a.setLocation(k.x, k.y);
    }
    
    public f() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* a */
        //     2: dup_x1         
        //     3: dup_x2         
        //     4: aload_0         /* a */
        //     5: invokespecial   ru/excalibur/launcher/f/c/D.<init>:()V
        //     8: new             Lru/excalibur/launcher/f/c/g;
        //    11: aload_0         /* a */
        //    12: dup            
        //    13: pop2           
        //    14: dup            
        //    15: aload_0         /* a */
        //    16: invokespecial   ru/excalibur/launcher/f/c/g.<init>:(Lru/excalibur/launcher/f/c/f;)V
        //    19: putfield        ru/excalibur/launcher/f/c/f.A:Lru/excalibur/launcher/f/c/g;
        //    22: putfield        ru/excalibur/launcher/f/c/f.H:Ljava/awt/Container;
        //    25: getstatic       ru/excalibur/launcher/f/c/d.l:Lru/excalibur/launcher/f/c/d;
        //    28: invokevirtual   ru/excalibur/launcher/f/c/d.g:()F
        //    31: invokevirtual   ru/excalibur/launcher/f/c/f.setOpacity:(F)V
        //    34: new             Ljavax/swing/JPanel;
        //    37: dup            
        //    38: new             Ljava/awt/BorderLayout;
        //    41: dup            
        //    42: invokespecial   java/awt/BorderLayout.<init>:()V
        //    45: invokespecial   javax/swing/JPanel.<init>:(Ljava/awt/LayoutManager;)V
        //    48: astore_1       
        //    49: aload_0         /* a */
        //    50: aload_1        
        //    51: dup_x1         
        //    52: iconst_0       
        //    53: iconst_1       
        //    54: dup            
        //    55: pop2           
        //    56: invokevirtual   javax/swing/JPanel.setOpaque:(Z)V
        //    59: getfield        ru/excalibur/launcher/f/c/f.A:Lru/excalibur/launcher/f/c/g;
        //    62: invokestatic    ru/excalibur/launcher/f/c/g.k:(Lru/excalibur/launcher/f/c/g;)Ljavax/swing/JLayer;
        //    65: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;)Ljava/awt/Component;
        //    68: aload_0         /* a */
        //    69: aload_1        
        //    70: invokevirtual   ru/excalibur/launcher/f/c/f.setContentPane:(Ljava/awt/Container;)V
        //    73: pop            
        //    74: return         
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:419)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:207)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.convertType(AstBuilder.java:203)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createParameters(AstBuilder.java:215)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:748)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:756)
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
    
    public void k(Container a) {
        final Container k;
        if ((k = this.k()) != null) {
            this.A.remove(k);
        }
        if (a != null) {
            final Rectangle rectangle = new Rectangle();
            f f;
            if (k != null) {
                final Rectangle rectangle2 = rectangle;
                f = this;
                rectangle2.setBounds(this.getBounds());
            }
            else {
                rectangle.setBounds(0, 0, ru.excalibur.launcher.j.L.g(), ru.excalibur.launcher.j.L.a());
                f = this;
            }
            f.A.add(this.H = a);
            final Container container = a;
            a = (Container)container.getPreferredSize();
            final Rectangle a2 = rectangle;
            final int n = 0;
            final int n2 = 0;
            final Container container2 = a;
            this.setBounds(k(a2, new Rectangle(n, n2, ((Dimension)container2).width, ((Dimension)container2).height)));
            container.requestFocusInWindow();
        }
    }
    
    public L k() {
        return this.A;
    }
    
    public Container k() {
        return this.H;
    }
    
    public void k(final Throwable a) {
        class h implements WindowListener
        {
            final /* synthetic */ f l;
            final /* synthetic */ Launcher A;
            final /* synthetic */ File H;
            
            @Override
            public void windowIconified(final WindowEvent a) {
            }
            
            @Override
            public void windowClosing(final WindowEvent a) {
                ru.excalibur.launcher.f.p.B.k((String)this.A.a().k(aa.k(Ja.g(K.g(ru.excalibur.launcher.k.f.B.k("0\u000b/\u00016\u000bL\f0\u00015\u001d'`$\u00010\u001b/")))), j.D));
                final int n = 1;
                ru.excalibur.launcher.f.p.B.k(this.H);
                System.exit(n);
            }
            
            @Override
            public void windowClosed(final WindowEvent a) {
            }
            
            @Override
            public void windowDeactivated(final WindowEvent a) {
            }
            
            @Override
            public void windowActivated(final WindowEvent a) {
            }
            
            @Override
            public void windowDeiconified(final WindowEvent a) {
            }
            
            @Override
            public void windowOpened(final WindowEvent a) {
            }
            
            h(final f a, final Launcher a2, final File h) {
                this.l = a;
                this.A = a2;
                this.H = h;
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: ldc             "V+t*}tg<e6g-"
        //     5: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //     8: invokestatic    c/h/f.k:(Ljava/lang/String;)Ljava/lang/String;
        //    11: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //    14: invokestatic    c/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //    17: aload_1         /* a */
        //    18: invokevirtual   org/apache/log4j/Logger.error:(Ljava/lang/Object;Ljava/lang/Throwable;)V
        //    21: invokestatic    ru/excalibur/launcher/Launcher.k:()Lru/excalibur/launcher/Launcher;
        //    24: dup            
        //    25: astore_1        /* a */
        //    26: invokevirtual   ru/excalibur/launcher/Launcher.a:()Lru/excalibur/launcher/h/G;
        //    29: ldc             "JRN[4_[FTPRVH=V\\]T_A"
        //    31: invokestatic    c/p/h/L.b:(Ljava/lang/String;)Ljava/lang/String;
        //    34: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //    37: invokestatic    c/p/c/J.k:(Ljava/lang/String;)Ljava/lang/String;
        //    40: invokestatic    c/c/f/f.a:(Ljava/lang/String;)Ljava/lang/String;
        //    43: getstatic       ru/excalibur/launcher/h/j.H:Lru/excalibur/launcher/h/L;
        //    46: invokevirtual   ru/excalibur/launcher/h/G.k:(Ljava/lang/String;Lru/excalibur/launcher/h/L;)Ljava/lang/Object;
        //    49: checkcast       Ljava/io/File;
        //    52: astore_2       
        //    53: new             Lru/excalibur/launcher/f/c/D;
        //    56: dup            
        //    57: invokespecial   ru/excalibur/launcher/f/c/D.<init>:()V
        //    60: astore_3       
        //    61: ldc             "x#i?p0x'p<w}m:m?|}z!x q"
        //    63: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //    66: invokestatic    c/h/f.k:(Ljava/lang/String;)Ljava/lang/String;
        //    69: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //    72: aload_3        
        //    73: dup_x1         
        //    74: ldc             "= /6( s'9+(&.6/|503=s0.2/;r#24"
        //    76: invokestatic    c/p/h/L.b:(Ljava/lang/String;)Ljava/lang/String;
        //    79: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //    82: invokestatic    c/p/c/J.k:(Ljava/lang/String;)Ljava/lang/String;
        //    85: invokestatic    c/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //    88: invokestatic    ru/excalibur/launcher/f/f/B.k:(Ljava/lang/String;)Lru/excalibur/launcher/f/f/B;
        //    91: invokevirtual   ru/excalibur/launcher/f/f/B.k:()Ljava/awt/image/BufferedImage;
        //    94: invokevirtual   javax/swing/JFrame.setIconImage:(Ljava/awt/Image;)V
        //    97: invokestatic    c/c/f/f.a:(Ljava/lang/String;)Ljava/lang/String;
        //   100: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   103: invokevirtual   javax/swing/JFrame.setTitle:(Ljava/lang/String;)V
        //   106: new             Ljavax/swing/JPanel;
        //   109: dup            
        //   110: new             Ljava/awt/BorderLayout;
        //   113: dup            
        //   114: invokespecial   java/awt/BorderLayout.<init>:()V
        //   117: invokespecial   javax/swing/JPanel.<init>:(Ljava/awt/LayoutManager;)V
        //   120: dup            
        //   121: astore          4
        //   123: iconst_0       
        //   124: iconst_1       
        //   125: dup            
        //   126: pop2           
        //   127: invokevirtual   javax/swing/JPanel.setOpaque:(Z)V
        //   130: new             Lru/excalibur/launcher/f/h/f/J;
        //   133: aload           4
        //   135: dup_x1         
        //   136: dup            
        //   137: pop2           
        //   138: dup            
        //   139: ldc             "r,|wq0t5z>;:g8f1g<e6g-;-|-y<"
        //   141: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   144: invokestatic    c/h/f.k:(Ljava/lang/String;)Ljava/lang/String;
        //   147: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   150: invokestatic    c/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //   153: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   156: ldc             "}fs=~z{\u007fut4phri{hvj|hg4~\u007f`ir}v"
        //   158: invokestatic    c/p/h/L.b:(Ljava/lang/String;)Ljava/lang/String;
        //   161: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   164: invokestatic    c/p/c/J.k:(Ljava/lang/String;)Ljava/lang/String;
        //   167: invokestatic    c/c/f/f.a:(Ljava/lang/String;)Ljava/lang/String;
        //   170: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   173: ldc             "05z>r<g|"
        //   175: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   178: invokestatic    c/h/f.k:(Ljava/lang/String;)Ljava/lang/String;
        //   181: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   184: invokestatic    c/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //   187: aload_2        
        //   188: invokevirtual   java/io/File.getAbsolutePath:()Ljava/lang/String;
        //   191: ldc             "FO"
        //   193: invokestatic    c/p/h/L.b:(Ljava/lang/String;)Ljava/lang/String;
        //   196: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   199: invokestatic    c/p/c/J.k:(Ljava/lang/String;)Ljava/lang/String;
        //   202: invokestatic    c/c/f/f.a:(Ljava/lang/String;)Ljava/lang/String;
        //   205: ldc             "v"
        //   207: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   210: invokestatic    c/h/f.k:(Ljava/lang/String;)Ljava/lang/String;
        //   213: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   216: invokestatic    c/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //   219: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   222: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   225: ldc_w           "<"
        //   228: invokestatic    c/p/h/L.b:(Ljava/lang/String;)Ljava/lang/String;
        //   231: invokestatic    c/f/Sa.k:(Ljava/lang/String;)Ljava/lang/String;
        //   234: invokestatic    c/p/c/J.k:(Ljava/lang/String;)Ljava/lang/String;
        //   237: invokestatic    c/c/f/f.a:(Ljava/lang/String;)Ljava/lang/String;
        //   240: ldc_w           "I\u0005"
        //   243: invokestatic    c/f/b.k:(Ljava/lang/String;)Ljava/lang/String;
        //   246: invokestatic    c/h/f.k:(Ljava/lang/String;)Ljava/lang/String;
        //   249: invokestatic    ru/excalibur/launcher/k/a.a:(Ljava/lang/String;)Ljava/lang/String;
        //   252: invokestatic    c/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //   255: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //   258: invokespecial   ru/excalibur/launcher/f/h/f/J.<init>:(Ljava/lang/String;Ljava/lang/String;)V
        //   261: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;)Ljava/awt/Component;
        //   264: aload_0         /* a */
        //   265: aload_3        
        //   266: dup            
        //   267: iconst_0       
        //   268: aload_3        
        //   269: dup            
        //   270: dup_x2         
        //   271: aload           4
        //   273: invokevirtual   javax/swing/JFrame.setContentPane:(Ljava/awt/Container;)V
        //   276: invokevirtual   javax/swing/JFrame.pack:()V
        //   279: iconst_1       
        //   280: dup            
        //   281: pop2           
        //   282: invokevirtual   javax/swing/JFrame.setDefaultCloseOperation:(I)V
        //   285: new             Lru/excalibur/launcher/f/c/h;
        //   288: aload_3        
        //   289: dup_x2         
        //   290: dup            
        //   291: pop2           
        //   292: dup            
        //   293: aload_0         /* a */
        //   294: aload_1         /* a */
        //   295: aload_2        
        //   296: invokespecial   ru/excalibur/launcher/f/c/h.<init>:(Lru/excalibur/launcher/f/c/f;Lru/excalibur/launcher/Launcher;Ljava/io/File;)V
        //   299: invokevirtual   javax/swing/JFrame.addWindowListener:(Ljava/awt/event/WindowListener;)V
        //   302: new             Ljava/awt/Rectangle;
        //   305: aload_3        
        //   306: dup            
        //   307: pop2           
        //   308: dup            
        //   309: iconst_0       
        //   310: iconst_1       
        //   311: dup            
        //   312: pop2           
        //   313: iconst_0       
        //   314: iconst_1       
        //   315: dup            
        //   316: pop2           
        //   317: invokestatic    ru/excalibur/launcher/j/L.g:()I
        //   320: invokestatic    ru/excalibur/launcher/j/L.a:()I
        //   323: invokespecial   java/awt/Rectangle.<init>:(IIII)V
        //   326: aload_3        
        //   327: invokevirtual   javax/swing/JFrame.getBounds:()Ljava/awt/Rectangle;
        //   330: invokestatic    ru/excalibur/launcher/f/c/f.k:(Ljava/awt/Rectangle;Ljava/awt/Rectangle;)Ljava/awt/Rectangle;
        //   333: invokevirtual   javax/swing/JFrame.setBounds:(Ljava/awt/Rectangle;)V
        //   336: invokestatic    ru/excalibur/launcher/f/c/t.k:(Ljava/lang/Object;Ljava/awt/Window;)V
        //   339: pop            
        //   340: return         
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
    
    public static Rectangle k(final Rectangle a, final Rectangle a) {
        final int n = a.x + (a.width - a.width) / 2;
        final Rectangle rectangle = a;
        a.setLocation(n, rectangle.y + (rectangle.height - a.height) / 2);
        return a;
    }
}
