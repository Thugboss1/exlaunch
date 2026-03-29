// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d.c;

import ru.excalibur.launcher.h.j;
import ru.excalibur.launcher.p.g;
import c.f.aa;
import c.f.Sa;
import ru.excalibur.launcher.h.G;
import java.util.ArrayList;
import java.util.function.Predicate;
import java.util.List;

public class L
{
    private final List<i> H;
    
    public <T extends ru.excalibur.launcher.k.L<c>> T a(final T a) {
        class B extends L<i>
        {
            final /* synthetic */ L A;
            final /* synthetic */ L H;
            
            B(final L a, final L h) {
                this.A = a;
                this.H = h;
            }
            
            @Override
            public void k(final i a) {
                if (this.H.k()) {
                    a.k(this.H);
                    return;
                }
                this.k();
            }
        }
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     3: aload_1         /* a */
        //     4: dup_x1         
        //     5: dup            
        //     6: aload_0         /* a */
        //     7: dup            
        //     8: pop2           
        //     9: pop2           
        //    10: dup            
        //    11: aload_0         /* a */
        //    12: dup_x2         
        //    13: aload_1         /* a */
        //    14: invokespecial   ru/excalibur/launcher/d/c/B.<init>:(Lru/excalibur/launcher/d/c/L;Lru/excalibur/launcher/k/L;)V
        //    17: invokevirtual   ru/excalibur/launcher/d/c/L.k:(Lru/excalibur/launcher/k/L;)Lru/excalibur/launcher/k/L;
        //    20: pop            
        //    21: areturn        
        //    Signature:
        //  <T:Lru/excalibur/launcher/k/L<Lru/excalibur/launcher/d/c/c;>;>(TT;)TT;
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
    
    public List<c> a(final Predicate<c> a, final List<c> a) {
        return this.a(ru.excalibur.launcher.k.L.j.k((List<Object>)a).k((Predicate<Object>)a)).k();
    }
    
    public L() {
        this.H = new ArrayList<i>();
    }
    
    public <T extends ru.excalibur.launcher.k.L<i>> T k(final T a) {
        return ru.excalibur.launcher.k.L.k(this.H, a);
    }
    
    public i k(final String a) {
        class l implements Predicate<i>
        {
            final /* synthetic */ String A;
            final /* synthetic */ L H;
            
            l(final L a, final String a2) {
                this.H = a;
                this.A = a2;
            }
            
            public boolean k(final i a) {
                return a.k().equals(this.A);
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
        //     9: aload_1         /* a */
        //    10: invokespecial   ru/excalibur/launcher/d/c/l.<init>:(Lru/excalibur/launcher/d/c/L;Ljava/lang/String;)V
        //    13: invokevirtual   ru/excalibur/launcher/d/c/L.k:(Ljava/util/function/Predicate;)Lru/excalibur/launcher/d/c/i;
        //    16: areturn        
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
    
    public i k(final Predicate<i> a) {
        return this.k(ru.excalibur.launcher.k.L.j.k().k((Predicate<Object>)a)).k();
    }
    
    public List<i> k(final Predicate<i> a, final List<i> a) {
        return this.k(ru.excalibur.launcher.k.L.j.k((List<Object>)a).k((Predicate<Object>)a)).k();
    }
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 3 ^ 0x1;
        final int n2 = 5 << 3 ^ (0x2 ^ 0x5);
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
    
    public boolean k() {
        return !this.H.isEmpty();
    }
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 4;
        final int n2 = 1;
        final int n3 = n ^ n2 << n2;
        final int n4 = (0x2 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n3;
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
        final int n = (0x2 ^ 0x5) << 4;
        final int n2 = 1;
        final int n3 = n ^ n2 << n2;
        final int n4 = 2 << 3 ^ 0x1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n3;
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
    
    public static L k(final G a) {
        final L l = new L();
        final j a2;
        if ((a2 = a.a(G.g(g.g(aa.a(Sa.b("Jk@bGs'dFi]bGs")))))) != null) {
            int a3;
            int i = a3 = 0;
            j j = a2;
            while (i < j.k()) {
                final i k;
                if ((k = a2.k(a3).k(a, ru.excalibur.launcher.d.c.i.H)) != null) {
                    l.H.add(k);
                }
                i = ++a3;
                j = a2;
            }
        }
        return l;
    }
}
