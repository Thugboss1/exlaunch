// 
// Decompiled by Procyon v0.6.0
// 

package c.c.f;

import java.security.PrivilegedExceptionAction;
import java.io.ObjectStreamException;
import java.io.InvalidObjectException;
import java.io.InvalidClassException;
import java.io.Serializable;

class d implements Serializable
{
    private g J;
    private String l;
    private String[] A;
    private byte[] H;
    
    d(Class a, byte[] a, g a) {
        final Class[] array = a;
        final g j = a;
        final byte[] h = a;
        this.H = h;
        this.J = j;
        this.l = ((Class)(Object)array).getSuperclass().getName();
        a = (byte[])(Object)(a = ((Class)(Object)array).getInterfaces()).length;
        this.A = new String[a - 1];
        a = (g)i.class.getName();
        final String name = B.class.getName();
        int n;
        int i = n = 0;
        byte[] array2 = a;
        while (i < array2) {
            final String name2;
            if (!(name2 = a[n].getName()).equals(a) && !name2.equals(name)) {
                this.A[n] = name2;
            }
            i = ++n;
            array2 = a;
        }
    }
    
    Object k() throws ObjectStreamException {
        try {
            final int length;
            final Class[] array = new Class[length = this.A.length];
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                final Class[] array2 = array;
                final String[] a = this.A;
                final int n3 = n++;
                array2[n3] = this.k(a[n3]);
                i = n;
                n2 = length;
            }
            final c c2;
            final c c = c2 = new c();
            final Class[] a2 = array;
            c.k(this.k(this.l));
            c2.k(a2);
            final B b;
            (b = c2.k(this.H).newInstance()).k(this.J);
            return b;
        }
        catch (final ClassNotFoundException ex) {
            throw new InvalidClassException(ex.getMessage());
        }
        catch (final InstantiationException ex2) {
            throw new InvalidObjectException(ex2.getMessage());
        }
        catch (final IllegalAccessException ex3) {
            throw new InvalidClassException(ex3.getMessage());
        }
    }
    
    protected Class k(final String a) throws ClassNotFoundException {
        class k implements PrivilegedExceptionAction
        {
            final /* synthetic */ String A;
            final /* synthetic */ d H;
            
            @Override
            public Object run() throws Exception {
                return Class.forName(this.A, true, Thread.currentThread().getContextClassLoader());
            }
            
            k(final d a, final String a2) {
                this.H = a;
                this.A = a2;
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: aload_0         /* a */
        //     5: aload_1         /* a */
        //     6: invokespecial   c/c/f/k.<init>:(Lc/c/f/d;Ljava/lang/String;)V
        //     9: invokestatic    java/security/AccessController.doPrivileged:(Ljava/security/PrivilegedExceptionAction;)Ljava/lang/Object;
        //    12: checkcast       Ljava/lang/Class;
        //    15: areturn        
        //    16: pop            
        //    17: pop            
        //    18: pop            
        //    19: pop            
        //    20: astore_2       
        //    21: new             Ljava/lang/RuntimeException;
        //    24: dup            
        //    25: new             Ljava/lang/StringBuilder;
        //    28: dup            
        //    29: invokespecial   java/lang/StringBuilder.<init>:()V
        //    32: iconst_0       
        //    33: ldc             ">\u001d3\u00122\b}\u00102\u001d9\\)\u00148\\>\u0010<\u000f.F}"
        //    35: invokestatic    c/g.a:(Ljava/lang/String;)Ljava/lang/String;
        //    38: invokestatic    c/d/i.a:(Ljava/lang/String;)Ljava/lang/String;
        //    41: invokestatic    c/f/Za.k:(Ljava/lang/String;)Ljava/lang/String;
        //    44: invokestatic    ru/excalibur/launcher/k/f/L.a:(Ljava/lang/String;)Ljava/lang/String;
        //    47: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //    50: aload_1         /* a */
        //    51: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    54: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    57: aload_2        
        //    58: invokevirtual   java/security/PrivilegedActionException.getException:()Ljava/lang/Exception;
        //    61: invokespecial   java/lang/RuntimeException.<init>:(Ljava/lang/String;Ljava/lang/Throwable;)V
        //    64: athrow         
        //    Exceptions:
        //  throws java.lang.ClassNotFoundException
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                     
        //  -----  -----  -----  -----  -----------------------------------------
        //  0      15     20     65     Ljava/security/PrivilegedActionException;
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
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:479)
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
