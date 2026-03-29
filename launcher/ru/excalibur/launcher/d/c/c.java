// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d.c;

import ru.excalibur.launcher.h.j;
import java.io.File;

public class c
{
    private i D;
    private String B;
    private String a;
    private String k;
    private boolean G;
    private long J;
    private File l;
    public static final j.L<c> A;
    private File H;
    
    public void k(final String a) {
        this.a = a;
    }
    
    public void k(final i a) {
        this.D = a;
    }
    
    public void k(final long a) {
        this.J = a;
    }
    
    public boolean g() {
        return this.G;
    }
    
    public File a() {
        return this.H;
    }
    
    public i k() {
        return this.D;
    }
    
    static {
        A = new g();
    }
    
    public c a(final String a) {
        this.k = a;
        return this;
    }
    
    public c k(final String a) {
        this.B = a;
        return this;
    }
    
    public String g() {
        return this.a;
    }
    
    public long k() {
        return this.J;
    }
    
    public String a() {
        return this.k;
    }
    
    public File k() {
        return this.l;
    }
    
    public boolean a() {
        return this.H != null;
    }
    
    public c k(final File a) {
        this.H = a;
        return this;
    }
    
    public c k(final boolean a) {
        this.G = a;
        return this;
    }
    
    public String k() {
        return this.B;
    }
    
