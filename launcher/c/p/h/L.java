// 
// Decompiled by Procyon v0.6.0
// 

package c.p.h;

import java.lang.reflect.InvocationTargetException;
import java.io.InputStream;
import java.net.URLConnection;
import java.io.IOException;
import java.net.URL;
import c.T;
import ru.excalibur.launcher.p.g;
import c.p.c.l;
import c.k.i;
import ru.excalibur.launcher.f.f.f.K;

public class L extends ClassLoader
{
    private String A;
    private int H;
    
    public String k() {
        return this.A;
    }
    
    @Override
    protected Class findClass(final String a) throws ClassNotFoundException {
        Class<?> clazz = null;
        if (a.startsWith(g.k(l.a(i.a(K.M.k("~_b_:"))))) || a.startsWith(c.f.c.K.a(T.a(ru.excalibur.launcher.d.c.L.k(c.k.g.a(".M2M<\u0002"))))) || a.equals("c.p.h.L")) {
            clazz = this.findSystemClass(a);
        }
        if (clazz == null) {
            try {
                final byte[] k;
                if ((k = this.k(a)) != null) {
                    final int n = 0;
                    final byte[] array = k;
                    clazz = this.defineClass(a, array, n, array.length);
                    return clazz;
                }
            }
            catch (final Exception ex) {}
        }
        return clazz;
    }
    
    public static String b(final String a) {
        final int n = 5 << 4;
        final char c = '\u0005';
        final int length = a.length();
        final char[] array = new char[length];
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final char c2 = c;
        final int n3 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n4 = n2;
            final char char1 = a.charAt(n4);
            --n2;
            array3[n4] = (char)(char1 ^ n3);
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n2--;
            array4[n5] = (char)(a.charAt(n5) ^ c2);
            i = n2;
        }
        return new String(array2);
    }
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = (0x3 ^ 0x5) << 4 ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final char c = (char)n2;
        final int n4 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n5 = n3;
            final char char1 = a.charAt(n5);
            --n3;
            array3[n5] = (char)(char1 ^ n4);
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n6 = n3--;
            array4[n6] = (char)(a.charAt(n6) ^ c);
            i = n3;
        }
        return new String(array2);
    }
    
    public static String a(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (0x2 ^ 0x5);
        final int n3 = 0x2 ^ 0x5;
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
    
    public int k() {
        return this.H;
    }
    
    protected byte[] k(final String a) throws Exception {
        final URLConnection openConnection = new URL(g.k(l.a(ru.excalibur.launcher.d.c.L.k(K.M.k("dFxB")))), this.A, this.H, new StringBuilder().insert(0, c.f.c.K.a(T.a(i.a(c.k.g.a("%"))))).append(a.replace('.', '/')).append(g.k(l.a(ru.excalibur.launcher.d.c.L.k(K.M.k("\"Q`S\u007fA"))))).toString()).openConnection();
        openConnection.connect();
        final int contentLength = openConnection.getContentLength();
        final InputStream inputStream = openConnection.getInputStream();
        byte[] k;
        InputStream inputStream2;
        if (contentLength <= 0) {
            k = this.k(inputStream);
            inputStream2 = inputStream;
        }
        else {
            k = new byte[contentLength];
            int n = 0;
            int read;
            do {
                final InputStream inputStream3 = inputStream;
                final byte[] array = k;
                final int n2 = contentLength;
                final int n3 = n;
                if ((read = inputStream3.read(array, n3, n2 - n3)) < 0) {
                    inputStream.close();
                    throw new IOException(new StringBuilder().insert(0, c.f.c.K.a(T.a(i.a(c.k.g.a("~\u001eoVy\u0002x\u0013k\u001b*\u0001k\u0005*\u0015f\u0019y\u0013nL*"))))).append(a).toString());
                }
            } while ((n += read) < contentLength);
            inputStream2 = inputStream;
        }
        inputStream2.close();
        return k;
    }
    
    public L(final String a, final int a) {
        this.A = a;
        this.H = a;
    }
    
    @Override
    protected synchronized Class loadClass(final String a, final boolean a) throws ClassNotFoundException {
        Class<?> clazz;
        if ((clazz = this.findLoadedClass(a)) == null) {
            clazz = this.findClass(a);
        }
        if (clazz == null) {
            throw new ClassNotFoundException(a);
        }
        if (a) {
            this.resolveClass(clazz);
        }
        return clazz;
    }
    
    public static String k(final String a) {
        final int n = 5 << 3 ^ 0x1;
        final int n2 = 5 << 4 ^ 0x1;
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
    
    public static void main(final String[] a) throws Throwable {
        if (a.length >= 3) {
            final L l = new L(a[0], Integer.parseInt(a[1]));
            final String[] a2 = new String[a.length - 3];
            System.arraycopy(a, 3, a2, 0, a.length - 3);
            l.k(a[2], a2);
            return;
        }
        System.err.println(g.k(T.a(ru.excalibur.launcher.d.c.L.k(K.M.k("P\u0018d\f`Q%\u0001d\u001ddKo\ns\nv\u0018l\u0018qEq\u0004j\u0007vEr\u000egES\u0002`\u001c`\u0019%Wm\u0004v\u001f;K9\u001bj\u0019qU%\bi\nv\u0018%0d\u0019b\u0018%E+EX")))));
    }
    
    public void k(String a2, final String[] a) throws Throwable {
        a2 = (String)this.loadClass(a2);
        try {
            ((Class)a2).getDeclaredMethod(c.f.c.K.a(l.a(i.a(c.k.g.a("|\\xS")))), String[].class).invoke(null, a);
        }
        catch (final InvocationTargetException a2) {
            throw ((InvocationTargetException)a2).getTargetException();
        }
    }
    
    private /* synthetic */ byte[] k(final InputStream a) throws IOException {
        byte[] array = new byte[4096];
        int n = 0;
        int read = 0;
        byte[] array2;
        int n2;
        do {
            n += read;
            if (array.length - n <= 0) {
                final byte[] array3 = new byte[array.length * 2];
                final byte[] array4 = array;
                final int n3 = 0;
                final byte[] array5 = array3;
                System.arraycopy(array4, n3, array5, 0, n);
                array = array5;
            }
            n2 = n;
            array2 = array;
        } while ((read = a.read(array2, n2, array2.length - n)) >= 0);
        final byte[] array6 = new byte[n];
        final byte[] array7 = array;
        final int n4 = 0;
        final byte[] array8 = array6;
        System.arraycopy(array7, n4, array8, 0, n);
        return array8;
    }
}
