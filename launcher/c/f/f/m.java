// 
// Decompiled by Procyon v0.6.0
// 

package c.f.f;

import java.util.HashSet;
import c.h.D;
import c.f.c.M;
import c.f.Ua;
import c.ea;
import java.util.ArrayList;
import c.f.ca;
import c.f.U;
import c.y;
import c.f.dC;
import c.f.La;
import ru.excalibur.launcher.p.f.c;
import ru.excalibur.launcher.k.f.L;
import ru.excalibur.launcher.f.f.f.b;
import c.f.Za;
import java.io.ByteArrayOutputStream;
import c.f.la;
import c.f.Yc;

public class m extends A
{
    private /* synthetic */ void k(final Yc.b a, final la a, final int a, final C a) {
        a.k(a);
        this.k(a, a, a.H, a.A);
        this.k(a, a, a.J, a.l);
    }
    
    public c.f.A k(final C[] a) {
        final Object a2 = new Object(32) {
            ByteArrayOutputStream A = new ByteArrayOutputStream(a);
            int H = h;
            
            public void a(final int a, final int a) {
                ++this.H;
                this.A.write(251 - a);
                this.a(a);
            }
            
            public byte[] k() {
                final byte[] byteArray = this.A.toByteArray();
                Za.a(this.H, byteArray, 0);
                return byteArray;
            }
            
            {
                this.A.write(0);
                this.A.write(0);
            }
            
            public A k(final la a) {
                return new A(a, this.k());
            }
            
            public void k(int a, final int[] a, final int[] a) {
                ++this.H;
                final int length = a.length;
                final int i = 0;
                final int a2 = a;
                this.A.write(length + 251);
                this.a(a2);
                a = i;
                int n = length;
                while (i < n) {
                    this.k(a[a], a[a]);
                    ++a;
                    n = length;
                }
            }
            
            private /* synthetic */ void a(final int a) {
                this.A.write(a >>> 8 & 0xFF);
                this.A.write(a & 0xFF);
            }
            
            private /* synthetic */ void k(final int a, final int a) {
                this.A.write(a);
                if (a == 7 || a == 8) {
                    this.a(a);
                }
            }
            
            public void k(final int a, final int a, final int a) {
                final int n = 64;
                ++this.H;
                Object object;
                int a2;
                int a3;
                if (a < n) {
                    object = this;
                    this.A.write(a + 64);
                    a2 = a;
                    a3 = a;
                }
                else {
                    object = this;
                    this.A.write(247);
                    this.a(a);
                    a2 = a;
                    a3 = a;
                }
                object.k(a2, a3);
            }
            
            public void k(int a, final int[] a, final int[] a, final int[] a, final int[] a) {
                final int a2 = a;
                ++this.H;
                this.A.write(255);
                this.a(a2);
                a = a.length;
                final int i = 0;
                this.a(a);
                int n = i;
                int n2 = a;
                while (i < n2) {
                    this.k(a[n], a[n]);
                    ++n;
                    n2 = a;
                }
                a = a.length;
                final int j = 0;
                this.a(a);
                int n3 = j;
                int n4 = a;
                while (j < n4) {
                    this.k(a[n3], a[n3]);
                    ++n3;
                    n4 = a;
                }
            }
            
            public void k(final int a) {
                final int n = 64;
                ++this.H;
                if (a < n) {
                    this.A.write(a);
                    return;
                }
                this.A.write(251);
                this.a(a);
            }
        };
        final int length = a.length;
        C a3;
        final C c = a3 = a[0];
        int k = c.k;
        if (c.H > 0) {
            --k;
            a2.k(0);
        }
        int n;
        int i = n = 1;
        int n2 = length;
        while (i < n2) {
            final C c2 = a[n];
            if (this.k(c2, a[n - 1])) {
                final C c3 = a3;
                final C c4 = c2;
                c4.k();
                final int a4 = c3.A;
                final a[] h = a3.H;
                final C c5 = c2;
                this.k(a2, c2, k(a4, h, c5.A, c5.H), k, a3);
                k = c4.k - 1;
                a3 = c4;
            }
            else if (c2.H == 0) {
                final C c6 = c2;
                a2.k(k);
                k = c6.k - 1;
                a3 = c6;
            }
            else {
                k += c2.k;
            }
            i = ++n;
            n2 = length;
        }
        return a2.k(this.l);
    }
    
