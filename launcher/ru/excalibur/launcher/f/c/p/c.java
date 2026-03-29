// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.p;

import ru.excalibur.launcher.d.c.L;
import ru.excalibur.launcher.f.p.a;
import c.h.D;
import c.f.TA;
import c.f.f.B;
import c.p.c.l;
import c.f.Ua;
import ru.excalibur.launcher.f.h.c.I;
import java.awt.LayoutManager;
import java.awt.BorderLayout;
import java.awt.event.MouseMotionListener;
import java.awt.event.MouseListener;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.event.MouseEvent;
import java.awt.Window;
import java.awt.event.MouseAdapter;
import javax.swing.JComponent;
import ru.excalibur.launcher.f.c.N;

public abstract class c extends N
{
    private final JComponent l;
    private final JComponent A;
    private MouseAdapter H;
    
    public void k(final boolean a) {
        class B extends MouseAdapter
        {
            private int J;
            private Window l;
            final /* synthetic */ c A;
            private int H;
            
            B(final c a) {
                this.A = a;
            }
            
            @Override
            public void mousePressed(final MouseEvent a) {
                (this.l = SwingUtilities.getWindowAncestor((Component)a.getSource())).requestFocus();
                this.J = a.getXOnScreen() - this.l.getX();
                this.H = a.getYOnScreen() - this.l.getY();
            }
            
            @Override
            public void mouseDragged(final MouseEvent a) {
                if (SwingUtilities.getWindowAncestor((Component)a.getSource()) == this.l) {
                    this.l.setLocation(a.getXOnScreen() - this.J, a.getYOnScreen() - this.H);
                }
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/excalibur/launcher/f/c/p/c.k:()Z
        //     4: iload_1         /* a */
        //     5: if_icmpeq       81
        //     8: aload_0         /* a */
        //     9: invokevirtual   ru/excalibur/launcher/f/c/p/c.k:()Z
        //    12: ifeq            47
        //    15: aconst_null    
        //    16: aload_0         /* a */
        //    17: dup            
        //    18: dup_x2         
        //    19: invokevirtual   ru/excalibur/launcher/f/c/p/c.b:()Ljavax/swing/JComponent;
        //    22: aload_0         /* a */
        //    23: getfield        ru/excalibur/launcher/f/c/p/c.H:Ljava/awt/event/MouseAdapter;
        //    26: invokevirtual   javax/swing/JComponent.removeMouseListener:(Ljava/awt/event/MouseListener;)V
        //    29: invokevirtual   ru/excalibur/launcher/f/c/p/c.b:()Ljavax/swing/JComponent;
        //    32: aload_0         /* a */
        //    33: getfield        ru/excalibur/launcher/f/c/p/c.H:Ljava/awt/event/MouseAdapter;
        //    36: invokevirtual   javax/swing/JComponent.removeMouseMotionListener:(Ljava/awt/event/MouseMotionListener;)V
        //    39: putfield        ru/excalibur/launcher/f/c/p/c.H:Ljava/awt/event/MouseAdapter;
        //    42: return         
        //    43: nop            
        //    44: nop            
        //    45: nop            
        //    46: athrow         
        //    47: aload_0         /* a */
        //    48: dup            
        //    49: new             Lru/excalibur/launcher/f/c/p/B;
        //    52: dup            
        //    53: aload_0         /* a */
        //    54: dup_x2         
        //    55: invokespecial   ru/excalibur/launcher/f/c/p/B.<init>:(Lru/excalibur/launcher/f/c/p/c;)V
        //    58: putfield        ru/excalibur/launcher/f/c/p/c.H:Ljava/awt/event/MouseAdapter;
        //    61: invokevirtual   ru/excalibur/launcher/f/c/p/c.b:()Ljavax/swing/JComponent;
        //    64: aload_0         /* a */
        //    65: getfield        ru/excalibur/launcher/f/c/p/c.H:Ljava/awt/event/MouseAdapter;
        //    68: invokevirtual   javax/swing/JComponent.addMouseListener:(Ljava/awt/event/MouseListener;)V
        //    71: invokevirtual   ru/excalibur/launcher/f/c/p/c.b:()Ljavax/swing/JComponent;
        //    74: aload_0         /* a */
        //    75: getfield        ru/excalibur/launcher/f/c/p/c.H:Ljava/awt/event/MouseAdapter;
        //    78: invokevirtual   javax/swing/JComponent.addMouseMotionListener:(Ljava/awt/event/MouseMotionListener;)V
        //    81: return         
        //    StackMapTable: 00 03 FF 00 2B 00 00 00 01 07 00 30 FD 00 03 07 00 02 01 21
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
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addType(AstBuilder.java:137)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.buildAst(JavaLanguage.java:71)
        //     at com.strobel.decompiler.languages.java.JavaLanguage.decompileType(JavaLanguage.java:59)
        //     at com.strobel.decompiler.DecompilerDriver.decompileType(DecompilerDriver.java:333)
        //     at com.strobel.decompiler.DecompilerDriver.decompileJar(DecompilerDriver.java:254)
        //     at com.strobel.decompiler.DecompilerDriver.main(DecompilerDriver.java:129)
        // 
        throw new IllegalStateException("An error occurred while decompiling this method.");
    }
    
    public boolean k() {
        return this.H != null;
    }
    
    public JComponent b() {
        return this.A;
    }
    
    public JComponent g() {
        return this.l;
    }
    
    public c() {
        final MouseAdapter h = null;
        this.H = h;
        this.setLayout(new BorderLayout());
        this.add(this.A = this.k(), B.a(c.p.c.l.a(Ua.RA.k(I.Z.S.a(">B\u0002Y\u0018")))));
        this.add(this.l = this.a(), L.a(a.k(D.g(TA.Ca.k("\u0001B,S'U")))));
    }
    
    protected abstract JComponent a();
    
    protected abstract JComponent k();
}
