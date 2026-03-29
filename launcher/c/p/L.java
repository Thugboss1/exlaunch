// 
// Decompiled by Procyon v0.6.0
// 

package c.p;

import c.f;
import c.f.h.J;
import ru.excalibur.launcher.d.I;
import c.f.Sa;
import c.f.S;
import c.y;
import ru.excalibur.launcher.k.a;
import c.f.f.B;
import c.f.aa;
import c.h.D;

public class L
{
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 4 << 1;
        final int n2 = 5 << 4 ^ 3 << 1;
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
    
    public static void main(final String[] a) throws Exception {
        if (a.length != 1) {
            System.err.println(a.b(B.k(aa.a(D.a("-5\u0019!\u001d|X,\u00190\u0019f\u0012'\u000e'\u000b5\u00115\fh\f)\u0017*\u000bh\u001e4\u0019+\u001d\"\r+\bfD \r*\u0014?U7\r'\u0014/\u001e/\u001d\"X%\u0014'\u000b5X(\u0019+\u001dx")))));
            return;
        }
        final f b = y.k().b(a[0]);
        System.out.println(new StringBuilder().insert(0, I.a(ru.excalibur.launcher.f.p.a.k(Sa.k(S.Ra.k("H;o$kiJ<c9.&hi"))))).append(b.k()).append(a.b(B.k(aa.a(D.a("|"))))).toString());
        J.k(b, System.out);
    }
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x3;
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
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x1);
        final int length = a.length();
        final char[] array = new char[length];
        final char c = '\u0001';
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c2 = c;
        final int n5 = n3;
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
            array4[n7] = (char)(a.charAt(n7) ^ c2);
            i = n4;
        }
        return new String(array2);
    }
}
