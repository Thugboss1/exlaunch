// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.f.Ua;
import c.f.L;

public class h implements L
{
    public static boolean b(final int a) {
        return a == 168 || a == 201;
    }
    
    public static boolean g(final int a) {
        return a >= 172 && a <= 177;
    }
    
    public static boolean a(final int a) {
        return (a >= 153 && a <= 168) || a == 198 || a == 199 || a == 201 || a == 200;
    }
    
    public static boolean k(final int a) {
        return a == 167 || a == 200;
    }
    
    public static int k(int a, final Ua a) {
        final int i = a.I(a);
        return a += ((i == 201 || i == 200) ? a.g(a + 1) : a.D(a + 1));
    }
}
