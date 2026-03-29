// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c;

import ru.excalibur.launcher.p.f.c;
import ru.excalibur.launcher.d.G;
import c.h.a;
import c.La;
import java.awt.image.BufferedImage;
import ru.excalibur.launcher.c.k;
import c.f.dC;
import c.c.f.M;
import ru.excalibur.launcher.Launcher;
import java.awt.Rectangle;
import ru.excalibur.launcher.f.f.f.m;
import ru.excalibur.launcher.f.f.B;
import ru.excalibur.launcher.f.f.c.g;
import javax.swing.plaf.SliderUI;
import ru.excalibur.launcher.f.c.h.A;
import ru.excalibur.launcher.f.c.f.L;
import javax.swing.JComponent;
import javax.swing.JSlider;

public class i extends JSlider
{
    private JComponent l;
    protected L<ru.excalibur.launcher.f.f.c.L> A;
    private JComponent H;
    
    public L<ru.excalibur.launcher.f.f.c.L> k() {
        return this.A;
    }
    
    public i(final int a, final int a) {
        this(a, a, (a + a) / 2);
    }
    
    public i(final int a, final int a, final int a) {
        this(0, a, a, a);
    }
    
    public i(final int a, final int a, final int a, final int a) {
        super(a, a, a, a);
        this.A = k(a == 0);
    }
    
    public A k() {
        return (A)super.getUI();
    }
    
    @Override
    public void updateUI() {
        if (this.l == null) {
            this.l = new K();
        }
        if (this.H == null) {
            this.H = new K();
        }
        this.setUI(new A(this));
    }
    
    public i(final int a) {
        this(a, 0, 100);
    }
    
    public JComponent a() {
        return this.H;
    }
    
