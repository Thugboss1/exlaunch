// 
// Decompiled by Procyon v0.6.0
// 

package c.p.c;

import java.io.ObjectInputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.io.Serializable;

public class l implements Serializable
{
    protected Method[] l;
    protected L A;
    protected B H;
    
    public static String a(final String a) {
        final int n = 4;
        final char c = '\u0003';
        final int n2 = n << c ^ 0x5;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c2 = (char)n2;
        final char c3 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n4 = n3;
            final char char1 = a.charAt(n4);
            --n3;
            array3[n4] = (char)(char1 ^ c3);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n3--;
            array4[n5] = (char)(a.charAt(n5) ^ c2);
            i = n3;
        }
        return new String(array2);
    }
    
    public final Class k(final int a) {
        return this.l[a].getReturnType();
    }
    
    public final Class[] k(final int a) {
        return this.l[a].getParameterTypes();
    }
    
    protected l() {
        final Method[] l = null;
        final B b = null;
        this.A = (L)b;
        this.H = b;
        this.l = l;
    }
    
    public Object k(final String a2) {
        final Class k = this.k().k();
        try {
            return k.getField(a2).get(this.k());
        }
        catch (final NoSuchFieldException a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
        catch (final IllegalAccessException a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
    }
    
    public final B k() {
        return this.H;
    }
    
    public Object k(final int a2, final Object[] a) throws Throwable {
        try {
            return this.l[a2].invoke(this.k(), a);
        }
        catch (final InvocationTargetException a2) {
            throw ((InvocationTargetException)a2).getTargetException();
        }
        catch (final IllegalAccessException a2) {
            throw new J((IllegalAccessException)a2);
        }
    }
    
    public l(final Object a, final Object[] a) {
        this.A = (L)a;
        this.H = this.A.k();
        this.l = this.H.k();
    }
    
    public final String k(int a) {
        a = (int)this.l[a].getName();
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
    
    public final Object k() {
        return this.A;
    }
    
    public final void k(final Object a) {
        this.A = (L)a;
        this.H = this.A.k();
        this.l = this.H.k();
        this.A.k(this);
    }
    
    public static String k(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x1;
        final int n3 = 5 << 4 ^ 3 << 1;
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
    
    public void k(final String a2, final Object a) {
        final Class k = this.k().k();
        try {
            k.getField(a2).set(this.k(), a);
        }
        catch (final NoSuchFieldException a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
        catch (final IllegalAccessException a2) {
            throw new RuntimeException(((Throwable)a2).toString());
        }
    }
}
