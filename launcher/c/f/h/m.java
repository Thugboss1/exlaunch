// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.f.La;
import c.Da;
import c.p.c.i;
import c.h.D;
import c.f.Yc;
import ru.excalibur.launcher.p.f.c;
import c.M;
import c.f.f.B;
import c.f;
import c.f.U;

public class m
{
    private U J;
    private K[] l;
    private i[] A;
    private f H;
    
    public L[] a() {
        class M extends a
        {
            final /* synthetic */ m H;
            
            @Override
            B[] a(final L a) {
                return a.l.J;
            }
            
            M(final m a, final L[] a) {
                this.H = a;
            }
            
            @Override
            B[] k(final L a) {
                return a.l.k();
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        c/f/h/m.A:[Lc/f/h/i;
        //     4: arraylength    
        //     5: dup            
        //     6: istore_1       
        //     7: ifne            16
        //    10: aconst_null    
        //    11: areturn        
        //    12: pop            
        //    13: pop            
        //    14: pop            
        //    15: pop            
        //    16: iload_1        
        //    17: anewarray       Lc/f/h/L;
        //    20: iconst_1       
        //    21: dup            
        //    22: iconst_1       
        //    23: dup            
        //    24: iconst_1       
        //    25: dup            
        //    26: iconst_1       
        //    27: dup            
        //    28: pop2           
        //    29: pop2           
        //    30: pop2           
        //    31: pop2           
        //    32: astore_2       
        //    33: iload_1        
        //    34: newarray        Z
        //    36: iconst_1       
        //    37: dup            
        //    38: iconst_1       
        //    39: dup            
        //    40: iconst_1       
        //    41: dup            
        //    42: iconst_1       
        //    43: dup            
        //    44: pop2           
        //    45: pop2           
        //    46: pop2           
        //    47: pop2           
        //    48: astore_3       
        //    49: iload_1        
        //    50: newarray        I
        //    52: iconst_1       
        //    53: dup            
        //    54: iconst_1       
        //    55: dup            
        //    56: iconst_1       
        //    57: dup            
        //    58: iconst_1       
        //    59: dup            
        //    60: pop2           
        //    61: pop2           
        //    62: pop2           
        //    63: pop2           
        //    64: astore          4
        //    66: iconst_0       
        //    67: iconst_1       
        //    68: dup            
        //    69: pop2           
        //    70: dup            
        //    71: istore          5
        //    73: iload_1        
        //    74: if_icmpge       119
        //    77: aload_3        
        //    78: aload_2        
        //    79: iload           5
        //    81: dup_x1         
        //    82: new             Lc/f/h/L;
        //    85: iload           5
        //    87: dup            
        //    88: pop2           
        //    89: dup            
        //    90: aload_0         /* a */
        //    91: getfield        c/f/h/m.A:[Lc/f/h/i;
        //    94: iload           5
        //    96: iinc            5, 1
        //    99: aaload         
        //   100: invokespecial   c/f/h/L.<init>:(Lc/f/h/i;)V
        //   103: aastore        
        //   104: iconst_0       
        //   105: iconst_1       
        //   106: dup            
        //   107: pop2           
        //   108: bastore        
        //   109: iload           5
        //   111: iload_1        
        //   112: goto            74
        //   115: iconst_0       
        //   116: dup            
        //   117: dup            
        //   118: dup            
        //   119: new             Lc/f/h/M;
        //   122: dup            
        //   123: aload_0         /* a */
        //   124: aload_2        
        //   125: invokespecial   c/f/h/M.<init>:(Lc/f/h/m;[Lc/f/h/L;)V
        //   128: astore          5
        //   130: iconst_0       
        //   131: iconst_1       
        //   132: dup            
        //   133: pop2           
        //   134: istore          6
        //   136: iconst_0       
        //   137: iconst_1       
        //   138: dup            
        //   139: pop2           
        //   140: dup            
        //   141: istore          7
        //   143: iload_1        
        //   144: if_icmpge       186
        //   147: aload_2        
        //   148: iload           7
        //   150: aaload         
        //   151: invokestatic    c/f/h/L.k:(Lc/f/h/L;)Lc/f/h/i;
        //   154: invokevirtual   c/f/h/i.g:()I
        //   157: ifne            177
        //   160: aload_2        
        //   161: iload           7
        //   163: aaload         
        //   164: aconst_null    
        //   165: aload_3        
        //   166: iload           6
        //   168: aload           4
        //   170: aload           5
        //   172: invokevirtual   c/f/h/L.k:(Lc/f/h/L;[ZI[ILc/f/h/a;)I
        //   175: istore          6
        //   177: iinc            7, 1
        //   180: iload           7
        //   182: iload_1        
        //   183: goto            144
        //   186: iconst_0       
        //   187: iconst_1       
        //   188: dup            
        //   189: pop2           
        //   190: dup            
        //   191: istore          6
        //   193: iload_1        
        //   194: if_icmpge       214
        //   197: aload_3        
        //   198: iload           6
        //   200: iinc            6, 1
        //   203: iconst_0       
        //   204: iconst_1       
        //   205: dup            
        //   206: pop2           
        //   207: bastore        
        //   208: iload           6
        //   210: iload_1        
        //   211: goto            194
        //   214: iconst_0       
        //   215: iconst_1       
        //   216: dup            
        //   217: pop2           
        //   218: istore          7
        //   220: iconst_0       
        //   221: iconst_1       
        //   222: dup            
        //   223: pop2           
        //   224: dup            
        //   225: istore          6
        //   227: iload_1        
        //   228: if_icmpge       274
        //   231: aload_2        
        //   232: iload           6
        //   234: aaload         
        //   235: invokestatic    c/f/h/L.k:(Lc/f/h/L;)Lc/f/h/i;
        //   238: invokevirtual   c/f/h/i.g:()I
        //   241: ifne            265
        //   244: aload_2        
        //   245: iload           6
        //   247: aaload         
        //   248: aload_3        
        //   249: aload           4
        //   251: aload           5
        //   253: invokevirtual   c/f/h/L.k:([Z[ILc/f/h/a;)Z
        //   256: ifeq            265
        //   259: iconst_1       
        //   260: dup            
        //   261: dup            
        //   262: pop2           
        //   263: istore          7
        //   265: iinc            6, 1
        //   268: iload           6
        //   270: iload_1        
        //   271: goto            228
        //   274: iload           7
        //   276: ifne            186
        //   279: aload_2        
        //   280: dup            
        //   281: invokestatic    c/f/h/L.k:([Lc/f/h/L;)V
        //   284: areturn        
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
    
    public static String b(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ (3 << 2 ^ 0x3);
        final int n2 = (0x3 ^ 0x5) << 4 ^ 0x1;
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
    
    public i[] k() {
        return this.A;
    }
    
    public m(final Da a) throws La {
        this(a.k(), a.k());
    }
    
    public static String g(final String a) {
        final int n = 2 << 3 ^ (0x3 ^ 0x5);
        final int n2 = 3;
        final int n3 = n2 << n2 ^ 0x2;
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
        final int n = 0x3 ^ 0x5;
        final int n2 = (0x2 ^ 0x5) << 3 ^ 0x3;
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
    
    public K k(final int a) throws La {
        if (this.l == null) {
            this.l = new c.f.h.B().k(this.H, this.J);
        }
        return this.l[a];
    }
    
    public m(final f a, final U a) throws La {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: aload_0         /* a */
        //     2: dup_x1         
        //     3: dup_x2         
        //     4: aload_2         /* a */
        //     5: aload_1         /* a */
        //     6: aload_0         /* a */
        //     7: dup_x1         
        //     8: invokespecial   java/lang/Object.<init>:()V
        //    11: putfield        c/f/h/m.H:Lc/f;
        //    14: putfield        c/f/h/m.J:Lc/f/U;
        //    17: putfield        c/f/h/m.l:[Lc/f/h/K;
        //    20: new             Lc/f/h/b;
        //    23: aload_0         /* a */
        //    24: dup            
        //    25: pop2           
        //    26: dup            
        //    27: aload_0         /* a */
        //    28: invokespecial   c/f/h/b.<init>:(Lc/f/h/m;)V
        //    31: aload_2         /* a */
        //    32: invokevirtual   c/f/h/b.k:(Lc/f/U;)[Lc/f/f/B;
        //    35: checkcast       [Lc/f/h/i;
        //    38: checkcast       [Lc/f/h/i;
        //    41: putfield        c/f/h/m.A:[Lc/f/h/i;
        //    44: aload_0         /* a */
        //    45: getfield        c/f/h/m.A:[Lc/f/h/i;
        //    48: ifnonnull       74
        //    51: aload_0         /* a */
        //    52: iconst_0       
        //    53: iconst_1       
        //    54: dup            
        //    55: pop2           
        //    56: anewarray       Lc/f/h/i;
        //    59: iconst_1       
        //    60: dup            
        //    61: iconst_1       
        //    62: dup            
        //    63: iconst_1       
        //    64: dup            
        //    65: iconst_1       
        //    66: dup            
        //    67: pop2           
        //    68: pop2           
        //    69: pop2           
        //    70: pop2           
        //    71: putfield        c/f/h/m.A:[Lc/f/h/i;
        //    74: aload_0         /* a */
        //    75: getfield        c/f/h/m.A:[Lc/f/h/i;
        //    78: arraylength    
        //    79: dup            
        //    80: istore_1        /* a */
        //    81: newarray        I
        //    83: iconst_1       
        //    84: dup            
        //    85: iconst_1       
        //    86: dup            
        //    87: iconst_1       
        //    88: dup            
        //    89: iconst_1       
        //    90: dup            
        //    91: pop2           
        //    92: pop2           
        //    93: pop2           
        //    94: pop2           
        //    95: astore_2        /* a */
        //    96: iconst_0       
        //    97: iconst_1       
        //    98: dup            
        //    99: pop2           
        //   100: dup            
        //   101: istore_3       
        //   102: iload_1         /* a */
        //   103: if_icmpge       161
        //   106: aload_0         /* a */
        //   107: getfield        c/f/h/m.A:[Lc/f/h/i;
        //   110: iload_3        
        //   111: aaload         
        //   112: dup            
        //   113: astore          4
        //   115: dup            
        //   116: dup_x1         
        //   117: iload_3        
        //   118: putfield        c/f/h/i.A:I
        //   121: invokevirtual   c/f/h/i.C:()I
        //   124: anewarray       Lc/f/h/i;
        //   127: iconst_1       
        //   128: dup            
        //   129: iconst_1       
        //   130: dup            
        //   131: iconst_1       
        //   132: dup            
        //   133: iconst_1       
        //   134: dup            
        //   135: pop2           
        //   136: pop2           
        //   137: pop2           
        //   138: pop2           
        //   139: putfield        c/f/h/i.J:[Lc/f/h/i;
        //   142: aload_2         /* a */
        //   143: iload_3        
        //   144: iinc            3, 1
        //   147: iconst_0       
        //   148: iconst_1       
        //   149: dup            
        //   150: pop2           
        //   151: iastore        
        //   152: iload_3        
        //   153: iload_1         /* a */
        //   154: goto            103
        //   157: pop            
        //   158: pop            
        //   159: pop            
        //   160: pop            
        //   161: iconst_0       
        //   162: iconst_1       
        //   163: dup            
        //   164: pop2           
        //   165: dup            
        //   166: istore_3       
        //   167: iload_1         /* a */
        //   168: if_icmpge       309
        //   171: aload_0         /* a */
        //   172: getfield        c/f/h/m.A:[Lc/f/h/i;
        //   175: iload_3        
        //   176: aaload         
        //   177: astore          4
        //   179: iconst_0       
        //   180: iconst_1       
        //   181: dup            
        //   182: pop2           
        //   183: dup            
        //   184: istore          5
        //   186: aload           4
        //   188: invokevirtual   c/f/h/i.g:()I
        //   191: if_icmpge       239
        //   194: aload           4
        //   196: iload           5
        //   198: invokevirtual   c/f/h/i.a:(I)Lc/f/h/i;
        //   201: dup            
        //   202: astore          6
        //   204: getfield        c/f/h/i.J:[Lc/f/h/i;
        //   207: aload_2         /* a */
        //   208: aload           6
        //   210: getfield        c/f/h/i.A:I
        //   213: dup2           
        //   214: iaload         
        //   215: iinc            5, 1
        //   218: dup_x2         
        //   219: iconst_1       
        //   220: dup            
        //   221: dup            
        //   222: pop2           
        //   223: iadd           
        //   224: iastore        
        //   225: aload           4
        //   227: aastore        
        //   228: iload           5
        //   230: aload           4
        //   232: goto            188
        //   235: iconst_0       
        //   236: dup            
        //   237: dup            
        //   238: dup            
        //   239: aload           4
        //   241: invokevirtual   c/f/h/i.k:()[Lc/f/h/E;
        //   244: astore          5
        //   246: iconst_0       
        //   247: iconst_1       
        //   248: dup            
        //   249: pop2           
        //   250: dup            
        //   251: istore          6
        //   253: aload           5
        //   255: arraylength    
        //   256: if_icmpge       301
        //   259: aload           5
        //   261: iload           6
        //   263: aaload         
        //   264: invokestatic    c/f/h/E.k:(Lc/f/h/E;)Lc/f/h/i;
        //   267: dup            
        //   268: astore          7
        //   270: getfield        c/f/h/i.J:[Lc/f/h/i;
        //   273: aload_2         /* a */
        //   274: aload           7
        //   276: getfield        c/f/h/i.A:I
        //   279: dup2           
        //   280: iaload         
        //   281: iinc            6, 1
        //   284: dup_x2         
        //   285: iconst_1       
        //   286: dup            
        //   287: dup            
        //   288: pop2           
        //   289: iadd           
        //   290: iastore        
        //   291: aload           4
        //   293: aastore        
        //   294: iload           6
        //   296: aload           5
        //   298: goto            255
        //   301: iinc            3, 1
        //   304: iload_3        
        //   305: iload_1         /* a */
        //   306: goto            168
        //   309: return         
        //    Exceptions:
        //  throws c.f.La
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
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformByteCode(AstMethodBodyBuilder.java:548)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformExpression(AstMethodBodyBuilder.java:534)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:377)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformBlock(AstMethodBodyBuilder.java:318)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:213)
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.createMethodBody(AstMethodBodyBuilder.java:93)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createMethodBody(AstBuilder.java:868)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.createConstructor(AstBuilder.java:799)
        //     at com.strobel.decompiler.languages.java.ast.AstBuilder.addTypeMembers(AstBuilder.java:635)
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
    
    public L[] k() {
        class l extends a
        {
            final /* synthetic */ m H;
            
            l(final m a, final L[] a) {
                this.H = a;
            }
            
            @Override
            B[] a(final L a) {
                return a.l.k();
            }
            
            @Override
            B[] k(final L a) {
                return a.l.J;
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     1: getfield        c/f/h/m.A:[Lc/f/h/i;
        //     4: arraylength    
        //     5: dup            
        //     6: istore_1       
        //     7: ifne            16
        //    10: aconst_null    
        //    11: areturn        
        //    12: pop            
        //    13: pop            
        //    14: pop            
        //    15: pop            
        //    16: iload_1        
        //    17: anewarray       Lc/f/h/L;
        //    20: iconst_1       
        //    21: dup            
        //    22: iconst_1       
        //    23: dup            
        //    24: iconst_1       
        //    25: dup            
        //    26: iconst_1       
        //    27: dup            
        //    28: pop2           
        //    29: pop2           
        //    30: pop2           
        //    31: pop2           
        //    32: astore_2       
        //    33: iload_1        
        //    34: newarray        Z
        //    36: iconst_1       
        //    37: dup            
        //    38: iconst_1       
        //    39: dup            
        //    40: iconst_1       
        //    41: dup            
        //    42: iconst_1       
        //    43: dup            
        //    44: pop2           
        //    45: pop2           
        //    46: pop2           
        //    47: pop2           
        //    48: astore_3       
        //    49: iload_1        
        //    50: newarray        I
        //    52: iconst_1       
        //    53: dup            
        //    54: iconst_1       
        //    55: dup            
        //    56: iconst_1       
        //    57: dup            
        //    58: iconst_1       
        //    59: dup            
        //    60: pop2           
        //    61: pop2           
        //    62: pop2           
        //    63: pop2           
        //    64: astore          4
        //    66: iconst_0       
        //    67: iconst_1       
        //    68: dup            
        //    69: pop2           
        //    70: dup            
        //    71: istore          5
        //    73: iload_1        
        //    74: if_icmpge       119
        //    77: aload_3        
        //    78: aload_2        
        //    79: iload           5
        //    81: dup_x1         
        //    82: new             Lc/f/h/L;
        //    85: iload           5
        //    87: dup            
        //    88: pop2           
        //    89: dup            
        //    90: aload_0         /* a */
        //    91: getfield        c/f/h/m.A:[Lc/f/h/i;
        //    94: iload           5
        //    96: iinc            5, 1
        //    99: aaload         
        //   100: invokespecial   c/f/h/L.<init>:(Lc/f/h/i;)V
        //   103: aastore        
        //   104: iconst_0       
        //   105: iconst_1       
        //   106: dup            
        //   107: pop2           
        //   108: bastore        
        //   109: iload           5
        //   111: iload_1        
        //   112: goto            74
        //   115: iconst_0       
        //   116: dup            
        //   117: dup            
        //   118: dup            
        //   119: new             Lc/f/h/l;
        //   122: dup            
        //   123: aload_0         /* a */
        //   124: aload_2        
        //   125: invokespecial   c/f/h/l.<init>:(Lc/f/h/m;[Lc/f/h/L;)V
        //   128: astore          5
        //   130: aload_2        
        //   131: iconst_0       
        //   132: iconst_1       
        //   133: dup            
        //   134: pop2           
        //   135: aaload         
        //   136: aconst_null    
        //   137: aload_3        
        //   138: iconst_0       
        //   139: iconst_1       
        //   140: dup            
        //   141: pop2           
        //   142: aload           4
        //   144: aload           5
        //   146: invokevirtual   c/f/h/L.k:(Lc/f/h/L;[ZI[ILc/f/h/a;)I
        //   149: pop            
        //   150: iconst_0       
        //   151: iconst_1       
        //   152: dup            
        //   153: pop2           
        //   154: dup            
        //   155: istore          6
        //   157: iload_1        
        //   158: if_icmpge       178
        //   161: aload_3        
        //   162: iload           6
        //   164: iinc            6, 1
        //   167: iconst_0       
        //   168: iconst_1       
        //   169: dup            
        //   170: pop2           
        //   171: bastore        
        //   172: iload           6
        //   174: iload_1        
        //   175: goto            158
        //   178: aload_2        
        //   179: iconst_0       
        //   180: iconst_1       
        //   181: dup            
        //   182: pop2           
        //   183: aaload         
        //   184: aload_3        
        //   185: aload           4
        //   187: aload           5
        //   189: invokevirtual   c/f/h/L.k:([Z[ILc/f/h/a;)Z
        //   192: ifne            150
        //   195: aload_2        
        //   196: dup            
        //   197: invokestatic    c/f/h/L.k:([Lc/f/h/L;)V
        //   200: areturn        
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
    
    public static String k(final String a) {
        final int n = 3;
        final int n2 = n << n ^ (0x2 ^ 0x5);
        final int n3 = 4 << 3 ^ 0x5;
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
}