    protected static L<ru.excalibur.launcher.f.f.c.L> k(final boolean a) {
        final class a extends g
        {
            final /* synthetic */ boolean H;
            
            @Override
            public L k(final B a) {
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: invokevirtual   ru/excalibur/launcher/f/c/a.k:()I
                //     4: anewarray       Lru/excalibur/launcher/f/f/B;
                //     7: iconst_1       
                //     8: dup            
                //     9: iconst_1       
                //    10: dup            
                //    11: iconst_1       
                //    12: dup            
                //    13: iconst_1       
                //    14: dup            
                //    15: pop2           
                //    16: pop2           
                //    17: pop2           
                //    18: pop2           
                //    19: astore_2       
                //    20: aload_1         /* a */
                //    21: ifnull          434
                //    24: aload_1         /* a */
                //    25: invokevirtual   ru/excalibur/launcher/f/f/B.k:()Ljava/awt/image/BufferedImage;
                //    28: astore_3       
                //    29: aload_0         /* a */
                //    30: getfield        ru/excalibur/launcher/f/c/a.H:Z
                //    33: ifeq            47
                //    36: aload_3        
                //    37: invokevirtual   java/awt/image/BufferedImage.getWidth:()I
                //    40: goto            51
                //    43: nop            
                //    44: nop            
                //    45: nop            
                //    46: athrow         
                //    47: aload_3        
                //    48: invokevirtual   java/awt/image/BufferedImage.getHeight:()I
                //    51: istore          4
                //    53: aload_0         /* a */
                //    54: getfield        ru/excalibur/launcher/f/c/a.H:Z
                //    57: ifeq            71
                //    60: aload_3        
                //    61: invokevirtual   java/awt/image/BufferedImage.getHeight:()I
                //    64: goto            75
                //    67: nop            
                //    68: nop            
                //    69: nop            
                //    70: athrow         
                //    71: aload_3        
                //    72: invokevirtual   java/awt/image/BufferedImage.getWidth:()I
                //    75: istore          5
                //    77: iload           5
                //    79: iconst_3       
                //    80: iconst_1       
                //    81: dup            
                //    82: pop2           
                //    83: irem           
                //    84: ifne            414
                //    87: iload           4
                //    89: iload           5
                //    91: iconst_3       
                //    92: iconst_1       
                //    93: dup            
                //    94: pop2           
                //    95: idiv           
                //    96: if_icmple       414
                //    99: iload           5
                //   101: iconst_3       
                //   102: iconst_1       
                //   103: dup            
                //   104: pop2           
                //   105: idiv           
                //   106: istore          4
                //   108: new             Lru/excalibur/launcher/f/f/f/m;
                //   111: dup            
                //   112: invokespecial   ru/excalibur/launcher/f/f/f/m.<init>:()V
                //   115: astore          5
                //   117: aload_0         /* a */
                //   118: getfield        ru/excalibur/launcher/f/c/a.H:Z
                //   121: aload           5
                //   123: swap           
                //   124: new             Ljava/awt/Rectangle;
                //   127: swap           
                //   128: ifeq            276
                //   131: aload           5
                //   133: dup            
                //   134: pop2           
                //   135: dup            
                //   136: iconst_0       
                //   137: iconst_1       
                //   138: dup            
                //   139: pop2           
                //   140: iconst_0       
                //   141: iconst_1       
                //   142: dup            
                //   143: pop2           
                //   144: aload_3        
                //   145: invokevirtual   java/awt/image/BufferedImage.getWidth:()I
                //   148: iload           4
                //   150: isub           
                //   151: aload_3        
                //   152: invokevirtual   java/awt/image/BufferedImage.getHeight:()I
                //   155: invokespecial   java/awt/Rectangle.<init>:(IIII)V
                //   158: invokevirtual   ru/excalibur/launcher/f/f/f/m.k:(Ljava/awt/Rectangle;)V
                //   161: aload_2        
                //   162: iconst_0       
                //   163: iconst_1       
                //   164: dup            
                //   165: pop2           
                //   166: aload_1         /* a */
                //   167: iconst_1       
                //   168: dup            
                //   169: dup            
                //   170: pop2           
                //   171: anewarray       Lru/excalibur/launcher/f/f/f/K;
                //   174: iconst_1       
                //   175: dup            
                //   176: iconst_1       
                //   177: dup            
                //   178: iconst_1       
                //   179: dup            
                //   180: iconst_1       
                //   181: dup            
                //   182: pop2           
                //   183: pop2           
                //   184: pop2           
                //   185: pop2           
                //   186: dup            
                //   187: iconst_0       
                //   188: iconst_1       
                //   189: dup            
                //   190: pop2           
                //   191: aload           5
                //   193: aastore        
                //   194: invokestatic    ru/excalibur/launcher/f/f/f/K.k:(Lru/excalibur/launcher/f/f/B;[Lru/excalibur/launcher/f/f/f/K;)Lru/excalibur/launcher/f/f/B;
                //   197: aastore        
                //   198: new             Ljava/awt/Rectangle;
                //   201: iconst_1       
                //   202: aload_2        
                //   203: dup_x2         
                //   204: dup            
                //   205: pop2           
                //   206: dup_x1         
                //   207: dup            
                //   208: pop2           
                //   209: aload           5
                //   211: dup_x1         
                //   212: dup            
                //   213: pop2           
                //   214: dup            
                //   215: aload_3        
                //   216: invokevirtual   java/awt/image/BufferedImage.getWidth:()I
                //   219: iload           4
                //   221: isub           
                //   222: iconst_0       
                //   223: iconst_1       
                //   224: dup            
                //   225: pop2           
                //   226: iload           4
                //   228: aload_3        
                //   229: invokevirtual   java/awt/image/BufferedImage.getHeight:()I
                //   232: invokespecial   java/awt/Rectangle.<init>:(IIII)V
                //   235: invokevirtual   ru/excalibur/launcher/f/f/f/m.k:(Ljava/awt/Rectangle;)V
                //   238: iconst_1       
                //   239: dup            
                //   240: pop2           
                //   241: aload_1         /* a */
                //   242: iconst_1       
                //   243: dup            
                //   244: dup            
                //   245: pop2           
                //   246: anewarray       Lru/excalibur/launcher/f/f/f/K;
                //   249: iconst_1       
                //   250: dup            
                //   251: iconst_1       
                //   252: dup            
                //   253: iconst_1       
                //   254: dup            
                //   255: iconst_1       
                //   256: dup            
                //   257: pop2           
                //   258: pop2           
                //   259: pop2           
                //   260: pop2           
                //   261: dup            
                //   262: iconst_0       
                //   263: iconst_1       
                //   264: dup            
                //   265: pop2           
                //   266: aload           5
                //   268: aastore        
                //   269: invokestatic    ru/excalibur/launcher/f/f/f/K.k:(Lru/excalibur/launcher/f/f/B;[Lru/excalibur/launcher/f/f/f/K;)Lru/excalibur/launcher/f/f/B;
                //   272: aastore        
                //   273: goto            434
                //   276: dup            
                //   277: iconst_0       
                //   278: iconst_1       
                //   279: dup            
                //   280: pop2           
                //   281: iconst_0       
                //   282: iconst_1       
                //   283: dup            
                //   284: pop2           
                //   285: aload_3        
                //   286: invokevirtual   java/awt/image/BufferedImage.getWidth:()I
                //   289: aload_3        
                //   290: invokevirtual   java/awt/image/BufferedImage.getHeight:()I
                //   293: iload           4
                //   295: isub           
                //   296: invokespecial   java/awt/Rectangle.<init>:(IIII)V
                //   299: invokevirtual   ru/excalibur/launcher/f/f/f/m.k:(Ljava/awt/Rectangle;)V
                //   302: aload_2        
                //   303: iconst_0       
                //   304: iconst_1       
                //   305: dup            
                //   306: pop2           
                //   307: aload_1         /* a */
                //   308: iconst_1       
                //   309: dup            
                //   310: dup            
                //   311: pop2           
                //   312: anewarray       Lru/excalibur/launcher/f/f/f/K;
                //   315: iconst_1       
                //   316: dup            
                //   317: iconst_1       
                //   318: dup            
                //   319: iconst_1       
                //   320: dup            
                //   321: iconst_1       
                //   322: dup            
                //   323: pop2           
                //   324: pop2           
                //   325: pop2           
                //   326: pop2           
                //   327: dup            
                //   328: iconst_0       
                //   329: iconst_1       
                //   330: dup            
                //   331: pop2           
                //   332: aload           5
                //   334: aastore        
                //   335: invokestatic    ru/excalibur/launcher/f/f/f/K.k:(Lru/excalibur/launcher/f/f/B;[Lru/excalibur/launcher/f/f/f/K;)Lru/excalibur/launcher/f/f/B;
                //   338: aastore        
                //   339: aload_2        
                //   340: new             Ljava/awt/Rectangle;
                //   343: iconst_1       
                //   344: dup_x1         
                //   345: dup            
                //   346: pop2           
                //   347: aload           5
                //   349: dup_x1         
                //   350: dup            
                //   351: pop2           
                //   352: dup            
                //   353: iconst_0       
                //   354: iconst_1       
                //   355: dup            
                //   356: pop2           
                //   357: aload_3        
                //   358: invokevirtual   java/awt/image/BufferedImage.getHeight:()I
                //   361: iload           4
                //   363: isub           
                //   364: aload_3        
                //   365: invokevirtual   java/awt/image/BufferedImage.getWidth:()I
                //   368: iload           4
                //   370: invokespecial   java/awt/Rectangle.<init>:(IIII)V
                //   373: invokevirtual   ru/excalibur/launcher/f/f/f/m.k:(Ljava/awt/Rectangle;)V
                //   376: iconst_1       
                //   377: dup            
                //   378: pop2           
                //   379: aload_1         /* a */
                //   380: iconst_1       
                //   381: dup            
                //   382: dup            
                //   383: pop2           
                //   384: anewarray       Lru/excalibur/launcher/f/f/f/K;
                //   387: iconst_1       
                //   388: dup            
                //   389: iconst_1       
                //   390: dup            
                //   391: iconst_1       
                //   392: dup            
                //   393: iconst_1       
                //   394: dup            
                //   395: pop2           
                //   396: pop2           
                //   397: pop2           
                //   398: pop2           
                //   399: dup            
                //   400: iconst_0       
                //   401: iconst_1       
                //   402: dup            
                //   403: pop2           
                //   404: aload           5
                //   406: aastore        
                //   407: invokestatic    ru/excalibur/launcher/f/f/f/K.k:(Lru/excalibur/launcher/f/f/B;[Lru/excalibur/launcher/f/f/f/K;)Lru/excalibur/launcher/f/f/B;
                //   410: aastore        
                //   411: goto            434
                //   414: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
                //   417: ldc             "B8m5a=$-kyw)h0pyw5m=a+$-a!p,v<%"
                //   419: invokestatic    c/c/f/M.a:(Ljava/lang/String;)Ljava/lang/String;
                //   422: invokestatic    c/f/F.k:(Ljava/lang/String;)Ljava/lang/String;
                //   425: invokestatic    ru/excalibur/launcher/c/k.k:(Ljava/lang/String;)Ljava/lang/String;
                //   428: invokestatic    c/M.g:(Ljava/lang/String;)Ljava/lang/String;
                //   431: invokevirtual   org/apache/log4j/Logger.warn:(Ljava/lang/Object;)V
                //   434: iconst_0       
                //   435: iconst_1       
                //   436: dup            
                //   437: pop2           
                //   438: dup            
                //   439: istore_3       
                //   440: aload_0         /* a */
                //   441: invokevirtual   ru/excalibur/launcher/f/c/a.k:()I
                //   444: if_icmpge       469
                //   447: aload_0         /* a */
                //   448: iload_3        
                //   449: invokevirtual   ru/excalibur/launcher/f/c/a.k:(I)Lru/excalibur/launcher/f/f/c/L;
                //   452: aload_2        
                //   453: iload_3        
                //   454: aaload         
                //   455: invokeinterface ru/excalibur/launcher/f/f/c/L.k:(Lru/excalibur/launcher/f/f/B;)Lru/excalibur/launcher/f/f/c/L;
                //   460: pop            
                //   461: iinc            3, 1
                //   464: iload_3        
                //   465: aload_0         /* a */
                //   466: goto            441
                //   469: aload_0         /* a */
                //   470: areturn        
                //    StackMapTable: 00 0B FF 00 2B 00 00 00 01 07 00 5C FF 00 03 00 04 07 00 02 07 00 12 07 00 5E 07 00 19 00 00 43 01 FF 00 0F 00 00 00 01 07 00 5C FF 00 03 00 05 07 00 02 07 00 12 07 00 5E 07 00 19 01 00 00 43 01 FF 00 C8 00 06 07 00 02 07 00 12 07 00 5E 07 00 19 01 07 00 21 00 02 07 00 21 08 00 7C FF 00 89 00 06 07 00 02 07 00 12 07 00 5E 07 00 19 01 01 00 00 F8 00 13 FF 00 06 00 04 07 00 02 07 00 12 07 00 5E 01 00 02 01 07 00 02 1B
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
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:761)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:638)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeCore(AstBuilder.java:605)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createTypeNoCache(AstBuilder.java:195)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createType(AstBuilder.java:162)
                //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethod(AstBuilder.java:756)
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
            
            a(final L[] a, final boolean h) {
                this.H = h;
                super(a);
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   ru/excalibur/launcher/f/c/f/i.<init>:()V
        //     7: astore_1       
        //     8: ldc             "/4:%0"
        //    10: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //    13: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //    16: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //    19: aload_1        
        //    20: ldc             "SkFzL7IvUtFu"
        //    22: invokestatic    c/h/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //    25: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //    28: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //    31: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //    34: invokestatic    ru/excalibur/launcher/f/f/c/B.k:()Lru/excalibur/launcher/f/f/c/B;
        //    37: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    40: aload_1        
        //    41: dup_x2         
        //    42: ldc             "/4:%0h+4>5(#?"
        //    44: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //    47: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //    50: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //    53: invokestatic    ru/excalibur/launcher/p/f/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //    56: invokestatic    ru/excalibur/launcher/f/f/c/B.k:()Lru/excalibur/launcher/f/f/c/B;
        //    59: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    62: aload_1        
        //    63: ldc             "SkFzL7CpTxEuB}"
        //    65: invokestatic    c/h/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //    68: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //    71: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //    74: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //    77: invokestatic    ru/excalibur/launcher/f/f/c/B.k:()Lru/excalibur/launcher/f/f/c/B;
        //    80: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //    83: pop            
        //    84: pop2           
        //    85: invokestatic    ru/excalibur/launcher/p/f/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //    88: new             Lru/excalibur/launcher/f/f/c/a;
        //    91: dup            
        //    92: iload_0         /* a */
        //    93: ifeq            108
        //    96: iconst_3       
        //    97: iconst_1       
        //    98: dup            
        //    99: pop2           
        //   100: iload_0         /* a */
        //   101: goto            113
        //   104: nop            
        //   105: nop            
        //   106: nop            
        //   107: athrow         
        //   108: iconst_1       
        //   109: dup            
        //   110: dup            
        //   111: pop2           
        //   112: iload_0         /* a */
        //   113: ifeq            127
        //   116: iconst_1       
        //   117: dup            
        //   118: dup            
        //   119: pop2           
        //   120: goto            131
        //   123: nop            
        //   124: nop            
        //   125: nop            
        //   126: athrow         
        //   127: iconst_3       
        //   128: iconst_1       
        //   129: dup            
        //   130: pop2           
        //   131: iconst_3       
        //   132: iconst_1       
        //   133: dup            
        //   134: pop2           
        //   135: anewarray       Lru/excalibur/launcher/f/f/c/L;
        //   138: iconst_1       
        //   139: dup            
        //   140: iconst_1       
        //   141: dup            
        //   142: iconst_1       
        //   143: dup            
        //   144: iconst_1       
        //   145: dup            
        //   146: pop2           
        //   147: pop2           
        //   148: pop2           
        //   149: pop2           
        //   150: dup            
        //   151: iconst_0       
        //   152: iconst_1       
        //   153: dup            
        //   154: pop2           
        //   155: aload_1        
        //   156: ldc             "u*`;jvo7s5`4"
        //   158: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //   161: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   164: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   167: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   170: invokevirtual   ru/excalibur/launcher/f/c/f/i.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   173: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   176: aastore        
        //   177: dup            
        //   178: iconst_1       
        //   179: dup            
        //   180: dup            
        //   181: pop2           
        //   182: aload_1        
        //   183: ldc             "n\u0012{\u0003qNj\u0012\u007f\u0013i\u0005~"
        //   185: invokestatic    c/h/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //   188: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //   191: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   194: invokestatic    ru/excalibur/launcher/p/f/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //   197: invokevirtual   ru/excalibur/launcher/f/c/f/i.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   200: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   203: aastore        
        //   204: dup            
        //   205: iconst_2       
        //   206: iconst_1       
        //   207: dup            
        //   208: pop2           
        //   209: aload_1        
        //   210: ldc             "u*`;jve1r9c4d<"
        //   212: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //   215: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   218: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   221: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   224: invokevirtual   ru/excalibur/launcher/f/c/f/i.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   227: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   230: aastore        
        //   231: invokespecial   ru/excalibur/launcher/f/f/c/a.<init>:(II[Lru/excalibur/launcher/f/f/c/L;)V
        //   234: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   237: aload_1        
        //   238: ldc             "\u0014r\u0015w\u00024\u000eu\u0012w\u0001v"
        //   240: invokestatic    c/h/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //   243: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //   246: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   249: invokestatic    ru/excalibur/launcher/p/f/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //   252: invokestatic    ru/excalibur/launcher/f/f/c/B.k:()Lru/excalibur/launcher/f/f/c/B;
        //   255: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   258: aload_1        
        //   259: ldc             ",i-l:/(s=r+d<"
        //   261: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //   264: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   267: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   270: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   273: invokestatic    ru/excalibur/launcher/f/f/c/B.k:()Lru/excalibur/launcher/f/f/c/B;
        //   276: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   279: aload_1        
        //   280: ldc             "\u0014r\u0015w\u00024\u0004s\u0013{\u0002v\u0005~"
        //   282: invokestatic    c/h/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //   285: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //   288: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   291: invokestatic    ru/excalibur/launcher/p/f/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //   294: invokestatic    ru/excalibur/launcher/f/f/c/B.k:()Lru/excalibur/launcher/f/f/c/B;
        //   297: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   300: pop2           
        //   301: pop2           
        //   302: aload_1        
        //   303: ldc             ",i-l:"
        //   305: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //   308: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   311: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   314: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   317: new             Lru/excalibur/launcher/f/f/c/a;
        //   320: dup            
        //   321: iload_0         /* a */
        //   322: ifeq            333
        //   325: iconst_3       
        //   326: iconst_1       
        //   327: dup            
        //   328: pop2           
        //   329: iload_0         /* a */
        //   330: goto            338
        //   333: iconst_1       
        //   334: dup            
        //   335: dup            
        //   336: pop2           
        //   337: iload_0         /* a */
        //   338: ifeq            348
        //   341: iconst_1       
        //   342: dup            
        //   343: dup            
        //   344: pop2           
        //   345: goto            352
        //   348: iconst_3       
        //   349: iconst_1       
        //   350: dup            
        //   351: pop2           
        //   352: iconst_3       
        //   353: iconst_1       
        //   354: dup            
        //   355: pop2           
        //   356: anewarray       Lru/excalibur/launcher/f/f/c/L;
        //   359: iconst_1       
        //   360: dup            
        //   361: iconst_1       
        //   362: dup            
        //   363: iconst_1       
        //   364: dup            
        //   365: iconst_1       
        //   366: dup            
        //   367: pop2           
        //   368: pop2           
        //   369: pop2           
        //   370: pop2           
        //   371: dup            
        //   372: iconst_0       
        //   373: iconst_1       
        //   374: dup            
        //   375: pop2           
        //   376: aload_1        
        //   377: ldc             "\u0014r\u0015w\u00024\u000eu\u0012w\u0001v"
        //   379: invokestatic    c/h/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //   382: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //   385: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   388: invokestatic    ru/excalibur/launcher/p/f/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //   391: invokevirtual   ru/excalibur/launcher/f/c/f/i.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   394: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   397: aastore        
        //   398: dup            
        //   399: iconst_1       
        //   400: dup            
        //   401: dup            
        //   402: pop2           
        //   403: aload_1        
        //   404: ldc             ",i-l:/(s=r+d<"
        //   406: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //   409: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   412: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   415: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   418: invokevirtual   ru/excalibur/launcher/f/c/f/i.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   421: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   424: aastore        
        //   425: dup            
        //   426: iconst_2       
        //   427: iconst_1       
        //   428: dup            
        //   429: pop2           
        //   430: aload_1        
        //   431: ldc             "\u0014r\u0015w\u00024\u0004s\u0013{\u0002v\u0005~"
        //   433: invokestatic    c/h/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //   436: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //   439: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   442: invokestatic    ru/excalibur/launcher/p/f/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //   445: invokevirtual   ru/excalibur/launcher/f/c/f/i.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   448: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   451: aastore        
        //   452: invokespecial   ru/excalibur/launcher/f/f/c/a.<init>:(II[Lru/excalibur/launcher/f/f/c/L;)V
        //   455: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   458: pop            
        //   459: aload_1        
        //   460: ldc             "b7l5n6"
        //   462: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //   465: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   468: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   471: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   474: new             Lru/excalibur/launcher/f/c/a;
        //   477: dup            
        //   478: iconst_2       
        //   479: iconst_1       
        //   480: dup            
        //   481: pop2           
        //   482: anewarray       Lru/excalibur/launcher/f/f/c/L;
        //   485: iconst_1       
        //   486: dup            
        //   487: iconst_1       
        //   488: dup            
        //   489: iconst_1       
        //   490: dup            
        //   491: iconst_1       
        //   492: dup            
        //   493: pop2           
        //   494: pop2           
        //   495: pop2           
        //   496: pop2           
        //   497: dup            
        //   498: iconst_0       
        //   499: iconst_1       
        //   500: dup            
        //   501: pop2           
        //   502: aload_1        
        //   503: ldc             "n\u0012{\u0003q"
        //   505: invokestatic    c/h/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //   508: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //   511: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   514: invokestatic    ru/excalibur/launcher/p/f/c.a:(Ljava/lang/String;)Ljava/lang/String;
        //   517: invokevirtual   ru/excalibur/launcher/f/c/f/i.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   520: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   523: aastore        
        //   524: dup            
        //   525: iconst_1       
        //   526: dup            
        //   527: dup            
        //   528: pop2           
        //   529: aload_1        
        //   530: ldc             ",i-l:"
        //   532: invokestatic    c/f/c/M.a:(Ljava/lang/String;)Ljava/lang/String;
        //   535: invokestatic    ru/excalibur/launcher/k/f/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   538: invokestatic    c/La.a:(Ljava/lang/String;)Ljava/lang/String;
        //   541: invokestatic    ru/excalibur/launcher/f/c/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   544: invokevirtual   ru/excalibur/launcher/f/c/f/i.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //   547: checkcast       Lru/excalibur/launcher/f/f/c/L;
        //   550: aastore        
        //   551: iload_0         /* a */
        //   552: invokespecial   ru/excalibur/launcher/f/c/a.<init>:([Lru/excalibur/launcher/f/f/c/L;Z)V
        //   555: invokevirtual   ru/excalibur/launcher/f/c/f/i.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   558: pop            
        //   559: aload_1        
        //   560: areturn        
        //    Signature:
        //  (Z)Lru/excalibur/launcher/f/c/f/L<Lru/excalibur/launcher/f/f/c/L;>;
        //    StackMapTable: 00 0A FF 00 68 00 00 00 01 07 00 22 FF 00 03 00 02 01 07 00 40 00 04 07 00 40 07 00 91 08 00 58 08 00 58 FF 00 04 00 02 01 07 00 40 00 06 07 00 40 07 00 91 08 00 58 08 00 58 01 01 FF 00 09 00 00 00 01 07 00 22 FF 00 03 00 02 01 07 00 40 00 05 07 00 40 07 00 91 08 00 58 08 00 58 01 FF 00 03 00 02 01 07 00 40 00 06 07 00 40 07 00 91 08 00 58 08 00 58 01 01 FF 00 C9 00 02 01 07 00 40 00 04 07 00 40 07 00 91 08 01 3D 08 01 3D FF 00 04 00 02 01 07 00 40 00 06 07 00 40 07 00 91 08 01 3D 08 01 3D 01 01 FF 00 09 00 02 01 07 00 40 00 05 07 00 40 07 00 91 08 01 3D 08 01 3D 01 FF 00 03 00 02 01 07 00 40 00 06 07 00 40 07 00 91 08 01 3D 08 01 3D 01 01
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
    
    public JComponent k() {
        return this.l;
    }
}
