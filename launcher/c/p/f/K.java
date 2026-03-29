// 
// Decompiled by Procyon v0.6.0
// 

package c.p.f;

import c.p.h.B;
import ru.excalibur.launcher.p.i;
import c.f.dC;

public class K
{
    private J A;
    private int H;
    
    public static Object a(final Object[] a, final int a) throws l {
        throw new l(B.k(i.g(dC.Da.k(ru.excalibur.launcher.d.K.g("\u000e_\u0003P\u0002JM]\fR\u0001\u001e\f\u001e\u001eJ\fJ\u0004]MS\bJ\u0005Q\t\u0010")))));
    }
    
    public Object k(final Object[] a, final int a) {
        return this.A.k(this.H, a, a);
    }
    
    public static String g(final String a) {
        final int n = 5 << 3 ^ 0x1;
        final int n2 = 4;
        final int n3 = n2 << n2 ^ 2 << 1;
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
    
    public static String a(final String a) {
        final char c = '\u0003';
        final int n = 5 << 3 ^ (0x3 ^ 0x5);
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
    
    public static String k(final String a) {
        final int n = 5 << 4 ^ (0x2 ^ 0x5);
        final int n2 = 1 << 3 ^ 0x3;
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
}
