// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.util.ListIterator;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.DataOutputStream;
import java.util.Map;
import c.k.i;
import ru.excalibur.launcher.d.I;
import c.M;
import java.util.List;
import ru.excalibur.launcher.f.f.L;
import ru.excalibur.launcher.k.a;
import c.p.f.l;
import c.k.g;
import java.util.ArrayList;

public final class j
{
    int[] b;
    public static final int m = 45;
    public static final int e = 46;
    ArrayList d;
    public static final int j = 47;
    String g;
    public static final int C;
    ArrayList L;
    int h;
    public static final int M = 48;
    String f;
    ArrayList E;
    public static final int K = 49;
    int D;
    public static final int B = 51;
    public static final int a = 50;
    String[] k;
    public static final int G = 52;
    int J;
    int l;
    la A;
    int H;
    
    public int C() {
        return this.J;
    }
    
    public void g(final int a) {
        this.J = a;
    }
    
    public c a(final String a) {
        return c.a(this.L, a);
    }
    
    private /* synthetic */ void a(final String a, String a) throws NC {
        a = (String)this.E.listIterator(0);
        while (((ListIterator)a).hasNext()) {
            if (((ListIterator<K>)a).next().k().equals(a)) {
                throw new NC(new StringBuilder().insert(0, ru.excalibur.launcher.f.f.L.k(a.a(c.p.f.l.g(c.k.g.a("_/K6R9Z.^z]3^6_`\u001b"))))).append(a).toString());
            }
        }
    }
    
    public void k(final c a) {
        c.a(this.L, a.k());
        this.L.add(a);
    }
    
    public final void g(final U a) {
        this.d.add(a);
    }
    
    public void g() {
        final int j = 0;
        this.D = 49;
        this.J = j;
    }
    
