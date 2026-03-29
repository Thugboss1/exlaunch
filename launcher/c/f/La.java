// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.p.f.g;
import ru.excalibur.launcher.f.c.c.L;
import ru.excalibur.launcher.f.f.f.K;
import c.h.f.B;
import ru.excalibur.launcher.f.f.i;

public class La extends Exception
{
    public La(final String a, final Throwable a) {
        super(a, a);
    }
    
    public La(final U a, final Throwable a) {
        super(a.toString() + L.b(K.a(B.g(i.g("`c.*")))) + a.k().k() + Sa.a(ru.excalibur.launcher.d.c.L.g(ru.excalibur.launcher.d.c.L.k(g.k("x7")))) + a.getMessage(), a);
    }
    
    public La(final int a) {
        super(Sa.a(ru.excalibur.launcher.d.c.L.g(B.g(i.g("6E Y7S0Yt")))) + a);
    }
    
    public La(final String a) {
        super(a);
    }
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x5;
        final int n2 = 4 << 3;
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
    
    public static String a(final String a) {
        final int n = 2 << 3;
        final int n2 = (0x2 ^ 0x5) << 4 ^ 5 << 1;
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
    
    public static String k(final String a) {
        final int n = 5;
        final char c = '\u0004';
        final int n2 = n << c ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final int n4 = n2;
        final char c2 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n5 = n3;
            final char c3 = (char)(a.charAt(n5) ^ c2);
            --n3;
            array3[n5] = c3;
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n6 = n3;
            final char char1 = a.charAt(n6);
            final char c4 = (char)n4;
            --n3;
            array4[n6] = (char)(char1 ^ c4);
            i = n3;
        }
        return new String(array2);
    }
}
