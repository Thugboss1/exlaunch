// 
// Decompiled by Procyon v0.6.0
// 

package c;

import c.f.aa;
import java.util.HashMap;

public class n extends HashMap
{
    private n H;
    
    @Override
    public Object get(final Object a) {
        final Object value;
        if ((value = super.get(a)) == null && this.H != null) {
            return this.H.get(a);
        }
        return value;
    }
    
    public static String C(final String a) {
        return aa.g(a);
    }
    
    public static String b(final String a) {
        final int n = 1 << 3 ^ 0x4;
        final int n2 = (0x2 ^ 0x5) << 4 ^ 0x1;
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
    
    public void a(String a, final String a) {
        if (a == a) {
            return;
        }
        a = k(a);
        final String s;
        if ((s = (String)this.get(a)) == null || !s.equals(a)) {
            super.put(a, k(a));
        }
    }
    
    public void k(String a) {
        final String k;
        a = (k = k(a));
        super.put(k, k);
    }
    
    public n() {
        final n h = null;
        this.H = h;
    }
    
    protected final void k(final Object a, final Object a) {
        super.put(a, a);
    }
    
    public static String g(final String a) {
        final int n = 3;
        final int n2 = n << n ^ (0x3 ^ 0x5);
        final int n3 = 3;
        final int n4 = n3 << n3 ^ (0x2 ^ 0x5);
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
    
    public static String a(final String a) {
        final int n = 2 << 3;
        final int n2 = (0x2 ^ 0x5) << 4 ^ 3 << 1;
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
    
    public static String k(final String a) {
        return aa.C(a);
    }
    
    public void k(String a, final String a) {
        if (a == a) {
            return;
        }
        a = k(a);
        if (this.get(a) == null) {
            super.put(a, k(a));
        }
    }
    
    n(final n a) {
        this.H = a;
    }
    
    public void k(final f a) {
        this.k(a.k());
    }
    
    public void k(final f a, final f a) {
        this.a(a.k(), a.k());
    }
}
