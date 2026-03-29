// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.h.f;

import javax.swing.JComponent;
import java.awt.Window;
import javax.swing.JFrame;
import ru.excalibur.launcher.f.c.t;
import ru.excalibur.launcher.Launcher;
import ru.excalibur.launcher.c.f.f;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.NameValuePair;
import ru.excalibur.launcher.f.h.f.f.C;
import java.awt.Container;
import javax.swing.BoxLayout;
import ru.excalibur.launcher.k.l;
import c.f.Ua;
import java.awt.LayoutManager;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JPanel;
import java.awt.Color;
import javax.swing.border.Border;
import javax.swing.border.EmptyBorder;
import ru.excalibur.launcher.f.k.i;
import java.awt.event.KeyEvent;
import java.awt.event.KeyAdapter;
import javax.swing.JTextField;
import java.awt.Component;
import java.awt.Insets;
import ru.excalibur.launcher.f.f.f.G;
import ru.excalibur.launcher.f.f.f.K;
import ru.excalibur.launcher.f.f.f.I;
import c.f.Za;
import ru.excalibur.launcher.k.f.B;
import ru.excalibur.launcher.j.L;
import java.awt.Dimension;
import ru.excalibur.launcher.f.c.y;
import ru.excalibur.launcher.p.c;

public abstract class a extends g
{
    protected final A l;
    protected final ru.excalibur.launcher.p.c A;
    protected final String H;
    
