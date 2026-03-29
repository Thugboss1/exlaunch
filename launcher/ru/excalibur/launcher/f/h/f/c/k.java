// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.h.f.c;

import javax.swing.JList;
import ru.excalibur.launcher.f.c.O;
import javax.swing.ListCellRenderer;
import ru.excalibur.launcher.f.f.f.G;
import java.awt.Dimension;
import ru.excalibur.launcher.f.f.f.I;
import java.awt.BorderLayout;
import java.util.ArrayList;
import java.util.List;
import ru.excalibur.launcher.f.c.N;
import java.awt.Component;
import ru.excalibur.launcher.f.k.i;
import javax.swing.JLabel;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import java.awt.Insets;
import java.awt.LayoutManager;
import java.awt.GridBagLayout;
import c.p.f.K;
import c.M;
import ru.excalibur.launcher.k.l;
import ru.excalibur.launcher.f.p.B;
import ru.excalibur.launcher.f.f.L;
import c.f.Ua;
import ru.excalibur.launcher.d.g;

public class k extends f
{
    private final C A;
    private final g H;
    
    public g k() {
        return this.H;
    }
    
    public k(final g a) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* a */
        //     2: dup_x1         
        //     3: dup_x2         
        //     4: ldc             "5N;\u00156R3W=\\|H7O&R<\\!\u00151W;^<O|O;O>^"
        //     6: invokestatic    c/f/RA.a:(Ljava/lang/String;)Ljava/lang/String;
        //     9: invokestatic    ru/excalibur/launcher/f/f/L.a:(Ljava/lang/String;)Ljava/lang/String;
        //    12: invokestatic    c/h/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //    15: invokestatic    ru/excalibur/launcher/f/p/B.k:(Ljava/lang/String;)Ljava/lang/String;
        //    18: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //    21: ldc             "fa/k&l7]7k7n&'"
        //    23: invokestatic    c/M.k:(Ljava/lang/String;)Ljava/lang/String;
        //    26: invokestatic    c/f/f/i.a:(Ljava/lang/String;)Ljava/lang/String;
        //    29: invokestatic    c/p/h/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //    32: invokestatic    c/p/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //    35: aload_1         /* a */
        //    36: invokevirtual   ru/excalibur/launcher/d/g.k:()Lru/excalibur/launcher/d/G;
        //    39: invokevirtual   ru/excalibur/launcher/d/G.g:()Ljava/lang/String;
        //    42: invokevirtual   java/lang/String.replaceAll:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //    45: invokespecial   ru/excalibur/launcher/f/h/f/c/f.<init>:(Ljava/lang/String;)V
        //    48: putfield        ru/excalibur/launcher/f/h/f/c/k.H:Lru/excalibur/launcher/d/g;
        //    51: invokevirtual   ru/excalibur/launcher/f/h/f/c/k.a:()Lru/excalibur/launcher/f/h/f/b;
        //    54: invokevirtual   ru/excalibur/launcher/f/h/f/b.k:()Lru/excalibur/launcher/f/h/f/b;
        //    57: aload_0         /* a */
        //    58: dup            
        //    59: dup_x1         
        //    60: dup2           
        //    61: dup2           
        //    62: invokevirtual   ru/excalibur/launcher/f/h/f/c/k.k:()Ljavax/swing/JPanel;
        //    65: new             Ljava/awt/GridBagLayout;
        //    68: dup            
        //    69: invokespecial   java/awt/GridBagLayout.<init>:()V
        //    72: invokevirtual   javax/swing/JPanel.setLayout:(Ljava/awt/LayoutManager;)V
        //    75: invokevirtual   ru/excalibur/launcher/f/h/f/c/k.k:()Ljavax/swing/JPanel;
        //    78: new             Ljavax/swing/border/EmptyBorder;
        //    81: dup            
        //    82: new             Ljava/awt/Insets;
        //    85: dup            
        //    86: bipush          20
        //    88: iconst_1       
        //    89: dup            
        //    90: iconst_1       
        //    91: dup            
        //    92: pop2           
        //    93: pop2           
        //    94: bipush          10
        //    96: iconst_1       
        //    97: dup            
        //    98: pop2           
        //    99: bipush          10
        //   101: dup_x1         
        //   102: iconst_1       
        //   103: dup            
        //   104: pop2           
        //   105: invokespecial   java/awt/Insets.<init>:(IIII)V
        //   108: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Insets;)Ljava/awt/Insets;
        //   111: invokespecial   javax/swing/border/EmptyBorder.<init>:(Ljava/awt/Insets;)V
        //   114: invokevirtual   javax/swing/JPanel.setBorder:(Ljavax/swing/border/Border;)V
        //   117: new             Ljavax/swing/JLabel;
        //   120: dup            
        //   121: ldc             "\\'R|_;Z>T5\u0015!^&O;U5H|X>R7U&\u00151T<O7U&\u0015>R!O"
        //   123: invokestatic    c/f/RA.a:(Ljava/lang/String;)Ljava/lang/String;
        //   126: invokestatic    ru/excalibur/launcher/f/f/L.a:(Ljava/lang/String;)Ljava/lang/String;
        //   129: invokestatic    c/h/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   132: invokestatic    ru/excalibur/launcher/f/p/B.k:(Ljava/lang/String;)Ljava/lang/String;
        //   135: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   138: invokespecial   javax/swing/JLabel.<init>:(Ljava/lang/String;)V
        //   141: dup            
        //   142: astore_2       
        //   143: getstatic       ru/excalibur/launcher/f/k/i.H:Ljava/awt/Font;
        //   146: getstatic       ru/excalibur/launcher/f/k/B.J:Lru/excalibur/launcher/f/k/B;
        //   149: getstatic       ru/excalibur/launcher/f/k/g.G:Lru/excalibur/launcher/f/k/g;
        //   152: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Font;Lru/excalibur/launcher/f/k/B;Lru/excalibur/launcher/f/k/g;)Ljava/awt/Font;
        //   155: invokevirtual   javax/swing/JLabel.setFont:(Ljava/awt/Font;)V
        //   158: invokevirtual   ru/excalibur/launcher/f/h/f/c/k.k:()Ljavax/swing/JPanel;
        //   161: aload_2        
        //   162: invokestatic    ru/excalibur/launcher/f/p/i.k:()Lru/excalibur/launcher/f/p/i;
        //   165: iconst_0       
        //   166: iconst_1       
        //   167: dup            
        //   168: pop2           
        //   169: invokevirtual   ru/excalibur/launcher/f/p/i.C:(I)Lru/excalibur/launcher/f/p/i;
        //   172: bipush          10
        //   174: iconst_1       
        //   175: dup            
        //   176: pop2           
        //   177: invokevirtual   ru/excalibur/launcher/f/p/i.D:(I)Lru/excalibur/launcher/f/p/i;
        //   180: new             Ljava/awt/Insets;
        //   183: dup            
        //   184: iconst_1       
        //   185: dup            
        //   186: iconst_1       
        //   187: dup            
        //   188: pop2           
        //   189: pop2           
        //   190: iconst_5       
        //   191: iconst_1       
        //   192: dup            
        //   193: pop2           
        //   194: iconst_0       
        //   195: dup_x1         
        //   196: dup_x2         
        //   197: iconst_1       
        //   198: dup            
        //   199: pop2           
        //   200: invokespecial   java/awt/Insets.<init>:(IIII)V
        //   203: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Insets;)Ljava/awt/Insets;
        //   206: invokevirtual   ru/excalibur/launcher/f/p/i.k:(Ljava/awt/Insets;)Lru/excalibur/launcher/f/p/i;
        //   209: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;Ljava/lang/Object;)V
        //   212: new             Lru/excalibur/launcher/f/h/f/c/C;
        //   215: aload_0         /* a */
        //   216: dup            
        //   217: pop2           
        //   218: dup            
        //   219: aload_1         /* a */
        //   220: invokespecial   ru/excalibur/launcher/f/h/f/c/C.<init>:(Lru/excalibur/launcher/d/g;)V
        //   223: putfield        ru/excalibur/launcher/f/h/f/c/k.A:Lru/excalibur/launcher/f/h/f/c/C;
        //   226: invokevirtual   ru/excalibur/launcher/f/h/f/c/k.k:()Ljavax/swing/JPanel;
        //   229: aload_0         /* a */
        //   230: getfield        ru/excalibur/launcher/f/h/f/c/k.A:Lru/excalibur/launcher/f/h/f/c/C;
        //   233: invokestatic    ru/excalibur/launcher/f/p/i.k:()Lru/excalibur/launcher/f/p/i;
        //   236: iconst_0       
        //   237: iconst_1       
        //   238: dup            
        //   239: pop2           
        //   240: invokevirtual   ru/excalibur/launcher/f/p/i.C:(I)Lru/excalibur/launcher/f/p/i;
        //   243: iconst_2       
        //   244: iconst_1       
        //   245: dup            
        //   246: pop2           
        //   247: invokevirtual   ru/excalibur/launcher/f/p/i.k:(I)Lru/excalibur/launcher/f/p/i;
        //   250: new             Ljava/awt/Insets;
        //   253: dup            
        //   254: iconst_1       
        //   255: dup            
        //   256: iconst_1       
        //   257: dup            
        //   258: pop2           
        //   259: pop2           
        //   260: bipush          10
        //   262: iconst_1       
        //   263: dup            
        //   264: pop2           
        //   265: iconst_0       
        //   266: dup_x1         
        //   267: dup_x2         
        //   268: iconst_1       
        //   269: dup            
        //   270: pop2           
        //   271: invokespecial   java/awt/Insets.<init>:(IIII)V
        //   274: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Insets;)Ljava/awt/Insets;
        //   277: invokevirtual   ru/excalibur/launcher/f/p/i.k:(Ljava/awt/Insets;)Lru/excalibur/launcher/f/p/i;
        //   280: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;Ljava/lang/Object;)V
        //   283: new             Ljavax/swing/JPanel;
        //   286: dup            
        //   287: new             Ljava/awt/GridBagLayout;
        //   290: dup            
        //   291: invokespecial   java/awt/GridBagLayout.<init>:()V
        //   294: invokespecial   javax/swing/JPanel.<init>:(Ljava/awt/LayoutManager;)V
        //   297: astore_1        /* a */
        //   298: ldc             "$w*,'k\"n,emq&v7k-e0, n*g-vmp&q7m1g"
        //   300: invokestatic    c/M.k:(Ljava/lang/String;)Ljava/lang/String;
        //   303: invokestatic    c/f/f/i.a:(Ljava/lang/String;)Ljava/lang/String;
        //   306: invokestatic    c/p/h/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   309: aload_1         /* a */
        //   310: dup_x1         
        //   311: dup_x2         
        //   312: iconst_0       
        //   313: iconst_1       
        //   314: dup            
        //   315: pop2           
        //   316: invokevirtual   javax/swing/JPanel.setOpaque:(Z)V
        //   319: invokestatic    c/p/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //   322: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   325: invokestatic    ru/excalibur/launcher/f/h/f/c/k.g:(Ljava/lang/String;)Lru/excalibur/launcher/f/c/A;
        //   328: astore_2       
        //   329: ldc             "5N;\u00156R3W=\\|H7O&R<\\!\u00151W;^<O|_;I7X&T B"
        //   331: invokestatic    c/f/RA.a:(Ljava/lang/String;)Ljava/lang/String;
        //   334: invokestatic    ru/excalibur/launcher/f/f/L.a:(Ljava/lang/String;)Ljava/lang/String;
        //   337: invokestatic    c/h/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   340: new             Ljava/awt/Dimension;
        //   343: aload_2        
        //   344: dup_x1         
        //   345: dup_x2         
        //   346: dup            
        //   347: pop2           
        //   348: dup            
        //   349: sipush          210
        //   352: iconst_1       
        //   353: dup            
        //   354: pop2           
        //   355: bipush          55
        //   357: iconst_1       
        //   358: dup            
        //   359: pop2           
        //   360: invokespecial   java/awt/Dimension.<init>:(II)V
        //   363: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Dimension;)Ljava/awt/Dimension;
        //   366: invokevirtual   ru/excalibur/launcher/f/c/A.setPreferredSize:(Ljava/awt/Dimension;)V
        //   369: new             Lru/excalibur/launcher/f/h/f/c/M;
        //   372: aload_2        
        //   373: dup            
        //   374: pop2           
        //   375: dup            
        //   376: aload_0         /* a */
        //   377: invokespecial   ru/excalibur/launcher/f/h/f/c/M.<init>:(Lru/excalibur/launcher/f/h/f/c/k;)V
        //   380: invokevirtual   ru/excalibur/launcher/f/c/A.addActionListener:(Ljava/awt/event/ActionListener;)V
        //   383: invokestatic    ru/excalibur/launcher/f/p/B.k:(Ljava/lang/String;)Ljava/lang/String;
        //   386: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   389: invokestatic    ru/excalibur/launcher/f/h/f/c/k.g:(Ljava/lang/String;)Lru/excalibur/launcher/f/c/A;
        //   392: dup            
        //   393: astore_3       
        //   394: invokestatic    ru/excalibur/launcher/f/p/i.k:()Lru/excalibur/launcher/f/p/i;
        //   397: iconst_0       
        //   398: iconst_1       
        //   399: dup            
        //   400: pop2           
        //   401: invokevirtual   ru/excalibur/launcher/f/p/i.a:(I)Lru/excalibur/launcher/f/p/i;
        //   404: bipush          13
        //   406: iconst_1       
        //   407: dup            
        //   408: pop2           
        //   409: invokevirtual   ru/excalibur/launcher/f/p/i.D:(I)Lru/excalibur/launcher/f/p/i;
        //   412: new             Ljava/awt/Insets;
        //   415: dup            
        //   416: iconst_1       
        //   417: dup            
        //   418: pop2           
        //   419: iconst_0       
        //   420: iconst_1       
        //   421: dup            
        //   422: pop2           
        //   423: iconst_0       
        //   424: dup_x1         
        //   425: iconst_1       
        //   426: dup            
        //   427: pop2           
        //   428: iconst_5       
        //   429: iconst_1       
        //   430: dup            
        //   431: pop2           
        //   432: invokespecial   java/awt/Insets.<init>:(IIII)V
        //   435: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Insets;)Ljava/awt/Insets;
        //   438: invokevirtual   ru/excalibur/launcher/f/p/i.k:(Ljava/awt/Insets;)Lru/excalibur/launcher/f/p/i;
        //   441: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;Ljava/lang/Object;)V
        //   444: aload_2        
        //   445: invokestatic    ru/excalibur/launcher/f/p/i.k:()Lru/excalibur/launcher/f/p/i;
        //   448: iconst_0       
        //   449: iconst_1       
        //   450: dup            
        //   451: pop2           
        //   452: invokevirtual   ru/excalibur/launcher/f/p/i.a:(I)Lru/excalibur/launcher/f/p/i;
        //   455: bipush          17
        //   457: iconst_1       
        //   458: dup            
        //   459: pop2           
        //   460: invokevirtual   ru/excalibur/launcher/f/p/i.D:(I)Lru/excalibur/launcher/f/p/i;
        //   463: new             Ljava/awt/Insets;
        //   466: dup            
        //   467: iconst_1       
        //   468: dup            
        //   469: pop2           
        //   470: iconst_5       
        //   471: iconst_1       
        //   472: dup            
        //   473: pop2           
        //   474: iconst_0       
        //   475: iconst_1       
        //   476: dup            
        //   477: pop2           
        //   478: iconst_0       
        //   479: dup_x2         
        //   480: iconst_1       
        //   481: dup            
        //   482: pop2           
        //   483: invokespecial   java/awt/Insets.<init>:(IIII)V
        //   486: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Insets;)Ljava/awt/Insets;
        //   489: invokevirtual   ru/excalibur/launcher/f/p/i.k:(Ljava/awt/Insets;)Lru/excalibur/launcher/f/p/i;
        //   492: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;Ljava/lang/Object;)V
        //   495: new             Ljava/awt/Dimension;
        //   498: aload_3        
        //   499: dup_x1         
        //   500: dup_x2         
        //   501: dup            
        //   502: pop2           
        //   503: dup            
        //   504: sipush          210
        //   507: iconst_1       
        //   508: dup            
        //   509: pop2           
        //   510: bipush          55
        //   512: iconst_1       
        //   513: dup            
        //   514: pop2           
        //   515: invokespecial   java/awt/Dimension.<init>:(II)V
        //   518: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Dimension;)Ljava/awt/Dimension;
        //   521: invokevirtual   ru/excalibur/launcher/f/c/A.setPreferredSize:(Ljava/awt/Dimension;)V
        //   524: new             Lru/excalibur/launcher/f/h/f/c/c;
        //   527: aload_3        
        //   528: dup            
        //   529: pop2           
        //   530: dup            
        //   531: aload_0         /* a */
        //   532: invokespecial   ru/excalibur/launcher/f/h/f/c/c.<init>:(Lru/excalibur/launcher/f/h/f/c/k;)V
        //   535: invokevirtual   ru/excalibur/launcher/f/c/A.addActionListener:(Ljava/awt/event/ActionListener;)V
        //   538: invokevirtual   ru/excalibur/launcher/f/h/f/c/k.k:()Ljavax/swing/JPanel;
        //   541: aload_1         /* a */
        //   542: invokestatic    ru/excalibur/launcher/f/p/i.k:()Lru/excalibur/launcher/f/p/i;
        //   545: iconst_0       
        //   546: iconst_1       
        //   547: dup            
        //   548: pop2           
        //   549: invokevirtual   ru/excalibur/launcher/f/p/i.C:(I)Lru/excalibur/launcher/f/p/i;
        //   552: bipush          10
        //   554: iconst_1       
        //   555: dup            
        //   556: pop2           
        //   557: invokevirtual   ru/excalibur/launcher/f/p/i.k:(I)Lru/excalibur/launcher/f/p/i;
        //   560: new             Ljava/awt/Insets;
        //   563: dup            
        //   564: iconst_1       
        //   565: dup            
        //   566: iconst_1       
        //   567: dup            
        //   568: pop2           
        //   569: pop2           
        //   570: bipush          30
        //   572: iconst_1       
        //   573: dup            
        //   574: pop2           
        //   575: iconst_0       
        //   576: dup_x1         
        //   577: dup_x2         
        //   578: iconst_1       
        //   579: dup            
        //   580: pop2           
        //   581: invokespecial   java/awt/Insets.<init>:(IIII)V
        //   584: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Insets;)Ljava/awt/Insets;
        //   587: invokevirtual   ru/excalibur/launcher/f/p/i.k:(Ljava/awt/Insets;)Lru/excalibur/launcher/f/p/i;
        //   590: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;Ljava/lang/Object;)V
        //   593: ldc             "$w*,'k\"n,emq&v7k-e0, n*g-vma,l%k1o"
        //   595: invokestatic    c/M.k:(Ljava/lang/String;)Ljava/lang/String;
        //   598: invokestatic    c/f/f/i.a:(Ljava/lang/String;)Ljava/lang/String;
        //   601: invokestatic    c/p/h/L.g:(Ljava/lang/String;)Ljava/lang/String;
        //   604: invokestatic    c/p/f/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //   607: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   610: invokestatic    ru/excalibur/launcher/f/h/f/c/k.a:(Ljava/lang/String;)Lru/excalibur/launcher/f/c/A;
        //   613: astore_1        /* a */
        //   614: new             Lru/excalibur/launcher/f/h/f/c/D;
        //   617: aload_1         /* a */
        //   618: dup_x1         
        //   619: dup            
        //   620: pop2           
        //   621: dup            
        //   622: aload_0         /* a */
        //   623: invokespecial   ru/excalibur/launcher/f/h/f/c/D.<init>:(Lru/excalibur/launcher/f/h/f/c/k;)V
        //   626: invokevirtual   ru/excalibur/launcher/f/c/A.addActionListener:(Ljava/awt/event/ActionListener;)V
        //   629: invokevirtual   ru/excalibur/launcher/f/h/f/c/k.k:()Ljavax/swing/JPanel;
        //   632: aload_1         /* a */
        //   633: invokestatic    ru/excalibur/launcher/f/p/i.k:()Lru/excalibur/launcher/f/p/i;
        //   636: iconst_0       
        //   637: iconst_1       
        //   638: dup            
        //   639: pop2           
        //   640: invokevirtual   ru/excalibur/launcher/f/p/i.C:(I)Lru/excalibur/launcher/f/p/i;
        //   643: bipush          10
        //   645: iconst_1       
        //   646: dup            
        //   647: pop2           
        //   648: invokevirtual   ru/excalibur/launcher/f/p/i.D:(I)Lru/excalibur/launcher/f/p/i;
        //   651: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;Ljava/lang/Object;)V
        //   654: pop            
        //   655: return         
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
}
