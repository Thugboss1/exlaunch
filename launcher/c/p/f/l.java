// 
// Decompiled by Procyon v0.6.0
// 

package c.p.f;

import c.h.D;
import c.f.h.m;
import c.h.M;
import c.f.dC;

public class l extends RuntimeException
{
    public static String g(final String a) {
        final int n = 3;
        final int n2 = n << n;
        final int n3 = 1 << 3 ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n2;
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
    
    public l(final Exception a) {
        super(D.b(m.g(M.k(dC.u.k("\u0006\u000fD")))) + a.toString());
    }
    
    public static String a(final String a) {
        final char c = '\u0002';
        final int n = 4;
        final int n2 = n << n;
        final int n3 = 1;
        final int n4 = n2 ^ n3 << n3;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c2 = (char)n4;
        final char c3 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n5;
            final char char1 = a.charAt(n6);
            --n5;
            array3[n6] = (char)(char1 ^ c3);
            if (n5 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n5--;
            array4[n7] = (char)(a.charAt(n7) ^ c2);
            i = n5;
        }
        return new String(array2);
    }
    
    public static String k(final String a) {
        final int n = 2 << 3 ^ 0x1;
        final int n2 = 3;
        final int n3 = n2 << n2;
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
    
    public l(final String a) {
        super(a);
    }
}
