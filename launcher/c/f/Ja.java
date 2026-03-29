// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataOutputStream;
import java.io.IOException;
import java.io.DataInputStream;
import java.util.Map;
import java.util.Collection;
import java.util.ArrayList;

public class Ja implements Cloneable
{
    private ArrayList A;
    private la H;
    
    public void k(final int a, final int a, final int a, final int a, final int a) {
        if (a < a) {
            this.A.add(a, new Hd(a, a, a, a));
        }
    }
    
    private static /* synthetic */ int k(int a, final int a, final int a, final boolean a) {
        if (a > a || (a && a == a)) {
            a += a;
        }
        return a;
    }
    
    public int b(final int a) {
        return this.A.get(a).J;
    }
    
    public void b(final int a, final int a) {
        this.A.get(a).H = a;
    }
    
    public void g(final int a, final int a) {
        this.A.get(a).J = a;
    }
    
    public static String b(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (3 << 2 ^ 0x3);
        final int n3 = (0x2 ^ 0x5) << 4 ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final int n5 = n3;
        final int n6 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n4;
            final char c = (char)(a.charAt(n7) ^ n6);
            --n4;
            array3[n7] = c;
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n4;
            final char char1 = a.charAt(n8);
            final char c2 = (char)n5;
            --n4;
            array4[n8] = (char)(char1 ^ c2);
            i = n4;
        }
        return new String(array2);
    }
    
    public int g(final int a) {
        return this.A.get(a).H;
    }
    
    public void k(final int a, final int a, final int a, final int a) {
        if (a < a) {
            this.A.add(new Hd(a, a, a, a));
        }
    }
    
    public int k() {
        return this.A.size();
    }
    
    public static String g(final String a) {
        final int n = 5 << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x1);
        final int n4 = (0x2 ^ 0x5) << 4 ^ 4 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c = (char)n4;
        final int n6 = n3;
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
    
    public static String a(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (3 << 2 ^ 0x3);
        final int n3 = 4 << 3 ^ 0x5;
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
    
    public void k(final int a, final Ja a, final int a) {
        int k = a.k();
        while (--k >= 0) {
            final Hd hd = a.A.get(k);
            this.k(a, hd.l + a, hd.H + a, hd.A + a, hd.J);
        }
    }
    
    public Object clone() throws CloneNotSupportedException {
        final Ja ja = (Ja)super.clone();
        ja.A = new ArrayList(this.A);
        return ja;
    }
    
    public static String k(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x2;
        final int n3 = 4;
        final int n4 = n3 << n3;
        final int n5 = 2;
        final int n6 = n4 ^ (n5 << n5 ^ 0x1);
        final int length = a.length();
        final char[] array = new char[length];
        int n7;
        int i = n7 = length - 1;
        final char[] array2 = array;
        final int n8 = n6;
        final int n9 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n10 = n7;
            final char c = (char)(a.charAt(n10) ^ n9);
            --n7;
            array3[n10] = c;
            if (n7 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n11 = n7;
            final char char1 = a.charAt(n11);
            final char c2 = (char)n8;
            --n7;
            array4[n11] = (char)(char1 ^ c2);
            i = n7;
        }
        return new String(array2);
    }
    
    public Ja k(final la a, final Map a) {
        final Ja ja = new Ja(a);
        final la h = this.H;
        final int k = this.k();
        int n;
        int i = n = 0;
        int n2 = k;
        while (i < n2) {
            final Hd hd = this.A.get(n);
            final Ja ja2 = ja;
            final la la = h;
            final Hd hd2 = hd;
            final int j = hd2.J;
            ++n;
            ja2.k(hd2.l, hd2.H, hd.A, la.k(j, a, a));
            i = n;
            n2 = k;
        }
        return ja;
    }
    
    public void a(final int a, final int a) {
        this.A.get(a).l = a;
    }
    
    public int a(final int a) {
        return this.A.get(a).A;
    }
    
    void k(final int a, final int a, final boolean a) {
        final int k = this.k();
        int n;
        int i = n = 0;
        int n2 = k;
        while (i < n2) {
            final Hd hd = this.A.get(n);
            hd.l = k(hd.l, a, a, a);
            ++n;
            hd.H = k(hd.H, a, a, a);
            hd.A = k(hd.A, a, a, a);
            i = n;
            n2 = k;
        }
    }
    
    public void k(final int a, final int a) {
        this.A.get(a).A = a;
    }
    
    public void k(final int a) {
        this.A.remove(a);
    }
    
    public int k(final int a) {
        return this.A.get(a).l;
    }
    
    Ja(la a, final DataInputStream a) throws IOException {
        final la h = a;
        this.H = h;
        a = (la)a.readUnsignedShort();
        final ArrayList a2 = new ArrayList((int)a);
        int n;
        int i = n = 0;
        la la = a;
        while (i < la) {
            final int unsignedShort = a.readUnsignedShort();
            final int unsignedShort2 = a.readUnsignedShort();
            final int unsignedShort3 = a.readUnsignedShort();
            final int unsignedShort4 = a.readUnsignedShort();
            ++n;
            a2.add(new Hd(unsignedShort, unsignedShort2, unsignedShort3, unsignedShort4));
            i = n;
            la = a;
        }
        this.A = a2;
    }
    
    public Ja(final la a) {
        this.H = a;
        this.A = new ArrayList();
    }
    
    void k(final DataOutputStream a) throws IOException {
        final int k;
        a.writeShort(k = this.k());
        int n;
        int i = n = 0;
        int n2 = k;
        while (i < n2) {
            final Hd hd2;
            final Hd hd = hd2 = this.A.get(n);
            ++n;
            final Hd hd3 = hd2;
            a.writeShort(hd2.l);
            a.writeShort(hd3.H);
            a.writeShort(hd3.A);
            a.writeShort(hd.J);
            i = n;
            n2 = k;
        }
    }
}
