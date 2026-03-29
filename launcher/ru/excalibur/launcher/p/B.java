// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p;

import ru.excalibur.launcher.k.i;
import ru.excalibur.launcher.k.d;

public class B
{
    private static final boolean J;
    private static final int l;
    private static int A;
    private static final int H;
    
    public static l k(final int a, final int a) {
        return new Object(a, a, null) {
            private final int A = a;
            private final int H = a;
            
            public int a() {
                return this.H;
            }
            
            public int k() {
                return this.A;
            }
            
            public static String k(final String a) {
                final int n = (0x3 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
                final int n2 = 5 << 3 ^ 0x3;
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
        };
    }
    
    public static void k(final int a) {
        B.A = Math.max(Math.min(a, g()), a());
    }
    
    public static int g() {
        return B.H;
    }
    
    public static boolean k() {
        return B.J;
    }
    
    public static int a() {
        return B.l;
    }
    
    static {
        final d k = d.k();
        final int n = 128;
        final d d = k;
        H = d.k();
        l = Math.min(n, B.H);
        J = (d.k() == ru.excalibur.launcher.k.d.M.J || B.H >= i.B.b(4L));
        k((int)i.B.b(1L));
    }
    
    public static int k() {
        return B.A;
    }
}
