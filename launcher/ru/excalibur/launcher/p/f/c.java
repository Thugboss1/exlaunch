// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.f;

public class c
{
    private final int G = a;
    private final int J = a;
    private final int l = a;
    private final boolean A = a;
    private final int H = a;
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x4;
        final int n2 = (0x2 ^ 0x5) << 4;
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
    
    public int b() {
        return this.H;
    }
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 3;
        final int n2 = 4;
        final int n3 = n2 << n2;
        final int n4 = 1;
        final int n5 = n3 ^ n4 << n4;
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final int n7 = n5;
        final int n8 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n9 = n6;
            final char c = (char)(a.charAt(n9) ^ n8);
            --n6;
            array3[n9] = c;
            if (n6 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n10 = n6;
            final char char1 = a.charAt(n10);
            final char c2 = (char)n7;
            --n6;
            array4[n10] = (char)(char1 ^ c2);
            i = n6;
        }
        return new String(array2);
    }
    
    public boolean k() {
        return this.A;
    }
    
    public static c k(final L a, final l a) {
        int n = 0;
        int n2 = 0;
        int a2 = a.b();
        int a3 = a.C();
        switch (g.H[a.ordinal()]) {
            case 1: {
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                n = a.g();
                n2 = a.g();
                break;
            }
            case 2: {
                n = a.g() + a.b() + a.g();
                n2 = a.g();
                break;
            }
            case 3: {
                n = a.g();
                a3 = a.g();
                break;
            }
            case 4: {
                n = a.g() + a.b();
                a3 = a.g();
                break;
            }
            case 5: {
                n2 = a.g();
                a2 = a.g();
                break;
            }
            case 6: {
                n2 = a.g();
                n = a.g() + a.b();
                a2 = a.g();
                break;
            }
        }
        return new c(a.k() + n, a.a() + n2, a2, a3, a.k());
    }
    
    public static String k(final String a) {
        final int n = 4 << 3 ^ 0x4;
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
    
    public int g() {
        return this.J;
    }
    
    public int a() {
        return this.l;
    }
    
    public int k() {
        return this.G;
    }
}
