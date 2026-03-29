// 
// Decompiled by Procyon v0.6.0
// 

package c.f.c;

import c.f.U;
import c.ca;
import c.f.h.f;
import c.h.M;
import c.f.h.J;
import c.p.f.l;
import c.f.f.B;
import java.lang.reflect.Proxy;
import java.lang.reflect.Method;
import c.y;
import java.lang.reflect.InvocationHandler;

public class A implements InvocationHandler
{
    private y a = a;
    private K k = a;
    private ClassLoader G = a;
    private static Method J;
    private static final String l = "java.lang.annotation.Annotation";
    private transient int A = a2;
    private transient Class H;
    
    public static Object k(final ClassLoader a, final Class a, y a, final K a) {
        a = (y)new A(a, a, a);
        return Proxy.newProxyInstance(a, new Class[] { a }, (InvocationHandler)a);
    }
    
    public K k() {
        return this.k;
    }
    
    static {
        A.J = null;
        try {
            A.J = Class.forName("java.lang.annotation.Annotation").getMethod(c.p.c.K.a(c.f.h.J.k(c.p.f.l.g(B.i.k("$E+D1J1B*E\u0011R5N")))), (Class<?>[])null);
        }
        catch (final Exception ex) {}
    }
    
    @Override
    public Object invoke(Object a, final Method a, final Object[] a) throws Throwable {
        a = a.getName();
        if (Object.class == a.getDeclaringClass()) {
            if (c.p.c.K.a(c.f.h.J.k(M.k(M.b("OP_@FR")))).equals(a)) {
                return new Boolean(this.k(a[0]));
            }
            if (f.a(B.k(c.p.f.l.g(B.i.k("(\u0019\u000f\u0002.\u001f2\u0011")))).equals(a)) {
                return this.k.toString();
            }
            if (c.p.c.K.a(c.f.h.J.k(M.k(M.b("B@YIiNND")))).equals(a)) {
                return new Integer(this.hashCode());
            }
        }
        else if (f.a(B.k(c.p.f.l.g(B.i.k("=\u00182\u0019(\u0017(\u001f3\u0018\b\u000f,\u0013")))).equals(a) && a.getParameterTypes().length == 0) {
            return this.k();
        }
        final c.f.c.B k;
        if ((k = this.k.k((String)a)) == null) {
            return this.k((String)a, a);
        }
        return k.k(this.G, this.a, a);
    }
    
    @Override
    public int hashCode() {
        if (this.A == Integer.MIN_VALUE) {
            int a = 0;
            this.k();
            final Method[] declaredMethods = this.H.getDeclaredMethods();
            int i;
            int n = i = 0;
            Method[] array = declaredMethods;
            while (i < array.length) {
                final String name = declaredMethods[n].getName();
                int n2 = 0;
                final c.f.c.B k = this.k.k(name);
                Object j = null;
                Object l = null;
                Label_0194: {
                    try {
                        if (k != null) {
                            j = k.k(this.G, this.a, declaredMethods[n]);
                        }
                        if (j == null) {
                            j = (l = this.k(name, declaredMethods[n]));
                            break Label_0194;
                        }
                    }
                    catch (final RuntimeException ex) {
                        throw ex;
                    }
                    catch (final Exception ex2) {
                        throw new RuntimeException(new StringBuilder().insert(0, c.p.c.K.a(c.f.h.J.k(M.k(M.b("dXSES\nSOUXHOWCOM\u0001\\@FTO\u0001"))))).append(name).append(f.a(B.k(c.p.f.l.g(B.i.k("|\u00103\u0004|\u00172\u00183\u0002=\u00025\u00192V"))))).append(this.k.k()).toString(), ex2);
                    }
                    l = j;
                }
                int n3 = 0;
                Label_0231: {
                    if (l != null) {
                        if (j.getClass().isArray()) {
                            n2 = k(j);
                            n3 = a;
                            break Label_0231;
                        }
                        n2 = j.hashCode();
                    }
                    n3 = a;
                }
                final int n4 = 127;
                final String s = name;
                ++n;
                a = n3 + (n4 * s.hashCode() ^ n2);
                i = n;
                array = declaredMethods;
            }
            this.A = a;
        }
        return this.A;
    }
    
