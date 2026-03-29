// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f;

import java.awt.image.BufferedImage;
import java.awt.Rectangle;

public class L
{
    public static String g(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (0x2 ^ 0x5) << 1;
        final int n3 = 1 << 3;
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
    
    public static B k(final B a, final Rectangle a) {
        if (a == null) {
            return null;
        }
        if (a != null) {
            return new B(a.k().getSubimage(a.x, a.y, a.width, a.height));
        }
        return a;
    }
    
    public static String a(final String a) {
        final int n = 1 << 3 ^ 0x2;
        final int n2 = (0x3 ^ 0x5) << 4;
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
    
    public static B k(final B a, final float a, final float a, final float a, final float a) {
        if (a != null) {
            return k(a, Math.round(a.k() * a), Math.round(a.a() * a), Math.round(a.k() * a), Math.round(a.a() * a));
        }
        return B.k((BufferedImage)null);
    }
    
    public static B k(final B a, final int a, final int a, final int a, final int a) {
        return k(a, new Rectangle(a, a, a - a, a - a));
    }
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 5 << 1;
        final int n3 = (0x2 ^ 0x5) << 3 ^ 0x2;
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
}
