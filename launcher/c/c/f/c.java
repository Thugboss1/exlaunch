// 
// Decompiled by Procyon v0.6.0
// 

package c.c.f;

import java.util.Collections;
import java.util.Collection;
import java.lang.reflect.Field;
import java.util.Set;
import java.util.HashSet;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import c.f.NC;
import c.f.Za;
import java.io.ByteArrayOutputStream;
import c.f.A;
import java.lang.reflect.Constructor;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import c.M;
import c.f.K;
import c.f.j;
import c.f.ca;
import c.f.aa;
import java.util.ArrayList;
import java.lang.reflect.InvocationTargetException;
import c.f.Q;
import c.q;
import c.a.H;
import c.f.Sa;
import c.p.i;
import ru.excalibur.launcher.j.B;
import c.N;
import java.util.Map;
import java.util.Iterator;
import java.security.ProtectionDomain;
import c.f.U;
import c.f.la;
import java.lang.reflect.Method;
import c.f.mb;
import java.lang.reflect.AccessibleObject;
import java.util.List;
import java.util.Comparator;
import java.util.WeakHashMap;

public class c
{
    private static char[] X;
    private byte[] t;
    private String U;
    private static final String x = "J";
    public String W;
    private String Z;
    private g r;
    private static final String z = "setHandler";
    private static final String p;
    private l n;
    private static final String w;
    private static final String s = "_filter_signature";
    private static final String i = "handler";
    public static L c;
    private static final String I;
    public static volatile boolean F;
    private static final Class b;
    private boolean m;
    private Class e;
    private static final long d = -1L;
    private static WeakHashMap j;
    public static volatile boolean g;
    private Class C;
    private static final String L = "default_interceptor";
    private static final String h = "getHandler";
    private String M;
    private static final String f = "getHandler:()";
    private static Comparator E;
    private boolean K;
    private static final String D = "serialVersionUID";
    private boolean B;
    private static final String a = "_methods_";
    private List k;
    private static final String G = "[Ljava/lang/reflect/Method;";
    public static a J;
    private static final String l = "[B";
    private Class[] A;
    private static final String H = "c.c.f.m";
    
    private /* synthetic */ void k(String a2, final Object a) {
        if (this.e != null && a != null) {
            try {
                a2 = (String)this.e.getField(a2);
                final boolean a3 = false;
                final String a4 = a2;
                final Object o = null;
                c.c.f.e.k((AccessibleObject)a2, true);
                ((Field)a4).set(o, a);
                c.c.f.e.k((AccessibleObject)a4, a3);
            }
            catch (final Exception a2) {
                throw new RuntimeException((Throwable)a2);
            }
        }
    }
    
    static byte[] k(final Class a) {
        return (byte[])k(a, "_filter_signature");
    }
    
    @Deprecated
    public void k(final g a) {
        if (this.m && a != null) {
            final Class e = null;
            this.m = false;
            this.e = e;
        }
        this.k("default_interceptor", this.r = a);
    }
    
    protected ProtectionDomain k() {
        Class<? extends c> class1 = null;
        if (this.C != null && !this.C.getName().equals("java.lang.Object")) {
            final Class c = this.C;
        }
        else if (this.A != null && this.A.length > 0) {
            final Class c = this.A[0];
        }
        else {
            class1 = this.getClass();
        }
        return class1.getProtectionDomain();
    }
    
    public void k(final Class[] a) {
        final byte[] t = null;
        this.A = a;
        this.t = t;
    }
    
    private /* synthetic */ void k(final byte[] a) {
        this.a();
        if (a.length != this.k.size() + 7 >> 3) {
            throw new RuntimeException(Sa.a(c.f.c.B.k(c.a.H.k(ru.excalibur.launcher.f.d.f.g.k("]\u0016B\u0019X\u0011PXR\u0011X\fQ\n\u0014\u000b]\u001fZ\u0019@\rF\u001d\u0014\u0014Q\u0016S\f\\XR\u0017FXP\u001dG\u001dF\u0011U\u0014]\u0002Q\u001c\u0014\bF\u0017L\u0001\u0014\u001bX\u0019G\u000b")))));
        }
        this.t = a;
    }
    
    public void a(final l a) {
        final byte[] t = null;
        this.n = a;
        this.t = t;
    }
    
