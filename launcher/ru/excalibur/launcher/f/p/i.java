// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.p;

import java.awt.Insets;
import java.awt.GridBagConstraints;

public class i extends GridBagConstraints
{
    public i D(final int a) {
        this.anchor = a;
        return this;
    }
    
    public i I(final int a) {
        return this.a(a, this.ipady);
    }
    
    public i l(final int a) {
        return this.g(this.gridwidth, a);
    }
    
    public static String b(final String a) {
        final int n = 3;
        final int n2 = n << n;
        final int n3 = (0x3 ^ 0x5) << 3 ^ 0x3;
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
    
    public i k(final double a, final double a) {
        this.weightx = a;
        this.weighty = a;
        return this;
    }
    
    public i a(final double a) {
        return this.k(this.weightx, a);
    }
    
    public static String g(final String a) {
        final int n = 4;
        final int n2 = n << n;
        final int n3 = 1;
        final int n4 = n2 ^ n3 << n3;
        final int n5 = 5 << 4;
        final int n6 = 1;
        final int n7 = n5 ^ n6 << n6;
        final int length = a.length();
        final char[] array = new char[length];
        int n8;
        int i = n8 = length - 1;
        final char[] array2 = array;
        final char c = (char)n7;
        final int n9 = n4;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n10 = n8;
            final char char1 = a.charAt(n10);
            --n8;
            array3[n10] = (char)(char1 ^ n9);
            if (n8 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n11 = n8--;
            array4[n11] = (char)(a.charAt(n11) ^ c);
            i = n8;
        }
        return new String(array2);
    }
    
    public i C(final int a) {
        return this.k(a, this.gridy);
    }
    
    public static String a(final String a) {
        final int n = 5 << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = 4 << 3 ^ (0x2 ^ 0x5);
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
    
    public i g(final int a, final int a) {
        this.gridwidth = a;
        this.gridheight = a;
        return this;
    }
    
    public i b(final int a) {
        return this.g(a, this.gridheight);
    }
    
    public i k(Insets a) {
        if (a == null) {
            final int n = 0;
            final int n2 = 0;
            a = new Insets(n2, n2, n, n2);
        }
        this.insets = a;
        return this;
    }
    
    public i k(final double a) {
        return this.k(a, this.weighty);
    }
    
    public i a(final int a, final int a) {
        this.ipadx = a;
        this.ipady = a;
        return this;
    }
    
    public i k(final int a, final int a) {
        this.gridx = a;
        this.gridy = a;
        return this;
    }
    
    public static i k() {
        return k((GridBagConstraints)null);
    }
    
    public i g(final int a) {
        return this.a(this.ipadx, a);
    }
    
    public i a(final int a) {
        return this.k(this.gridx, a);
    }
    
    public static String k(final String a) {
        final int n = 2 << 3 ^ 0x2;
        final int n2 = 1 << 3 ^ 0x3;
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
    
    public i k(final int a) {
        this.fill = a;
        return this;
    }
    
    public i a(final GridBagConstraints a) {
        if (a != null) {
            this.k(a.gridx, a.gridy);
            this.g(a.gridwidth, a.gridheight);
            this.k(a.fill);
            this.a(a.ipadx, a.ipady);
            this.k(a.insets);
            this.D(a.anchor);
        }
        return this;
    }
    
    public static i k(final GridBagConstraints a) {
        return new i(a);
    }
}
