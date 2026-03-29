// 
// Decompiled by Procyon v0.6.0
// 

package c.p.c;

import java.io.PrintStream;
import c.q;
import c.k.i;
import c.p.L;
import c.f.La;
import c.h.f;
import c.f.c;
import c.y;

public class b
{
    private static /* synthetic */ void k(final g[] a, final int a) throws Exception {
        final A a2 = new A();
        final y k = y.k();
        final int i = 0;
        a2.k(k);
        int n = i;
        int n2 = a;
        while (i < n2) {
            final c.f b = k.b(a[n].A);
            if (a[n].H != null || a[n].l != null) {
                String h;
                g[] array;
                int n3;
                if (a[n].H == null) {
                    h = "c.p.c.l";
                    array = a;
                    n3 = n;
                }
                else {
                    array = a;
                    h = a[n].H;
                    n3 = n;
                }
                String l;
                A a3;
                c.f a4;
                y y;
                String a5;
                if (array[n3].l == null) {
                    l = "c.p.c.B";
                    a3 = a2;
                    a4 = b;
                    y = k;
                    a5 = h;
                }
                else {
                    l = a[n].l;
                    a3 = a2;
                    a4 = b;
                    y = k;
                    a5 = h;
                }
                if (!a3.a(a4, y.b(a5), k.b(l))) {
                    System.err.println(new StringBuilder().insert(0, La.k(ru.excalibur.launcher.p.f.c.g(f.k(c.g("\u001c\b9\u0007\"\u0007,Sk"))))).append(b.k()).append(f.g(q.k(c.k.i.a(L.a("!Jr\u0003sFgOd@uJwF/\u0003!ju\u0003vBr\u0003oLu\u0003bK`MfFe\r"))))).toString());
                }
                System.err.println(new StringBuilder().insert(0, b.k()).append(La.k(ru.excalibur.launcher.p.f.c.g(f.k(c.g("Sk"))))).append(h).append(f.g(q.k(c.k.i.a(L.a("-\u0003"))))).append(l).toString());
            }
            else {
                System.err.println(new StringBuilder().insert(0, b.k()).append(La.k(ru.excalibur.launcher.p.f.c.g(f.k(c.g("Sk\u0007$\u001dk\u001b.\u000f'\f(\u001d\"\u001f."))))).toString());
            }
            ++n;
            n2 = a;
        }
        int n4;
        int j = n4 = 0;
        int n5 = a;
        while (j < n5) {
            final A a6 = a2;
            final y a7 = k;
            a6.k(a7, a[n4].A);
            a7.b(a[n4++].A).C();
            j = n4;
            n5 = a;
        }
    }
    
    public static void main(final String[] a) throws Exception {
        if (a.length == 0) {
            k(System.err);
            return;
        }
        final g[] array = new g[a.length];
        final int k;
        if ((k = k(a, array)) < 1) {
            System.err.println(f.g(q.k(i.a(L.a("cBe\u0003qBsBlFuFs\r")))));
            return;
        }
        k(array, k);
    }
    
    private static /* synthetic */ void k(final PrintStream a) {
        final String g = ru.excalibur.launcher.p.f.c.g(f.k(c.g("&V&V&V&V&V&V.Je\u001ag\u0005uH&-+\u001b&Jk\u0013r\u0017i\u0014l\u0013e\u00028+&-+\u0015&Je\u001ag\u0005uVk\u0013r\u0017i\u0014l\u0013e\u00028+/]")));
        a.println(La.k(q.k(i.a(L.a(";m\u000fy\u000b$Nt\u000fh\u000f>\u0004\u007f\u0018\u007f\u001dm\u0007m\u001a0\u001aq\u0001r\u001d0\u001c{\br\u000b}\u001a0-q\u0003n\u0007r\u000bl")))));
        a.println(f.g(g));
    }
    
    public static String b(final String a) {
        final int n = 1 << 3 ^ 0x4;
        final int n2 = (0x2 ^ 0x5) << 3 ^ (0x2 ^ 0x5);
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
    
    public static String g(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (3 << 2 ^ 0x1);
        final int n3 = 4 << 3 ^ 0x3;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n2;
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
        final int n = 1 << 3 ^ 0x5;
        final int n2 = 0x3 ^ 0x5;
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
    
    private static /* synthetic */ int k(final String[] a, final g[] a) {
        int n = -1;
        int n2;
        int i = n2 = 0;
        String[] array = a;
        while (i < array.length) {
            final String a2;
            if ((a2 = a[n2]).equals(La.k(ru.excalibur.launcher.p.f.c.g(f.k(c.g("D&")))))) {
                if (n < 0 || n2 + 1 > a.length) {
                    return -1;
                }
                a[n].H = a[++n2];
            }
            else if (a2.equals(f.g(q.k(c.k.i.a(L.a(",@")))))) {
                if (n < 0 || n2 + 1 > a.length) {
                    return -1;
                }
                a[n].l = a[++n2];
            }
            else {
                if (a2.charAt(0) == '-') {
                    return -1;
                }
                ++n;
                final g g = new g();
                final String l = null;
                final g g2 = g;
                final String h = null;
                g.A = a2;
                g2.H = h;
                g2.l = l;
                a[n] = g;
            }
            i = ++n2;
            array = a;
        }
        return n + 1;
    }
    
    public static String k(final String a) {
        final int n = 4 << 3 ^ 0x4;
        final int n2 = 5 << 3 ^ (0x3 ^ 0x5);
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
