// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.util.Enumeration;
import java.net.URL;
import java.util.Iterator;
import c.f.c.K;
import java.security.PrivilegedActionException;
import ru.excalibur.launcher.f.f.i;
import java.security.PrivilegedExceptionAction;
import java.security.AccessController;
import c.h.f.B;
import c.f.La;
import c.f.j;
import java.io.BufferedInputStream;
import java.io.InputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.InvocationTargetException;
import java.security.ProtectionDomain;
import java.io.File;
import c.f.aa;
import java.util.Hashtable;
import java.util.ArrayList;
import java.lang.reflect.Method;

public class y
{
    private static Method L;
    private static final int h = 100;
    private static y M;
    private ArrayList f;
    public static boolean E;
    public static boolean K;
    private static Method D;
    protected F B;
    protected Hashtable a;
    private static final int k = 191;
    public boolean G;
    private Hashtable J;
    protected y l;
    private int A;
    private static Method H;
    
    public f d(final String a) throws ca {
        if (a.charAt(0) == '[') {
            return aa.k(a, this);
        }
        return this.b(a);
    }
    
    protected synchronized f a(final String a, final boolean a) throws ca {
        final f k;
        if (a && (k = this.k(a)) != null) {
            return k;
        }
        final f a2;
        if (!this.G && this.l != null && (a2 = this.l.a(a, a)) != null) {
            return a2;
        }
        f a3;
        if ((a3 = this.k(a, a)) != null) {
            if (a) {
                this.k(a3.k(), a3, false);
            }
            return a3;
        }
        if (this.G && this.l != null) {
            a3 = this.l.a(a, a);
        }
        return a3;
    }
    
    public void k(final L a) {
        this.B.k(a);
    }
    
    public ClassLoader a() {
        return k();
    }
    