    public c k(final String a) {
        final ArrayList l;
        final int size = (l = this.L).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final c c;
            if ((c = l.get(n)).k().equals(a)) {
                return c;
            }
            i = ++n;
            n2 = size;
        }
        return null;
    }
    
    public final void a(final K a) {
        this.E.add(a);
    }
    
    public int b() {
        return this.D;
    }
    
    public void a(int a) {
        if ((a & 0x200) == 0x0) {
            a |= 0x20;
        }
        this.l = a;
    }
    
    public void k(final K a) throws NC {
        this.a(a.k(), a.a());
        this.E.add(a);
    }
    
    public la a() {
        return this.A;
    }
    
    public String g() {
        return this.g;
    }
    
    private static /* synthetic */ boolean k(final U a) {
        return (a.k() & 0x40) == 0x0;
    }
    
    public String a() {
        if (this.f == null) {
            this.f = this.A.l(this.H);
        }
        return this.f;
    }
    
    private /* synthetic */ la k() {
        final la la = new la(this.g);
        this.h = la.g();
        if (this.a() != null) {
            this.H = la.g(this.a());
        }
        if (this.b != null) {
            final int length = this.b.length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                this.b[n] = la.g(this.A.l(this.b[n++]));
                i = n;
                n2 = length;
            }
        }
        return la;
    }
    
    public List g() {
        return this.L;
    }
    
    private /* synthetic */ void b(final String a) {
        if (a != null) {
            this.H = this.A.g(a);
            this.f = a;
            return;
        }
        final la a2 = this.A;
        final String s = "java.lang.Object";
        this.H = a2.g(s);
        this.f = s;
    }
    
    public List a() {
        return this.E;
    }
    
    public j(final boolean a, final String a, final String a) {
        final int j = 0;
        this.D = c.f.j.C;
        this.J = j;
        this.A = new la(a);
        this.h = this.A.g();
        j i;
        String a2;
        if (a) {
            i = this;
            this.l = 1536;
            a2 = a;
        }
        else {
            i = this;
            this.l = 32;
            a2 = a;
        }
        i.b(a2);
        this.b = null;
        this.E = new ArrayList();
        this.d = new ArrayList();
        this.g = a;
        (this.L = new ArrayList()).add(new Tb(this.A, k(this.g)));
    }
    
    public void g(String a) throws M {
        if (a == null) {
            a = "java.lang.Object";
        }
        try {
            this.H = this.A.g(a);
            ArrayList d;
            for (int size = (d = this.d).size(), i = 0; i < size; ++i) {
                ((U)d.get(i)).a(a);
            }
        }
        catch (final La a2) {
            throw new M(a2);
        }
        this.f = a;
    }
    
    public void k(final String[] a) {
        this.k = null;
        if (a != null) {
            final int length = a.length;
            final int i = 0;
            this.b = new int[length];
            int n = i;
            int n2 = length;
            while (i < n2) {
                final int[] b = this.b;
                final la a2 = this.A;
                final int n3 = n++;
                b[n3] = a2.g(a[n3]);
                n2 = length;
            }
        }
    }
    
    static {
        int n = 47;
        int c;
        try {
            Class.forName(i.g(I.k(TA.Ca.a(ru.excalibur.launcher.k.a.k("`\u001e|\u001e$\u0013k\u0011mQY\u000bx\u0016d\u0018H\nc\u0013n\u001ax")))));
            n = 49;
            Class.forName(L.k(ru.excalibur.launcher.k.a.a(l.g(g.a("Q;M;\u0015/O3WtA3Kt\u007f?]6Z.^(r4K/O\tO(^;V")))));
            n = 50;
            Class.forName(i.g(I.k(TA.Ca.a(ru.excalibur.launcher.k.a.k("`\u001e|\u001e$\u0013k\u0011mQc\u0011|\u0010a\u001a$<k\u0013f,c\u000bo")))));
            n = 51;
            Class.forName(L.k(ru.excalibur.launcher.k.a.a(l.g(g.a("Q;M;\u0015/O3Wt]/U9O3T4\u0015\u001cN4X.R5U")))));
            n = (c = 52);
        }
        catch (final Throwable t) {
            c = n;
        }
        C = c;
    }
    
    public final void a(final Map a) {
        this.A.k(a);
        c.a(this.L, a);
        final ArrayList d;
        final int size = (d = this.d).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final Object value = d.get(n);
            ++n;
            final U u;
            aa.k((u = (U)value).a(), a);
            c.a(u.k(), a);
            i = n;
            n2 = size;
        }
        final ArrayList e;
        final int size2 = (e = this.E).size();
        int n3;
        int j = n3 = 0;
        int n4 = size2;
        while (j < n4) {
            final Object value2 = e.get(n3);
            ++n3;
            final K k;
            aa.k((k = (K)value2).a(), a);
            c.a(k.k(), a);
            j = n3;
            n4 = size2;
        }
    }
    
    public String[] k() {
        if (this.k != null) {
            return this.k;
        }
        String[] array;
        j j;
        String[] k;
        if (this.b == null) {
            array = new String[0];
            j = this;
            k = array;
        }
        else {
            final int length;
            final String[] array2 = new String[length = this.b.length];
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                final String[] array3 = array2;
                final la a = this.A;
                final int[] b = this.b;
                final int n3 = n++;
                array3[n3] = a.l(b[n3]);
                i = n;
                n2 = length;
            }
            array = array2;
            j = this;
            k = array;
        }
        j.k = k;
        return array;
    }
    
    public void a(final String a) {
        this.k(this.g, a);
    }
    
    private static /* synthetic */ String k(String a) {
        final int lastIndex;
        if ((lastIndex = a.lastIndexOf(46)) >= 0) {
            a = a.substring(lastIndex + 1);
        }
        return new StringBuilder().insert(0, a).append(i.g(a.a(TA.Ca.a(a.k("\u0000EOYO"))))).toString();
    }
    
    public int g() {
        return this.l;
    }
    
    public void k(final DataOutputStream a) throws IOException {
        a.writeInt(-889275714);
        a.writeShort(this.J);
        a.writeShort(this.D);
        this.A.k(a);
        a.writeShort(this.l);
        a.writeShort(this.h);
        a.writeShort(this.H);
        int length;
        DataOutputStream dataOutputStream;
        int n;
        if (this.b == null) {
            length = 0;
            dataOutputStream = a;
            n = length;
        }
        else {
            length = this.b.length;
            dataOutputStream = a;
            n = length;
        }
        dataOutputStream.writeShort(n);
        int n2;
        int i = n2 = 0;
        int n3 = length;
        while (i < n3) {
            a.writeShort(this.b[n2]);
            i = ++n2;
            n3 = length;
        }
        final ArrayList e = this.E;
        final int size;
        a.writeShort(size = e.size());
        int n4;
        int j = n4 = 0;
        int n5 = size;
        while (j < n5) {
            ((K)e.get(n4++)).k(a);
            j = n4;
            n5 = size;
        }
        final ArrayList d = this.d;
        final int size2;
        a.writeShort(size2 = d.size());
        int n6;
        int k = n6 = 0;
        int n7 = size2;
        while (k < n7) {
            ((U)d.get(n6++)).k(a);
            k = n6;
            n7 = size2;
        }
        a.writeShort(this.L.size());
        c.k(this.L, a);
    }
    
    public void k(String a) {
        this.k = null;
        a = (String)this.A.g(a);
        if (this.b == null) {
            (this.b = new int[1])[0] = (int)a;
            return;
        }
        final int length;
        final int[] array;
        final int[] b = array = new int[(length = this.b.length) + 1];
        final int[] b2 = this.b;
        final int[] array2 = array;
        final int n = 0;
        System.arraycopy(b2, n, array2, n, length);
        b[length] = (int)a;
        this.b = b;
    }
    
    public void a(final U a) throws NC {
        this.k(a);
        this.d.add(a);
    }
    
    public int a() {
        return this.H;
    }
    
    public String k() {
        final Tb tb;
        if ((tb = (Tb)this.k("SourceFile")) == null) {
            return null;
        }
        return tb.a();
    }
    
    public int k() {
        final z z;
        if ((z = (z)this.k("InnerClasses")) == null) {
            return -1;
        }
        final String g = this.g();
        final int a = z.a();
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            if (g.equals(z.a(n))) {
                return z.a(n);
            }
            i = ++n;
            n2 = a;
        }
        return -1;
    }
    
    public boolean g() {
        return (this.l & 0x200) != 0x0;
    }
    
    public void k(final int a) {
        this.D = a;
    }
    
    public void a() {
        final la k = this.k();
        final ArrayList d;
        final int size = (d = this.d).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            ((U)d.get(n++)).k(k);
            i = n;
            n2 = size;
        }
        final ArrayList e;
        final int size2 = (e = this.E).size();
        int n3;
        int j = n3 = 0;
        int n4 = size2;
        while (j < n4) {
            ((K)e.get(n3++)).a(k);
            j = n3;
            n4 = size2;
        }
        final ArrayList l = this.L;
        final la la = k;
        this.L = c.k(l, la);
        this.A = la;
    }
    
    public final void k(String a, String a) {
        if (a.equals(a)) {
            return;
        }
        if (a.equals(this.g)) {
            this.g = a;
        }
        a = aa.C(a);
        a = aa.C(a);
        this.A.k(a, a);
        c.k(this.L, a, a);
        final ArrayList d;
        final int size = (d = this.d).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final U u = d.get(n);
            ++n;
            u.k(aa.k(u.a(), a, a));
            c.k(u.k(), a, a);
            i = n;
            n2 = size;
        }
        final ArrayList e;
        final int size2 = (e = this.E).size();
        int n3;
        int j = n3 = 0;
        int n4 = size2;
        while (j < n4) {
            final K k = e.get(n3);
            ++n3;
            k.k(aa.k(k.a(), a, a));
            c.k(k.k(), a, a);
            j = n3;
            n4 = size2;
        }
    }
    
    private /* synthetic */ void k(final DataInputStream a) throws IOException {
        final int int1;
        if ((int1 = a.readInt()) != -889275714) {
            throw new IOException(new StringBuilder().insert(0, ru.excalibur.launcher.f.f.L.k(I.k(TA.Ca.a(c.k.g.a("4B2\u0003;B1J5\u00038V;A3Ql\u0003"))))).append(Integer.toHexString(int1)).toString());
        }
        this.J = a.readUnsignedShort();
        this.D = a.readUnsignedShort();
        this.A = new la(a);
        this.l = a.readUnsignedShort();
        this.h = a.readUnsignedShort();
        this.A.k(this.h);
        this.H = a.readUnsignedShort();
        final int unsignedShort;
        j j;
        if ((unsignedShort = a.readUnsignedShort()) == 0) {
            j = this;
            this.b = null;
        }
        else {
            this.b = new int[unsignedShort];
            int n;
            int i = n = 0;
            int n2 = unsignedShort;
            while (i < n2) {
                this.b[n++] = a.readUnsignedShort();
                i = n;
                n2 = unsignedShort;
            }
            j = this;
        }
        final la a2 = j.A;
        final int unsignedShort2 = a.readUnsignedShort();
        this.E = new ArrayList();
        int n3;
        int k = n3 = 0;
        int n4 = unsignedShort2;
        while (k < n4) {
            ++n3;
            this.a(new K(a2, a));
            k = n3;
            n4 = unsignedShort2;
        }
        final int unsignedShort3 = a.readUnsignedShort();
        final int l = 0;
        this.d = new ArrayList();
        int n5 = l;
        int n6 = unsignedShort3;
        while (l < n6) {
            ++n5;
            this.g(new U(a2, a));
            n6 = unsignedShort3;
        }
        this.L = new ArrayList();
        final int unsignedShort4 = a.readUnsignedShort();
        int n8;
        int n7 = n8 = 0;
        int n9 = unsignedShort4;
        while (n7 < n9) {
            this.k(c.k(a2, a));
            n7 = ++n8;
            n9 = unsignedShort4;
        }
        this.g = this.A.l(this.h);
    }
    
    private /* synthetic */ void k(final U a) throws NC {
        final String k = a.k();
        final String a2 = a.a();
        final ListIterator listIterator = this.d.listIterator(0);
        while (listIterator.hasNext()) {
            if (k(a, k, a2, (U)listIterator.next(), listIterator)) {
                throw new NC(new StringBuilder().insert(0, i.g(I.k(c.p.f.l.g(a.k("GCSZJUBBF\u0016NSW^LR\u0019\u0016"))))).append(k).append(ru.excalibur.launcher.f.f.L.k(a.a(TA.Ca.a(c.k.g.a("&nh'"))))).append(this.g()).toString());
            }
        }
    }
    
    public U k() {
        return this.k("<clinit>");
    }
    
    public j(final DataInputStream a) throws IOException {
        this.k(a);
    }
    
    private static /* synthetic */ boolean k(final U a, String a, final String a, final U a, final ListIterator a) {
        if (!a.k().equals(a)) {
            return false;
        }
        if (!aa.k(a = a.a(), a)) {
            return false;
        }
        if (!a.equals(a)) {
            return false;
        }
        if (k(a)) {
            return true;
        }
        a.remove();
        return false;
    }
    
    public boolean a() {
        return (this.l & 0x400) != 0x0;
    }
    
    public U k(final String a) {
        final ArrayList d;
        final int size = (d = this.d).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final U u;
            if ((u = d.get(n)).k().equals(a)) {
                return u;
            }
            i = ++n;
            n2 = size;
        }
        return null;
    }
    
    public final void k(final Map a) {
        final String a2;
        if ((a2 = a.get(aa.C(this.g))) != null) {
            this.g = aa.g(a2);
        }
        this.A.k(a);
        c.k(this.L, a);
        final ArrayList d;
        final int size = (d = this.d).size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final U u = d.get(n);
            ++n;
            u.k(aa.k(u.a(), a));
            c.k(u.k(), a);
            i = n;
            n2 = size;
        }
        final ArrayList e;
        final int size2 = (e = this.E).size();
        int n3;
        int j = n3 = 0;
        int n4 = size2;
        while (j < n4) {
            final K k = e.get(n3);
            ++n3;
            k.k(aa.k(k.a(), a));
            c.k(k.k(), a);
            j = n3;
            n4 = size2;
        }
    }
    
    public List k() {
        return this.d;
    }
    
    public boolean k() {
        return (this.l & 0x10) != 0x0;
    }
    
    public void k() {
        final la k = this.k();
        final ArrayList l = new ArrayList();
        final c i;
        if ((i = this.k("RuntimeInvisibleAnnotations")) != null) {
            l.add(i.k(k, (Map)null));
        }
        final c j;
        if ((j = this.k("RuntimeVisibleAnnotations")) != null) {
            l.add(j.k(k, (Map)null));
        }
        final c m;
        if ((m = this.k("Signature")) != null) {
            l.add(m.k(k, (Map)null));
        }
        final ArrayList d;
        final int size = (d = this.d).size();
        int n2;
        int n = n2 = 0;
        int n3 = size;
        while (n < n3) {
            ((U)d.get(n2++)).a(k);
            n = n2;
            n3 = size;
        }
        final ArrayList e;
        final int size2 = (e = this.E).size();
        int n5;
        int n4 = n5 = 0;
        int n6 = size2;
        while (n4 < n6) {
            ((K)e.get(n5++)).k(k);
            n4 = n5;
            n6 = size2;
        }
        final la a = k;
        this.L = l;
        this.A = a;
    }
}
