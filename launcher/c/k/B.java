// 
// Decompiled by Procyon v0.6.0
// 

package c.k;

import c.f.A;
import ru.excalibur.launcher.d.G;
import c.f.aa;
import java.io.Serializable;
import c.p.c.b;
import c.La;
import ru.excalibur.launcher.f.d.f.g;

public class B
{
    public static boolean H;
    
    public static Class g(final String a) {
        final Class[] a2;
        if ((a2 = a(a, a.length(), 0, 0)) == null || a2.length != 1) {
            throw new RuntimeException(b.k(La.a(c.h.f.B.g(g.k("c;>?\"ug&);\"=).+o\"=5 5")))));
        }
        return a2[0];
    }
    
    private static /* synthetic */ Class a(final String a) throws ClassNotFoundException {
        if (B.H) {
            return Class.forName(a, true, Thread.currentThread().getContextClassLoader());
        }
        return Class.forName(a);
    }
    
    private static /* synthetic */ Class[] a(final String a, final int a, final int a, final int a) {
        if (a >= a) {
            return new Class[a];
        }
        Serializable s = null;
        String a2 = null;
        int a3 = 0;
        int n = 0;
        switch (a.charAt(a)) {
            case 'Z': {
                s = Boolean.TYPE;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'C': {
                s = Character.TYPE;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'B': {
                final Class<Byte> type = Byte.TYPE;
                while (false) {}
                while (false) {}
                while (false) {}
                while (false) {}
                s = type;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'S': {
                s = Short.TYPE;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'I': {
                s = Integer.TYPE;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'J': {
                s = Long.TYPE;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'F': {
                s = Float.TYPE;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'D': {
                s = Double.TYPE;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'V': {
                s = Void.TYPE;
                a2 = a;
                a3 = a;
                n = a;
                break;
            }
            case 'L':
            case '[': {
                return k(a, a, a, a);
            }
            default: {
                return new Class[a];
            }
        }
        final Class[] a4 = a(a2, a3, n + 1, a + 1);
        a4[a] = (Class)s;
        return a4;
    }
    
    private static /* synthetic */ Class[] k(final String a, int a, final int a2, final int a) {
        int index = a2;
        String s = a;
        int n = index;
        while (s.charAt(n) == '[') {
            ++index;
            s = a;
            n = index;
        }
        if (a.charAt(index) == 'L' && (index = a.indexOf(59, index)) < 0) {
            throw new IndexOutOfBoundsException(G.a(La.a(c.h.f.B.g(aa.ia.k("GdA%A`VfWlUqJw")))));
        }
        String a3;
        String s2;
        int a4;
        int n2;
        if (a.charAt(a2) == 'L') {
            a3 = a;
            s2 = a.substring(a2 + 1, index);
            a4 = a;
            n2 = index;
        }
        else {
            a3 = a;
            s2 = a.substring(a2, index + 1);
            a4 = a;
            n2 = index;
        }
        a = (int)(Object)a(a3, a4, n2 + 1, a + 1);
        try {
            a[a] = a(s2.replace('/', '.'));
            return (Class[])(Object)a;
        }
        catch (final ClassNotFoundException a2) {
            throw new RuntimeException(((Throwable)a2).getMessage());
        }
    }
    
    public static Class[] k(final String a) {
        if (a.charAt(0) != '(') {
            throw new RuntimeException(b.k(L.g(A.q.k(g.k("\"3o'<`o.r%t.g,&%t2i2")))));
        }
        return a(a, a.length(), 1, 0);
    }
    
    public static Class k(final String a) {
        try {
            return a(a);
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(new StringBuilder().insert(0, G.a(L.g(A.q.k(aa.ia.k("Ha\u0000c\u001fqV\"\u0005l\u0018g\u001el\rnLg\u001ep\u0003p@\"\u000fm\u0019n\b\"\u0002m\u0018\"\nk\u0002fLa\u0000c\u001fqL%"))))).append(a).append(b.k(La.a(c.h.f.B.g(g.k("`oo\u000b\"<$a2<\"\f(!3*?;\u0004#&<4\u0003(.#*5ug"))))).append(Boolean.toString(B.H)).append(G.a(L.g(A.q.k(aa.ia.k("+"))))).toString(), ex);
        }
    }
    
    static {
        B.H = false;
    }
}
