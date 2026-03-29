// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d;

public class G
{
    private String J;
    private String l;
    private String A;
    private String H;
    
    public static String b(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (0x2 ^ 0x5);
        final int n3 = 4;
        final int n4 = n3 << n3 ^ 4 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c = (char)n4;
        final int n6 = n2;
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
    
    public void b(final String a) {
        this.A = a;
    }
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 2 << 1;
        final int n2 = (0x2 ^ 0x5) << 4 ^ 5 << 1;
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
    
    public void g(final String a) {
        this.H = a;
    }
    
    public String b() {
        return this.l;
    }
    
    public String g() {
        return this.A;
    }
    
    public static String a(final String a) {
        final char c = '\u0002';
        final int n = (c ^ '\u0005') << 4 ^ 4 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final int n3 = n;
        final char c2 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n4 = n2;
            final char c3 = (char)(a.charAt(n4) ^ c2);
            --n2;
            array3[n4] = c3;
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n2;
            final char char1 = a.charAt(n5);
            final char c4 = (char)n3;
            --n2;
            array4[n5] = (char)(char1 ^ c4);
            i = n2;
        }
        return new String(array2);
    }
    
    public void a(final String a) {
        this.J = a;
    }
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n;
        final int n3 = 1;
        final int n4 = n2 ^ n3 << n3;
        final int n5 = (0x3 ^ 0x5) << 4 ^ 0x1;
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
    
    public boolean k() {
        return this.H != null;
    }
    
    public String a() {
        return this.J;
    }
    
    public void k(final String a) {
        this.l = a;
    }
    
    public String k() {
        return this.H;
    }
}
