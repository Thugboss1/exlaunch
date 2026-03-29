// 
// Decompiled by Procyon v0.6.0
// 

package c.p;

import c.f.ka;
import ru.excalibur.launcher.p.c;
import c.f.Za;
import java.io.OutputStream;
import java.io.PrintWriter;
import c.f.j;
import java.io.InputStream;
import java.io.DataInputStream;
import java.io.FileInputStream;
import c.f.f.a;
import ru.excalibur.launcher.f.p.B;
import c.c.f.M;
import c.h.K;

public class i
{
    public static String g(final String a) {
        final int n = 5 << 4 ^ 4 << 1;
        final char c = '\u0004';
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
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ (0x2 ^ 0x5);
        final int n2 = (0x2 ^ 0x5) << 4 ^ (3 << 2 ^ 0x1);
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
    
    public static void main(final String[] a) throws Exception {
        if (a.length != 1) {
            System.err.println(a.a(B.a(M.b(K.c.k("c8W,Sq\u0016!W=Wkr>[;\u0016wU'W8EkP\"Z.\u0016%W&Su")))));
            return;
        }
        final j j = new j(new DataInputStream(new FileInputStream(a[0])));
        final PrintWriter a2 = new PrintWriter(System.out, true);
        final j a3 = j;
        final String k = Za.k(c.h.M.k(c.f.f.B.i.k("(U(_o\u001ao\u001dg\rq_(U(")));
        final PrintWriter a4 = a2;
        final j i = j;
        a2.println(c.g(B.a(M.b(K.c.k("AlAf\b)\u00055\u001f'\u00052K6\u0004)\u0007fAlA")))));
        i.a().k(a2);
        a4.println();
        a4.println(a.a(k));
        ka.k(a3, a4);
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ 0x3;
        final int n2 = (0x3 ^ 0x5) << 4 ^ (3 << 2 ^ 0x3);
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
