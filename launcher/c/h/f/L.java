// 
// Decompiled by Procyon v0.6.0
// 

package c.h.f;

import c.h.M;

public class L
{
    public void k(final E a) throws M {
    }
    
    public static String g(final String a) {
        final int n = 0x3 ^ 0x5;
        final int n2 = 1 << 3;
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
        final int n = 1 << 3;
        final int n2 = (0x3 ^ 0x5) << 3 ^ 0x1;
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
    
    public void k(final c.h.f.M a) throws M {
    }
    
    public void k(final b a) throws M {
    }
    
    public void k(final J a) throws M {
    }
    
    public void k(final G a) throws M {
    }
    
    public void k(final d a) throws M {
    }
    
    public void k(final a a) throws M {
    }
    
    public void k(final f a) throws M {
    }
    
    public void k(final l a) throws M {
    }
    
    public void k(final D a) throws M {
    }
    
    public void k(final I a) throws M {
    }
    
    public void k(final m a) throws M {
    }
    
    public void k(final A a) throws M {
    }
    
    public void k(final C a) throws M {
    }
    
    public void k(final H a) throws M {
    }
    
    public void k(final j a) throws M {
    }
    
    public void k(final K a) throws M {
    }
    
    public void k(final g a) throws M {
    }
    
    public void k(final c a) throws M {
    }
    
    public void k(final h a) throws M {
    }
    
    public static String k(final String a) {
        final int n = 5 << 4 ^ 0x1;
        final int n2 = 4 << 3 ^ 0x2;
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
    
    public void k(final i a) throws M {
    }
    
    public void k(final F a) throws M {
    }
}
