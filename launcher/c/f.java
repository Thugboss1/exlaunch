// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.io.FilterOutputStream;
import c.h.D;
import c.f.aa;
import java.security.ProtectionDomain;
import c.a.H;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.File;
import java.util.Collection;
import java.io.IOException;
import java.io.DataOutputStream;
import java.net.URL;
import c.p.c.b;
import c.f.j;
import ru.excalibur.launcher.d.g;
import ru.excalibur.launcher.f.f.f.K;
import c.f.dC;

public abstract class f
{
    public static f h;
    static final String M = "java.lang.Object";
    public static f f;
    public static String E;
    public static final String K = "3.21.0-GA";
    protected String D;
    static f[] B;
    public static f a;
    public static f k;
    public static f G;
    public static f J;
    public static f l;
    public static f A;
    public static f H;
    
    public void k(final String a, final String a) {
        this.I();
    }
    
    public void d() {
    }
    
    public void G() {
        throw new RuntimeException(new StringBuilder().insert(0, g.a(ru.excalibur.launcher.f.f.f.K.a(c.M.b(dC.u.k("835<4&{6>4)=(&{"))))).append(this.k()).toString());
    }
    
    public void D() {
        final y k;
        final f g;
        if ((g = (k = this.k()).g(this.k())) != this) {
            k.k(this.k(), g, false);
        }
    }
    
    public f g() throws ca {
        return null;
    }
    
    public a k() throws ca {
        return null;
    }
    
    public f[] g() throws ca {
        return this.a();
    }
    
    public N[] a() {
        return new N[0];
    }
    
    public j a() {
        this.I();
        return this.k();
    }
    
    public void k(final ea a) throws M {
        this.I();
    }
    
    public void b(final String a) {
        this.I();
        if (a != null) {
            this.D = a;
        }
    }
    
    public boolean I() {
        return false;
    }
    
    public boolean l() {
        return false;
    }
    
    public void a(final f a) throws M {
        this.I();
    }
    
    public l[] a() {
        return new l[0];
    }
    
    public static void main(final String[] a) {
        System.out.println(ea.g(b.g(ru.excalibur.launcher.k.a.g(c.g.a("1\b\r\b\b\u001a\u0012\u001a\u000fI\r\f\t\u001a\u0012\u0006\u0015IHGIXUYV.:")))));
        System.out.println(g.a(ru.excalibur.launcher.f.f.f.K.a(c.M.b(dC.u.k("\u0018=++);<:/rs\u0011rrjkbkv`kcmr\b:25> .r\u0018:20:|{\u00137>{\u0000253&(r\t7(7)$>6u")))));
    }
    
    public boolean k(final Class a) {
        return this.k(a.getName());
    }
    
    public void k(final String a, final byte[] a) {
        this.I();
    }
    
    public l[] k() {
        return new l[0];
    }
    
    public f a() throws ca {
        return null;
    }
    
    public Class k() throws M {
        return this.k().k(this);
    }
    
    public Da k(final String a) throws ca {
        throw new ca(a);
    }
    
    public Da[] a() {
        return new Da[0];
    }
    
