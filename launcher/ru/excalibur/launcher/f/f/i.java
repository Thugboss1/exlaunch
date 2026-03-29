// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f;

import java.net.URL;
import javax.swing.ImageIcon;
import javax.imageio.ImageIO;
import java.io.IOException;
import c.f.Za;
import c.ea;
import c.h.E;
import c.h.M;
import java.awt.image.BufferedImage;
import java.io.InputStream;
import java.io.File;

public class i
{
    public static B k(final File a, final B a) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ifnull          126
        //     4: aload_0         /* a */
        //     5: invokevirtual   java/io/File.exists:()Z
        //     8: ifeq            126
        //    11: aload_0         /* a */
        //    12: invokevirtual   java/io/File.isFile:()Z
        //    15: ifeq            126
        //    18: new             Ljava/io/FileInputStream;
        //    21: dup            
        //    22: aload_0         /* a */
        //    23: invokespecial   java/io/FileInputStream.<init>:(Ljava/io/File;)V
        //    26: astore_2       
        //    27: aconst_null    
        //    28: astore_3       
        //    29: aload_2        
        //    30: invokestatic    ru/excalibur/launcher/f/f/i.k:(Ljava/io/InputStream;)Ljava/awt/image/BufferedImage;
        //    33: invokestatic    ru/excalibur/launcher/f/f/B.k:(Ljava/awt/image/BufferedImage;)Lru/excalibur/launcher/f/f/B;
        //    36: astore          4
        //    38: aload_2        
        //    39: ifnull          76
        //    42: aload_3        
        //    43: ifnull          72
        //    46: aload_2        
        //    47: invokevirtual   java/io/FileInputStream.close:()V
        //    50: aload           4
        //    52: areturn        
        //    53: nop            
        //    54: nop            
        //    55: nop            
        //    56: athrow         
        //    57: astore          5
        //    59: aload           4
        //    61: aload_3        
        //    62: aload           5
        //    64: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //    67: areturn        
        //    68: nop            
        //    69: nop            
        //    70: nop            
        //    71: athrow         
        //    72: aload_2        
        //    73: invokevirtual   java/io/FileInputStream.close:()V
        //    76: aload           4
        //    78: areturn        
        //    79: astore          4
        //    81: aload           4
        //    83: dup            
        //    84: astore_3       
        //    85: athrow         
        //    86: astore          6
        //    88: aload_2        
        //    89: ifnull          122
        //    92: aload_3        
        //    93: ifnull          118
        //    96: aload_2        
        //    97: invokevirtual   java/io/FileInputStream.close:()V
        //   100: aload           6
        //   102: goto            124
        //   105: astore          4
        //   107: aload           6
        //   109: aload_3        
        //   110: aload           4
        //   112: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   115: goto            124
        //   118: aload_2        
        //   119: invokevirtual   java/io/FileInputStream.close:()V
        //   122: aload           6
        //   124: athrow         
        //   125: astore_2       
        //   126: aload_1         /* a */
        //   127: areturn        
        //    StackMapTable: 00 0D FF 00 35 00 00 00 01 07 00 09 FF 00 03 00 05 07 00 0D 07 00 1F 07 00 16 05 07 00 1F 00 01 07 00 09 FF 00 0A 00 00 00 01 07 00 09 FF 00 03 00 05 07 00 0D 07 00 1F 07 00 16 05 07 00 1F 00 00 03 FF 00 02 00 04 07 00 0D 07 00 1F 07 00 16 05 00 01 07 00 09 FF 00 06 00 04 07 00 0D 07 00 1F 07 00 16 07 00 09 00 01 07 00 09 FF 00 12 00 07 07 00 0D 07 00 1F 07 00 16 07 00 09 00 00 07 00 09 00 01 07 00 09 0C 03 41 07 00 09 FF 00 00 00 02 07 00 0D 07 00 1F 00 01 07 00 0B 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  46     50     57     68     Ljava/lang/Throwable;
        //  29     38     79     86     Ljava/lang/Throwable;
        //  29     38     86     125    Any
        //  96     100    105    118    Ljava/lang/Throwable;
        //  79     88     86     125    Any
        //  18     53     125    126    Ljava/io/IOException;
        //  57     68     125    126    Ljava/io/IOException;
        //  72     76     125    126    Ljava/io/IOException;
        //  79     125    125    126    Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0124 (coming from #0102).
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
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x3;
        final int n2 = 4;
        final int n3 = n2 << n2 ^ 5 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n4;
            final char char1 = a.charAt(n6);
            --n4;
            array3[n6] = (char)(char1 ^ n5);
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n4--;
            array4[n7] = (char)(a.charAt(n7) ^ c);
            i = n4;
        }
        return new String(array2);
    }
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 3;
        final int n2 = (0x2 ^ 0x5) << 4;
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
    
    public static B k(final String a, final B a) {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: ifnull          113
        //     4: ldc             Lru/excalibur/launcher/f/f/i;.class
        //     6: invokevirtual   java/lang/Class.getClassLoader:()Ljava/lang/ClassLoader;
        //     9: aload_0         /* a */
        //    10: invokevirtual   java/lang/ClassLoader.getResourceAsStream:(Ljava/lang/String;)Ljava/io/InputStream;
        //    13: astore_2       
        //    14: aconst_null    
        //    15: astore_3       
        //    16: aload_2        
        //    17: invokestatic    ru/excalibur/launcher/f/f/i.k:(Ljava/io/InputStream;)Ljava/awt/image/BufferedImage;
        //    20: invokestatic    ru/excalibur/launcher/f/f/B.k:(Ljava/awt/image/BufferedImage;)Lru/excalibur/launcher/f/f/B;
        //    23: astore          4
        //    25: aload_2        
        //    26: ifnull          63
        //    29: aload_3        
        //    30: ifnull          59
        //    33: aload_2        
        //    34: invokevirtual   java/io/InputStream.close:()V
        //    37: aload           4
        //    39: areturn        
        //    40: nop            
        //    41: nop            
        //    42: nop            
        //    43: athrow         
        //    44: astore          5
        //    46: aload           4
        //    48: aload_3        
        //    49: aload           5
        //    51: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //    54: areturn        
        //    55: nop            
        //    56: nop            
        //    57: nop            
        //    58: athrow         
        //    59: aload_2        
        //    60: invokevirtual   java/io/InputStream.close:()V
        //    63: aload           4
        //    65: areturn        
        //    66: astore          4
        //    68: aload           4
        //    70: dup            
        //    71: astore_3       
        //    72: athrow         
        //    73: astore          6
        //    75: aload_2        
        //    76: ifnull          109
        //    79: aload_3        
        //    80: ifnull          105
        //    83: aload_2        
        //    84: invokevirtual   java/io/InputStream.close:()V
        //    87: aload           6
        //    89: goto            111
        //    92: astore          4
        //    94: aload           6
        //    96: aload_3        
        //    97: aload           4
        //    99: invokevirtual   java/lang/Throwable.addSuppressed:(Ljava/lang/Throwable;)V
        //   102: goto            111
        //   105: aload_2        
        //   106: invokevirtual   java/io/InputStream.close:()V
        //   109: aload           6
        //   111: athrow         
        //   112: astore_2       
        //   113: aload_1         /* a */
        //   114: areturn        
        //    StackMapTable: 00 0D FF 00 28 00 00 00 01 07 00 09 FF 00 03 00 05 07 00 4F 07 00 1F 07 00 6C 05 07 00 1F 00 01 07 00 09 FF 00 0A 00 00 00 01 07 00 09 FF 00 03 00 05 07 00 4F 07 00 1F 07 00 6C 05 07 00 1F 00 00 03 FF 00 02 00 04 07 00 4F 07 00 1F 07 00 6C 05 00 01 07 00 09 FF 00 06 00 04 07 00 4F 07 00 1F 07 00 6C 07 00 09 00 01 07 00 09 FF 00 12 00 07 07 00 4F 07 00 1F 07 00 6C 07 00 09 00 00 07 00 09 00 01 07 00 09 0C 03 41 07 00 09 FF 00 00 00 02 07 00 4F 07 00 1F 00 01 07 00 0B 00
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type                 
        //  -----  -----  -----  -----  ---------------------
        //  33     37     44     55     Ljava/lang/Throwable;
        //  16     25     66     73     Ljava/lang/Throwable;
        //  16     25     73     112    Any
        //  83     87     92     105    Ljava/lang/Throwable;
        //  66     75     73     112    Any
        //  4      40     112    113    Ljava/io/IOException;
        //  44     55     112    113    Ljava/io/IOException;
        //  59     63     112    113    Ljava/io/IOException;
        //  66     112    112    113    Ljava/io/IOException;
        // 
        // The error that occurred was:
        // 
        // java.lang.IllegalStateException: Inconsistent stack size at #0111 (coming from #0089).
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
    
    public static String k(final String a) {
        final int n = 3;
        final int n2 = n << n ^ (0x3 ^ 0x5);
        final int n3 = (0x3 ^ 0x5) << 4 ^ 5 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n4;
            final char char1 = a.charAt(n6);
            --n4;
            array3[n6] = (char)(char1 ^ n5);
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n4--;
            array4[n7] = (char)(a.charAt(n7) ^ c);
            i = n4;
        }
        return new String(array2);
    }
    
    public static ImageIcon k(final String a, final ImageIcon a) {
        final URL resource;
        if (a != null && (resource = i.class.getClassLoader().getResource(a)) != null) {
            return new ImageIcon(resource);
        }
        return a;
    }
}
