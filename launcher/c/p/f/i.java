// 
// Decompiled by Procyon v0.6.0
// 

package c.p.f;

import c.k.L;
import c.a.H;
import ru.excalibur.launcher.j.B;
import c.f.c.M;
import c.n;
import c.g;
import ru.excalibur.launcher.d.K;
import c.c.f.f;

public class i extends Exception
{
    public i(final String a) {
        super(a + n.b(g.b(K.k(f.g("Tu\u0007<\u001as\u0000<\u0011d\u0004s\u0006h\u0011x")))));
    }
    
    public static String a(final String a) {
        final int n = 4 << 3 ^ 0x5;
        final char c = '\u0005';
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
            final char c3 = (char)(a.charAt(n4) ^ n3);
            --n2;
            array3[n4] = c3;
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n2;
            final char char1 = a.charAt(n5);
            final char c4 = c2;
            --n2;
            array4[n5] = (char)(char1 ^ c4);
            i = n2;
        }
        return new String(array2);
    }
    
    public i(final String a, final Exception a) {
        super(a + L.k(H.a(B.b(M.a("bl'm#{1kba$.")))) + a.toString());
    }
    
    public static String k(final String a) {
        final int n = 5 << 4 ^ 5 << 1;
        final int n2 = 5 << 4 ^ (3 << 2 ^ 0x1);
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
}
