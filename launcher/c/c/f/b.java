// 
// Decompiled by Procyon v0.6.0
// 

package c.c.f;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.AccessibleObject;
import java.io.DataOutputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.io.FileOutputStream;
import java.io.File;
import ru.excalibur.launcher.d.I;
import c.f.Za;
import ru.excalibur.launcher.p.g;
import c.f.Ja;
import c.h.D;
import c.f.c.B;
import java.io.IOException;
import c.M;
import java.security.ProtectionDomain;
import c.f.j;
import java.lang.reflect.Method;

public class b
{
    public static final Class[] B;
    public static final String[] a;
    public static final int[] k;
    private static Method G;
    public static final String[] J;
    public static final String[] l;
    private static Method A;
    public static final String[] H;
    
    public static Class k(final j a, final ClassLoader a) throws M {
        return k(a, a, null);
    }
    
    public static void a(final j a, final String a2) throws M {
        try {
            k(a, a2);
        }
        catch (final IOException a2) {
            throw new M((Throwable)a2);
        }
    }
    
    public static final int k(final Class a) {
        final Class[] b;
        final int length = (b = c.c.f.b.B).length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            if (b[n] == a) {
                return n;
            }
            i = ++n;
            n2 = length;
        }
        throw new RuntimeException(new StringBuilder().insert(0, g.k(Ja.g(D.g(c.f.c.B.C("JcL\"\\{Xg\u0012"))))).append(a.getName()).toString());
    }
    
    static {
        try {
            final Class<?> forName;
            b.G = e.k(forName = Class.forName(I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("doxo bo`i Mbo}}Baojk|"))))), g.k(Ja.g(D.g(c.f.c.B.C("LgNkFgknIq[")))), new Class[] { String.class, byte[].class, Integer.TYPE, Integer.TYPE });
            b.A = e.k(forName, I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("jkhg`kMbo}}")))), new Class[] { String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class });
        }
        catch (final Exception ex) {
            throw new RuntimeException(g.k(Ja.g(D.g(c.f.c.B.C("KcFlGv\bkFk\\kInAxM")))));
        }
        B = new Class[] { Boolean.TYPE, Byte.TYPE, Character.TYPE, Short.TYPE, Integer.TYPE, Long.TYPE, Float.TYPE, Double.TYPE, Void.TYPE };
        H = new String[] { I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("doxo bo`i Laabko`")))), g.k(Ja.g(D.g(c.f.c.B.C("hItI,DcFe\u0006@QvM")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("doxo bo`i Mfo|omzk|")))), g.k(Ja.g(D.g(c.f.c.B.C("Bc^c\u0006nIlO,{jGp\\")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("doxo bo`i G`zkik|")))), g.k(Ja.g(D.g(c.f.c.B.C("hItI,DcFe\u0006NGlO")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("doxo bo`i Hbaoz")))), g.k(Ja.g(D.g(c.f.c.B.C("hItI,DcFe\u0006FGwJnM")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("doxo bo`i Xagj")))) };
        l = new String[] { g.k(Ja.g(D.g(c.f.c.B.C("*r+~")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("&L'X")))), g.k(Ja.g(D.g(c.f.c.B.C("*k+~")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("&]'X")))), g.k(Ja.g(D.g(c.f.c.B.C("*a+~")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("&D'X")))), g.k(Ja.g(D.g(c.f.c.B.C("*n+~")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("&J'X")))) };
        J = new String[] { g.k(Ja.g(D.g(c.f.c.B.C("`GmDgIl~cDwM")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("lwzkXob{k")))), g.k(Ja.g(D.g(c.f.c.B.C("KjIp~cDwM")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("}fa|zXob{k")))), g.k(Ja.g(D.g(c.f.c.B.C("kFv~cDwM")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("ba`iXob{k")))), g.k(Ja.g(D.g(c.f.c.B.C("dDmIv~cDwM")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("ja{lbkXob{k")))) };
        a = new String[] { g.k(Ja.g(D.g(c.f.c.B.C("\u0000+r")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("&'L")))), g.k(Ja.g(D.g(c.f.c.B.C("\u0000+k")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("&']")))), g.k(Ja.g(D.g(c.f.c.B.C("\u0000+a")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("&'D")))), g.k(Ja.g(D.g(c.f.c.B.C("\u0000+n")))), I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(Za.g("&'J")))) };
        final int[] i = new int[8];
        i[0] = 1;
        final int n = 1;
        i[n] = n;
        i[2] = 1;
        i[4] = (i[3] = 1);
        i[5] = 2;
        i[6] = 1;
        i[7] = 2;
        k = i;
    }
    
    private static /* synthetic */ void k(final j a, String a) throws M, IOException {
        final int lastIndex;
        final String substring;
        if ((lastIndex = (a = new StringBuilder().insert(0, a).append(File.separatorChar).append(a.g().replace((char)46, File.separatorChar)).append(I.a(ru.excalibur.launcher.f.p.B.a(ru.excalibur.launcher.f.c.f.B.k(c.f.c.B.C("]\u0016\u001f\u0014\u0000\u0006"))))).toString()).lastIndexOf(File.separatorChar)) > 0 && !(substring = a.substring(0, lastIndex)).equals(g.k(Ja.g(D.g(Za.g("}")))))) {
            new File(substring).mkdirs();
        }
        final DataOutputStream a2 = new DataOutputStream(new BufferedOutputStream(new FileOutputStream(a)));
        try {
            a.k(a2);
            a2.close();
        }
        catch (final IOException ex) {
            throw ex;
        }
        finally {
            a2.close();
        }
    }
    
    private static synchronized /* synthetic */ Class k(final Method a, final ClassLoader a, final Object[] a) throws Exception {
        e.k(a, true);
        final Class clazz = (Class)a.invoke(a, a);
        e.k(a, false);
        return clazz;
    }
    
    private static /* synthetic */ byte[] k(final j a) throws IOException {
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
        //    19: invokevirtual   c/f/j.k:(Ljava/io/DataOutputStream;)V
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
    
    public static Class k(final j a, final ClassLoader a, final ProtectionDomain a) throws M {
        try {
            final byte[] k = k(a);
            Method a2;
            ClassLoader a3;
            Object[] a4;
            if (a == null) {
                final Method g = b.G;
                final Object[] array = { a.g(), k, new Integer(0), new Integer(k.length) };
                a2 = g;
                a3 = a;
                a4 = array;
            }
            else {
                final Method a5 = b.A;
                final Object[] array2 = { a.g(), k, new Integer(0), new Integer(k.length), a };
                a2 = a5;
                a3 = a;
                a4 = array2;
            }
            return k(a2, a3, a4);
        }
        catch (final RuntimeException ex) {
            throw ex;
        }
        catch (final InvocationTargetException ex2) {
            throw new M(ex2.getTargetException());
        }
        catch (final Exception a6) {
            throw new M(a6);
        }
    }
}
