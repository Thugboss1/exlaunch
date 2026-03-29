// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import c.ba;
import c.ca;
import c.y;
import c.p.c.J;
import c.f.c.D;
import ru.excalibur.launcher.p.f.c;
import c.c.f.f;
import c.M;

public class aa
{
    public static String d(final String a) {
        return a.substring(0, a.indexOf(41) + 1);
    }
    
    public static int b(final String a) {
        int n = 0;
        String s = a;
        int n2 = n;
        while (s.charAt(n2) == '[') {
            ++n;
            s = a;
            n2 = n;
        }
        return n;
    }
    
    public static String G(final String a) {
        if (a.equals(c.a(f.k(dC.Ga.k(M.k("ogpl")))))) {
            return J.g(D.k(La.g(Yc.m.k("/"))));
        }
        if (a.equals(c.a(f.k(dC.Ga.k(M.k("aw|")))))) {
            return J.g(D.k(La.g(Yc.m.k("0"))));
        }
        if (a.equals(c.a(f.k(dC.Ga.k(M.k("{qmm")))))) {
            return J.g(D.k(La.g(Yc.m.k(";"))));
        }
        if (a.equals(c.a(f.k(dC.Ga.k(M.k("ugwo")))))) {
            return "J";
        }
        if (a.equals(J.g(D.k(La.g(Yc.m.k("D\u0016U\u001bL\u001c")))))) {
            return c.a(f.k(dC.Ga.k(M.k("L"))));
        }
        if (a.equals(J.g(D.k(La.g(Yc.m.k("\u001fL\u0016A\r")))))) {
            return c.a(f.k(dC.Ga.k(M.k("N"))));
        }
        if (a.equals(J.g(D.k(La.g(Yc.m.k("C\u0011A\u000b")))))) {
            return c.a(f.k(dC.Ga.k(M.k("K"))));
        }
        if (a.equals(J.g(D.k(La.g(Yc.m.k("\nH\u0016R\r")))))) {
            return c.a(f.k(dC.Ga.k(M.k("["))));
        }
        if (a.equals(J.g(D.k(La.g(Yc.m.k("\u001bO\u0016L\u001cA\u0017")))))) {
            return c.a(f.k(dC.Ga.k(M.k("R"))));
        }
        return new StringBuilder().insert(0, J.g(D.k(La.g(Yc.m.k("5"))))).append(C(a)).append(c.a(f.k(dC.Ga.k(M.k("3"))))).toString();
    }
    
    private static /* synthetic */ int k(final y a, String a, final int a, final c.f[] a, final int a) throws ca {
        int n = 0;
        char a2;
        char c = a2 = a.charAt(a);
        while (c == '[') {
            ++n;
            c = (a2 = a.charAt(++a));
        }
        int index;
        String a3;
        int n2;
        if (a2 == 'L') {
            index = a.indexOf(59, ++a);
            a3 = a.substring(a, index++).replace('/', '.');
            n2 = n;
        }
        else {
            final c.f k;
            if ((k = k(a2)) == null) {
                return -1;
            }
            index = a + 1;
            if (n == 0) {
                final int n3 = index;
                a[a] = k;
                return n3;
            }
            a3 = k.k();
            n2 = n;
        }
        if (n2 > 0) {
            final StringBuffer sb = new StringBuffer(a3);
            int n4 = n;
            while (true) {
                --n;
                if (n4 <= 0) {
                    break;
                }
                n4 = n;
                sb.append(J.g(D.k(La.g(Yc.m.k("{$")))));
            }
            a3 = sb.toString();
        }
        a[a] = a.b(a3);
        return index;
    }
    
    public static String g(final String a, final String a) {
        final int index;
        if ((index = a.indexOf(41)) < 0) {
            return a;
        }
        final StringBuffer sb;
        (sb = new StringBuffer()).append(a.substring(0, index + 1));
        sb.append('L');
        final StringBuffer sb2 = sb;
        sb2.append(a.replace('.', '/'));
        sb.append(';');
        return sb2.toString();
    }
    
