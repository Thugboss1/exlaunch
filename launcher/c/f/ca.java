// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import c.p.c.K;
import c.a.H;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.DataInputStream;
import c.h.f;
import c.f.f.B;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class ca extends c implements L
{
    public static final String ab = "Code";
    private ArrayList aB = new ArrayList();
    private Ja WC = a.k().k(a, a);
    private int KB = a.a();
    private int Cc = a.b();
    
    public Ua k() {
        return new Ua(this);
    }
    
    @Override
    void k(final String a, final String a) {
        c.k(this.aB, a, a);
    }
    
    @Override
    public c k(final la a2, final Map a) throws Aa {
        try {
            return new ca(a2, this, a);
        }
        catch (final La a2) {
            throw new RuntimeException(c.h.f.g(c.p.h.B.a(c.f.A.q.k(c.f.f.B.g("ito5il\u007fphzop%5mt\u007ftg*"))))) {
                public static String a(final String a) {
                    final int n = (0x3 ^ 0x5) << 3 ^ 0x5;
                    final int n2 = 4;
                    final int n3 = n2 << n2 ^ 0x5;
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
                
                public static String k(final String a) {
                    final int n = 4;
                    final int n2 = n << n ^ 4 << 1;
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
            };
        }
    }
    
    public ca(final la a, final int a, final int a, final byte[] a, final Ja a) {
        super(a, "Code");
        this.KB = a;
        this.Cc = a;
        this.S = a;
        this.WC = a;
        this.aB = new ArrayList();
    }
    
    ca(final la a, int a, final DataInputStream a) throws IOException {
        super(a, a, (byte[])null);
        a = a.readInt();
        this.KB = a.readUnsignedShort();
        this.Cc = a.readUnsignedShort();
        a = a.readInt();
        a.readFully(this.S = new byte[a]);
        this.WC = new Ja(a, a);
        this.aB = new ArrayList();
        a = a.readUnsignedShort();
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            i = ++n;
            n2 = a;
            this.aB.add(c.k(a, a));
        }
    }
    
    private static /* synthetic */ void k(final Ua a, final int a, final int a) throws La {
        final int k;
        final int i;
        if ((i = a.I(k = a.k())) < 21) {
            return;
        }
        if (i < 79) {
            if (i < 26) {
                k(a, k, i, a, a);
                return;
            }
            if (i < 46) {
                k(a, k, i, a, a, 26, 21);
                return;
            }
            if (i < 54) {
                return;
            }
            if (i < 59) {
                k(a, k, i, a, a);
                return;
            }
            k(a, k, i, a, a, 59, 54);
        }
        else if (i == 132) {
            final int j;
            if ((j = a.I(k + 1)) < a) {
                return;
            }
            final int n;
            if ((n = j + a) < 256) {
                a.b(n, k + 1);
                return;
            }
            final byte a2 = (byte)a.I(k + 2);
            final int a3 = a.a(3);
            a.b(196, a3 - 3);
            a.b(132, a3 - 2);
            a.a(n, a3 - 1);
            a.a((int)a2, a3 + 1);
        }
        else {
            if (i == 169) {
                k(a, k, i, a, a);
                return;
            }
            if (i == 196) {
                final int b;
                if ((b = a.b(k + 2)) < a) {
                    return;
                }
                a.a(b + a, k + 2);
            }
        }
    }
    
    public List k() {
        return this.aB;
    }
    
    public int C() throws La {
        return this.KB = new oa(this).k();
    }
    
    public int b() {
        return this.Cc;
    }
    
    public int g() {
        return this.S.length;
    }
    
    @Override
    void k(final DataOutputStream a) throws IOException {
        a.writeShort(this.V);
        a.writeInt(this.k() - 6);
        a.writeShort(this.KB);
        a.writeShort(this.Cc);
        a.writeInt(this.S.length);
        a.write(this.S);
        this.WC.k(a);
        a.writeShort(this.aB.size());
        c.k(this.aB, a);
    }
    
    public String a() {
        return this.k().k();
    }
    
    @Override
    void k(final Map a) {
        c.a(this.aB, a);
    }
    
    public Ja k() {
        return this.WC;
    }
    
    public void a(final int a) {
        this.KB = a;
    }
    
    @Override
    public void k(final byte[] a) {
        throw new UnsupportedOperationException(c.h.f.g(c.p.h.B.a(c.f.A.q.k(c.f.Rac.f.S.Ra.k("T[sQV@cF~Vb@r\u001adQc\u001c>")))));
    }
    
    @Override
    public int k() {
        return 18 + this.S.length + this.WC.k() * 8 + c.k(this.aB);
    }
    
    public int a() {
        return this.KB;
    }
    
    public byte[] a() {
        return this.S;
    }
    
    public void k(final int a) {
        this.Cc = a;
    }
    
    void a(final byte[] a) {
        super.k(a);
    }
    
    public c k(final String a) {
        return c.k(this.aB, a);
    }
    
    @Override
    void a(final Map a) {
        c.k(this.aB, a);
    }
    
    @Override
    public byte[] k() {
        throw new UnsupportedOperationException(c.h.f.g(c.p.c.K.k(c.a.H.k(c.f.f.B.g("\tm.g\u000bv>p#`?v/,-g>*c")))));
    }
    
    public void k(final Yc a) {
        c.a(this.aB, "StackMap");
        if (a != null) {
            this.aB.add(a);
        }
    }
    
    public void k(final A a) {
        c.a(this.aB, "StackMapTable");
        if (a != null) {
            this.aB.add(a);
        }
    }
    
    public void k(final int a, final int a) throws La {
        final Ua k;
        Ua ua = k = this.k();
        while (ua.k()) {
            k(ua = k, a, a);
        }
        this.k(this.b() + a);
    }
}
