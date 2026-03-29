// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.h.K;
import c.h.f.L;
import c.a.H;
import ru.excalibur.launcher.f.p.B;
import c.k.i;
import c.f.h.J;
import java.util.Arrays;
import java.io.OutputStream;
import java.io.DataOutputStream;
import java.io.ByteArrayOutputStream;
import java.util.Comparator;
import c.f.aa;

public class G
{
    public static long k(final f a) throws M {
        final class V implements Comparator
        {
            @Override
            public int compare(Object a, Object a) {
                a = a;
                a = a;
                return ((N)a).a().compareTo(((N)a).a());
            }
        }
        final class H implements Comparator
        {
            @Override
            public int compare(Object a, Object a) {
                a = a;
                a = a;
                return ((a)a).k().a().compareTo(((a)a).k().a());
            }
        }
        final class k implements Comparator
        {
            @Override
            public int compare(Object a, Object a) {
                a = a;
                a = a;
                int n;
                if ((n = ((Da)a).a().compareTo(((Da)a).a())) == 0) {
                    n = ((a)a).k().a().compareTo(((a)a).k().a());
                }
                return n;
            }
        }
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
        //    18: dup            
        //    19: dup2           
        //    20: invokevirtual   c/f.a:()Lc/f/j;
        //    23: astore_3       
        //    24: invokestatic    c/G.k:(Lc/f;)Ljava/lang/String;
        //    27: astore          4
        //    29: aload_2        
        //    30: aload           4
        //    32: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //    35: invokevirtual   c/f.k:()[Lc/Da;
        //    38: astore          4
        //    40: invokevirtual   c/f.k:()I
        //    43: dup            
        //    44: istore          5
        //    46: sipush          512
        //    49: iconst_1       
        //    50: dup            
        //    51: pop2           
        //    52: iand           
        //    53: ifeq            94
        //    56: aload           4
        //    58: arraylength    
        //    59: ifle            83
        //    62: iload           5
        //    64: sipush          1024
        //    67: iconst_1       
        //    68: dup            
        //    69: pop2           
        //    70: ior            
        //    71: istore          5
        //    73: aload_2        
        //    74: iload           5
        //    76: goto            97
        //    79: pop            
        //    80: pop            
        //    81: pop            
        //    82: pop            
        //    83: iload           5
        //    85: sipush          -1025
        //    88: iconst_1       
        //    89: dup            
        //    90: pop2           
        //    91: iand           
        //    92: istore          5
        //    94: aload_2        
        //    95: iload           5
        //    97: invokevirtual   java/io/DataOutputStream.writeInt:(I)V
        //   100: aload_3        
        //   101: invokevirtual   c/f/j.k:()[Ljava/lang/String;
        //   104: astore          5
        //   106: iconst_0       
        //   107: iconst_1       
        //   108: dup            
        //   109: pop2           
        //   110: dup            
        //   111: istore          6
        //   113: aload           5
        //   115: arraylength    
        //   116: if_icmpge       145
        //   119: iload           6
        //   121: aload           5
        //   123: dup_x1         
        //   124: iload           6
        //   126: iinc            6, 1
        //   129: aaload         
        //   130: invokestatic    c/G.g:(Ljava/lang/String;)Ljava/lang/String;
        //   133: aastore        
        //   134: iload           6
        //   136: aload           5
        //   138: goto            115
        //   141: iconst_0       
        //   142: dup            
        //   143: dup            
        //   144: dup            
        //   145: aload           5
        //   147: invokestatic    java/util/Arrays.sort:([Ljava/lang/Object;)V
        //   150: iconst_0       
        //   151: iconst_1       
        //   152: dup            
        //   153: pop2           
        //   154: dup            
        //   155: istore          6
        //   157: aload           5
        //   159: arraylength    
        //   160: if_icmpge       182
        //   163: aload_2        
        //   164: aload           5
        //   166: iload           6
        //   168: aaload         
        //   169: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   172: iinc            6, 1
        //   175: iload           6
        //   177: aload           5
        //   179: goto            159
        //   182: aload_0         /* a */
        //   183: invokevirtual   c/f.a:()[Lc/N;
        //   186: astore          6
        //   188: new             Lc/V;
        //   191: iconst_0       
        //   192: dup_x1         
        //   193: dup            
        //   194: pop2           
        //   195: aload           6
        //   197: dup_x1         
        //   198: dup            
        //   199: pop2           
        //   200: dup            
        //   201: invokespecial   c/V.<init>:()V
        //   204: invokestatic    java/util/Arrays.sort:([Ljava/lang/Object;Ljava/util/Comparator;)V
        //   207: iconst_1       
        //   208: dup            
        //   209: pop2           
        //   210: dup            
        //   211: istore          5
        //   213: aload           6
        //   215: arraylength    
        //   216: if_icmpge       290
        //   219: aload           6
        //   221: iload           5
        //   223: aaload         
        //   224: dup            
        //   225: astore          7
        //   227: invokevirtual   c/N.k:()I
        //   230: dup            
        //   231: istore          8
        //   233: iconst_2       
        //   234: iconst_1       
        //   235: dup            
        //   236: pop2           
        //   237: iand           
        //   238: ifeq            253
        //   241: iload           8
        //   243: sipush          136
        //   246: iconst_1       
        //   247: dup            
        //   248: pop2           
        //   249: iand           
        //   250: ifne            280
        //   253: aload_2        
        //   254: aload           7
        //   256: iload           8
        //   258: aload_2        
        //   259: dup_x1         
        //   260: aload           7
        //   262: invokevirtual   c/N.a:()Ljava/lang/String;
        //   265: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   268: invokevirtual   java/io/DataOutputStream.writeInt:(I)V
        //   271: invokevirtual   c/N.k:()Lc/f/K;
        //   274: invokevirtual   c/f/K.a:()Ljava/lang/String;
        //   277: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   280: iinc            5, 1
        //   283: iload           5
        //   285: aload           6
        //   287: goto            215
        //   290: aload_3        
        //   291: invokevirtual   c/f/j.k:()Lc/f/U;
        //   294: ifnull          330
        //   297: ldc             "t\u0007\n"
        //   299: invokestatic    c/f/h/J.b:(Ljava/lang/String;)Ljava/lang/String;
        //   302: invokestatic    c/ea.b:(Ljava/lang/String;)Ljava/lang/String;
        //   305: invokestatic    ru/excalibur/launcher/f/p/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //   308: aload_2        
        //   309: dup_x1         
        //   310: bipush          8
        //   312: iconst_1       
        //   313: aload_2        
        //   314: ldc             "<clinit>"
        //   316: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   319: dup            
        //   320: pop2           
        //   321: invokevirtual   java/io/DataOutputStream.writeInt:(I)V
        //   324: invokestatic    c/a/H.g:(Ljava/lang/String;)Ljava/lang/String;
        //   327: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   330: aload_0         /* a */
        //   331: invokevirtual   c/f.k:()[Lc/l;
        //   334: astore          5
        //   336: new             Lc/H;
        //   339: iconst_0       
        //   340: dup_x1         
        //   341: dup            
        //   342: pop2           
        //   343: aload           5
        //   345: dup_x1         
        //   346: dup            
        //   347: pop2           
        //   348: dup            
        //   349: invokespecial   c/H.<init>:()V
        //   352: invokestatic    java/util/Arrays.sort:([Ljava/lang/Object;Ljava/util/Comparator;)V
        //   355: iconst_1       
        //   356: dup            
        //   357: pop2           
        //   358: dup            
        //   359: istore          7
        //   361: aload           5
        //   363: arraylength    
        //   364: if_icmpge       436
        //   367: aload           5
        //   369: iload           7
        //   371: aaload         
        //   372: dup            
        //   373: astore          8
        //   375: invokevirtual   c/l.k:()I
        //   378: dup            
        //   379: istore          9
        //   381: iconst_2       
        //   382: iconst_1       
        //   383: dup            
        //   384: pop2           
        //   385: iand           
        //   386: ifne            426
        //   389: aload           8
        //   391: aload_2        
        //   392: dup_x1         
        //   393: iload           9
        //   395: aload_2        
        //   396: ldc             "<init>"
        //   398: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   401: invokevirtual   java/io/DataOutputStream.writeInt:(I)V
        //   404: invokevirtual   c/l.k:()Lc/f/U;
        //   407: invokevirtual   c/f/U.a:()Ljava/lang/String;
        //   410: bipush          47
        //   412: iconst_1       
        //   413: dup            
        //   414: pop2           
        //   415: bipush          46
        //   417: iconst_1       
        //   418: dup            
        //   419: pop2           
        //   420: invokevirtual   java/lang/String.replace:(CC)Ljava/lang/String;
        //   423: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   426: iinc            7, 1
        //   429: iload           7
        //   431: aload           5
        //   433: goto            363
        //   436: aload           4
        //   438: new             Lc/k;
        //   441: dup            
        //   442: invokespecial   c/k.<init>:()V
        //   445: invokestatic    java/util/Arrays.sort:([Ljava/lang/Object;Ljava/util/Comparator;)V
        //   448: iconst_0       
        //   449: iconst_1       
        //   450: dup            
        //   451: pop2           
        //   452: dup            
        //   453: istore          7
        //   455: aload           4
        //   457: arraylength    
        //   458: if_icmpge       540
        //   461: aload           4
        //   463: iload           7
        //   465: aaload         
        //   466: dup            
        //   467: astore          8
        //   469: invokevirtual   c/Da.k:()I
        //   472: sipush          3391
        //   475: iconst_1       
        //   476: dup            
        //   477: pop2           
        //   478: iand           
        //   479: dup            
        //   480: istore          9
        //   482: iconst_2       
        //   483: iconst_1       
        //   484: dup            
        //   485: pop2           
        //   486: iand           
        //   487: ifne            530
        //   490: aload           8
        //   492: aload_2        
        //   493: dup_x1         
        //   494: iload           9
        //   496: aload_2        
        //   497: aload           8
        //   499: invokevirtual   c/Da.a:()Ljava/lang/String;
        //   502: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   505: invokevirtual   java/io/DataOutputStream.writeInt:(I)V
        //   508: invokevirtual   c/Da.k:()Lc/f/U;
        //   511: invokevirtual   c/f/U.a:()Ljava/lang/String;
        //   514: bipush          47
        //   516: iconst_1       
        //   517: dup            
        //   518: pop2           
        //   519: bipush          46
        //   521: iconst_1       
        //   522: dup            
        //   523: pop2           
        //   524: invokevirtual   java/lang/String.replace:(CC)Ljava/lang/String;
        //   527: invokevirtual   java/io/DataOutputStream.writeUTF:(Ljava/lang/String;)V
        //   530: iinc            7, 1
        //   533: iload           7
        //   535: aload           4
        //   537: goto            457
        //   540: aload_2        
        //   541: invokevirtual   java/io/DataOutputStream.flush:()V
        //   544: ldc             "5J'"
        //   546: invokestatic    c/ea.a:(Ljava/lang/String;)Ljava/lang/String;
        //   549: invokestatic    c/k/i.a:(Ljava/lang/String;)Ljava/lang/String;
        //   552: invokestatic    c/h/f/L.k:(Ljava/lang/String;)Ljava/lang/String;
        //   555: invokestatic    c/f/h/K.a:(Ljava/lang/String;)Ljava/lang/String;
        //   558: invokestatic    java/security/MessageDigest.getInstance:(Ljava/lang/String;)Ljava/security/MessageDigest;
        //   561: dup            
        //   562: astore          7
        //   564: aload_1        
        //   565: invokevirtual   java/io/ByteArrayOutputStream.toByteArray:()[B
        //   568: invokevirtual   java/security/MessageDigest.digest:([B)[B
        //   571: astore          8
        //   573: lconst_0       
        //   574: lstore          9
        //   576: aload           8
        //   578: arraylength    
        //   579: bipush          8
        //   581: iconst_1       
        //   582: dup            
        //   583: pop2           
        //   584: invokestatic    java/lang/Math.min:(II)I
        //   587: iconst_1       
        //   588: dup            
        //   589: dup            
        //   590: pop2           
        //   591: isub           
        //   592: dup            
        //   593: istore_2       
        //   594: iflt            627
        //   597: lload           9
        //   599: bipush          8
        //   601: iconst_1       
        //   602: dup            
        //   603: pop2           
        //   604: lshl           
        //   605: aload           8
        //   607: iload_2        
        //   608: baload         
        //   609: sipush          255
        //   612: iconst_1       
        //   613: iinc            2, -1
        //   616: dup            
        //   617: pop2           
        //   618: iand           
        //   619: i2l            
        //   620: lor            
        //   621: lstore          9
        //   623: iload_2        
        //   624: goto            594
        //   627: lload           9
        //   629: lreturn        
        //   630: astore_1       
        //   631: new             Lc/M;
        //   634: dup            
        //   635: aload_1        
        //   636: invokespecial   c/M.<init>:(Ljava/lang/Throwable;)V
        //   639: athrow         
        //   640: astore_1       
        //   641: new             Lc/M;
        //   644: dup            
        //   645: aload_1        
        //   646: invokespecial   c/M.<init>:(Ljava/lang/Throwable;)V
        //   649: athrow         
        //    Exceptions:
        //  throws c.M
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                                    
        //  -----  -----  -----  -----  ----------------------------------------
        //  0      629    630    640    Ljava/io/IOException;
        //  0      629    640    650    Ljava/security/NoSuchAlgorithmException;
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
    
    public static String a(final String a) {
        final int n = 2 << 3 ^ 0x3;
        final int n2 = (0x3 ^ 0x5) << 4;
        final int n3 = 1;
        final int n4 = n2 ^ n3 << n3;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n8 = n5;
            final char c = (char)(a.charAt(n8) ^ n7);
            --n5;
            array3[n8] = c;
            if (n5 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n9 = n5;
            final char char1 = a.charAt(n9);
            final char c2 = (char)n6;
            --n5;
            array4[n9] = (char)(char1 ^ c2);
            i = n5;
        }
        return new String(array2);
    }
    
    public static String k(final String a) {
        final int n = 1 << 3 ^ (0x2 ^ 0x5);
        final int n2 = 4 << 3 ^ 0x1;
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
    
    public static void k(final f a) throws M, ca {
        try {
            a.a("serialVersionUID");
            return;
        }
        catch (final ca ca) {
            if (!k(a)) {
                return;
            }
        }
        final N a2 = new N(f.k, "serialVersionUID", a);
        a2.k(26);
        a.k(a2, k(a) + H.g(B.a(i.a(J.b("-")))));
    }
    
    private static /* synthetic */ boolean k(final f a) throws ca {
        return a.k(a.k().b(K.a(L.k(ea.b(ea.a("M:Q:\t2Hut>U2F7N!F9K>"))))));
    }
}
