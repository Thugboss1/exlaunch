// 
// Decompiled by Procyon v0.6.0
// 

package c.p.c;

import java.util.Arrays;
import java.io.ObjectOutputStream;
import c.T;
import c.ca;
import c.f.Ja;
import ru.excalibur.launcher.d.K;
import java.io.IOException;
import java.io.ObjectInputStream;
import c.h.D;
import c.k.g;
import c.ea;
import ru.excalibur.launcher.f.f.i;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Constructor;
import java.io.Serializable;

public class B implements Serializable
{
    static final int k = 3;
    static final String G = "_m_";
    public static boolean J;
    private Constructor[] l;
    private Method[] A;
    private Class H;
    
    public void k(final String a2, final Object a) {
        final Class k = this.k();
        try {
            k.getField(a2).set(null, a);
        }
        catch (final NoSuchFieldException a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
        catch (final IllegalAccessException a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
    }
    
    public Object k(final String a2) {
        final Class k = this.k();
        try {
            return k.getField(a2).get(null);
        }
        catch (final NoSuchFieldException a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
        catch (final IllegalAccessException a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
    }
    
    public final Class k() {
        return this.H;
    }
    
    public static Object k(final Object a, int a, final Object[] a) throws Throwable {
        final Method[] methods;
        final int length = (methods = a.getClass().getMethods()).length;
        a = (int)new StringBuilder().insert(0, "_m_").append(a).toString();
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            if (methods[n].getName().startsWith((String)a)) {
                try {
                    return methods[n].invoke(a, a);
                }
                catch (final InvocationTargetException ex) {
                    throw ex.getTargetException();
                }
                catch (final IllegalAccessException a2) {
                    throw new J(a2);
                }
            }
            i = ++n;
            n2 = length;
        }
        throw new J(D.b(g.g(ea.b(ru.excalibur.launcher.f.f.i.g("!C,L-VbD+L&\u0002#\u0002/G6J-F")))));
    }
    
    static {
        B.J = false;
    }
    
    public final String k() {
        return this.H.getName();
    }
    
    public final Method k(final int a) {
        return this.k()[a];
    }
    
    public final boolean k(final Object a) {
        return this.H.isInstance(a);
    }
    
    public final Class k(final int a) {
        return this.k()[a].getReturnType();
    }
    
    private /* synthetic */ Class k(final String a) throws ClassNotFoundException {
        if (B.J) {
            return Thread.currentThread().getContextClassLoader().loadClass(a);
        }
        return Class.forName(a);
    }
    
    public final String k(int a) {
        a = (int)this.k()[a].getName();
        int n = 3;
        char char1;
        while ((char1 = ((String)a).charAt(n++)) >= '0') {
            if ('9' < char1) {
                final int n2 = a;
                final int n3 = n;
                return ((String)n2).substring(n3);
            }
        }
        final int n2 = a;
        final int n3 = n;
        return ((String)n2).substring(n3);
    }
    
    public final Object k(final Object[] a) throws c.p.c.i {
        final int length = this.l.length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            try {
                return this.l[n].newInstance(a);
            }
            catch (final IllegalArgumentException ex) {}
            catch (final InstantiationException a2) {
                throw new c.p.c.i(a2);
            }
            catch (final IllegalAccessException a3) {
                throw new c.p.c.i(a3);
            }
            catch (final InvocationTargetException a4) {
                throw new c.p.c.i(a4);
            }
            i = ++n;
            n2 = length;
        }
        throw new c.p.c.i(T.k(ca.k(Ja.b(K.g("EP\u000b\\DQXKYJHKDM\u000bRJKHWNL")))));
    }
    
    public final Method[] k() {
        if (this.A != null) {
            return this.A;
        }
        final Method[] declaredMethods;
        final int length;
        final int[] array = new int[length = (declaredMethods = this.k().getDeclaredMethods()).length];
        int n = 0;
        int n2;
        int i = n2 = 0;
        int n3 = length;
        while (i < n3) {
            final String name;
            if ((name = declaredMethods[n2].getName()).startsWith("_m_")) {
                int n4 = 0;
                int n5 = 3;
                String s = name;
                int n6 = n5;
                while (true) {
                    final char char1 = s.charAt(n6);
                    if ('0' > char1 || char1 > '9') {
                        break;
                    }
                    final int n7 = n4;
                    ++n5;
                    n4 = n7 * 10 + char1 - 48;
                    s = name;
                    n6 = n5;
                }
                array[n2] = ++n4;
                if (n4 > n) {
                    n = n4;
                }
            }
            i = ++n2;
            n3 = length;
        }
        this.A = new Method[n];
        int n8;
        int j = n8 = 0;
        int n9 = length;
        while (j < n9) {
            if (array[n8] > 0) {
                this.A[array[n8] - 1] = declaredMethods[n8];
            }
            j = ++n8;
            n9 = length;
        }
        return this.A;
    }
    
    public B(final String[] a) {
        try {
            this.H = this.k(a[0]);
        }
        catch (final ClassNotFoundException ex) {
            throw new RuntimeException(new StringBuilder().insert(0, D.b(ca.k(ea.b(i.g("3n)!;n(o9;}"))))).append(a[0]).append(T.k(g.g(Ja.b(K.g("lH5\u001b%+/\u00064\r8\u001c\u0003\u0004!\u001b3$/\t$\r2R`"))))).append(Boolean.toString(B.J)).toString(), ex);
        }
        this.l = this.H.getConstructors();
        this.A = null;
    }
    
    public final Class[] k(final int a) {
        return this.k()[a].getParameterTypes();
    }
    
    public Object k(final int a, final Object[] a) throws Throwable {
        try {
            return this.k()[a].invoke(null, a);
        }
        catch (final InvocationTargetException ex) {
            throw ex.getTargetException();
        }
        catch (final IllegalAccessException a2) {
            throw new J(a2);
        }
    }
    
    public final int k(final String a, final Class[] a) throws NoSuchMethodException {
        final Method[] k = this.k();
        int a2;
        int i = a2 = 0;
        Method[] array = k;
        while (i < array.length) {
            if (k[a2] != null) {
                if (this.k(a2).equals(a) && Arrays.equals(a, k[a2].getParameterTypes())) {
                    return a2;
                }
            }
            i = ++a2;
            array = k;
        }
        throw new NoSuchMethodException(new StringBuilder().insert(0, D.b(g.g(Ja.b(ru.excalibur.launcher.f.f.i.g("IVp[kW$"))))).append(a).append(T.k(ca.k(ea.b(K.g("zw5mz\u007f5l4}"))))).toString());
    }
}