    void I() throws RuntimeException {
        if (this.b()) {
            throw new RuntimeException(new StringBuilder().insert(0, this.k()).append(g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u007f@3B,P\u007fJ,\u00039Q0Y:M"))))).toString());
        }
    }
    
    public URL k() throws ca {
        throw new ca(this.k());
    }
    
    public Object[] a() {
        return new Object[0];
    }
    
    public y k() {
        return null;
    }
    
    public void a(final l a) throws ca {
        this.I();
    }
    
    public final String b() {
        final String d;
        final int lastIndex;
        if ((lastIndex = (d = this.D).lastIndexOf(46)) < 0) {
            return null;
        }
        return d.substring(0, lastIndex);
    }
    
    public void k(final f a) {
        this.I();
    }
    
    public boolean C() {
        return false;
    }
    
    public void k(final l a) throws M {
        this.I();
    }
    
    public Da k(final String a, final f[] a) throws ca {
        throw new ca(a);
    }
    
    public void k(final DataOutputStream a) throws M, IOException {
        throw new M(g.a(b.g(c.M.b(dC.u.k("gC}\fh\fj@h_z")))));
    }
    
    public byte[] k() throws IOException, M {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/io/ByteArrayOutputStream.<init>:()V
        //     7: astore_1       
        //     8: new             Ljava/io/DataOutputStream;
        //    11: dup            
        //    12: aload_1        
        //    13: invokespecial   java/io/DataOutputStream.<init>:(Ljava/io/OutputStream;)V
        //    16: astore_2       
        //    17: aload_0         /* a */
        //    18: aload_2        
        //    19: invokevirtual   c/f.k:(Ljava/io/DataOutputStream;)V
        //    22: aload_1        
        //    23: aload_2        
        //    24: invokevirtual   java/io/DataOutputStream.close:()V
        //    27: goto            42
        //    30: pop            
        //    31: pop            
        //    32: pop            
        //    33: pop            
        //    34: astore_3       
        //    35: aload_3        
        //    36: aload_2        
        //    37: invokevirtual   java/io/DataOutputStream.close:()V
        //    40: athrow         
        //    41: aload_1        
        //    42: invokevirtual   java/io/ByteArrayOutputStream.toByteArray:()[B
        //    45: areturn        
        //    Exceptions:
        //  throws java.io.IOException
        //  throws c.M
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type
        //  -----  -----  -----  -----  ----
        //  17     22     34     41     Any
        // 
        // The error that occurred was:
        // 
        // java.lang.ArrayIndexOutOfBoundsException: -1
        //     at java.util.ArrayList.elementData(ArrayList.java:424)
        //     at java.util.ArrayList.remove(ArrayList.java:501)
        //     at com.strobel.assembler.ir.StackMappingVisitor.pop(StackMappingVisitor.java:267)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:780)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.visit(StackMappingVisitor.java:398)
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2086)
        //     at com.strobel.decompiler.ast.AstBuilder.build(AstBuilder.java:108)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:203)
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
    
    protected f(final String a) {
        this.D = a;
    }
    
    @Deprecated
    public final Class k(final ClassLoader a) throws M {
        return this.k().k(this, a);
    }
    
    public void a(final N a) throws ca {
        this.I();
    }
    
    public f[] a() throws ca {
        return new f[0];
    }
    
    public Da k(final String a, final String a) throws ca {
        throw new ca(a);
    }
    
    public boolean k(final boolean a) {
        return true;
    }
    
    public synchronized Collection k() {
        class W extends n
        {
            final /* synthetic */ f H;
            
            @Override
            public Object get(Object a) {
                a = n.C((String)a);
                final Object o = null;
                final Object o2 = a;
                this.k(o2, o2);
                return o;
            }
            
            @Override
            public void a(final String a, final String a) {
                this.k(a, (Object)a);
            }
            
            W(final f a) {
                this.H = a;
            }
            
            @Override
            public void k(final String a) {
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   c/f.k:()Lc/f/j;
        //     4: dup            
        //     5: astore_1       
        //     6: ifnull          32
        //     9: new             Lc/W;
        //    12: dup            
        //    13: aload_0         /* a */
        //    14: invokespecial   c/W.<init>:(Lc/f;)V
        //    17: astore_2       
        //    18: aload_1        
        //    19: aload_2        
        //    20: dup_x1         
        //    21: invokevirtual   c/f/j.a:(Ljava/util/Map;)V
        //    24: invokevirtual   c/n.values:()Ljava/util/Collection;
        //    27: areturn        
        //    28: pop            
        //    29: pop            
        //    30: pop            
        //    31: pop            
        //    32: aconst_null    
        //    33: areturn        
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
    
    public void a(final Da a) throws ca {
        this.I();
    }
    
    public Da[] k() {
        return new Da[0];
    }
    
    public void k(final int a) {
        this.I();
    }
    
    public a[] k() {
        return new a[0];
    }
    
    public boolean b() {
        return true;
    }
    
    N g(final String a, final String a) {
        return null;
    }
    
    public void k(final f[] a) {
        this.I();
    }
    
    void l() {
    }
    
    public void g(String a2) {
        try {
            final String a3 = a2;
            a2 = (String)this.k(true);
            this.k(a3);
            this.G();
            this.k((boolean)a2);
        }
        catch (final Exception a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    public String g() {
        return null;
    }
    
    public Da[] k(final String a) throws ca {
        throw new ca(a);
    }
    
    public boolean g() {
        return false;
    }
    
    protected DataOutputStream k(String a) {
        final int lastIndex;
        final String substring;
        if ((lastIndex = (a = new StringBuilder().insert(0, a).append(File.separatorChar).append(this.k().replace((char)46, File.separatorChar)).append(g.a(b.g(ru.excalibur.launcher.k.a.g(c.g.a("\u000f\u0012M\u0010R\u0002"))))).toString()).lastIndexOf(File.separatorChar)) > 0 && !(substring = a.substring(0, lastIndex)).equals(ea.g(ru.excalibur.launcher.f.f.f.K.a(c.M.b(dC.u.k("\u007f")))))) {
            new File(substring).mkdirs();
        }
        return new DataOutputStream(new BufferedOutputStream(new OutputStream(a) {
            private FileOutputStream A = a2;
            private String H = a;
            
            @Override
            public void write(final int a) throws IOException {
                this.k();
                this.A.write(a);
            }
            
            @Override
            public void close() throws IOException {
                this.k();
                this.A.close();
            }
            
            @Override
            public void write(final byte[] a, final int a, final int a) throws IOException {
                this.k();
                this.A.write(a, a, a);
            }
            
            @Override
            public void flush() throws IOException {
                this.k();
                this.A.flush();
            }
            
            @Override
            public void write(final byte[] a) throws IOException {
                this.k();
                this.A.write(a);
            }
            
            private /* synthetic */ void k() throws IOException {
                if (this.A == null) {
                    this.A = new FileOutputStream(this.H);
                }
            }
        }));
    }
    
    public void k(final H a) throws M {
        this.I();
    }
    
    public int k() {
        return 0;
    }
    
    public void k(final n a) {
        this.I();
    }
    
    public void a(final String a) {
        this.I();
    }
    
    public boolean a() {
        return false;
    }
    
    public N[] k() {
        return new N[0];
    }
    
    public void C() throws ca, IOException, M {
        this.k(ea.g(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u0007")))));
    }
    
    public void b() {
    }
    
    public void k(final N a) throws M {
        this.k(a, (N.A)null);
    }
    
    public l a() throws M {
        throw new M(ea.g(b.g(ru.excalibur.launcher.k.a.g(dC.u.k("u\u001aoUzUx\u0019z\u0006h")))));
    }
    
    public String k(final String a) {
        throw new RuntimeException(new StringBuilder().insert(0, ea.g(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("Gx]7HaH~EvK{L7@y\t"))))).append(this.k()).toString());
    }
    
    public N a(final String a, final String a) throws ca {
        throw new ca(a);
    }
    
    public N k(final String a, final String a) throws ca {
        throw new ca(a);
    }
    
    public f[] k() throws ca {
        return new f[0];
    }
    
    public l k(final String a) throws ca {
        throw new ca(g.a(b.g(c.M.b(dC.u.k("gC)_|Oa\fjCg_}^|O}C{")))));
    }
    
    public boolean k() {
        return false;
    }
    
    public Class k(ClassLoader a, final ProtectionDomain a) throws M {
        final y k = this.k();
        if (a == null) {
            a = k.a();
        }
        return k.k(this, a, a);
    }
    
    public j k() {
        return null;
    }
    
    public byte[] k(final String a) {
        return null;
    }
    
    void g() {
    }
    
    public void a() {
        this.g(ea.g(b.g(c.M.b(c.g.a("M")))));
    }
    
    public Object[] k() throws ClassNotFoundException {
        return new Object[0];
    }
    
    @Deprecated
    public final Da k() throws ca {
        final a k;
        if ((k = this.k()) == null) {
            return null;
        }
        if (k instanceof Da) {
            return (Da)k;
        }
        throw new ca(new StringBuilder().insert(0, k.b()).append(ea.g(ru.excalibur.launcher.f.f.f.K.a(c.M.b(dC.u.k(":8iq\u007f?y=u\"s?}q"))))).append(this.k()).toString());
    }
    
    @Override
    public String toString() {
        final StringBuffer sb;
        (sb = new StringBuffer(this.getClass().getName())).append(g.a(b.g(ru.excalibur.launcher.k.a.g(c.g.a("1")))));
        sb.append(Integer.toHexString(this.hashCode()));
        final StringBuffer sb2 = sb;
        sb2.append(ea.g(ru.excalibur.launcher.f.f.f.K.a(c.M.b(dC.u.k("\n")))));
        final String g = b.g(ru.excalibur.launcher.k.a.g(c.g.a(",")));
        final StringBuffer a = sb;
        this.k(a);
        a.append(ru.excalibur.launcher.d.g.a(g));
        return sb2.toString();
    }
    
    public l k() {
        return null;
    }
    
    public l k(f[] a) throws ca {
        a = (f[])(Object)aa.k(a);
        return this.k((String)(Object)a);
    }
    
    public N a(final String a) throws ca {
        throw new ca(a);
    }
    
    public void k() {
    }
    
    public final String a() {
        final String d;
        final int lastIndex;
        if ((lastIndex = (d = this.D).lastIndexOf(46)) < 0) {
            return d;
        }
        return d.substring(lastIndex + 1);
    }
    
    static {
        c.f.E = null;
        c.f.B = new f[9];
        c.f.f = new ba(ea.g(b.g(c.M.b(dC.u.k("a\u000bl\bf\u0005m")))), 'Z', g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("I>U>\r3B1Dqa0L3F>M")))), ea.g(b.g(c.M.b(dC.u.k("\u0006l\u000bo\u0001b\nU\u0005o\u0011f")))), g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u000bvy")))), 172, 4, 1);
        c.f.B[0] = c.f.f;
        c.f.a = new ba(ea.g(b.g(c.M.b(dC.u.k("\u0007k\u0005q")))), 'C', g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("I>U>\r3B1Dq`7B-B<W:Q")))), ea.g(b.g(c.M.b(dC.u.k("`\fb\u0016U\u0005o\u0011f")))), g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u000bv`")))), 172, 5, 1);
        c.f.B[1] = c.f.a;
        c.f.A = new ba(ea.g(b.g(c.M.b(dC.u.k("\u0006z\u0010f")))), 'B', g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("5B)BqO>M8\r\u001dZ+F")))), ea.g(b.g(c.M.b(dC.u.k("a\u001dw\u0001U\u0005o\u0011f")))), g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u000bva")))), 172, 8, 1);
        c.f.B[2] = c.f.A;
        c.f.H = new ba(ea.g(b.g(c.M.b(dC.u.k("p\fl\u0016w")))), 'S', g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("I>U>\r3B1Dqp7L-W")))), ea.g(b.g(c.M.b(dC.u.k("\u0017k\u000bq\u0010U\u0005o\u0011f")))), g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u000bvp")))), 172, 9, 1);
        c.f.B[3] = c.f.H;
        c.f.h = new ba(ea.g(b.g(c.M.b(dC.u.k("j\nw")))), 'I', g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("I>U>\r3B1Dqj1W:D:Q")))), ea.g(b.g(c.M.b(dC.u.k("\rm\u0010U\u0005o\u0011f")))), g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u000bvj")))), 172, 10, 1);
        c.f.B[4] = c.f.h;
        c.f.k = new ba(ea.g(b.g(c.M.b(dC.u.k("\bl\nd")))), 'J', g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("5B)BqO>M8\r\u0013L1D")))), ea.g(b.g(c.M.b(dC.u.k("o\u000bm\u0003U\u0005o\u0011f")))), g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u000bvi")))), 173, 11, 2);
        c.f.B[5] = c.f.k;
        c.f.l = new ba(ea.g(b.g(c.M.b(dC.u.k("e\bl\u0005w")))), 'F', g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("I>U>\r3B1Dqe3L>W")))), ea.g(b.g(c.M.b(dC.u.k("\u0002o\u000bb\u0010U\u0005o\u0011f")))), g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u000bve")))), 174, 6, 1);
        c.f.B[6] = c.f.l;
        c.f.G = new ba(ea.g(b.g(c.M.b(dC.u.k("\u0000l\u0011a\bf")))), 'D', g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("5B)BqO>M8\r\u001bL*A3F")))), ea.g(b.g(c.M.b(dC.u.k("g\u000bv\u0006o\u0001U\u0005o\u0011f")))), g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("\u000bvg")))), 175, 7, 2);
        c.f.B[7] = c.f.G;
        final String g = ea.g(b.g(c.M.b(dC.u.k("\u0012l\rg"))));
        final char a = 'V';
        final String a2 = ru.excalibur.launcher.d.g.a(ru.excalibur.launcher.f.f.f.K.a(ru.excalibur.launcher.k.a.g(c.g.a("5B)BqO>M8\r\tL6G"))));
        final String s = null;
        c.f.J = new ba(g, a, a2, s, s, 177, 0, 0);
        c.f.B[8] = c.f.J;
    }
    
    public f k(final String a, final boolean a) {
        throw new RuntimeException(new StringBuilder().insert(0, this.k()).append(g.a(b.g(ru.excalibur.launcher.k.a.g(dC.u.k("1Tb\u001d\u007fRe\u001dp\u001drQpNb"))))).toString());
    }
    
    public String k() {
        return this.D;
    }
    
    public void k(final N a, final String a) throws M {
        this.I();
    }
    
    public f k() throws ca {
        return null;
    }
    
    public D k() {
        return null;
    }
    
    public void k(String a) throws M, IOException {
        a = (String)this.k(a);
        try {
            this.k((DataOutputStream)a);
            ((FilterOutputStream)a).close();
        }
        finally {
            ((FilterOutputStream)a).close();
        }
    }
    
    public boolean a(final f a) {
        return false;
    }
    
    public Object k(final Class a) throws ClassNotFoundException {
        return null;
    }
    
    public N k(final String a) throws ca {
        return this.k(a, (String)null);
    }
    
    public void k(final Da a) throws M {
        this.I();
    }
    
    public boolean k(final String a) {
        return false;
    }
    
    public void k(final N a, final N.A a) throws M {
        this.I();
    }
    
    public boolean k(final f a) throws ca {
        return this == a || this.k().equals(a.k());
    }
    
    protected void k(final StringBuffer a) {
        a.append(this.k());
    }
}
