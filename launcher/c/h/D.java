// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import c.y;
import c.f.la;
import c.ca;
import c.f.mb;
import c.f.c;
import c.f.ea;
import c.f.aa;
import ru.excalibur.launcher.c.k;
import ru.excalibur.launcher.f.p.i;
import c.f.U;
import c.h.f.B;
import c.p.c.K;
import c.p.c.b;
import c.f.j;
import java.util.HashMap;
import c.f;

public class D
{
    private int J;
    private f l;
    static final String A = "c.k.i";
    private HashMap H;
    
    public static String b(final String a) {
        final int n = 4 << 3 ^ 0x4;
        final int n2 = 4;
        final int n3 = n2 << n2 ^ (3 << 2 ^ 0x3);
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n4;
            final char c = (char)(a.charAt(n7) ^ n6);
            --n4;
            array3[n7] = c;
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n4;
            final char char1 = a.charAt(n8);
            final char c2 = (char)n5;
            --n4;
            array4[n8] = (char)(char1 ^ c2);
            i = n4;
        }
        return new String(array2);
    }
    
    public static String g(final String a) {
        final int n = 0x2 ^ 0x5;
        final int n2 = (0x2 ^ 0x5) << 3 ^ (0x3 ^ 0x5);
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
    
    public D(final f a) {
        final int j = 1;
        this.l = a;
        this.J = j;
        this.H = new HashMap();
    }
    
    private /* synthetic */ String k(final j a) {
        String string;
        do {
            string = new StringBuilder().insert(0, B.a(K.k(K.g(b.a("\u000fh\rn\u001dxJ"))))).append(this.J++).toString();
        } while (a.k(string) != null);
        return string;
    }
    
    public String k(final f a, final String a, final U a) throws M {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/lang/StringBuilder.<init>:()V
        //     7: iconst_0       
        //     8: ldc             "AY\u0013Y\t\u000eG"
        //    10: invokestatic    ru/excalibur/launcher/k/f/B.k:(Ljava/lang/String;)Ljava/lang/String;
        //    13: invokestatic    c/p/c/K.g:(Ljava/lang/String;)Ljava/lang/String;
        //    16: invokestatic    c/h/m.a:(Ljava/lang/String;)Ljava/lang/String;
        //    19: invokestatic    c/h/f/B.a:(Ljava/lang/String;)Ljava/lang/String;
        //    22: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //    25: aload_2         /* a */
        //    26: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    29: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    32: astore_1        /* a */
        //    33: aload_0         /* a */
        //    34: getfield        c/h/D.H:Ljava/util/HashMap;
        //    37: aload_1         /* a */
        //    38: invokevirtual   java/util/HashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    41: checkcast       Ljava/lang/String;
        //    44: dup            
        //    45: astore          4
        //    47: ifnull          57
        //    50: aload           4
        //    52: areturn        
        //    53: pop            
        //    54: pop            
        //    55: pop            
        //    56: pop            
        //    57: ldc             "c.k.i"
        //    59: aload_2         /* a */
        //    60: invokestatic    c/f/aa.k:(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
        //    63: astore          4
        //    65: aload_0         /* a */
        //    66: getfield        c/h/D.l:Lc/f;
        //    69: invokevirtual   c/f.a:()Lc/f/j;
        //    72: astore          5
        //    74: aload           5
        //    76: invokevirtual   c/f/j.a:()Lc/f/la;
        //    79: astore          6
        //    81: aload_0         /* a */
        //    82: getfield        c/h/D.l:Lc/f;
        //    85: invokevirtual   c/f.k:()Lc/y;
        //    88: astore          7
        //    90: new             Lc/f/U;
        //    93: dup            
        //    94: aload           6
        //    96: ldc             "<init>"
        //    98: aload           4
        //   100: invokespecial   c/f/U.<init>:(Lc/f/la;Ljava/lang/String;Ljava/lang/String;)V
        //   103: astore          8
        //   105: aload_3         /* a */
        //   106: aload           8
        //   108: iconst_0       
        //   109: iconst_1       
        //   110: dup            
        //   111: pop2           
        //   112: invokevirtual   c/f/U.k:(I)V
        //   115: new             Lc/f/ea;
        //   118: aload           8
        //   120: dup_x1         
        //   121: dup            
        //   122: pop2           
        //   123: dup            
        //   124: aload           6
        //   126: invokespecial   c/f/ea.<init>:(Lc/f/la;)V
        //   129: invokevirtual   c/f/U.k:(Lc/f/c;)V
        //   132: invokevirtual   c/f/U.k:()Lc/f/Q;
        //   135: dup            
        //   136: astore_3        /* a */
        //   137: ifnull          152
        //   140: aload           8
        //   142: aload_3         /* a */
        //   143: aload           6
        //   145: aconst_null    
        //   146: invokevirtual   c/f/Q.k:(Lc/f/la;Ljava/util/Map;)Lc/f/c;
        //   149: invokevirtual   c/f/U.k:(Lc/f/c;)V
        //   152: aload_2         /* a */
        //   153: aload           7
        //   155: invokestatic    c/f/aa.k:(Ljava/lang/String;Lc/y;)[Lc/f;
        //   158: astore_3        /* a */
        //   159: new             Lc/f/mb;
        //   162: dup            
        //   163: aload           6
        //   165: invokespecial   c/f/mb.<init>:(Lc/f/la;)V
        //   168: dup            
        //   169: astore          7
        //   171: iconst_0       
        //   172: iconst_1       
        //   173: dup_x2         
        //   174: dup            
        //   175: pop2           
        //   176: invokevirtual   c/f/mb.h:(I)V
        //   179: iconst_1       
        //   180: dup            
        //   181: pop2           
        //   182: istore          9
        //   184: iconst_0       
        //   185: iconst_1       
        //   186: dup            
        //   187: pop2           
        //   188: dup            
        //   189: istore          10
        //   191: aload_3         /* a */
        //   192: arraylength    
        //   193: if_icmpge       224
        //   196: aload           7
        //   198: iload           9
        //   200: dup_x1         
        //   201: aload_3         /* a */
        //   202: iload           10
        //   204: iinc            10, 1
        //   207: aaload         
        //   208: invokevirtual   c/f/mb.a:(ILc/f;)I
        //   211: iadd           
        //   212: istore          9
        //   214: iload           10
        //   216: aload_3         /* a */
        //   217: goto            192
        //   220: iconst_0       
        //   221: dup            
        //   222: dup            
        //   223: dup            
        //   224: aload           7
        //   226: aconst_null    
        //   227: aload_0         /* a */
        //   228: aload           7
        //   230: dup_x1         
        //   231: iload           9
        //   233: iconst_1       
        //   234: dup            
        //   235: dup            
        //   236: pop2           
        //   237: iadd           
        //   238: invokevirtual   c/f/mb.g:(I)V
        //   241: getfield        c/h/D.l:Lc/f;
        //   244: ldc             "<init>"
        //   246: aload_2         /* a */
        //   247: invokevirtual   c/f/mb.g:(Lc/f;Ljava/lang/String;Ljava/lang/String;)V
        //   250: invokevirtual   c/f/mb.k:(Lc/f;)V
        //   253: aload           5
        //   255: aload           8
        //   257: dup            
        //   258: aload           7
        //   260: invokevirtual   c/f/mb.k:()Lc/f/ca;
        //   263: invokevirtual   c/f/U.k:(Lc/f/ca;)V
        //   266: invokevirtual   c/f/j.a:(Lc/f/U;)V
        //   269: aload_0         /* a */
        //   270: goto            298
        //   273: astore          6
        //   275: new             Lc/h/M;
        //   278: dup            
        //   279: aload           6
        //   281: invokespecial   c/h/M.<init>:(Lc/M;)V
        //   284: athrow         
        //   285: astore          6
        //   287: new             Lc/h/M;
        //   290: dup            
        //   291: aload           6
        //   293: invokespecial   c/h/M.<init>:(Lc/ca;)V
        //   296: athrow         
        //   297: aload_0         /* a */
        //   298: getfield        c/h/D.H:Ljava/util/HashMap;
        //   301: aload_1         /* a */
        //   302: aload           4
        //   304: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   307: pop            
        //   308: aload           4
        //   310: areturn        
        //    Exceptions:
        //  throws c.h.M
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type  
        //  -----  -----  -----  -----  ------
        //  74     269    273    285    Lc/M;
        //  74     269    285    297    Lc/ca;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.assembler.ir.StackMappingVisitor.push(StackMappingVisitor.java:290)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:837)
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
    
    public static String a(final String a) {
        final int n = 5;
        final char c = '\u0004';
        final int n2 = n << c ^ 2 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c2 = (char)n2;
        final char c3 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n4 = n3;
            final char char1 = a.charAt(n4);
            --n3;
            array3[n4] = (char)(char1 ^ c3);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n3--;
            array4[n5] = (char)(a.charAt(n5) ^ c2);
            i = n3;
        }
        return new String(array2);
    }
    
    public U a(c.f.K a, boolean a) throws M {
        final String k = a.k();
        final String string = new StringBuilder().insert(0, k).append(ru.excalibur.launcher.c.k.a(m.a(i.b(b.a("\u0015\u001eJ\u0019[\b]"))))).toString();
        final Object value;
        if ((value = this.H.get(string)) != null) {
            return (U)value;
        }
        final j a2;
        final String i = this.k(a2 = this.l.a());
        try {
            final la a3 = a2.a();
            final y j = this.l.k();
            a = (c.f.K)a.a();
            String a4;
            if (a) {
                a4 = new StringBuilder().insert(0, B.a(K.k(K.g(ru.excalibur.launcher.k.f.B.k("6"))))).append((String)a).append(ru.excalibur.launcher.c.k.a(m.a(ru.excalibur.launcher.f.p.i.b(b.a("Dy"))))).toString();
            }
            else {
                a4 = new StringBuilder().insert(0, B.a(K.k(K.g(ru.excalibur.launcher.k.f.B.k("6"))))).append(aa.a(this.l)).append((String)a).append(ru.excalibur.launcher.c.k.a(m.a(ru.excalibur.launcher.f.p.i.b(b.a("Dy"))))).toString();
            }
            final U u;
            (u = new U(a3, i, a4)).k(8);
            u.k(new ea(a3));
            final mb mb2;
            final mb mb = mb2 = new mb(a3);
            final int n = 0;
            mb mb3;
            if (a) {
                a = (mb2.a(n, aa.k((String)a, j)) != 0);
                (mb3 = mb).a(c.f.mb.S, k, (String)a);
            }
            else {
                mb2.h(n);
                final mb mb4 = mb3 = mb;
                a = (mb4.a(1, aa.k((String)a, j)) + 1 != 0);
                mb4.b(c.f.mb.S, k, (String)a);
            }
            mb3.k((f)null);
            final j l = a2;
            final U a5 = u;
            final mb mb5 = mb;
            mb5.g((int)(a ? 1 : 0));
            a5.k(mb5.k());
            l.a(a5);
            this.H.put(string, u);
            return u;
        }
        catch (final c.M a6) {
            throw new M(a6);
        }
        catch (final ca a7) {
            throw new M(a7);
        }
    }
    
    public static String k(final String a) {
        final int n = 4 << 3 ^ 0x5;
        final int n2 = 4;
        final int n3 = n2 << n2;
        final int n4 = 1;
        final int n5 = n3 ^ n4 << n4;
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final char c = (char)n5;
        final int n7 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n8 = n6;
            final char char1 = a.charAt(n8);
            --n6;
            array3[n8] = (char)(char1 ^ n7);
            if (n6 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n9 = n6--;
            array4[n9] = (char)(a.charAt(n9) ^ c);
            i = n6;
        }
        return new String(array2);
    }
    
    public String k(final String a, final String a, final String a, final U a) throws M {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: dup            
        //     4: invokespecial   java/lang/StringBuilder.<init>:()V
        //     7: iconst_0       
        //     8: aload_1         /* a */
        //     9: invokevirtual   java/lang/StringBuilder.insert:(ILjava/lang/String;)Ljava/lang/StringBuilder;
        //    12: ldc             "\u0006"
        //    14: invokestatic    ru/excalibur/launcher/k/f/B.k:(Ljava/lang/String;)Ljava/lang/String;
        //    17: invokestatic    ru/excalibur/launcher/f/p/i.b:(Ljava/lang/String;)Ljava/lang/String;
        //    20: invokestatic    c/p/c/K.k:(Ljava/lang/String;)Ljava/lang/String;
        //    23: invokestatic    ru/excalibur/launcher/c/k.a:(Ljava/lang/String;)Ljava/lang/String;
        //    26: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    29: aload_2         /* a */
        //    30: invokevirtual   java/lang/StringBuilder.append:(Ljava/lang/String;)Ljava/lang/StringBuilder;
        //    33: invokevirtual   java/lang/StringBuilder.toString:()Ljava/lang/String;
        //    36: astore          5
        //    38: aload_0         /* a */
        //    39: getfield        c/h/D.H:Ljava/util/HashMap;
        //    42: aload           5
        //    44: invokevirtual   java/util/HashMap.get:(Ljava/lang/Object;)Ljava/lang/Object;
        //    47: checkcast       Ljava/lang/String;
        //    50: dup            
        //    51: astore          6
        //    53: ifnull          63
        //    56: aload           6
        //    58: areturn        
        //    59: pop            
        //    60: pop            
        //    61: pop            
        //    62: pop            
        //    63: aload_0         /* a */
        //    64: dup            
        //    65: getfield        c/h/D.l:Lc/f;
        //    68: invokevirtual   c/f.a:()Lc/f/j;
        //    71: dup            
        //    72: astore          7
        //    74: invokespecial   c/h/D.k:(Lc/f/j;)Ljava/lang/String;
        //    77: astore          6
        //    79: aload           7
        //    81: invokevirtual   c/f/j.a:()Lc/f/la;
        //    84: astore          8
        //    86: aload_0         /* a */
        //    87: getfield        c/h/D.l:Lc/f;
        //    90: invokevirtual   c/f.k:()Lc/y;
        //    93: astore          9
        //    95: new             Lc/f/U;
        //    98: dup            
        //    99: aload           8
        //   101: aload           6
        //   103: aload_3         /* a */
        //   104: invokespecial   c/f/U.<init>:(Lc/f/la;Ljava/lang/String;Ljava/lang/String;)V
        //   107: astore          10
        //   109: aload           a
        //   111: aload           10
        //   113: bipush          8
        //   115: iconst_1       
        //   116: dup            
        //   117: pop2           
        //   118: invokevirtual   c/f/U.k:(I)V
        //   121: new             Lc/f/ea;
        //   124: aload           10
        //   126: dup_x1         
        //   127: dup            
        //   128: pop2           
        //   129: dup            
        //   130: aload           8
        //   132: invokespecial   c/f/ea.<init>:(Lc/f/la;)V
        //   135: invokevirtual   c/f/U.k:(Lc/f/c;)V
        //   138: invokevirtual   c/f/U.k:()Lc/f/Q;
        //   141: dup            
        //   142: astore          a
        //   144: ifnull          160
        //   147: aload           10
        //   149: aload           a
        //   151: aload           8
        //   153: aconst_null    
        //   154: invokevirtual   c/f/Q.k:(Lc/f/la;Ljava/util/Map;)Lc/f/c;
        //   157: invokevirtual   c/f/U.k:(Lc/f/c;)V
        //   160: aload_3         /* a */
        //   161: aload           9
        //   163: invokestatic    c/f/aa.k:(Ljava/lang/String;Lc/y;)[Lc/f;
        //   166: astore          a
        //   168: iconst_0       
        //   169: iconst_1       
        //   170: dup            
        //   171: pop2           
        //   172: istore          11
        //   174: new             Lc/f/mb;
        //   177: dup            
        //   178: aload           8
        //   180: invokespecial   c/f/mb.<init>:(Lc/f/la;)V
        //   183: astore          12
        //   185: iconst_0       
        //   186: iconst_1       
        //   187: dup            
        //   188: pop2           
        //   189: dup            
        //   190: istore          13
        //   192: aload           a
        //   194: arraylength    
        //   195: if_icmpge       228
        //   198: aload           12
        //   200: iload           11
        //   202: dup_x1         
        //   203: aload           a
        //   205: iload           13
        //   207: iinc            13, 1
        //   210: aaload         
        //   211: invokevirtual   c/f/mb.a:(ILc/f;)I
        //   214: iadd           
        //   215: istore          11
        //   217: iload           13
        //   219: aload           a
        //   221: goto            194
        //   224: iconst_0       
        //   225: dup            
        //   226: dup            
        //   227: dup            
        //   228: aload           12
        //   230: iload           11
        //   232: invokevirtual   c/f/mb.g:(I)V
        //   235: aload_2         /* a */
        //   236: aload_3         /* a */
        //   237: if_acmpne       258
        //   240: aload           12
        //   242: dup            
        //   243: aload_0         /* a */
        //   244: getfield        c/h/D.l:Lc/f;
        //   247: aload_1         /* a */
        //   248: aload_2         /* a */
        //   249: invokevirtual   c/f/mb.I:(Lc/f;Ljava/lang/String;Ljava/lang/String;)V
        //   252: aload_2         /* a */
        //   253: aload           9
        //   255: goto            273
        //   258: aload           12
        //   260: dup            
        //   261: aload_0         /* a */
        //   262: getfield        c/h/D.l:Lc/f;
        //   265: aload_1         /* a */
        //   266: aload_2         /* a */
        //   267: invokevirtual   c/f/mb.C:(Lc/f;Ljava/lang/String;Ljava/lang/String;)V
        //   270: aload_2         /* a */
        //   271: aload           9
        //   273: invokestatic    c/f/aa.a:(Ljava/lang/String;Lc/y;)Lc/f;
        //   276: invokevirtual   c/f/mb.k:(Lc/f;)V
        //   279: aload           7
        //   281: aload           10
        //   283: dup            
        //   284: aload           12
        //   286: invokevirtual   c/f/mb.k:()Lc/f/ca;
        //   289: invokevirtual   c/f/U.k:(Lc/f/ca;)V
        //   292: invokevirtual   c/f/j.a:(Lc/f/U;)V
        //   295: aload_0         /* a */
        //   296: goto            324
        //   299: astore          8
        //   301: new             Lc/h/M;
        //   304: dup            
        //   305: aload           8
        //   307: invokespecial   c/h/M.<init>:(Lc/M;)V
        //   310: athrow         
        //   311: astore          8
        //   313: new             Lc/h/M;
        //   316: dup            
        //   317: aload           8
        //   319: invokespecial   c/h/M.<init>:(Lc/ca;)V
        //   322: athrow         
        //   323: aload_0         /* a */
        //   324: getfield        c/h/D.H:Ljava/util/HashMap;
        //   327: aload           5
        //   329: aload           6
        //   331: invokevirtual   java/util/HashMap.put:(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
        //   334: pop            
        //   335: aload           6
        //   337: areturn        
        //    Exceptions:
        //  throws c.h.M
        //    Exceptions:
        //  Try           Handler
        //  Start  End    Start  End    Type  
        //  -----  -----  -----  -----  ------
        //  79     295    299    311    Lc/M;
        //  79     295    311    323    Lc/ca;
        // 
        // The error that occurred was:
        // 
        // java.lang.NullPointerException
        //     at com.strobel.assembler.ir.StackMappingVisitor.push(StackMappingVisitor.java:290)
        //     at com.strobel.assembler.ir.StackMappingVisitor$InstructionAnalyzer.execute(StackMappingVisitor.java:837)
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
    
    public U k(c.f.K a, final boolean a) throws M {
        final String k = a.k();
        final String string = new StringBuilder().insert(0, k).append(ru.excalibur.launcher.c.k.a(m.a(i.b(b.a("\u0015\nJ\u0019[\b]"))))).toString();
        final Object value;
        if ((value = this.H.get(string)) != null) {
            return (U)value;
        }
        final j a2;
        final String i = this.k(a2 = this.l.a());
        try {
            final la a3 = a2.a();
            final y j = this.l.k();
            a = (c.f.K)a.a();
            String a4;
            if (a) {
                a4 = new StringBuilder().insert(0, B.a(K.k(K.g(ru.excalibur.launcher.k.f.B.k("77"))))).append((String)a).toString();
            }
            else {
                a4 = new StringBuilder().insert(0, ru.excalibur.launcher.c.k.a(m.a(ru.excalibur.launcher.f.p.i.b(b.a("\u0007"))))).append(aa.a(this.l)).append(B.a(K.k(K.g("J")))).append((String)a).toString();
            }
            final U u;
            (u = new U(a3, i, a4)).k(8);
            u.k(new ea(a3));
            final mb mb2;
            final mb mb = mb2 = new mb(a3);
            mb mb3;
            c.f.K a5;
            y a6;
            if (a) {
                mb2.l(c.f.mb.S, k, (String)a);
                mb3 = mb;
                a5 = a;
                a6 = j;
            }
            else {
                mb2.h(0);
                final int a7 = 1;
                final mb mb4 = mb3 = mb;
                mb4.k(c.f.mb.S, k, (String)a);
                mb4.g(a7);
                a5 = a;
                a6 = j;
            }
            mb3.k(aa.k((String)a5, a6));
            final j l = a2;
            final U a8 = u;
            a8.k(mb.k());
            l.a(a8);
            this.H.put(string, u);
            return u;
        }
        catch (final c.M a9) {
            throw new M(a9);
        }
        catch (final ca a10) {
            throw new M(a10);
        }
    }
}