    private /* synthetic */ Class k() {
        if (this.H == null) {
            final String k = this.k.k();
            try {
                this.H = this.G.loadClass(k);
                final A a = this;
                return a.H;
            }
            catch (final ClassNotFoundException ex) {
                final NoClassDefFoundError noClassDefFoundError = new NoClassDefFoundError(new StringBuilder().insert(0, f.a(B.k(M.k(M.b("v\u000eA\u0013A\\_\u0013R\u0018Z\u0012T\\R\u0012]\u0013G\u001dG\u0015\\\u0012\u0013\u001f_\u001d@\u000f\t\\"))))).append(k).toString());
                noClassDefFoundError.setStackTrace(ex.getStackTrace());
                throw noClassDefFoundError;
            }
        }
        final A a = this;
        return a.H;
    }
    
    public String k() {
        return this.k.k();
    }
    
    private static /* synthetic */ int k(final Object a) {
        if (a == null) {
            return 0;
        }
        int n = 1;
        final Object[] array = (Object[])a;
        int n2;
        int i = n2 = 0;
        Object[] array2 = array;
        while (i < array2.length) {
            int hashCode = 0;
            if (array[n2] != null) {
                hashCode = array[n2].hashCode();
            }
            final int n3 = 31;
            ++n2;
            n = n3 * n + hashCode;
            i = n2;
            array2 = array;
        }
        return n;
    }
    
    private /* synthetic */ Object k(final String a, final Method a) throws ClassNotFoundException, RuntimeException {
        final String k = this.k.k();
        if (this.a != null) {
            try {
                final U i;
                final c.f.J j;
                if ((i = this.a.b(k).k().k(a)) != null && (j = (c.f.J)i.k("AnnotationDefault")) != null) {
                    return j.k().k(this.G, this.a, a);
                }
            }
            catch (final ca ca) {
                throw new RuntimeException(new StringBuilder().insert(0, c.p.c.K.a(c.f.h.J.k(c.p.f.l.g(B.i.k("&J+E*_eM,E!\u000b$\u000b&G$X6\u000b#B)N\u007f\u000b"))))).append(k).toString());
            }
        }
        throw new RuntimeException(new StringBuilder().insert(0, f.a(B.k(M.k(M.b("]\u0013\u0013\u0018V\u001aR\t_\b\u0013\nR\u0010F\u0019\t\\"))))).append(k).append(c.p.c.K.a(c.f.h.J.k(c.p.f.l.g(B.i.k("\u0005"))))).append(a).append(f.a(B.k(M.k(M.b("\u001bU"))))).toString());
    }
    
    private /* synthetic */ boolean k(final Object a) throws Exception {
        if (a == null) {
            return false;
        }
        final InvocationHandler invocationHandler;
        if (a instanceof Proxy && (invocationHandler = Proxy.getInvocationHandler(a)) instanceof A) {
            return this.k.equals(((A)invocationHandler).k);
        }
        if (!this.k().equals(c.f.c.A.J.invoke(a, (Object[])null))) {
            return false;
        }
        final Method[] declaredMethods = this.H.getDeclaredMethods();
        int n;
        int i = n = 0;
        Method[] array = declaredMethods;
        while (i < array.length) {
            final String name = declaredMethods[n].getName();
            final c.f.c.B k = this.k.k(name);
            Object o = null;
            Object invoke;
            Object o2;
            try {
                if (k != null) {
                    o = k.k(this.G, this.a, declaredMethods[n]);
                }
                if (o == null) {
                    o = this.k(name, declaredMethods[n]);
                }
                invoke = declaredMethods[n].invoke(a, (Object[])null);
                o2 = o;
            }
            catch (final RuntimeException ex) {
                throw ex;
            }
            catch (final Exception ex2) {
                throw new RuntimeException(new StringBuilder().insert(0, f.a(c.f.h.J.k(M.k(B.i.k("Y^nCn\fnIh^uIjErK<Z}@iI<"))))).append(name).append(c.p.c.K.a(B.k(c.p.f.l.g(M.b("z-59z*4%5?;?3$4k"))))).append(this.k.k()).toString(), ex2);
            }
            if (o2 == null && invoke != null) {
                return false;
            }
            if (o != null && !o.equals(invoke)) {
                return false;
            }
            i = ++n;
            array = declaredMethods;
        }
        return true;
    }
}