    public static String k(final String a, final String a, final String a) {
        if (a.indexOf(a) < 0) {
            return a;
        }
        final StringBuffer sb = new StringBuffer();
        int n = 0;
        int n2 = 0;
    Label_0194:
        while (true) {
            int index;
            do {
                String s = a;
            Block_7_Outer:
                while ((index = s.indexOf(76, n2)) >= 0) {
                    if (a.startsWith(a, index + 1) && a.charAt(index + a.length() + 1) == ';') {
                        final StringBuffer sb2 = sb;
                        s = a;
                        sb2.append(a.substring(n, index));
                        sb.append('L');
                        sb.append(a);
                        sb.append(';');
                        n2 = (n = index + a.length() + 2);
                        continue Block_7_Outer;
                    }
                    continue Label_0194;
                    while (true) {
                        final int length;
                        sb.append(a.substring(n, length));
                        return sb.toString();
                        Label_0199: {
                            length = a.length();
                        }
                        iftrue(Label_0225:)(n >= length);
                        continue;
                    }
                    final int n3;
                    iftrue(Label_0199:)(n3 != 0);
                    return a;
                    Label_0225: {
                        return sb.toString();
                    }
                }
                final int n3 = n;
                continue Label_0194;
            } while ((n2 = a.indexOf(59, index) + 1) >= 1);
            final int n3 = n;
            continue Label_0194;
        }
    }
    
    public static String a(final c.f a, final String a) {
        if (a.charAt(0) != '(') {
            return a;
        }
        return new StringBuilder().insert(0, c.a(f.k(La.g(M.k("N"))))).append(a(a)).append(a.substring(1)).toString();
    }
    
    public static String a(final c.f[] a) {
        return k(null, a);
    }
    
