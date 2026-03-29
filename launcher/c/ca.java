// 
// Decompiled by Procyon v0.6.0
// 

package c;

import ru.excalibur.launcher.k.L;
import c.f.Ja;
import c.a.H;
import ru.excalibur.launcher.k.a;

public class ca extends Exception
{
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 0x5;
        final int n2 = 4 << 3 ^ 0x5;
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
    
    public ca(final String a, final Exception a) {
        super(a + L.a(Ja.g(H.k(a.k("<iyh}~on<dz+")))) + a.toString());
    }
    
    public ca(final String a) {
        super(a);
    }
    
    public static String k(final String a) {
        final int n = 5 << 3 ^ 0x3;
        final char c = '\u0002';
        final int length = a.length();
        final char[] array = new char[length];
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final char c2 = c;
        final int n3 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n4 = n2;
            final char char1 = a.charAt(n4);
            --n2;
            array3[n4] = (char)(char1 ^ n3);
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n2--;
            array4[n5] = (char)(a.charAt(n5) ^ c2);
            i = n2;
        }
        return new String(array2);
    }
}