    @Override
    protected A k() {
        return new y(6, false) {
            final /* synthetic */ a H;
            
            {
                this.setPreferredSize((Dimension)(a = (int)ru.excalibur.launcher.j.L.k(new Dimension(300, 56))));
                this.setMinimumSize((Dimension)a);
                this.setMaximumSize((Dimension)a);
                final ru.excalibur.launcher.f.f.c.L a3 = this.k().k(ru.excalibur.launcher.f.f.B.k(Za.a(ru.excalibur.launcher.k.f.B.g(ru.excalibur.launcher.k.a.g(c.p.h.L.b("\\BYGWL\u0017MQNTO\u0016X]HJNLtSNA\u0005HE_")))))).a(new I().k(ru.excalibur.launcher.j.L.k(new Dimension(160, 56))));
                final G g = new G();
                final int n = 5;
                final int n2 = 5;
                a3.a(g.k(ru.excalibur.launcher.j.L.k(new Insets(n2, n2, n, n2))).k(this));
            }
            
            @Override
            protected void k(final JTextField a) {
                class i extends KeyAdapter
                {
                    final /* synthetic */ A H;
                    
                    i(final A a) {
                        this.H = a;
                    }
                    
                    @Override
                    public void keyReleased(final KeyEvent a) {
                        if (a.getKeyCode() == 10) {
                            this.H.H.k();
                        }
                    }
                }
                // 
                // This method could not be decompiled.
                // 
                // Original Bytecode:
                // 
                //     1: aload_1         /* a */
                //     2: dup_x1         
                //     3: dup_x2         
                //     4: invokespecial   ru/excalibur/launcher/f/c/y.k:(Ljavax/swing/JTextField;)V
                //     7: aload_1         /* a */
                //     8: dup            
                //     9: dup_x1         
                //    10: iconst_0       
                //    11: aload_1         /* a */
                //    12: dup_x1         
                //    13: getstatic       ru/excalibur/launcher/f/k/i.H:Ljava/awt/Font;
                //    16: getstatic       ru/excalibur/launcher/f/k/B.J:Lru/excalibur/launcher/f/k/B;
                //    19: getstatic       ru/excalibur/launcher/f/k/g.A:Lru/excalibur/launcher/f/k/g;
                //    22: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Font;Lru/excalibur/launcher/f/k/B;Lru/excalibur/launcher/f/k/g;)Ljava/awt/Font;
                //    25: invokevirtual   javax/swing/JTextField.setFont:(Ljava/awt/Font;)V
                //    28: iconst_1       
                //    29: dup            
                //    30: pop2           
                //    31: invokevirtual   javax/swing/JTextField.setHorizontalAlignment:(I)V
                //    34: new             Ljavax/swing/border/EmptyBorder;
                //    37: aload_1         /* a */
                //    38: dup_x2         
                //    39: dup            
                //    40: pop2           
                //    41: dup            
                //    42: new             Ljava/awt/Insets;
                //    45: dup            
                //    46: bipush          8
                //    48: iconst_1       
                //    49: dup            
                //    50: pop2           
                //    51: bipush          10
                //    53: iconst_1       
                //    54: dup            
                //    55: pop2           
                //    56: iconst_0       
                //    57: iconst_1       
                //    58: dup            
                //    59: pop2           
                //    60: iconst_0       
                //    61: iconst_1       
                //    62: dup            
                //    63: pop2           
                //    64: invokespecial   java/awt/Insets.<init>:(IIII)V
                //    67: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Insets;)Ljava/awt/Insets;
                //    70: invokespecial   javax/swing/border/EmptyBorder.<init>:(Ljava/awt/Insets;)V
                //    73: invokevirtual   javax/swing/JTextField.setBorder:(Ljavax/swing/border/Border;)V
                //    76: new             Ljava/awt/Color;
                //    79: aload_1         /* a */
                //    80: dup            
                //    81: pop2           
                //    82: dup            
                //    83: ldc             -2239803
                //    85: invokespecial   java/awt/Color.<init>:(I)V
                //    88: invokevirtual   javax/swing/JTextField.setForeground:(Ljava/awt/Color;)V
                //    91: new             Ljava/awt/Color;
                //    94: aload_1         /* a */
                //    95: dup            
                //    96: pop2           
                //    97: dup            
                //    98: iconst_m1      
                //    99: iconst_1       
                //   100: dup            
                //   101: pop2           
                //   102: invokespecial   java/awt/Color.<init>:(I)V
                //   105: invokevirtual   javax/swing/JTextField.setCaretColor:(Ljava/awt/Color;)V
                //   108: new             Ljava/awt/Color;
                //   111: aload_1         /* a */
                //   112: dup            
                //   113: pop2           
                //   114: dup            
                //   115: ldc             -16777216
                //   117: invokespecial   java/awt/Color.<init>:(I)V
                //   120: invokevirtual   javax/swing/JTextField.setSelectionColor:(Ljava/awt/Color;)V
                //   123: new             Ljava/awt/Color;
                //   126: aload_1         /* a */
                //   127: dup            
                //   128: pop2           
                //   129: dup            
                //   130: iconst_m1      
                //   131: iconst_1       
                //   132: dup            
                //   133: pop2           
                //   134: invokespecial   java/awt/Color.<init>:(I)V
                //   137: invokevirtual   javax/swing/JTextField.setSelectedTextColor:(Ljava/awt/Color;)V
                //   140: new             Lru/excalibur/launcher/f/h/f/i;
                //   143: aload_1         /* a */
                //   144: dup            
                //   145: pop2           
                //   146: dup            
                //   147: aload_0         /* a */
                //   148: invokespecial   ru/excalibur/launcher/f/h/f/i.<init>:(Lru/excalibur/launcher/f/h/f/A;)V
                //   151: invokevirtual   javax/swing/JTextField.addKeyListener:(Ljava/awt/event/KeyListener;)V
                //   154: return         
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
    }
    
    public ru.excalibur.launcher.p.c k() {
        return this.A;
    }
    
    protected JPanel b() {
        class M implements ActionListener
        {
            final /* synthetic */ a H;
            
            M(final a a) {
                this.H = a;
            }
            
            @Override
            public void actionPerformed(final ActionEvent a) {
                this.H.k();
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: new             Ljava/awt/FlowLayout;
        //     7: dup            
        //     8: iconst_1       
        //     9: dup            
        //    10: pop2           
        //    11: bipush          10
        //    13: iconst_1       
        //    14: dup            
        //    15: pop2           
        //    16: invokestatic    ru/excalibur/launcher/j/L.k:(I)I
        //    19: bipush          15
        //    21: iconst_1       
        //    22: dup_x2         
        //    23: dup            
        //    24: pop2           
        //    25: invokestatic    ru/excalibur/launcher/j/L.k:(I)I
        //    28: invokespecial   java/awt/FlowLayout.<init>:(III)V
        //    31: invokespecial   javax/swing/JPanel.<init>:(Ljava/awt/LayoutManager;)V
        //    34: astore_1       
        //    35: ldc             ",\u0015\"N/\t*\f$\u0007e\u0004.\u0006*\u0015'\u0014e\u0003$\u000e-\t9\r"
        //    37: invokestatic    c/f/RA.a:(Ljava/lang/String;)Ljava/lang/String;
        //    40: invokestatic    c/g.k:(Ljava/lang/String;)Ljava/lang/String;
        //    43: invokestatic    c/p/f/g.a:(Ljava/lang/String;)Ljava/lang/String;
        //    46: aload_1        
        //    47: dup_x1         
        //    48: dup_x2         
        //    49: new             Ljavax/swing/border/EmptyBorder;
        //    52: iconst_0       
        //    53: dup_x1         
        //    54: dup            
        //    55: pop2           
        //    56: aload_1        
        //    57: dup_x1         
        //    58: dup            
        //    59: pop2           
        //    60: dup            
        //    61: new             Ljava/awt/Insets;
        //    64: dup            
        //    65: iconst_5       
        //    66: iconst_1       
        //    67: dup            
        //    68: iconst_1       
        //    69: dup            
        //    70: pop2           
        //    71: pop2           
        //    72: iconst_0       
        //    73: iconst_1       
        //    74: dup            
        //    75: pop2           
        //    76: iconst_0       
        //    77: dup_x1         
        //    78: iconst_1       
        //    79: dup            
        //    80: pop2           
        //    81: invokespecial   java/awt/Insets.<init>:(IIII)V
        //    84: invokestatic    ru/excalibur/launcher/j/L.k:(Ljava/awt/Insets;)Ljava/awt/Insets;
        //    87: invokespecial   javax/swing/border/EmptyBorder.<init>:(Ljava/awt/Insets;)V
        //    90: invokevirtual   javax/swing/JPanel.setBorder:(Ljavax/swing/border/Border;)V
        //    93: iconst_1       
        //    94: dup            
        //    95: pop2           
        //    96: invokevirtual   javax/swing/JPanel.setOpaque:(Z)V
        //    99: invokestatic    ru/excalibur/launcher/p/g.k:(Ljava/lang/String;)Ljava/lang/String;
        //   102: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   105: invokestatic    ru/excalibur/launcher/f/h/f/L.k:(Ljava/lang/String;)Lru/excalibur/launcher/f/c/A;
        //   108: astore_2       
        //   109: new             Lru/excalibur/launcher/f/h/f/M;
        //   112: aload_2        
        //   113: dup_x1         
        //   114: dup_x2         
        //   115: dup            
        //   116: pop2           
        //   117: dup            
        //   118: aload_0         /* a */
        //   119: invokespecial   ru/excalibur/launcher/f/h/f/M.<init>:(Lru/excalibur/launcher/f/h/f/a;)V
        //   122: invokevirtual   javax/swing/JButton.addActionListener:(Ljava/awt/event/ActionListener;)V
        //   125: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;)Ljava/awt/Component;
        //   128: ldc             "P\r^VS\u0011V\u0014X\u001f\u0019\u001cR\u001eV\r[\f\u0019\u001bV\u0016T\u001d["
        //   130: invokestatic    c/g.a:(Ljava/lang/String;)Ljava/lang/String;
        //   133: invokestatic    ru/excalibur/launcher/d/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //   136: invokestatic    c/f/h/f.g:(Ljava/lang/String;)Ljava/lang/String;
        //   139: invokestatic    c/k/g.k:(Ljava/lang/String;)Ljava/lang/String;
        //   142: invokestatic    ru/excalibur/launcher/k/l.k:(Ljava/lang/String;)Ljava/lang/String;
        //   145: invokestatic    ru/excalibur/launcher/f/h/f/L.k:(Ljava/lang/String;)Lru/excalibur/launcher/f/c/A;
        //   148: astore_2       
        //   149: aload_1        
        //   150: aload_2        
        //   151: dup            
        //   152: getstatic       ru/excalibur/launcher/f/d/f/B.H:Ljava/awt/event/ActionListener;
        //   155: invokevirtual   javax/swing/JButton.addActionListener:(Ljava/awt/event/ActionListener;)V
        //   158: invokevirtual   javax/swing/JPanel.add:(Ljava/awt/Component;)Ljava/awt/Component;
        //   161: pop2           
        //   162: areturn        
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
    
    public a(ru.excalibur.launcher.p.c a, final String a, final String a, final String a) {
        final ru.excalibur.launcher.p.c a2 = a;
        super(a, a);
        this.A = a2;
        this.H = a;
        this.a().k();
        a = (ru.excalibur.launcher.p.c)new JPanel();
        final boolean opaque = false;
        final ru.excalibur.launcher.p.c c = a;
        ((Container)c).setLayout(new BoxLayout((Container)a, 1));
        final int n = 10;
        final int n2 = 0;
        final int n3 = 0;
        ((JComponent)c).setBorder(new EmptyBorder(ru.excalibur.launcher.j.L.k(new Insets(n, n3, n2, n3))));
        ((JComponent)c).setOpaque(opaque);
        ((Container)a).add(this.l = this.k());
        ((Container)a).add(this.b());
        this.g().add((Component)a);
    }
    
    public void k() {
        final ru.excalibur.launcher.p.c k = this.k();
        this.l.k().grabFocus();
        final String text;
        if (k != null && !(text = this.l.k().getText()).isEmpty()) {
            final C a = new C();
            f.k(ru.excalibur.launcher.c.G.a(), k, new BasicNameValuePair(this.H, text)).k(a.k()).k();
            t.k(this, t.k(Launcher.k().k(), a, true));
        }
    }
}
