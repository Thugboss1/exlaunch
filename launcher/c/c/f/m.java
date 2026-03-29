// 
// Decompiled by Procyon v0.6.0
// 

package c.c.f;

import java.io.Serializable;
import c.Z;
import c.f.Yc;
import c.G;
import c.p.h.L;
import java.io.InvalidClassException;
import java.lang.reflect.Method;

public class m
{
    public static g H;
    
    public static String k(final String a, final Class a) {
        final StringBuffer a2 = new StringBuffer(a);
        k(a2, a);
        return a2.toString();
    }
    
    private static /* synthetic */ Method C(final Class a, final String a, final String a) {
        final Method b;
        if ((b = b(a, a, a)) != null) {
            return b;
        }
        final Class superclass;
        final Method c;
        if ((superclass = a.getSuperclass()) != null && (c = C(superclass, a, a)) != null) {
            return c;
        }
        return g(a, a, a);
    }
    
    public static d k(final Object a) throws InvalidClassException {
        final Class<?> class1 = a.getClass();
        g a2 = null;
        if (a instanceof i) {
            a2 = ((i)a).k();
        }
        else if (a instanceof B) {
            a2 = c.k((B)a);
        }
        final Class<?> clazz = class1;
        return new d(clazz, c.k((Class)clazz), a2);
    }
    
    private static /* synthetic */ void k(final Class a, final String a, final String a) {
        throw new RuntimeException(new StringBuilder().insert(0, ru.excalibur.launcher.f.f.L.k(G.k(c.f.c.B.b(L.b("\u0005\u0018\u001fW\r\u0018\u001e\u0019\u000fW"))))).append(a).append(ru.excalibur.launcher.d.g.a(ru.excalibur.launcher.f.c.f.B.g(Z.b(Yc.b.k("X"))))).append(a).append(ru.excalibur.launcher.f.f.L.k(G.k(c.f.c.B.b(L.b("K\u001e\u0005W"))))).append(a.getName()).toString());
    }
    
    private static /* synthetic */ Method b(final Class a, final String a, final String a) {
        final Method[] k;
        final int length = (k = e.k(a)).length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            if (k[n].getName().equals(a) && k(k[n]).equals(a)) {
                return k[n];
            }
            i = ++n;
            n2 = length;
        }
        return null;
    }
    
    public static void k(final Class a, final String a, final String a, final int a, final String a, final Method[] a) {
        a[a + 1] = ((a == null) ? null : k(a, a, a));
        a[a] = a(a, a, a);
    }
    
    private static /* synthetic */ Method g(final Class a, final String a, final String a) {
        Method c = null;
        final Class[] interfaces = a.getInterfaces();
        int n;
        int i = n = 0;
        Class[] array = interfaces;
        while (i < array.length) {
            if ((c = C(interfaces[n], a, a)) != null) {
                return c;
            }
            i = ++n;
            array = interfaces;
        }
        return c;
    }
    
    public static Method a(final Class a, final String a, final String a) {
        Method method;
        if ((method = C(a.getSuperclass(), a, a)) == null) {
            method = g(a, a, a);
        }
        if (method == null) {
            k(a, a, a);
        }
        return method;
    }
    
    public static Method a(final Object a, final String a, final String a) {
        return a(a.getClass(), a, a);
    }
    
    public static String k(final Method a) {
        return k(a.getParameterTypes(), a.getReturnType());
    }
    
    @Deprecated
    public static Method k(final Object a, final String a, final String a) {
        final Method b;
        if ((b = b(a.getClass(), a, a)) == null) {
            k((Class)a.getClass(), a, a);
        }
        return b;
    }
    
    static {
        m.H = new g() {
            @Override
            public Object k(final Object a, final Method a, final Method a, final Object[] a) throws Exception {
                return a.invoke(a, a);
            }
        };
    }
    
    @Deprecated
    public static void k(final Object a, final String a, final String a, final int a, final String a, final Method[] a) {
        a[a + 1] = ((a == null) ? null : k(a, a, a));
        a[a] = a(a, a, a);
    }
    
    private static /* synthetic */ void k(final StringBuffer a, final Class a) {
        if (a.isArray()) {
            a.append('[');
            k(a, a.getComponentType());
            return;
        }
        if (!a.isPrimitive()) {
            a.append('L').append(a.getName().replace('.', '/')).append(';');
            return;
        }
        if (a == Void.TYPE) {
            a.append('V');
            return;
        }
        if (a == Integer.TYPE) {
            a.append('I');
            return;
        }
        if (a == Byte.TYPE) {
            a.append('B');
            return;
        }
        if (a == Long.TYPE) {
            a.append('J');
            return;
        }
        if (a == Double.TYPE) {
            a.append('D');
            return;
        }
        if (a == Float.TYPE) {
            a.append('F');
            return;
        }
        if (a == Character.TYPE) {
            a.append('C');
            return;
        }
        if (a == Short.TYPE) {
            a.append('S');
            return;
        }
        if (a == Boolean.TYPE) {
            a.append('Z');
            return;
        }
        throw new RuntimeException(new StringBuilder().insert(0, ru.excalibur.launcher.d.g.a(ru.excalibur.launcher.f.c.f.B.g(Z.b(Yc.b.k("\u000f\u0003\tB\u0019\u001b\u001d\u0007WB"))))).append(a.getName()).toString());
    }
    
    public static Method k(final Class a, final String a, final String a) {
        final Method b;
        if ((b = b(a, a, a)) == null) {
            k(a, a, a);
        }
        return b;
    }
    
    public static String k(final Class[] a, final Class a) {
        final StringBuffer sb;
        (sb = new StringBuffer()).append('(');
        int i;
        int n = i = 0;
        Class[] array = a;
        while (i < array.length) {
            k(sb, a[n]);
            i = ++n;
            array = a;
        }
        sb.append(')');
        if (a != null) {
            k(sb, a);
        }
        return sb.toString();
    }
}