    public boolean k() {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: invokevirtual   ru/excalibur/launcher/d/c/c.k:()Ljava/io/File;
        //     4: invokevirtual   java/io/File.exists:()Z
        //     7: ifeq            200
        //    10: aload_0         /* a */
        //    11: invokevirtual   ru/excalibur/launcher/d/c/c.k:()Ljava/io/File;
        //    14: invokevirtual   java/io/File.isFile:()Z
        //    17: ifeq            200
        //    20: aload_0         /* a */
        //    21: invokevirtual   ru/excalibur/launcher/d/c/c.k:()Ljava/io/File;
        //    24: invokevirtual   java/io/File.length:()J
        //    27: aload_0         /* a */
        //    28: invokevirtual   ru/excalibur/launcher/d/c/c.k:()J
        //    31: lcmp           
        //    32: ifne            200
        //    35: new             Ljava/io/FileInputStream;
        //    38: dup            
        //    39: aload_0         /* a */
        //    40: invokevirtual   ru/excalibur/launcher/d/c/c.k:()Ljava/io/File;
        //    43: invokespecial   java/io/FileInputStream.<init>:(Ljava/io/File;)V
        //    46: astore_1       
        //    47: aconst_null    
        //    48: astore_2       
        //    49: aload_0         /* a */
        //    50: invokevirtual   ru/excalibur/launcher/d/c/c.k:()Ljava/lang/String;
        //    53: aload_1        
        //    54: invokestatic    org/apache/commons/codec/digest/DigestUtils.md5Hex:(Ljava/io/InputStream;)Ljava/lang/String;
        //    57: invokevirtual   java/lang/String.equals:(Ljava/lang/Object;)Z
        //    60: istore_3       
        //    61: aload_1        
        //    62: ifnull          97
        //    65: aload_2        
        //    66: ifnull          93
        //    69: aload_1        
        //    70: invokevirtual   java/io/FileInputStream.close:()V
        //    73: iload_3        
        //    74: ireturn        
        //    75: nop            
        //    76: nop            
        //    77: nop            
        //    78: athrow         
        //    79: astore          4
        //    81: iload_3        
        //    82: aload_2        
        //    83: aload           4
        //    85: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //    88: ireturn        
        //    89: nop            
        //    90: nop            
        //    91: nop            
        //    92: athrow         
        //    93: aload_1        
        //    94: invokevirtual   java/io/FileInputStream.close:()V
        //    97: iload_3        
        //    98: ireturn        
        //    99: astore_3       
        //   100: aload_3        
        //   101: dup            
        //   102: astore_2       
        //   103: athrow         
        //   104: astore          5
        //   106: aload_1        
        //   107: ifnull          138
        //   110: aload_2        
        //   111: ifnull          134
        //   114: aload_1        
        //   115: invokevirtual   java/io/FileInputStream.close:()V
        //   118: aload           5
        //   120: goto            140
        //   123: astore_3       
        //   124: aload           5
        //   126: aload_2        
        //   127: aload_3        
        //   128: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   131: goto            140
        //   134: aload_1        
        //   135: invokevirtual   java/io/FileInputStream.close:()V
        //   138: aload           5
        //   140: athrow         
        //   141: astore_1       
        //   142: invokestatic    ru/excalibur/launcher/Launcher.k:()Lorg/apache/log4j/Logger;
        //   145: new             Ljava/lang/StringBuilder;
        //   148: dup            
        //   149: invokespecial   java/lang/StringBuilder.<init>:()V
        //   152: iconst_0       
        //   153: ldc             "\u0002\u0007-\n!\u0002d\u0012+F'\t)\u00161\u0012!F,\u00077\u000ed\t\"F\"\u000f(\u0003dZ"
        //   155: invokestatic    c/p/c/J.a:(Ljava/lang/String;)Ljava/lang/String;
        //   158: invokestatic    c/f/F.k:(Ljava/lang/String;)Ljava/lang/String;
        //   161: invokestatic    c/p/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   164: invokestatic    c/ca.a:(Ljava/lang/String;)Ljava/lang/String;
        //   167: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //   170: aload_0         /* a */
        //   171: invokevirtual   ru/excalibur/launcher/d/c/c.k:()Ljava/io/File;
        //   174: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/Object;)Ljava/lang/StringBuilder;
        //   177: ldc             "<"
        //   179: invokestatic    c/f/Aa.a:(Ljava/lang/String;)Ljava/lang/String;
        //   182: invokestatic    ru/excalibur/launcher/p/g.b:(Ljava/lang/String;)Ljava/lang/String;
        //   185: invokestatic    c/p/h/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   188: invokestatic    c/p/i.k:(Ljava/lang/String;)Ljava/lang/String;
        //   191: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //   194: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //   197: invokevirtual   org/apache/log4j/Logger.warn:(Ljava/lang/Object;)V
        //   200: iconst_0       
        //   201: iconst_1       
        //   202: dup            
        //   203: pop2           
        //   204: ireturn        
        //    StackMapTable: 00 0D FF 00 4B 00 00 00 01 07 00 3E FF 00 03 00 04 07 00 02 07 00 54 05 01 00 01 07 00 3E FF 00 09 00 00 00 01 07 00 3E FF 00 03 00 04 07 00 02 07 00 54 05 01 00 00 03 FF 00 01 00 03 07 00 02 07 00 54 05 00 01 07 00 3E FF 00 04 00 03 07 00 02 07 00 54 07 00 3E 00 01 07 00 3E FF 00 12 00 06 07 00 02 07 00 54 07 00 3E 00 00 07 00 3E 00 01 07 00 3E 0A 03 41 07 00 3E FF 00 00 00 01 07 00 02 00 01 07 00 43 3A
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  69     73     79     89     Ljava/lang/Throwable;
        //  49     61     99     104    Ljava/lang/Throwable;
        //  49     61     104    141    Any
        //  114    118    123    134    Ljava/lang/Throwable;
        //  99     106    104    141    Any
        //  35     75     141    200    Ljava/io/IOException;
        //  79     89     141    200    Ljava/io/IOException;
        //  93     97     141    200    Ljava/io/IOException;
        //  99     141    141    200    Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0140 (coming from #0120).
        //     at com.strobel.decompiler.ast.AstBuilder.performStackAnalysis(AstBuilder.java:2239)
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
    
    public c() {
        final boolean g = false;
        this.G = g;
    }
    
    public void k(final File a) {
        this.l = a;
    }
}
