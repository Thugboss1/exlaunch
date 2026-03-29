// 
// Decompiled by Procyon v0.6.0
// 

package c.f.f;

import c.d.i;
import c.G;
import ru.excalibur.launcher.p.f.c;
import c.f.aa;
import c.f.La;
import c.ea;
import c.ca;
import ru.excalibur.launcher.f.c.h.a;

public class B
{
    protected int k;
    protected B[] G;
    protected int J;
    protected b l;
    protected boolean A;
    protected int H;
    
    public static String g(final String a) {
        final int n = 3;
        final int n2 = n << n ^ (0x3 ^ 0x5);
        final int n3 = 5 << 4 ^ 2 << 1;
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
        final int n = 1 << 3;
        final int n2 = (0x3 ^ 0x5) << 3 ^ 0x5;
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
    
    public static B k(final B[] a, final int a) throws La {
        int n;
        int i = n = 0;
        B[] array = a;
        while (i < array.length) {
            final int j;
            if ((j = a[n].J) <= a && a < j + a[n].k) {
                return a[n];
            }
            i = ++n;
            array = a;
        }
        throw new La(new StringBuilder().insert(0, ea.g(ca.k(a.L.k(ru.excalibur.launcher.j.B.k(">\"p/1>9.p/<\"3&p,$m"))))).append(a).toString());
    }
    
    protected void k(final StringBuffer a) {
        a.append(c.G.a(c.g(a.L.k(aa.ia.k("\"\u0004!V"))))).append(this.J).append(ea.g(ca.k(c.d.i.a(ru.excalibur.launcher.j.B.k("/Io\fmT"))))).append(this.k).append(c.G.a(c.g(a.L.k(aa.ia.k("Gr\u0002<V"))))).append(this.H).append(ea.g(ca.k(c.d.i.a(ru.excalibur.launcher.j.B.k("E#\f{\u0000w\u0012")))));
        if (this.G != null) {
            int n;
            int i = n = 0;
            B b = this;
            while (i < b.G.length) {
                a.append(this.G[n++].J).append(c.G.a(c.g(a.L.k(aa.ia.k("G")))));
                i = n;
                b = this;
            }
        }
        a.append(ea.g(ca.k(c.d.i.a(ru.excalibur.launcher.j.B.k("~E#\u0012")))));
        Object object2;
        Object object = object2 = this.l;
        while (object2 != null) {
            a.append(c.G.a(c.g(a.L.k(aa.ia.k("C"))))).append(object.A.J).append(ea.g(ca.k(c.d.i.a(ru.excalibur.launcher.j.B.k("/I"))))).append(object.H).append(c.G.a(c.g(a.L.k(aa.ia.k("B~K")))));
            object = (object2 = object.l);
        }
        a.append(ea.g(ca.k(c.d.i.a(ru.excalibur.launcher.j.B.k("\u0014")))));
    }
    
    protected B(final int a) {
        final int h = 0;
        final int k = 0;
        this.J = a;
        this.k = k;
        this.H = h;
    }
    
    @Override
    public String toString() {
        final StringBuffer sb = new StringBuffer();
        final String name = this.getClass().getName();
        final int lastIndex;
        sb.append(((lastIndex = name.lastIndexOf(46)) < 0) ? name : name.substring(lastIndex + 1));
        sb.append(ea.g(c.g(a.L.k(aa.ia.k("Z")))));
        final String k = ca.k(c.d.i.a(ru.excalibur.launcher.j.B.k("^")));
        final StringBuffer a = sb;
        this.k(a);
        a.append(c.G.a(k));
        return sb.toString();
    }
    
    public static String k(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 3 << 1;
        final int n2 = (0x2 ^ 0x5) << 3 ^ (0x2 ^ 0x5);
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
