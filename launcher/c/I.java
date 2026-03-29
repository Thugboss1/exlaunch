// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.io.InputStream;
import java.io.File;
import java.net.URL;

final class I implements L
{
    u[] H;
    
    @Override
    public URL k(final String a) {
        if (this.H != null) {
            int n;
            int i = n = 0;
            I j = this;
            while (i < j.H.length) {
                final URL k;
                if ((k = this.H[n].k(a)) != null) {
                    return k;
                }
                i = ++n;
                j = this;
            }
        }
        return null;
    }
    
    I(final String a) throws ca {
        // 
        // This method could not be decompiled.
        // 
        // Original Bytecode:
        // 
        //     4: new             Ljava/io/File;
        //     7: dup            
        //     8: aload_1         /* a */
        //     9: invokespecial   java/io/File.<init>:(Ljava/lang/String;)V
        //    12: new             Lc/ha;
        //    15: dup            
        //    16: aload_0         /* a */
        //    17: invokespecial   c/ha.<init>:(Lc/I;)V
        //    20: invokevirtual   java/io/File.listFiles:(Ljava/io/FilenameFilter;)[Ljava/io/File;
        //    23: dup            
        //    24: astore_1        /* a */
        //    25: ifnull          94
        //    28: aload_0         /* a */
        //    29: aload_1         /* a */
        //    30: arraylength    
        //    31: anewarray       Lc/u;
        //    34: iconst_1       
        //    35: dup            
        //    36: iconst_1       
        //    37: dup            
        //    38: iconst_1       
        //    39: dup            
        //    40: iconst_1       
        //    41: dup            
        //    42: pop2           
        //    43: pop2           
        //    44: pop2           
        //    45: pop2           
        //    46: putfield        c/I.H:[Lc/u;
        //    49: iconst_0       
        //    50: iconst_1       
        //    51: dup            
        //    52: pop2           
        //    53: dup            
        //    54: istore_2       
        //    55: aload_1         /* a */
        //    56: arraylength    
        //    57: if_icmpge       94
        //    60: aload_0         /* a */
        //    61: getfield        c/I.H:[Lc/u;
        //    64: new             Lc/u;
        //    67: iload_2        
        //    68: dup_x1         
        //    69: dup            
        //    70: pop2           
        //    71: dup            
        //    72: aload_1         /* a */
        //    73: iload_2        
        //    74: iinc            2, 1
        //    77: aaload         
        //    78: invokevirtual   java/io/File.getPath:()Ljava/lang/String;
        //    81: invokespecial   c/u.<init>:(Ljava/lang/String;)V
        //    84: aastore        
        //    85: iload_2        
        //    86: aload_1         /* a */
        //    87: goto            56
        //    90: pop            
        //    91: pop            
        //    92: pop            
        //    93: pop            
        //    94: return         
        //    Exceptions:
        //  throws c.ca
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
        //     at com.strobel.decompiler.languages.java.ast.AstMethodBodyBuilder.transformNode(AstMethodBodyBuilder.java:424)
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
    
    @Override
    public InputStream k(final String a) throws ca {
        if (this.H != null) {
            int n;
            int i = n = 0;
            I j = this;
            while (i < j.H.length) {
                final InputStream k;
                if ((k = this.H[n].k(a)) != null) {
                    return k;
                }
                i = ++n;
                j = this;
            }
        }
        return null;
    }
    
    @Override
    public void k() {
        if (this.H != null) {
            int n;
            int i = n = 0;
            I j = this;
            while (i < j.H.length) {
                this.H[n].k();
                i = ++n;
                j = this;
            }
        }
    }
}
