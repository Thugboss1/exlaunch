// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d;

import ru.excalibur.launcher.d.c.L;
import ru.excalibur.launcher.d.f.M;

public abstract class g
{
    private K G;
    private final String J;
    private ru.excalibur.launcher.p.c.g l;
    private G A;
    private M H;
    
    public void k(final ru.excalibur.launcher.p.c.g a) {
        this.l = a;
    }
    
    public M k() {
        if (this.H == null) {
            this.H = M.k(this);
        }
        return this.H;
    }
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 0x3;
        final int n2 = 4;
        final int n3 = n2 << n2 ^ (3 << 2 ^ 0x3);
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
    
    public boolean g() {
        return this.k() != null;
    }
    
    public abstract I k();
    
    public g(final String a, final G a) {
        this.A = new G();
        this.J = a;
        this.A = a;
    }
    
    public abstract L k();
    
    public boolean a() {
        return this.k() != null;
    }
    
    public String k() {
        return this.J;
    }
    
    public boolean k() {
        return this.l != null;
    }
    
    public G k() {
        return this.A;
    }
    
    public K k() {
        return this.G;
    }
    
    public void k(final K a, final boolean a) {
        this.G = a;
    }
    
    public static String k(final String a) {
        final int n = 5 << 4 ^ (3 << 2 ^ 0x1);
        final int n2 = 4;
        final int n3 = n2 << n2 ^ (0x3 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n;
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
    
    public ru.excalibur.launcher.p.c.g k() {
        return this.l;
    }
    
    public abstract ru.excalibur.launcher.h.G k();
}