    public static String D(final String a) {
        final int n = 2 << 3;
        final int n2 = 1 << 3 ^ 0x3;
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
    
    public static String I(final String a) {
        int i = 0;
        int n = 0;
        char c2;
        char c = c2 = a.charAt(0);
        while (c == '[') {
            ++i;
            c = (c2 = a.charAt(++n));
        }
        String s;
        int n2 = 0;
        if (c2 == 'L') {
            final int index = a.indexOf(59, n++);
            s = a.substring(n, index).replace('/', '.');
            n2 = index;
        }
        else if (c2 == 'V') {
            s = ru.excalibur.launcher.p.f.c.a(f.k(dC.Ga.k(Yc.m.k("t,k'"))));
        }
        else if (c2 == 'I') {
            s = J.g(D.k(La.g(M.k("[UF"))));
        }
        else if (c2 == 'B') {
            s = ru.excalibur.launcher.p.f.c.a(f.k(dC.Ga.k(Yc.m.k("`:v&"))));
        }
        else if (c2 == 'J') {
            s = J.g(D.k(La.g(M.k("W]UU"))));
        }
        else if (c2 == 'D') {
            s = ru.excalibur.launcher.p.f.c.a(f.k(dC.Ga.k(Yc.m.k("f,w!n&"))));
        }
        else if (c2 == 'F') {
            s = J.g(D.k(La.g(M.k("TW]ZF"))));
        }
        else if (c2 == 'C') {
            s = ru.excalibur.launcher.p.f.c.a(f.k(dC.Ga.k(Yc.m.k("a+c1"))));
        }
        else if (c2 == 'S') {
            s = J.g(D.k(La.g(M.k("AS]IF"))));
        }
        else {
            if (c2 != 'Z') {
                throw new RuntimeException(new StringBuilder().insert(0, J.g(D.k(La.g(M.k("YS_\u0012_WHQI[KFT@\u0001\u0012"))))).append(a).toString());
            }
            s = ru.excalibur.launcher.p.f.c.a(f.k(dC.Ga.k(Yc.m.k("!m,n&c-"))));
        }
        if (n2 + 1 != a.length()) {
            throw new RuntimeException(new StringBuilder().insert(0, ru.excalibur.launcher.p.f.c.a(f.k(dC.Ga.k(Yc.m.k(".w/v*r/gcf&q p*r7m1q|8c"))))).append(a).toString());
        }
        if (i == 0) {
            return s;
        }
        final StringBuffer sb = new StringBuffer(s);
        do {
            final StringBuffer sb2 = sb;
            final String g = J.g(D.k(La.g(M.k("`o"))));
            --i;
            sb2.append(g);
        } while (i > 0);
        return sb.toString();
    }
    
    static c.f k(final char a) {
        c.f j = null;
        switch (a) {
            case 'Z': {
                return c.f.f;
            }
            case 'C': {
                return c.f.a;
            }
            case 'B': {
                final c.f a2 = c.f.A;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                return a2;
            }
            case 'S': {
                return c.f.H;
            }
            case 'I': {
                return c.f.h;
            }
            case 'J': {
                return c.f.k;
            }
            case 'F': {
                return c.f.l;
            }
            case 'D': {
                return c.f.G;
            }
            case 'V': {
                j = c.f.J;
                break;
            }
        }
        return j;
    }
    
    public static int g(final String a) {
        return -k(a, false);
    }
    
    public static c.f a(final String a, final y a) throws ca {
        final int index;
        if ((index = a.indexOf(41)) < 0) {
            return null;
        }
        final c.f[] a2 = { null };
        final int n = 0;
        k(a, a, index + 1, a2, 0);
        return a2[n];
    }
    
    private static /* synthetic */ void k(final StringBuffer a, final c.f a) {
        if (a.g()) {
            a.append('[');
            try {
                k(a, a.k());
                return;
            }
            catch (final ca ca) {
                a.append('L');
                final String k = a.k();
                final int n = 0;
                final String s = k;
                a.append(C(s.substring(n, s.length() - 2)));
                a.append(';');
                return;
            }
        }
        if (a.k()) {
            a.append(((ba)a).k());
            return;
        }
        a.append('L');
        a.append(a.k().replace('.', '/'));
        a.append(';');
    }
    
    public static String l(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 4 << 1;
        final int n3 = 3;
        final int n4 = n3 << n3 ^ 0x5;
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
    
    private static /* synthetic */ int k(final String a, final boolean a) {
        int n = 0;
        char c;
        boolean b2;
        if ((c = a.charAt(0)) == '(') {
            int n2 = 1;
            String s = a;
            int n3 = n2;
            char c2;
            while ((c2 = s.charAt(n3)) != ')') {
                boolean b = false;
                char c3 = c2;
                while (c3 == '[') {
                    ++n2;
                    b = true;
                    c3 = (c2 = a.charAt(n2));
                }
                if (c2 == 'L') {
                    if ((n2 = a.indexOf(59, n2) + 1) <= 0) {
                        throw new IndexOutOfBoundsException(J.g(D.k(La.g(Yc.m.k("B\u0018DYD\u001cS\u001aR\u0010P\rO\u000b")))));
                    }
                }
                else {
                    ++n2;
                }
                if (!b && (c2 == 'J' || c2 == 'D')) {
                    n -= 2;
                    s = a;
                    n3 = n2;
                }
                else {
                    --n;
                    s = a;
                    n3 = n2;
                }
            }
            c = a.charAt(n2 + 1);
            b2 = a;
        }
        else {
            b2 = a;
        }
        if (b2) {
            if (c == 'J' || c == 'D') {
                n += 2;
                return n;
            }
            if (c != 'V') {
                ++n;
            }
        }
        return n;
    }
    
    public static int a(final String a) {
        int n = 0;
        int n2 = 1;
        String s = a;
        int n3 = n2;
        char c;
        while ((c = s.charAt(n3)) != ')') {
            char c2 = c;
            while (c2 == '[') {
                c2 = (c = a.charAt(++n2));
            }
            if (c == 'L') {
                if ((n2 = a.indexOf(59, n2) + 1) <= 0) {
                    throw new IndexOutOfBoundsException(ru.excalibur.launcher.p.f.c.a(f.k(dC.Ga.k(M.k("{i}(}mjkkai|vz")))));
                }
            }
            else {
                ++n2;
            }
            ++n;
            s = a;
            n3 = n2;
        }
        return n;
    }
    
    public static String C(final String a) {
        return a.replace('.', '/');
    }
    
    public static String k(final String a, final int a) {
        return a.substring(a);
    }
    
    public static String b(final String a) {
        return Pa.k(a);
    }
    
    public static String g(final String a) {
        return a.replace('/', '.');
    }
    
    public static String k(final c.f[] a) {
        return k(c.f.J, a);
    }
    
    public static c.f k(final String a, final y a) throws ca {
        final c.f[] a2 = { null };
        final int n = 0;
        if (k(a, a, n, a2, n) >= 0) {
            return a2[0];
        }
        return a.b(a.replace('/', '.'));
    }
    
    public static String k(final c.f a, final String a) {
        final int index;
        if ((index = a.indexOf(41)) < 0) {
            return a;
        }
        final StringBuffer a2;
        (a2 = new StringBuffer()).append(a.substring(0, index));
        final StringBuffer sb = a2;
        final int n = index;
        k(a2, a);
        sb.append(a.substring(n));
        return sb.toString();
    }
    
    public static String k(final String a, final Map a) {
        if (a == null) {
            return a;
        }
        final StringBuffer sb = new StringBuffer();
        int n = 0;
        int n2 = 0;
        int n3 = 0;
    Label_0161:
        while (true) {
            String s = a;
            int index;
            while ((index = s.indexOf(76, n2)) >= 0) {
                final int index2;
                if ((index2 = a.indexOf(59, index)) < 0) {
                    n3 = n;
                    break Label_0161;
                }
                n2 = index2 + 1;
                final String s2;
                if ((s2 = a.get(a.substring(index + 1, index2))) == null) {
                    continue Label_0161;
                }
                final StringBuffer sb2 = sb;
                s = a;
                sb2.append(a.substring(n, index));
                sb.append('L');
                sb.append(s2);
                sb.append(';');
                n = n2;
            }
            n3 = n;
            break;
        }
        if (n3 == 0) {
            return a;
        }
        final int length = a.length();
        if (n < length) {
            sb.append(a.substring(n, length));
        }
        return sb.toString();
    }
    
    public static c.f[] k(final String a, final y a) throws ca {
        if (a.charAt(0) != '(') {
            return null;
        }
        final c.f[] a2 = new c.f[a(a)];
        int n = 0;
        int k = 1;
        while ((k = k(a, a, k, a2, n++)) > 0) {}
        return a2;
    }
    
    public static String a(final String a, final String a) {
        if (a.charAt(0) != '(') {
            return a;
        }
        return new StringBuilder().insert(0, J.g(D.k(dC.Ga.k(Yc.m.k("\u0014["))))).append(a.replace('.', '/')).append(';').append(a.substring(1)).toString();
    }
    
    public static boolean k(final String a, final String a) {
        if (a.charAt(0) != '(') {
            return false;
        }
        int n = 0;
        String s = a;
        int n2 = n;
        char char1;
        while ((char1 = s.charAt(n2)) == a.charAt(n)) {
            if (char1 == ')') {
                return true;
            }
            ++n;
            s = a;
            n2 = n;
        }
        return false;
    }
    
    public static String a(final c.f a) {
        final StringBuffer a2 = new StringBuffer();
        k(a2, a);
        return a2.toString();
    }
    
    public static int k(final String a) {
        return k(a, true);
    }
    
    public static String k(final String a, final String a) {
        final int index;
        if ((index = a.indexOf(41)) < 0) {
            return a;
        }
        final StringBuffer sb;
        (sb = new StringBuffer()).append(a.substring(0, index));
        sb.append('L');
        final StringBuffer sb2 = sb;
        sb2.append(a.replace('.', '/'));
        sb.append(';');
        sb.append(a.substring(index));
        return sb2.toString();
    }
    
    public static String k(final c.f a) {
        if (a.g()) {
            return a(a);
        }
        return C(a.k());
    }
    
    public static String k(final c.f a, final c.f[] a) {
        final StringBuffer sb = new StringBuffer();
        sb.append('(');
        if (a != null) {
            final int length = a.length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                k(sb, a[n]);
                i = ++n;
                n2 = length;
            }
        }
        sb.append(')');
        if (a != null) {
            k(sb, a);
        }
        return sb.toString();
    }
    
    public static String a(final String a) {
        final int n = 5 << 4 ^ (0x2 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        final char c = '\u0001';
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final char c2 = c;
        final char c3 = (char)n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n3 = n2;
            final char c4 = (char)(a.charAt(n3) ^ c3);
            --n2;
            array3[n3] = c4;
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n4 = n2;
            final char char1 = a.charAt(n4);
            final char c5 = c2;
            --n2;
            array4[n4] = (char)(char1 ^ c5);
            i = n2;
        }
        return new String(array2);
    }
    
    public static String k(final String a) {
        final int n = 1 << 3 ^ 0x3;
        final int n2 = 4 << 3 ^ 0x3;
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
