// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.List;
import c.La;
import c.p.h.L;
import c.c.f.f;
import c.f.f.B;
import c.f.h.J;
import c.p.c.l;
import c.g;
import java.io.OutputStream;
import java.io.PrintWriter;

public class ka
{
    public static void k(final j a) {
        k(a, new PrintWriter(System.out, true));
    }
    
    public static void k(final j a, final PrintWriter a) {
        final int l = Sa.l(a.g() & 0xFFFFFFDF);
        a.println(J.g(c.p.c.l.a(g.k(dC.u.k("\u0018\b\u001f\u0006\u0007SU")))) + a.D + L.a(f.k(B.b.k(J.b("\u0001+@bCd_1\r")))) + a.J + J.g(c.p.c.l.a(g.k(dC.u.k("I\u0018\u0006\u0011\u0000\u0013\u0000\u0010\u001b\u0006SU")))) + Integer.toHexString(a.g()));
        a.println(La.k(l) + L.a(f.k(B.b.k(J.b("\rhAj^x\r")))) + a.g() + J.g(c.p.c.l.a(g.k(dC.u.k("U\f\r\u001d\u0010\u0007\u0011\u001aU")))) + a.a());
        final String[] k;
        if ((k = a.k()) != null && k.length > 0) {
            final int i = 1;
            final String[] array = k;
            final int n = 0;
            a.print(L.a(f.k(B.b.k(J.b("\r+\r+Df]gHfHeYx\r")))));
            a.print(array[n]);
            int n2 = i;
            String[] array2 = k;
            while (i < array2.length) {
                a.print(J.g(c.p.c.l.a(g.k(dC.u.k("EU")))) + k[n2++]);
                array2 = k;
            }
            a.println();
        }
        a.println();
        final List a2;
        final int size = (a2 = a.a()).size();
        int n3;
        int j = n3 = 0;
        int n4 = size;
        while (j < n4) {
            final K m;
            final StringBuilder append = new StringBuilder().append(La.k(Sa.l((m = a2.get(n3)).k()))).append(L.a(f.k(B.b.k(J.b("\r")))));
            final K k2 = m;
            final StringBuilder append2 = append.append(k2.k()).append(J.g(c.p.c.l.a(g.k(dC.u.k("|")))));
            ++n3;
            a.println(append2.append(m.a()).toString());
            k(k2.k(), a, 'f');
            j = n3;
            n4 = size;
        }
        a.println();
        final List k3;
        final int size2 = (k3 = a.k()).size();
        int n6;
        int n5 = n6 = 0;
        int n7 = size2;
        while (n5 < n7) {
            final U u2;
            final U u = u2 = k3.get(n6);
            final StringBuilder append3 = new StringBuilder().append(La.k(Sa.l(u.k()))).append(L.a(f.k(B.b.k(J.b("\r"))))).append(u2.k()).append(J.g(c.p.c.l.a(g.k(dC.u.k("|")))));
            final String a3 = u2.a();
            ++n6;
            a.println(append3.append(a3).toString());
            k(u.k(), a, 'm');
            a.println();
            n5 = n6;
            n7 = size2;
        }
        a.println();
        k(a.g(), a, 'c');
    }
    
