// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import c.f.Za;
import java.io.IOException;
import c.f.la;
import java.io.OutputStream;

public class M
{
    protected OutputStream A;
    private la H;
    
    public void g(final String a) throws IOException {
        this.a(this.H.a(a));
    }
    
    protected void I(final int a) throws IOException {
        final byte[] a2 = new byte[2];
        Za.a(a, a2, 0);
        this.A.write(a2);
    }
    
    public void k(final byte a) throws IOException {
        this.g(66, this.H.k((int)a));
    }
    
    public M(final OutputStream a, final la a) {
        this.A = a;
        this.H = a;
    }
    
    public void k(final boolean a) throws IOException {
        this.g(90, this.H.k((int)(a ? 1 : 0)));
    }
    
    public void k(final double a) throws IOException {
        this.g(68, this.H.k(a));
    }
    
    public void k(final float a) throws IOException {
        this.g(70, this.H.k(a));
    }
    
    public void g(final int a, final int a) throws IOException {
        this.A.write(a);
        this.I(a);
    }
    
    public void l(final int a) throws IOException {
        this.g(73, this.H.k(a));
    }
    
    public static String g(final String a) {
        final int n = 5 << 3 ^ (0x3 ^ 0x5);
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
    
    public static String a(final String a) {
        final int n = 5 << 3 ^ (0x3 ^ 0x5);
        final int n2 = (0x2 ^ 0x5) << 3 ^ 0x2;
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
    
    public void k(final short a) throws IOException {
        this.g(83, this.H.k((int)a));
    }
    
    public la k() {
        return this.H;
    }
    
    public void k(final String a, final int a) throws IOException {
        this.k(this.H.a(a), a);
    }
    
    public void C(final int a) throws IOException {
        this.A.write(a);
    }
    
    public void a(final int a, final int a) throws IOException {
        this.A.write(101);
        this.I(a);
        this.I(a);
    }
    
    public void a(final String a) throws IOException {
        this.g(115, this.H.a(a));
    }
    
    public void k(final char a) throws IOException {
        this.g(67, this.H.k((int)a));
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = 3;
        final int n3 = n2 << n2 ^ 0x5;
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
    
    public void k(final int a, final int a) throws IOException {
        this.I(a);
        this.I(a);
    }
    
    public void k(final String a) throws IOException {
        this.b(this.H.a(a));
    }
    
    public void k(final String a, final String a) throws IOException {
        this.a(this.H.a(a), this.H.a(a));
    }
    
    public void b(final int a) throws IOException {
        this.I(a);
    }
    
    public void g(final int a) throws IOException {
        this.A.write(91);
        this.I(a);
    }
    
    public void a(final int a) throws IOException {
        this.A.write(99);
        this.I(a);
    }
    
    public void k(final long a) throws IOException {
        this.g(74, this.H.k(a));
    }
    
    public void a() throws IOException {
        this.A.write(64);
    }
    
    public void k() throws IOException {
        this.A.close();
    }
    
    public void k(final int a) throws IOException {
        this.I(a);
    }
}