    private /* synthetic */ void k(final c.f.A.Qa a, C a, int a, final int a, final C a) {
        final int l;
        if ((l = a.l) == 0) {
            if (a == 0) {
                a.k(a);
                return;
            }
            if (0 > a && a >= -3) {
                a.a(a, -a);
                return;
            }
            if (0 < a && a <= 3) {
                final int[] array = new int[a];
                a.k(a, this.k(a.A - a.A, a.A, array, a.H), array);
                return;
            }
        }
        else {
            if (l == 1 && a == 0) {
                final a a2 = a.J[0];
                a.k(a, a2.k(), a2.k(this.l));
                return;
            }
            final a a3;
            if (l == 2 && a == 0 && (a3 = a.J[0]).k()) {
                a.k(a, a3.k(), a3.k(this.l));
                return;
            }
        }
        final int[] array2 = new int[l];
        final int[] k = this.k(l, 0, array2, a.J);
        final C c = a;
        a = (int)(Object)new int[c.A];
        a = (C)(Object)this.k(c.A, 0, (int[])(Object)a, a.H);
        a.k(a, (int[])(Object)a, (int[])(Object)a, k, array2);
    }
    
    private static /* synthetic */ int k(final a[] a, int a, final int a) {
        int n = 0;
    Label_0005:
        while (true) {
            int i = a;
            int n2 = a;
            while (i < n2) {
                final a a2 = a[a++];
                ++n;
                if (!a2.k()) {
                    continue Label_0005;
                }
                i = ++a;
                n2 = a;
            }
            break;
        }
        return n;
    }
    
