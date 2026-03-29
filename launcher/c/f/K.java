// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.Map;
import ru.excalibur.launcher.k.L;
import c.f.h.m;
import ru.excalibur.launcher.f.h.c.I;
import ru.excalibur.launcher.f.f.f.b;
import java.io.DataInputStream;
import java.util.List;
import java.io.IOException;
import java.io.DataOutputStream;
import java.util.ArrayList;

public final class K
{
    int a;
    int k;
    la G = a;
    String J;
    ArrayList l = l;
    String A;
    int H = h;
    
    void k(final DataOutputStream a) throws IOException {
        a.writeShort(this.H);
        a.writeShort(this.k);
        a.writeShort(this.a);
        if (this.l == null) {
            a.writeShort(0);
            return;
        }
        a.writeShort(this.l.size());
        c.k(this.l, a);
    }
    
    public void k(final c a) {
        if (this.l == null) {
            this.l = new ArrayList();
        }
        c.a(this.l, a.k());
        this.l.add(a);
    }
    
    public List k() {
        if (this.l == null) {
            this.l = new ArrayList();
        }
        return this.l;
    }
    
    public void a(final String a) {
        this.k = this.G.a(a);
        this.A = a;
    }
    
    public int a() {
        if ((this.H & 0x8) == 0x0) {
            return 0;
        }
        final y y;
        if ((y = (y)this.a("ConstantValue")) == null) {
            return 0;
        }
        return y.a();
    }
    
    public static String a(final String a) {
        final int n = 4 << 3 ^ 0x5;
        final int n2 = 4;
        final int n3 = n2 << n2 ^ 3 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n;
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
    
    public c a(final String a) {
        return c.k(this.l, a);
    }
    
    void a(final la a) {
        this.k = a.a(this.k());
        this.a = a.a(this.a());
        this.l = c.k(this.l, a);
        this.G = a;
    }
    
    public static String k(final String a) {
        final int n = 5 << 4 ^ 3 << 1;
        final int n2 = (0x2 ^ 0x5) << 4 ^ (3 << 2 ^ 0x1);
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
    
    K(final la a, final DataInputStream a) throws IOException {
        this(a);
        this.k(a);
    }
    
    private /* synthetic */ void k(final DataInputStream a) throws IOException {
        this.H = a.readUnsignedShort();
        this.k = a.readUnsignedShort();
        this.a = a.readUnsignedShort();
        final int unsignedShort = a.readUnsignedShort();
        this.l = new ArrayList();
        int n;
        int i = n = 0;
        int n2 = unsignedShort;
        while (i < n2) {
            ++n;
            this.l.add(c.k(this.G, a));
            i = n;
            n2 = unsignedShort;
        }
    }
    
    public void k(final int a) {
        this.H = a;
    }
    
    public K(final la a, final String a, final String a) {
        this(a);
        this.k = a.a(a);
        this.A = a;
        this.a = a.a(a);
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, this.k()).append(L.a(m.g(I.Z.S.k(b.g.k("g"))))).append(this.a()).toString();
    }
    
    public void k(final String a) {
        if (!a.equals(this.a())) {
            this.a = this.G.a(a);
        }
    }
    
    public c k(final String a) {
        return c.a(this.l, a);
    }
    
    public int k() {
        return this.H;
    }
    
    void k(final la a) {
        final ArrayList l = new ArrayList();
        final c a2;
        if ((a2 = this.a("RuntimeInvisibleAnnotations")) != null) {
            l.add(a2.k(a, (Map)null));
        }
        final c a3;
        if ((a3 = this.a("RuntimeVisibleAnnotations")) != null) {
            l.add(a3.k(a, (Map)null));
        }
        final c a4;
        if ((a4 = this.a("Signature")) != null) {
            l.add(a4.k(a, (Map)null));
        }
        final int a5;
        if ((a5 = this.a()) != 0) {
            l.add(new y(a, this.G.k(a5, a, null)));
        }
        this.l = l;
        this.k = a.a(this.k());
        this.a = a.a(this.a());
        this.G = a;
    }
    
    public String a() {
        return this.G.a(this.a);
    }
    
    public la k() {
        return this.G;
    }
    
    public String k() {
        if (this.A == null) {
            this.A = this.G.a(this.k);
        }
        return this.A;
    }
}
