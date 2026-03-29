// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d.f;

import c.a.H;
import c.f.Yc;
import ru.excalibur.launcher.f.f.f.K;
import c.p.c.b;
import c.f.ka;
import c.ea;
import c.f.c;
import ru.excalibur.launcher.d.G;
import java.util.Iterator;
import java.util.ArrayList;
import ru.excalibur.launcher.d.g;
import java.io.File;
import ru.excalibur.launcher.Launcher;
import c.f.Ja;
import c.p.h.B;
import c.h.m;
import c.f.dC;
import c.p.h.L;
import c.c.f.f;
import c.p.c.i;
import ru.excalibur.launcher.k.a;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.List;

public class I extends M
{
    private final List<L> A;
    private boolean H;
    
    protected void a(final L a) {
        if (a != null) {
            this.A.remove(a);
        }
    }
    
    protected void k(final L a) {
        if (a != null) {
            this.A.add(a);
        }
    }
    
    public void k(final boolean a) {
        this.H = a;
    }
    
    protected void k(final Process a) throws Exception {
        final BufferedReader bufferedReader2;
        BufferedReader bufferedReader = bufferedReader2 = new BufferedReader(new InputStreamReader(a.getInputStream()));
        String line;
        while ((line = bufferedReader.readLine()) != null && !this.k()) {
            M.k().info(line);
            bufferedReader = bufferedReader2;
            this.k(line);
        }
        if (this.k()) {
            return;
        }
        if (a.exitValue() == 0) {
            throw new B() {};
        }
        throw new B(c.d.i.k(m.a(dC.Da.k(c.p.h.L.b("\u000b}\u0015}\u0011d\u0010"))))) {};
    }
    
    public boolean k() {
        return this.H;
    }
    
    @Override
    protected void k(final ProcessBuilder a2) throws Exception {
        Process start = null;
        try {
            start = a2.redirectErrorStream(true).start();
            this.k(start);
        }
        catch (final Exception ex) {
            try {
                if (start != null && start.isAlive()) {
                    start.destroy();
                    throw ex;
                }
            }
            catch (final Exception a2) {
                Launcher.k().warn(c.p.c.i.k(ru.excalibur.launcher.k.f.L.k(dC.Da.k(c.p.c.i.a("Vqy|ut0d\u007f0tucdb\u007fi0`b\u007fsucc")))), (Throwable)a2);
            }
            throw ex;
        }
    }
    
    @Override
    public void a() {
        final File file;
        if ((file = new File(this.k(), c.d.i.k(ru.excalibur.launcher.k.f.L.k(ru.excalibur.launcher.f.f.L.a(c.p.h.L.b("\u001e\u0007\u0005\u001e\u001e\u0019\u0002Y\u0005\u000f\u0005")))))).exists() && file.isFile()) {
            file.delete();
        }
    }
    
    protected I(final g a) {
        final boolean h = false;
        super(a);
        this.A = new ArrayList<L>();
        this.H = h;
        this.g();
    }
    
    protected void k(final String a) {
        final Iterator<L> iterator = this.A.iterator();
        while (iterator.hasNext()) {
            if (iterator.next().k(a)) {
                return;
            }
        }
    }
    
    protected void g() {
        class g implements L
        {
            final /* synthetic */ I H;
            
            g(final I a) {
                this.H = a;
            }
            
            @Override
            public boolean k(final String a) {
                if (a.contains(ru.excalibur.launcher.k.f.L.a(c.p.f.g.a(ru.excalibur.launcher.f.p.i.b(c.f.f.B.g("`THX\\"))))) && a.contains(K.g(b.g(ru.excalibur.launcher.f.h.c.I.Z.S.k(c.c.f.M.a("e8q:b##9l##6`4f;f%b#f3")))))) {
                    throw new M.B() {};
                }
                return false;
            }
        }
        class b implements L
        {
            final /* synthetic */ I H;
            
            b(final I a) {
                this.H = a;
            }
            
            @Override
            public boolean k(final String a) {
                if (a.contains(ka.k(c.k.i.k(ea.b(G.b("_r]r_")))))) {
                    throw new M.B(a) {};
                }
                return false;
            }
        }
        class c implements L
        {
            final /* synthetic */ I H;
            
            c(final I a) {
                this.H = a;
            }
            
            @Override
            public boolean k(final String a) {
                if (a.contains(c.p.c.i.k(ru.excalibur.launcher.k.f.B.g(c.f.f.B.b.k(G.b("L\u000ff\u0011B3"))))) && a.contains(c.f.f.B.a(c.f.f.B.k(ru.excalibur.launcher.p.f.c.k(c.f.c.g("\u00136\u0013,\u00139\u00161\u0000=\u001e")))))) {
                    final I h = this.H;
                    final boolean a2 = true;
                    h.k(a2);
                    return a2;
                }
                return false;
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_0         /* a */
        //     4: dup            
        //     5: pop2           
        //     6: dup            
        //     7: aload_0         /* a */
        //     8: dup_x2         
        //     9: dup_x2         
        //    10: invokespecial   ru/excalibur/launcher/d/f/g.<init>:(Lru/excalibur/launcher/d/f/I;)V
        //    13: invokevirtual   ru/excalibur/launcher/d/f/I.k:(Lru/excalibur/launcher/d/f/L;)V
        //    16: new             Lru/excalibur/launcher/d/f/b;
        //    19: aload_0         /* a */
        //    20: dup_x2         
        //    21: dup            
        //    22: pop2           
        //    23: dup            
        //    24: aload_0         /* a */
        //    25: invokespecial   ru/excalibur/launcher/d/f/b.<init>:(Lru/excalibur/launcher/d/f/I;)V
        //    28: invokevirtual   ru/excalibur/launcher/d/f/I.k:(Lru/excalibur/launcher/d/f/L;)V
        //    31: new             Lru/excalibur/launcher/d/f/c;
        //    34: aload_0         /* a */
        //    35: dup            
        //    36: pop2           
        //    37: dup            
        //    38: aload_0         /* a */
        //    39: invokespecial   ru/excalibur/launcher/d/f/c.<init>:(Lru/excalibur/launcher/d/f/I;)V
        //    42: invokevirtual   ru/excalibur/launcher/d/f/I.k:(Lru/excalibur/launcher/d/f/L;)V
        //    45: return         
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
}