    public static String a(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (3 << 2 ^ 0x3);
        final int n3 = 5 << 4 ^ 5 << 1;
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
    
    static void k(final List a, final PrintWriter a, final char a) {
        if (a == null) {
            return;
        }
        final int size = a.size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final c c;
            if ((c = a.get(n)) instanceof ca) {
                final ca ca = (ca)c;
                final String a2 = l.a(g.k(J.b("i\u0006:\u00010E4\u0011!\u0017<\u0007 \u00110E0\u000b1[")));
                final ca ca2 = ca;
                final String k = f.k(B.b.k(dC.u.k("\u000b^XYR\u001dVICO^_BIR\u001dUXPTY\u0003")));
                a.println(L.a(l.a(g.k(J.b("V\u000fC\t^\u0019B\u000fRA\u0017")))) + c.k() + J.g(f.k(B.b.k(dC.u.k("#O")))) + ((ca)c).getClass().getName());
                a.println(L.a(l.a(g.k(J.b("\u0016V\u0003\u0017\bC\u001aT\u0010\u0017")))) + ca.a() + J.g(f.k(B.b.k(dC.u.k("C9\u0002x\u00179\u0003v\fx\u0003jO")))) + ca.b() + L.a(l.a(g.k(J.b("W\u0017")))) + ca.k().k() + J.g(f.k(B.b.k(dC.u.k("Oz\u000em\fqO{\u0003v\fr\u001c")))));
                a.println(L.a(k));
                k(ca2.k(), a, a);
                a.println(J.g(a2));
            }
            else if (c instanceof Oa) {
                a.println(L.a(l.a(g.k(J.b("V\u0015Y\u0015X\u000fV\u000f^\u0014YA\u0017")))) + c.toString());
            }
            else if (c instanceof Oc) {
                a.println(J.g(f.k(B.b.k(dC.u.k("i\u000ek\u000et\nm\nkOx\u0001w\u0001v\u001bx\u001bp\u0000w\u001c#O")))) + c.toString());
            }
            else {
                final boolean b = c instanceof A;
                final ca ca3 = (ca)c;
                if (b) {
                    a.println(L.a(l.a(g.k(J.b("\u000b\bC\u001aT\u0010\u0017\u0016V\u000b\u0017\u000fV\u0019[\u001e\u0017\u0019R\u001c^\u0015\t")))));
                    A.Ia.k((A)ca3, a);
                    a.println(J.g(f.k(B.b.k(dC.u.k("Sj\u001bx\frOt\u000eiOm\u000e{\u0003|O|\u0001}Q")))));
                }
                else {
                    final boolean b2 = ca3 instanceof Yc;
                    final ca ca4 = (ca)c;
                    if (b2) {
                        a.println(L.a(l.a(g.k(J.b("\u000b\bC\u001aT\u0010\u0017\u0016V\u000b\u0017\u0019R\u001c^\u0015\t")))));
                        ((Yc)ca4).k(a);
                        a.println(J.g(f.k(B.b.k(dC.u.k("Sj\u001bx\frOt\u000eiO|\u0001}Q")))));
                    }
                    else if (ca4 instanceof dC) {
                        final String a3 = ((dC)c).a();
                        a.println(L.a(l.a(g.k(J.b("D\u0012P\u0015V\u000fB\tRA\u0017")))) + a3);
                        try {
                            String s;
                            PrintWriter printWriter;
                            if (a == 'c') {
                                s = dC.k(a3).toString();
                                printWriter = a;
                            }
                            else if (a == 'm') {
                                s = dC.a(a3).toString();
                                printWriter = a;
                            }
                            else {
                                s = dC.k(a3).toString();
                                printWriter = a;
                            }
                            printWriter.println(new StringBuilder().insert(0, J.g(f.k(B.b.k(dC.u.k("O9O9O9O9O9O"))))).append(s).toString());
                        }
                        catch (final c.f.La la) {
                            a.println(L.a(l.a(g.k(J.b("\u0017[\u0017[\u0017[\u0017[\u0017[\u0017\bN\u0015C\u001aO[R\tE\u0014E")))));
                        }
                    }
                    else {
                        a.println(new StringBuilder().insert(0, J.g(f.k(B.b.k(dC.u.k("\u000em\u001bk\u0006{\u001am\n#O"))))).append(c.k()).append(L.a(l.a(g.k(J.b("[\u001f"))))).append(c.k().length).append(J.g(f.k(B.b.k(dC.u.k("9\r`\u001b|F#O"))))).append(((dC)c).getClass().getName()).toString());
                    }
                }
            }
            i = ++n;
            n2 = size;
        }
    }
    
    public static String k(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x2;
        final int n3 = 5 << 4;
        final int n4 = 2;
        final int n5 = n3 ^ (n4 << n4 ^ 0x3);
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final int n7 = n5;
        final int n8 = n2;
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
}
