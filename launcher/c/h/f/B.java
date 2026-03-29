// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.h.M;
import java.io.Serializable;

public abstract class B implements Serializable
{
    public static String g(final String a) {
        final int n = 5 << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x3);
        final int n4 = 4;
        final int n5 = n4 << n4 ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final int n7 = n5;
        final int n8 = n3;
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
    
    public abstract void k(final L p0) throws M;
    
    @Override
    public String toString() {
        final StringBuffer sb;
        (sb = new StringBuffer()).append('<');
        sb.append(this.k());
        final StringBuffer sb2 = sb;
        sb2.append('>');
        return sb2.toString();
    }
    
    protected String k() {
        final String name = this.getClass().getName();
        return name.substring(name.lastIndexOf(46) + 1);
    }
    
    public B a() {
        return null;
    }
    
    public static String a(final String a) {
        final int n = 4 << 3;
        final int n2 = (0x3 ^ 0x5) << 3 ^ (0x3 ^ 0x5);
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
    
    public B k() {
        return null;
    }
    
    public static String k(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 0x5;
        final int n2 = 4;
        final int n3 = n2 << n2;
        final int n4 = 1;
        final int n5 = n3 ^ n4 << n4;
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final char c = (char)n5;
        final int n7 = n;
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
    
    public void a(final B a) {
    }
    
    public void k(final B a) {
    }
}
