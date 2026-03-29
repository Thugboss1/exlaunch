// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p;

import ru.excalibur.launcher.d.I;
import java.awt.image.BufferedImage;

public class c
{
    private BufferedImage B;
    private String a;
    private String k;
    private String G;
    private final i J;
    private final String l;
    private I A;
    private final String H;
    
    public c(final String a, final String a) {
        this.J = new i();
        this.l = a;
        this.H = a;
    }
    
    public String C() {
        return this.G;
    }
    
    public void g(final String a) {
        this.k = a;
    }
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = (0x3 ^ 0x5) << 4;
        final int n3 = 2;
        final int n4 = n2 ^ (n3 << n3 ^ 0x3);
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n;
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
    
    public void a(final String a) {
        this.G = a;
    }
    
    public String b() {
        return this.H;
    }
    
    public String g() {
        return this.a;
    }
    
    public String a() {
        return this.l;
    }
    
    public void k(final BufferedImage a) {
        this.B = a;
    }
    
    public i k() {
        return this.J;
    }
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x1;
        final int n2 = 0x3 ^ 0x5;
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
    
    public void k(final I a) {
        this.A = a;
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 4;
        final int n2 = 1;
        final int n3 = n ^ n2 << n2;
        final int n4 = 1 << 3 ^ 0x5;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c = (char)n4;
        final int n6 = n3;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n5;
            final char char1 = a.charAt(n7);
            --n5;
            array3[n7] = (char)(char1 ^ n6);
            if (n5 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n5--;
            array4[n8] = (char)(a.charAt(n8) ^ c);
            i = n5;
        }
        return new String(array2);
    }
    
    public boolean k() {
        return this.B != null;
    }
    
    public String k() {
        return this.k;
    }
    
    public I k() {
        return this.A;
    }
    
    public BufferedImage k() {
        return this.B;
    }
    
    public void k(final String a) {
        this.a = a;
    }
}