    public Object k(final Class[] a, final Object[] a) throws NoSuchMethodException, IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
        return this.a().getConstructor((Class<?>[])a).newInstance(a);
    }
    
    public boolean a() {
        return this.B;
    }
    
    public void a(final boolean a) {
        this.B = a;
    }
    
    public void k(final Class a) {
        final byte[] t = null;
        this.C = a;
        this.t = t;
    }
    
    protected ClassLoader a() {
        return c.c.f.c.c.k(this);
    }
    
    private /* synthetic */ void a(final ClassLoader a) {
        final String k = this.k(this.C, this.A, this.t, this.B);
        HashMap hashMap;
        if ((hashMap = c.c.f.c.j.get(a)) == null) {
            hashMap = new HashMap();
            c.c.f.c.j.put(a, hashMap);
        }
        final Object object;
        if ((object = (G)hashMap.get(k)) != null) {
            this.e = (Class)object.l.get();
            if (this.e != null) {
                return;
            }
        }
        this.k(a);
        hashMap.put(k, new Object(this.t, this.e, this.B) {
            WeakReference l = new WeakReference((T)a);
            byte[] A = a;
            boolean H = a;
        });
    }
    
    public void k(final boolean a) {
        if (this.r != null && a) {
            throw new RuntimeException(q.a(c.p.i.a(ru.excalibur.launcher.j.B.b(N.A.k("]E]LWJY\u0004]EPJQP\u001eF[\u0004[J_FRAZ\u0004WB\u001ePVA\u001eB_GJKL]\u001e@[B_QRP\u001eMPP[V]ANPQV\u001eL_W\u001eF[AP\u0004MAJ")))));
        }
        this.m = a;
    }
    
    private static /* synthetic */ Object k(final Class a, String a2) {
        try {
            a2 = (String)a.getField(a2);
            final Object o = null;
            final String s = a2;
            ((AccessibleObject)s).setAccessible(true);
            final Object value = ((Field)s).get(o);
            ((AccessibleObject)s).setAccessible(false);
            return value;
        }
        catch (final Exception a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    public Class k(final l a) {
        this.k(a);
        return this.g();
    }
    
    private /* synthetic */ void k(final ClassLoader a) {
        this.g();
        try {
            final j k = this.k();
            if (this.W != null) {
                c.c.f.b.a(k, this.W);
            }
            final String a2 = "_filter_signature";
            this.e = c.c.f.b.k(k, a, this.k());
            this.k(a2, this.t);
            if (!this.m) {
                this.k("default_interceptor", this.r);
            }
        }
        catch (final M m) {
            throw new RuntimeException(m.getMessage(), m);
        }
    }
    
    private /* synthetic */ Class g() {
        final Class e;
        if ((e = this.e) == null) {
            final ClassLoader a = this.a();
            final WeakHashMap j = c.c.f.c.j;
            synchronized (j) {
                c c;
                if (this.m) {
                    c = this;
                    this.a(a);
                }
                else {
                    c = this;
                    this.k(a);
                }
                final Class e2 = c.e;
                this.e = null;
                return e2;
            }
        }
        return e;
    }
    
    private static /* synthetic */ String a(final String a) {
        final int lastIndex;
        if ((lastIndex = a.lastIndexOf(46)) < 0) {
            return null;
        }
        return a.substring(0, lastIndex);
    }
    
    public Class a() {
        if (this.t == null) {
            this.k(this.n);
        }
        return this.g();
    }
    
    public Object k(Class[] a, final Object[] a, final g a) throws NoSuchMethodException, IllegalArgumentException, InstantiationException, IllegalAccessException, InvocationTargetException {
        ((c.c.f.B)(a = this.k((Class[])a, a))).k(a);
        return a;
    }
    
    public boolean k() {
        return this.m;
    }
    
    private /* synthetic */ void k(final l a) {
        this.a();
        final int size;
        this.t = new byte[(size = this.k.size()) + 7 >> 3];
        int a2;
        int i = a2 = 0;
        int n = size;
        while (i < n) {
            final Method a3;
            final int modifiers;
            if (!Modifier.isFinal(modifiers = (a3 = ((Map.Entry<K, Method>)this.k.get(a2)).getValue()).getModifiers()) && !Modifier.isStatic(modifiers) && k(modifiers, this.Z, a3) && (a == null || a.k(a3))) {
                this.k(this.t, a2);
            }
            i = ++a2;
            n = size;
        }
    }
    
    private static /* synthetic */ boolean k(final int a, String a, Member a) {
        if ((a & 0x2) != 0x0) {
            return false;
        }
        if ((a & 0x5) != 0x0) {
            return true;
        }
        a = a(a);
        a = (Member)a(a.getDeclaringClass().getName());
        if (a == null) {
            return a == null;
        }
        return a.equals(a);
    }
    
    public Class[] k() {
        return this.A;
    }
    
    static {
        b = Object.class;
        w = 'L' + g.class.getName().replace('.', '/') + ';';
        I = new StringBuilder().insert(0, q.a(c.f.c.B.k(c.a.H.k(ru.excalibur.launcher.f.d.f.g.k("5"))))).append(c.c.f.c.w).append(Sa.a(c.p.i.a(B.b(N.A.k("/\r"))))).toString();
        p = new StringBuilder().insert(0, q.a(c.f.c.B.k(c.a.H.k(ru.excalibur.launcher.f.d.f.g.k(">4"))))).append(c.c.f.c.w).toString();
        c.c.f.c.F = true;
        c.c.f.c.g = true;
        c.c.f.c.j = new WeakHashMap();
        c.c.f.c.X = new char[] { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
        c.c.f.c.c = new c.c.f.K();
        c.c.f.c.J = new D();
        c.c.f.c.E = new C();
    }
    
    private /* synthetic */ HashMap k(final Class a, final Class[] a) {
        final HashMap hashMap = new HashMap();
        final HashSet set = new HashSet();
        int n;
        int i = n = 0;
        Class[] array = a;
        while (i < array.length) {
            this.k(hashMap, a[n], set);
            i = ++n;
            array = a;
        }
        this.k(hashMap, a, set);
        return hashMap;
    }
    
    public String k(Class a, Class[] a, byte[] a, final boolean a) {
        final StringBuffer sb = new StringBuffer();
        if (a != null) {
            sb.append(((Class)a).getName());
        }
        sb.append(Sa.a(c.p.i.a(c.a.H.k(ru.excalibur.launcher.f.d.f.g.k("1")))));
        int i;
        a = (i = 0);
        int n = a;
        while (i < n.length) {
            sb.append(a[a].getName());
            ++a;
            sb.append(q.a(c.f.c.B.k(ru.excalibur.launcher.j.B.b(N.A.k("w")))));
            i = a;
            n = a;
        }
        int j = a = 0;
        byte[] array = a;
        while (j < array.length) {
            final StringBuffer sb2 = sb;
            final int n2 = (a = a[a]) & 0xF;
            final int n3 = a >> 4 & 0xF;
            ++a;
            a = n3;
            sb2.append(c.c.f.c.X[n2]);
            sb.append(c.c.f.c.X[a]);
            j = a;
            array = a;
        }
        if (a) {
            sb.append(Sa.a(c.p.i.a(c.a.H.k(ru.excalibur.launcher.f.d.f.g.k("m|")))));
        }
        return sb.toString();
    }
    
    public static g k(final c.c.f.B a) {
        try {
            final Field declaredField = a.getClass().getDeclaredField("handler");
            declaredField.setAccessible(true);
            final Object value = declaredField.get(a);
            declaredField.setAccessible(false);
            return (g)value;
        }
        catch (final Exception ex) {
            throw new RuntimeException(ex);
        }
    }
    
    protected ClassLoader k() {
        ClassLoader classLoader = null;
        ClassLoader classLoader2;
        if (this.C != null && !this.C.getName().equals("java.lang.Object")) {
            classLoader2 = (classLoader = this.C.getClassLoader());
        }
        else {
            if (this.A != null && this.A.length > 0) {
                classLoader = this.A[0].getClassLoader();
            }
            classLoader2 = classLoader;
        }
        if (classLoader2 == null && (classLoader = this.getClass().getClassLoader()) == null && (classLoader = Thread.currentThread().getContextClassLoader()) == null) {
            classLoader = ClassLoader.getSystemClassLoader();
        }
        return classLoader;
    }
    
    public static boolean k(final Class a) {
        return c.c.f.B.class.isAssignableFrom(a);
    }
    
    public c() {
        final String w = null;
        final Class e = null;
        final boolean k = false;
        final List list = null;
        final g g = null;
        final Class[] array = null;
        this.C = array;
        this.A = array;
        this.n = (l)g;
        this.r = g;
        this.t = (byte[])(Object)list;
        this.k = list;
        this.K = k;
        this.e = e;
        this.W = w;
        this.m = c.c.f.c.F;
        this.B = c.c.f.c.g;
    }
    
    Class k(final byte[] a) {
        this.k(a);
        return this.g();
    }
    
    private /* synthetic */ void a() {
        final boolean k = false;
        this.k();
        this.K = k;
        Collections.sort((List<Object>)(this.k = new ArrayList(this.k(this.C, this.A).entrySet())), c.c.f.c.E);
    }
    
    private /* synthetic */ void k() {
        if (this.A == null) {
            this.A = new Class[0];
        }
        c c;
        if (this.C == null) {
            this.C = c.c.f.c.b;
            this.U = this.C.getName();
            this.Z = ((this.A.length == 0) ? this.U : this.A[0].getName());
            c = this;
        }
        else {
            c = this;
            this.U = this.C.getName();
            this.Z = this.U;
        }
        if (Modifier.isFinal(c.C.getModifiers())) {
            throw new RuntimeException(new StringBuilder().insert(0, this.U).append(Sa.a(c.f.c.B.k(ru.excalibur.launcher.j.B.b(N.A.k("\b\f[EN\fF\u0004D"))))).toString());
        }
        if (this.Z.startsWith(q.a(c.p.i.a(c.a.H.k(ru.excalibur.launcher.f.d.f.g.k("\u0004\u0014\u0018\u0014@")))))) {
            this.Z = Sa.a(c.f.c.B.k(ru.excalibur.launcher.j.B.b(N.A.k("\nZ\u0002\u0006\u000fI\u0013I\u0016[\f[\u0011\u0006\u0011E\u0015\u0006")))) + this.Z;
        }
    }
    
    public Class k() {
        return this.C;
    }
    
    private /* synthetic */ void k(byte[] a, int a) {
        final int n;
        if ((n = a >> 3) < a.length) {
            a &= 0x7;
            a = 1 << a;
            final byte[] array = a;
            a = (byte[])(Object)array[n];
            array[n] = (byte)(a | a);
        }
    }
}
