// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k.f;

import java.io.InputStream;
import java.io.File;

public abstract class B
{
    private long l;
    private long A;
    private long H;
    
    public long C() {
        return this.H;
    }
    
    public long b() {
        return this.l;
    }
    
    public static String g(final String a) {
        final int n = 0x3 ^ 0x5;
        final int n2 = 2 << 3 ^ (0x3 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c = (char)n2;
        final int n4 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n5 = n3;
            final char char1 = a.charAt(n5);
            --n3;
            array3[n5] = (char)(char1 ^ n4);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n6 = n3--;
            array4[n6] = (char)(a.charAt(n6) ^ c);
            i = n3;
        }
        return new String(array2);
    }
    
    public void k(final File a) throws Exception {
        this.k(a, false);
    }
    
    public B() {
        final long h = 0L;
        final long n = 0L;
        this.A = n;
        this.l = n;
        this.H = h;
    }
    
    public abstract long g();
    
    public long a() {
        return this.A;
    }
    
    public long k() {
        return this.a() + this.C();
    }
    
    public static String a(final String a) {
        final int n = 2 << 3 ^ 0x5;
        final int n2 = 5 << 4 ^ (0x2 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final int n4 = n2;
        final int n5 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n3;
            final char c = (char)(a.charAt(n6) ^ n5);
            --n3;
            array3[n6] = c;
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n3;
            final char char1 = a.charAt(n7);
            final char c2 = (char)n4;
            --n3;
            array4[n7] = (char)(char1 ^ c2);
            i = n3;
        }
        return new String(array2);
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ (3 << 2 ^ 0x1);
        final int n2 = 2 << 3 ^ 0x2;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c = (char)n2;
        final int n4 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n5 = n3;
            final char char1 = a.charAt(n5);
            --n3;
            array3[n5] = (char)(char1 ^ n4);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n6 = n3--;
            array4[n6] = (char)(a.charAt(n6) ^ c);
            i = n3;
        }
        return new String(array2);
    }
    
    public void k(final File a, final boolean a) throws Exception {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: iload_2         /* a */
        //     2: aload_1         /* a */
        //     3: invokestatic    ru/excalibur/launcher/k/f/L.k:(Ljava/io/File;)Z
        //     6: pop            
        //     7: ifeq            21
        //    10: aload_1         /* a */
        //    11: invokevirtual   java/io/File.length:()J
        //    14: goto            22
        //    17: nop            
        //    18: nop            
        //    19: nop            
        //    20: athrow         
        //    21: lconst_0       
        //    22: putfield        ru/excalibur/launcher/k/f/B.A:J
        //    25: lconst_0       
        //    26: aload_0         /* a */
        //    27: dup_x2         
        //    28: dup_x2         
        //    29: aload_0         /* a */
        //    30: invokevirtual   ru/excalibur/launcher/k/f/B.g:()J
        //    33: aload_0         /* a */
        //    34: getfield        ru/excalibur/launcher/k/f/B.A:J
        //    37: lsub           
        //    38: putfield        ru/excalibur/launcher/k/f/B.l:J
        //    41: putfield        ru/excalibur/launcher/k/f/B.H:J
        //    44: getfield        ru/excalibur/launcher/k/f/B.l:J
        //    47: lconst_0       
        //    48: lcmp           
        //    49: ifle            404
        //    52: aload_0         /* a */
        //    53: invokevirtual   ru/excalibur/launcher/k/f/B.k:()Ljava/io/InputStream;
        //    56: astore_2        /* a */
        //    57: aconst_null    
        //    58: astore_3       
        //    59: aload_0         /* a */
        //    60: getfield        ru/excalibur/launcher/k/f/B.A:J
        //    63: lconst_0       
        //    64: lcmp           
        //    65: ifle            77
        //    68: aload_2         /* a */
        //    69: aload_0         /* a */
        //    70: getfield        ru/excalibur/launcher/k/f/B.A:J
        //    73: invokevirtual   java/io/InputStream.skip:(J)J
        //    76: pop2           
        //    77: aload_2         /* a */
        //    78: invokestatic    java/nio/channels/Channels.newChannel:(Ljava/io/InputStream;)Ljava/nio/channels/ReadableByteChannel;
        //    81: astore          4
        //    83: aconst_null    
        //    84: astore          5
        //    86: new             Ljava/io/FileOutputStream;
        //    89: dup            
        //    90: aload_1         /* a */
        //    91: aload_0         /* a */
        //    92: getfield        ru/excalibur/launcher/k/f/B.A:J
        //    95: lconst_0       
        //    96: lcmp           
        //    97: ifle            111
        //   100: iconst_1       
        //   101: dup            
        //   102: dup            
        //   103: pop2           
        //   104: goto            115
        //   107: nop            
        //   108: nop            
        //   109: nop            
        //   110: athrow         
        //   111: iconst_0       
        //   112: iconst_1       
        //   113: dup            
        //   114: pop2           
        //   115: invokespecial   java/io/FileOutputStream.<init>:(Ljava/io/File;Z)V
        //   118: astore_1        /* a */
        //   119: aconst_null    
        //   120: astore          6
        //   122: aload_1         /* a */
        //   123: invokevirtual   java/io/FileOutputStream.getChannel:()Ljava/nio/channels/FileChannel;
        //   126: new             Lru/excalibur/launcher/k/f/a;
        //   129: dup            
        //   130: aload_0         /* a */
        //   131: aload           4
        //   133: invokespecial   ru/excalibur/launcher/k/f/a.<init>:(Lru/excalibur/launcher/k/f/B;Ljava/nio/channels/ReadableByteChannel;)V
        //   136: aload_0         /* a */
        //   137: getfield        ru/excalibur/launcher/k/f/B.A:J
        //   140: aload_0         /* a */
        //   141: getfield        ru/excalibur/launcher/k/f/B.l:J
        //   144: invokevirtual   java/nio/channels/FileChannel.transferFrom:(Ljava/nio/channels/ReadableByteChannel;JJ)J
        //   147: pop2           
        //   148: aload_1         /* a */
        //   149: ifnull          238
        //   152: aload           6
        //   154: ifnull          180
        //   157: aload_1         /* a */
        //   158: invokevirtual   java/io/FileOutputStream.close:()V
        //   161: aload           4
        //   163: goto            240
        //   166: astore          7
        //   168: aload           4
        //   170: aload           6
        //   172: aload           7
        //   174: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   177: goto            240
        //   180: aload_1         /* a */
        //   181: invokevirtual   java/io/FileOutputStream.close:()V
        //   184: aload           4
        //   186: goto            240
        //   189: astore          7
        //   191: aload           7
        //   193: dup            
        //   194: astore          6
        //   196: athrow         
        //   197: astore          8
        //   199: aload_1         /* a */
        //   200: ifnull          235
        //   203: aload           6
        //   205: ifnull          231
        //   208: aload_1         /* a */
        //   209: invokevirtual   java/io/FileOutputStream.close:()V
        //   212: aload           8
        //   214: goto            237
        //   217: astore          7
        //   219: aload           8
        //   221: aload           6
        //   223: aload           7
        //   225: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   228: goto            237
        //   231: aload_1         /* a */
        //   232: invokevirtual   java/io/FileOutputStream.close:()V
        //   235: aload           8
        //   237: athrow         
        //   238: aload           4
        //   240: ifnull          333
        //   243: aload           5
        //   245: ifnull          270
        //   248: aload           4
        //   250: invokeinterface java/nio/channels/ReadableByteChannel.close:()V
        //   255: aload_2         /* a */
        //   256: goto            334
        //   259: astore_1        /* a */
        //   260: aload_2         /* a */
        //   261: aload           5
        //   263: aload_1         /* a */
        //   264: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   267: goto            334
        //   270: aload           4
        //   272: invokeinterface java/nio/channels/ReadableByteChannel.close:()V
        //   277: aload_2         /* a */
        //   278: goto            334
        //   281: astore_1        /* a */
        //   282: aload_1         /* a */
        //   283: dup            
        //   284: astore          5
        //   286: athrow         
        //   287: astore          9
        //   289: aload           4
        //   291: ifnull          330
        //   294: aload           5
        //   296: ifnull          323
        //   299: aload           4
        //   301: invokeinterface java/nio/channels/ReadableByteChannel.close:()V
        //   306: aload           9
        //   308: goto            332
        //   311: astore_1        /* a */
        //   312: aload           9
        //   314: aload           5
        //   316: aload_1         /* a */
        //   317: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   320: goto            332
        //   323: aload           4
        //   325: invokeinterface java/nio/channels/ReadableByteChannel.close:()V
        //   330: aload           9
        //   332: athrow         
        //   333: aload_2         /* a */
        //   334: ifnull          404
        //   337: aload_3        
        //   338: ifnull          355
        //   341: aload_2         /* a */
        //   342: invokevirtual   java/io/InputStream.close:()V
        //   345: return         
        //   346: astore          4
        //   348: aload_3        
        //   349: aload           4
        //   351: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   354: return         
        //   355: aload_2         /* a */
        //   356: invokevirtual   java/io/InputStream.close:()V
        //   359: return         
        //   360: astore          4
        //   362: aload           4
        //   364: dup            
        //   365: astore_3       
        //   366: athrow         
        //   367: astore          10
        //   369: aload_2         /* a */
        //   370: ifnull          401
        //   373: aload_3        
        //   374: ifnull          397
        //   377: aload_2         /* a */
        //   378: invokevirtual   java/io/InputStream.close:()V
        //   381: aload           10
        //   383: goto            403
        //   386: astore_1        /* a */
        //   387: aload           10
        //   389: aload_3        
        //   390: aload_1         /* a */
        //   391: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   394: goto            403
        //   397: aload_2         /* a */
        //   398: invokevirtual   java/io/InputStream.close:()V
        //   401: aload           10
        //   403: athrow         
        //   404: return         
        //    Exceptions:
        //  throws java.lang.Exception
        //    StackMapTable: 00 24 FF 00 11 00 00 00 01 07 00 2D FF 00 03 00 03 07 00 02 07 00 46 01 00 01 07 00 02 FF 00 00 00 03 07 00 02 07 00 46 01 00 02 07 00 02 04 FF 00 36 00 04 07 00 02 07 00 46 07 00 4F 05 00 00 FF 00 1D 00 00 00 01 07 00 2D FF 00 03 00 06 07 00 02 07 00 46 07 00 4F 05 07 00 73 05 00 03 08 00 56 08 00 56 07 00 46 FF 00 03 00 06 07 00 02 07 00 46 07 00 4F 05 07 00 73 05 00 04 08 00 56 08 00 56 07 00 46 01 FF 00 32 00 07 07 00 02 07 00 5B 07 00 4F 05 07 00 73 05 05 00 01 07 00 2D 0D 48 07 00 2D FF 00 07 00 07 07 00 02 07 00 5B 07 00 4F 05 07 00 73 05 07 00 2D 00 01 07 00 2D FF 00 13 00 09 07 00 02 07 00 5B 07 00 4F 05 07 00 73 05 07 00 2D 00 07 00 2D 00 01 07 00 2D 0D 03 41 07 00 2D FF 00 00 00 07 07 00 02 07 00 5B 07 00 4F 05 07 00 73 05 05 00 00 41 07 00 73 52 07 00 2D 0A FF 00 0A 00 06 07 00 02 07 00 04 07 00 4F 05 07 00 73 05 00 01 07 00 2D FF 00 05 00 06 07 00 02 07 00 04 07 00 4F 05 07 00 73 07 00 2D 00 01 07 00 2D FF 00 17 00 0A 07 00 02 07 00 04 07 00 4F 05 07 00 73 07 00 2D 00 00 00 07 00 2D 00 01 07 00 2D 0B 06 41 07 00 2D FF 00 00 00 07 07 00 02 07 00 5B 07 00 4F 05 07 00 73 05 05 00 00 FF 00 00 00 07 07 00 02 07 00 04 07 00 4F 05 07 00 73 05 05 00 01 07 00 4F 4B 07 00 2D 08 FF 00 04 00 04 07 00 02 07 00 04 07 00 4F 05 00 01 07 00 2D FF 00 06 00 04 07 00 02 07 00 04 07 00 4F 07 00 2D 00 01 07 00 2D FF 00 12 00 0B 07 00 02 07 00 04 07 00 4F 07 00 2D 00 00 00 00 00 00 07 00 2D 00 01 07 00 2D 0A 03 41 07 00 2D FF 00 00 00 02 07 00 02 07 00 04 00 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  157    161    166    180    Ljava/lang/Throwable;
        //  122    148    189    197    Ljava/lang/Throwable;
        //  122    148    197    238    Any
        //  208    212    217    231    Ljava/lang/Throwable;
        //  189    199    197    238    Any
        //  248    255    259    270    Ljava/lang/Throwable;
        //  86     107    281    287    Ljava/lang/Throwable;
        //  111    238    281    287    Ljava/lang/Throwable;
        //  86     107    287    333    Any
        //  111    238    287    333    Any
        //  299    306    311    323    Ljava/lang/Throwable;
        //  281    289    287    333    Any
        //  341    345    346    355    Ljava/lang/Throwable;
        //  59     107    360    367    Ljava/lang/Throwable;
        //  111    333    360    367    Ljava/lang/Throwable;
        //  59     107    367    404    Any
        //  111    333    367    404    Any
        //  377    381    386    397    Ljava/lang/Throwable;
        //  360    369    367    404    Any
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0403 (coming from #0383).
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
    
    protected abstract InputStream k() throws Exception;
}