    public f[] k(final String[] a) throws ca {
        if (a == null) {
            return new f[0];
        }
        final int length;
        final f[] array = new f[length = a.length];
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final f[] array2 = array;
            final int n3 = n++;
            array2[n3] = this.b(a[n3]);
            i = n;
            n2 = length;
        }
        return array;
    }
    
    synchronized f G(final String a) {
        this.a(a);
        final E a2 = new E(a, this, false, null);
        this.k(a, a2, true);
        return a2;
    }
    
    public L a(final L a) {
        return this.B.k(a);
    }
    
    public L a(final String a) throws ca {
        return this.B.a(a);
    }
    
    public void b(final String a) throws ca {
        final char pathSeparatorChar = File.pathSeparatorChar;
        int n = 0;
        String s = a;
        char c = pathSeparatorChar;
        int n2 = n;
        int index;
        while ((index = s.indexOf(c, n2)) >= 0) {
            this.k(a.substring(n, index));
            n = index + 1;
            s = a;
            c = pathSeparatorChar;
            n2 = n;
        }
        this.k(a.substring(n));
    }
    
    public f k(final String a, final String a) throws ca {
        final f a2;
        if ((a2 = this.a(a, false)) == null) {
            throw new ca(a);
        }
        if (a2 instanceof h) {
            ((h)a2).k(this);
        }
        final h h = (h)a2;
        h.b(a);
        return h;
    }
    
    f D(final String a) {
        f f;
        if ((f = this.k(a)) == null && !this.G && this.l != null) {
            try {
                f = this.l.a(a, true);
                return f;
            }
            catch (final ca ca) {}
        }
        return f;
    }
    
    @Deprecated
    public Class k(final f a, final ClassLoader a) throws M {
        return this.k(a, a, null);
    }
    
    public L k(final L a) {
        return this.B.a(a);
    }
    
    public void k(ClassLoader a, String a2) throws M {
        a2 = (String)new Object[] { a2, null, null, null, null, null, null, null };
        try {
            k(y.H, a, (Object[])(Object)a2);
            return;
        }
        catch (final InvocationTargetException a2) {
            if ((a = (ClassLoader)((InvocationTargetException)a2).getTargetException()) == null) {
                a = (ClassLoader)a2;
            }
            else if (a instanceof IllegalArgumentException) {
                return;
            }
        }
        catch (final Exception a2) {
            a = (ClassLoader)a2;
        }
        throw new M((Throwable)a);
    }
    
    public synchronized f a(final String a, f a) throws RuntimeException {
        this.a(a);
        a = new d(a, this, true, a);
        this.k(a, a, true);
        return a;
    }
    
    void k(final String a, final OutputStream a) throws ca, IOException, M {
        this.B.k(a, a);
    }
    
    static ClassLoader k() {
        return Thread.currentThread().getContextClassLoader();
    }
    
    public f a(InputStream a) throws IOException, RuntimeException {
        this.k();
        a = new BufferedInputStream(a);
        final InputStream inputStream = a = (InputStream)new h(a, this);
        ((f)inputStream).I();
        final String k;
        final f d;
        if ((d = this.D(k = ((f)inputStream).k())) != null) {
            return d;
        }
        this.k(k, (f)a, true);
        return (f)a;
    }
    
    public f I(final String a2) {
        f f = null;
        f a3;
        if (a2 == null) {
            a3 = (f = null);
        }
        else {
            try {
                f = (a3 = this.a(a2, true));
            }
            catch (final ca a2) {
                a3 = f;
            }
        }
        if (a3 != null) {
            f.g();
        }
        return f;
    }
    
    void k(final String a, final String a, final String a) {
        if (this.J == null) {
            this.J = new Hashtable();
        }
        this.J.put(a, new Object[] { a, a });
    }
    
    InputStream k(final String a) throws ca {
        return this.B.k(a);
    }
    
    public synchronized f k(final String a, f a) throws RuntimeException {
        this.a(a);
        a = new d(a, this, false, a);
        this.k(a, a, true);
        return a;
    }
    
    public f l(final String a) throws RuntimeException {
        return this.k(a, (f)null);
    }
    
    public L k(final String a) throws ca {
        return this.B.k(a);
    }
    
    public f C(String a2) throws RuntimeException {
        try {
            final String s = a2 = (String)this.a(a2, this.b("java.lang.annotation.Annotation"));
            ((f)s).k(((f)s).k() | 0x2000);
            return (f)a2;
        }
        catch (final ca a2) {
            throw new RuntimeException(((Throwable)a2).getMessage(), (Throwable)a2);
        }
    }
    
    public void g(final String a) {
        this.f.add(a);
    }
    
    public f b(final String a) throws ca {
        final f f;
        if ((f = ((a == null) ? null : this.a(a, true))) == null) {
            throw new ca(a);
        }
        final f f2 = f;
        f2.g();
        return f2;
    }
    
    public f k(j a, final boolean a) throws RuntimeException {
        this.k();
        final j j = a = (j)new h(a, this);
        ((f)j).I();
        final String k = ((f)j).k();
        if (a) {
            this.a(k);
        }
        this.k(k, (f)a, true);
        return (f)a;
    }
    
    public void a() {
        (this.f = new ArrayList()).add(c.h.f.B.a(La.a(c.c.f.M.b(c.h.M.b("]!A!\u0019,V.P")))));
    }
    
    static {
        try {
            AccessController.doPrivileged((PrivilegedExceptionAction<Object>)new J());
        }
        catch (final PrivilegedActionException ex) {
            throw new RuntimeException(c.p.h.B.k(La.a(c.c.f.M.b(i.g("bKoDn^!CoCuC`FhPd\nBF`YrznEm")))), ex.getException());
        }
        y.E = false;
        y.K = true;
        y.M = null;
    }
    
    protected f k(String a, final boolean a) {
        if (a.charAt(0) == '[') {
            a = aa.I(a);
        }
        if (a.endsWith(c.p.h.B.k(ru.excalibur.launcher.f.c.c.L.g(c.f.c.K.g(c.h.M.b(":&")))))) {
            final int n = 0;
            final String s = a;
            final String substring = s.substring(n, s.indexOf(91));
            if ((!a || this.k(substring) == null) && this.k(substring) == null) {
                return null;
            }
            return new z(a, this);
        }
        else {
            if (this.k(a) == null) {
                return null;
            }
            return new h(a, this);
        }
    }
    
    protected f g(final String a) {
        return this.a.remove(a);
    }
    
    public static synchronized y k() {
        if (y.M == null) {
            (y.M = new y(null)).k();
        }
        return y.M;
    }
    
    public f a(final String a) throws RuntimeException {
        return this.a(a, null);
    }
    
    public Class k(final f a, final ClassLoader a, final ProtectionDomain a) throws M {
        try {
            final byte[] k = a.k();
            Method a2;
            ClassLoader a3;
            Object[] a4;
            if (a == null) {
                final Method l = y.L;
                final Object[] array = { a.k(), k, new Integer(0), new Integer(k.length) };
                a2 = l;
                a3 = a;
                a4 = array;
            }
            else {
                final Method d = y.D;
                final Object[] array2 = { a.k(), k, new Integer(0), new Integer(k.length), a };
                a2 = d;
                a3 = a;
                a4 = array2;
            }
            return (Class)k(a2, a3, a4);
        }
        catch (final RuntimeException ex) {
            throw ex;
        }
        catch (final InvocationTargetException ex2) {
            throw new M(ex2.getTargetException());
        }
        catch (final Exception a5) {
            throw new M(a5);
        }
    }
    
    public Da k(final String a, final String a) throws ca {
        return this.b(a).k(a);
    }
    
    public f k(final InputStream a) throws IOException, RuntimeException {
        return this.k(a, true);
    }
    
    protected f k(final String a) {
        return this.a.get(a);
    }
    
    protected void k(final String a, final f a, final boolean a) {
        this.a.put(a, a);
    }
    
    void a(final String a) throws RuntimeException {
        f k;
        if ((k = this.k(a)) == null) {
            if (!this.G && this.l != null) {
                f a2;
                try {
                    k = (a2 = this.l.a(a, true));
                }
                catch (final ca ca) {
                    a2 = k;
                }
                if (a2 != null) {
                    throw new RuntimeException(new StringBuilder().insert(0, a).append(c.h.f.B.a(ru.excalibur.launcher.f.c.c.L.g(c.c.f.M.b(i.g("\u000f:\\sF=\u000f2\u000f#N!J=[sl?N \\\u0003@<C}\u000fsz Js[;Js_2]6A'\u0001"))))).toString());
                }
            }
        }
        else if (k.b()) {
            throw new RuntimeException(new StringBuilder().insert(0, a).append(c.p.h.B.k(La.a(c.f.c.K.g(c.h.M.b("QP\r\u0002\u0004\n\u000e\u001eK\u0013\u0007\u0011\u0018\u0003KX\b\u0011\u0005\u001e\u0004\u0004K\u0015\u000f\u0019\u001fY"))))).toString());
        }
    }
    
    synchronized void k(String a, final f a) {
        if (this.k(a) == a) {
            this.g(a);
        }
        final String a2 = a = a.k();
        this.a(a);
        this.k(a2, a, false);
    }
    
    public f k(final j a) throws RuntimeException {
        return this.k(a, true);
    }
    
    public y() {
        this(null);
    }
    
    public Iterator k() {
        return this.f.iterator();
    }
    
    @Deprecated
    public void k(final String a) {
    }
    
    public URL k(final String a) {
        return this.B.k(a);
    }
    
    public L k() {
        return this.B.k();
    }
    
    @Override
    public String toString() {
        return this.B.toString();
    }
    
    public y(final boolean a) {
        this(null);
        if (a) {
            this.k();
        }
    }
    
    public f k(InputStream a, final boolean a) throws IOException, RuntimeException {
        this.k();
        a = new BufferedInputStream(a);
        final InputStream inputStream = a = (InputStream)new h(a, this);
        ((f)inputStream).I();
        final String k = ((f)inputStream).k();
        if (a) {
            this.a(k);
        }
        this.k(k, (f)a, true);
        return (f)a;
    }
    
    void k() {
        if (this.A++ > 100) {
            this.A = 0;
            final Enumeration elements;
            Enumeration enumeration = elements = this.a.elements();
            while (enumeration.hasMoreElements()) {
                ((f)elements.nextElement()).l();
                enumeration = elements;
            }
        }
    }
    
    private static synchronized /* synthetic */ Object k(final Method a, ClassLoader a, final Object[] a) throws Exception {
        a.setAccessible(true);
        try {
            final Object invoke;
            a = (ClassLoader)(invoke = a.invoke(a, a));
            a.setAccessible(false);
            return invoke;
        }
        finally {
            a.setAccessible(false);
        }
    }
    
    public y(y a) {
        final y l = a;
        final Hashtable j = null;
        final boolean g = false;
        this.G = g;
        this.J = j;
        this.a = new Hashtable(191);
        this.B = new F();
        this.l = l;
        if (l == null) {
            a = (y)(Object)c.f.B;
            int n;
            int i = n = 0;
            y y = a;
            while (i < y.length) {
                this.a.put(a[n].k(), a[n]);
                i = ++n;
                y = a;
            }
        }
        final int a2 = 0;
        this.J = null;
        this.A = a2;
        this.a();
    }
    
    public Class k(final f a) throws M {
        return this.k(a, this.a());
    }
    
    public Object[] k(final String a) {
        if (this.J == null) {
            this.J = new Hashtable();
        }
        return this.J.get(a);
    }
}