    private /* synthetic */ void a(final byte[] a, final C[] a) throws La {
        final int length = a.length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final C c;
            if (!(c = a[n]).k()) {
                final C a2 = c;
                this.a(a, a2);
                final Object l;
                final C a3;
                if ((l = a2.l) != null && !(a3 = (C)l.A).k()) {
                    final int h = 1;
                    final C a4 = a3;
                    this.k(a3, l.H);
                    this.a(a, a4);
                    a4.H = h;
                }
            }
            i = ++n;
            n2 = length;
        }
    }
    
    private /* synthetic */ int[] k(final int a, final int a, final int[] a, final a[] a) {
        final int k = k(a, a, a + a);
        final la l = this.l;
        final int[] array = new int[k];
        int n = 0;
        int n2;
        int i = n2 = 0;
        int n3 = a;
        while (i < n3) {
            final a a2 = a[a + n2];
            final int[] array2 = array;
            final int n4 = n;
            array2[n4] = a2.k();
            final a a3 = a2;
            a[n4] = a3.k(l);
            if (a3.k()) {
                ++n2;
            }
            ++n;
            i = ++n2;
            n3 = a;
        }
        return array;
    }
    
    public Yc k(final la a, final C[] a) {
        final Object a2 = new Object() {
            private ByteArrayOutputStream H = new ByteArrayOutputStream();
            
            public byte[] k() {
                return this.H.toByteArray();
            }
            
            public static String k(final String a) {
                final int n = 5 << 4 ^ 2 << 1;
                final int n2 = 3;
                final int n3 = n2 << n2 ^ (0x3 ^ 0x5);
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
            
            public Yc k(final la a) {
                return new Yc(a, this.H.toByteArray());
            }
            
            public void k(final int a) {
                this.H.write(a >>> 8 & 0xFF);
                this.H.write(a & 0xFF);
            }
            
            public void k(final int a, final int a) {
                this.H.write(a);
                if (a == 7 || a == 8) {
                    this.k(a);
                }
            }
        };
        final int length;
        final boolean[] array = new boolean[length = a.length];
        array[0] = (a[0].H > 0);
        int a3 = array[0] ? 1 : 0;
        int n;
        int i = n = 1;
        int n2 = length;
        while (i < n2) {
            final C a4 = a[n];
            final boolean[] array2 = array;
            final int n3 = n;
            final boolean k = this.k(a4, a[n - 1]);
            array2[n3] = k;
            if (k) {
                a4.k();
                ++a3;
            }
            i = ++n;
            n2 = length;
        }
        if (a3 == 0) {
            return null;
        }
        a2.k(a3);
        int n4;
        int j = n4 = 0;
        int n5 = length;
        while (j < n5) {
            if (array[n4]) {
                this.k(a2, a, a[n4].J, a[n4]);
            }
            j = ++n4;
            n5 = length;
        }
        return a2.k(a);
    }
    
    private static /* synthetic */ int k(final int a, final a[] a, final int a, final a[] a) {
        final int n;
        int n2;
        a[] a2;
        a[] a3;
        int a4;
        if ((n = a - a) > 0) {
            n2 = a;
            a2 = a;
            a3 = a;
            a4 = n2;
        }
        else {
            n2 = a;
            a2 = a;
            a3 = a;
            a4 = n2;
        }
        if (!k(a2, a3, a4)) {
            return -100;
        }
        if (n > 0) {
            return k(a, n2, a);
        }
        return -k(a, n2, a);
    }
    
    private /* synthetic */ void k(final byte[] a, final C a) throws La {
        k(a.l, a.J, this.J);
        this.A = a.l;
        k(a.H.length, a.H, this.G);
        this.k(a, a.l);
        int j;
        final int n = (j = a.J) + a.k;
        int i = j;
        int n2 = n;
        while (i < n2) {
            final int a2 = j;
            i = (j = a2 + this.b(a2, a));
            n2 = n;
            this.k(a, a.l);
        }
        if (a.G != null) {
            int n3;
            int k = n3 = 0;
            C c = a;
            while (k < c.G.length) {
                final C a3;
                if ((a3 = (C)a.G[n3]).k()) {
                    this.k(a3, true);
                }
                else {
                    this.k(a3);
                    new m(this).k(a, a3);
                }
                k = ++n3;
                c = a;
            }
        }
    }
    
    public static c.f.A k(final y a, final U a) throws La {
        final ca k;
        if ((k = a.k()) == null) {
            return null;
        }
        C[] i;
        C[] a2;
        try {
            a2 = (i = C.k(a, k, (boolean)(1 != 0)));
        }
        catch (final B.g la) {
            return null;
        }
        if (i == null) {
            return null;
        }
        final m m = new m(a, a, k);
        m j;
        C[] a3;
        try {
            m.k(a2, k.a());
            j = m;
            a3 = a2;
        }
        catch (final La a4) {
            throw new La(a, a4);
        }
        return j.k(a3);
    }
    
    private /* synthetic */ void k(byte[] a, final C[] a) throws c.ca, La {
        a = (byte[])(Object)new ArrayList();
        final int length = a.length;
        int n = 0;
        int n2;
        int i = n2 = 0;
        int n3 = length;
        while (i < n3) {
            final C c;
            if ((c = a[n2]).k()) {
                final int length2 = c.H.length;
                int n4;
                int j = n4 = 0;
                int n5 = length2;
                while (j < n5) {
                    final a a2 = c.H[n4];
                    final byte[] a3 = a;
                    final int a4 = n;
                    ++n4;
                    n = a2.k((ArrayList)(Object)a3, a4, this.H);
                    j = n4;
                    n5 = length2;
                }
                final int l = c.l;
                int n6;
                int k = n6 = 0;
                int n7 = l;
                while (k < n7) {
                    final a a5 = c.J[n6];
                    final byte[] a6 = a;
                    final int a7 = n;
                    ++n6;
                    n = a5.k((ArrayList)(Object)a6, a7, this.H);
                    k = n6;
                    n7 = l;
                }
            }
            i = ++n2;
            n3 = length;
        }
    }
    
    public static Yc k(final y a, final U a) throws La {
        final ca k;
        if ((k = a.k()) == null) {
            return null;
        }
        C[] i;
        C[] array;
        try {
            array = (i = C.k(a, k, (boolean)(1 != 0)));
        }
        catch (final B.g la) {
            return null;
        }
        if (i == null) {
            return null;
        }
        final m m = new m(a, a, k);
        m j;
        try {
            m.k(array, k.a());
            j = m;
        }
        catch (final La a2) {
            throw new La(a, a2);
        }
        return j.k(a.k(), array);
    }
    
    public m(final y a, final U a, final ca a) {
        super(a, a.k(), a.a(), a.b(), C.b(a.a()));
    }
    
    private /* synthetic */ boolean k(C a, final C a) {
        return (a = (C)a.H) > 1 || (a >= 1 && a.A);
    }
    
    private static /* synthetic */ a k(final a[] a, final int a, final int a) {
        final a a2;
        if ((a2 = a[a]).k() && a + 1 < a && a[a + 1] != m.H) {
            return m.H;
        }
        return a2;
    }
    
    protected m(final m a) {
        super(a);
    }
    
    private static /* synthetic */ boolean k(final a[] a, final a[] a, final int a) {
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            if (!a[n].k(a[n])) {
                return false;
            }
            i = ++n;
            n2 = a;
        }
        return true;
    }
    
    protected static int k(final int a, final a[] a, final a[] a) {
        int n = -1;
        int a2;
        int i = a2 = 0;
        int n2 = a;
        while (i < n2) {
            final a k = k(a, a, a2);
            final int n3 = a2;
            final a a3 = k;
            a[n3] = a3.k();
            if (a3 != m.H) {
                n = a2 + 1;
            }
            i = ++a2;
            n2 = a;
        }
        return n + 1;
    }
    
    protected static void k(final int a, final a[] a, final a[] a) {
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            final int n3 = n++;
            a[n3] = a[n3];
            i = n;
            n2 = a;
        }
    }
    
    void k(final C[] a2, final byte[] a) throws La {
        final C[] a3 = a2;
        this.k(a, a2[0]);
        this.a(a, a3);
        try {
            this.k(a, a2);
        }
        catch (final c.ca a2) {
            throw new La(c.p.h.L.a(ru.excalibur.launcher.j.B.a(ru.excalibur.launcher.k.f.L.g(ru.excalibur.launcher.f.c.c.L.k("\u0014\f\u001b\u0001\u0017\tR\u0019\u001dM\u0000\b\u0001\u0002\u001e\u001b\u0017M\u0006\u0014\u0002\b\u0001")))), (Throwable)(Object)a2);
        }
    }
}
