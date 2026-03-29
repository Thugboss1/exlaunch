// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.c;

import java.awt.Component;
import java.awt.Dimension;
import java.awt.Container;
import java.awt.LayoutManager2;

public abstract class L implements LayoutManager2
{
    public static String b(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 0x5;
        final int n2 = 2 << 3;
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
    
    @Override
    public float getLayoutAlignmentX(final Container a) {
        return 0.5f;
    }
    
    public static String g(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x3;
        final int n3 = (0x2 ^ 0x5) << 4;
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
    
    @Override
    public Dimension minimumLayoutSize(final Container a) {
        return this.preferredLayoutSize(a);
    }
    
    @Override
    public void invalidateLayout(final Container a) {
    }
    
    @Override
    public void addLayoutComponent(final String a, final Component a) {
    }
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 3 ^ 0x2;
        final int n2 = (0x3 ^ 0x5) << 4 ^ (3 << 2 ^ 0x3);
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
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n;
        final int n3 = 2;
        final int n4 = n2 ^ (n3 << n3 ^ 0x3);
        final int n5 = (0x3 ^ 0x5) << 3 ^ 0x5;
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final char c = (char)n5;
        final int n7 = n4;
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
    
    @Override
    public Dimension maximumLayoutSize(final Container a) {
        final int n = Integer.MAX_VALUE;
        return new Dimension(n, n);
    }
    
    @Override
    public float getLayoutAlignmentY(final Container a) {
        return 0.5f;
    }
}
