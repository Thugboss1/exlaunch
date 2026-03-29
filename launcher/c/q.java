// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.io.InputStream;
import java.net.URL;
import ru.excalibur.launcher.f.p.a;
import java.lang.reflect.InvocationTargetException;
import ru.excalibur.launcher.f.c.c.L;
import c.f.S;
import java.util.Vector;
import java.util.Hashtable;
import java.security.ProtectionDomain;

public class q extends ClassLoader
{
    private y k;
    private i G;
    private ProtectionDomain J;
    public boolean l;
    private Hashtable A;
    private Vector H;
    
    public static void main(final String[] a) throws Throwable {
        new q().k(a);
    }
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 3;
        final int n2 = 5 << 4;
        final int n3 = 2;
        final int n4 = n2 ^ (n3 << n3 ^ 0x1);
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n8 = n5;
            final char c = (char)(a.charAt(n8) ^ n7);
            --n5;
            array3[n8] = c;
            if (n5 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n9 = n5;
            final char char1 = a.charAt(n9);
            final char c2 = (char)n6;
            --n5;
            array4[n9] = (char)(char1 ^ c2);
            i = n5;
        }
        return new String(array2);
    }
    
    public void k(final y a, final i a) throws ca, M {
        this.k = a;
        (this.G = a).k(a);
    }
    
    protected Class a(final String a) throws ClassNotFoundException {
        final ClassLoader parent;
        if ((parent = this.getParent()) != null) {
            return parent.loadClass(a);
        }
        return this.findSystemClass(a);
    }
    
    public q(final ClassLoader a, final y a) {
        final boolean l = true;
        super(a);
        this.l = l;
        this.k(a);
    }
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 4;
        final int n2 = (0x2 ^ 0x5) << 3 ^ 0x4;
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
    
    public void k(String a2, final String[] a) throws Throwable {
        a2 = (String)this.loadClass(a2);
        try {
            ((Class)a2).getDeclaredMethod(c.p.L.g(L.g(ru.excalibur.launcher.f.p.i.b(S.Ra.k("\u0013\u0006\u0017\t")))), String[].class).invoke(null, a);
        }
        catch (final InvocationTargetException a2) {
            throw ((InvocationTargetException)a2).getTargetException();
        }
    }
    
    public void k(final String a) {
        if (a.endsWith(a.a(n.g(ea.b(c.h.M.b("\u0014")))))) {
            this.H.addElement(a);
            return;
        }
        this.A.put(a, this);
    }
    
    protected Class k(final String a) throws ClassNotFoundException {
        Class a2 = null;
        if (this.l && (a.startsWith(a.a(n.g(ea.b(S.Ra.k("d6x6 "))))) || a.startsWith(c.p.L.g(L.g(ru.excalibur.launcher.f.p.i.b(c.h.M.b(",202>}"))))) || a.startsWith(a.a(n.g(ea.b(S.Ra.k("${9 "))))) || a.startsWith(c.p.L.g(L.g(ru.excalibur.launcher.f.p.i.b(c.h.M.b("%<+}5&(}"))))) || a.startsWith(a.a(n.g(ea.b(S.Ra.k("8|0  =4 "))))) || a.startsWith(c.p.L.g(L.g(ru.excalibur.launcher.f.p.i.b(c.h.M.b(")!!}>>*}"))))) || this.k(a))) {
            a2 = this.a(a);
        }
        return a2;
    }
    
    public q() {
        this((y)null);
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 0x5;
        final int n2 = (0x2 ^ 0x5) << 3;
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
    
    public q(final y a) {
        final boolean l = true;
        this.l = l;
        this.k(a);
    }
    
    public void k(final ProtectionDomain a) {
        this.J = a;
    }
    
    public void k(final String[] a) throws Throwable {
        final int n;
        if ((n = a.length - 1) >= 0) {
            final String[] a2 = new String[n];
            int n2;
            int i = n2 = 0;
            int n3 = n;
            while (i < n3) {
                final String[] array = a2;
                final int n4 = n2++;
                array[n4] = a[n4 + 1];
                i = n2;
                n3 = n;
            }
            this.k(a[0], a2);
        }
    }
    
    public void a(final y a) {
        this.k = a;
    }
    
    private /* synthetic */ boolean k(final String a) {
        if (this.A.get(a) != null) {
            return true;
        }
        final int size = this.H.size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            if (a.startsWith((String)this.H.elementAt(n))) {
                return true;
            }
            i = ++n;
            n2 = size;
        }
        return false;
    }
    
    @Override
    protected Class findClass(final String a) throws ClassNotFoundException {
        byte[] array = null;
        String s = null;
        Label_0179: {
            try {
                if (this.k != null) {
                    if (this.G != null) {
                        this.G.k(this.k, a);
                    }
                    try {
                        array = this.k.b(a).k();
                        s = a;
                        break Label_0179;
                    }
                    catch (final ca ca) {
                        return null;
                    }
                }
                final InputStream resourceAsStream;
                if ((resourceAsStream = this.getClass().getResourceAsStream(new StringBuilder().insert(0, a.a("J")).append(a.replace('.', '/')).append(c.p.L.g(L.g(ru.excalibur.launcher.f.p.i.b(S.Ra.k("P\u0004\u0012\u0006\r\u0014"))))).toString())) == null) {
                    return null;
                }
                array = F.k(resourceAsStream);
                s = a;
            }
            catch (final Exception ex) {
                throw new ClassNotFoundException(new StringBuilder().insert(0, a.a(n.g(ea.b(c.h.M.b("Y\u000eO\bR\u001b\u001a\u000eTO_\u0017Y\nJ\u001bS\u0000TOM\u0007S\u0003_OU\rN\u000eS\u0001S\u0001]O[OY\u0003[\u001cIO\\\u0006V\n\u001a\tU\u001d\u001a"))))).append(a).toString(), ex);
            }
        }
        q q = null;
        Label_0236: {
            final int lastIndex;
            if ((lastIndex = s.lastIndexOf(46)) != -1) {
                final String substring = a.substring(0, lastIndex);
                if (this.getPackage(substring) == null) {
                    try {
                        final String s2 = substring;
                        final String s3 = null;
                        final String s4 = null;
                        this.definePackage(s2, s3, s3, s3, s3, s4, s4, (URL)s4);
                        q = this;
                        break Label_0236;
                    }
                    catch (final IllegalArgumentException ex2) {}
                }
            }
            q = this;
        }
        if (q.J == null) {
            final int n = 0;
            final byte[] array2 = array;
            return this.defineClass(a, array2, n, array2.length);
        }
        final int n2 = 0;
        final byte[] array3 = array;
        return this.defineClass(a, array3, n2, array3.length, this.J);
    }
    
    private /* synthetic */ void k(final y a) {
        final String a2 = "c.q";
        final ProtectionDomain protectionDomain = null;
        this.A = new Hashtable();
        this.H = new Vector();
        this.k = a;
        this.G = (i)protectionDomain;
        this.J = protectionDomain;
        this.k(a2);
    }
    
    @Override
    protected Class loadClass(String a, final boolean a) throws ClassFormatError, ClassNotFoundException {
        final String s = a = a.intern();
        synchronized (s) {
            Class<?> clazz;
            if ((clazz = this.findLoadedClass(a)) == null) {
                clazz = this.k(a);
            }
            if (clazz == null) {
                clazz = this.findClass(a);
            }
            if (clazz == null) {
                clazz = this.a(a);
            }
            if (a) {
                this.resolveClass(clazz);
            }
            return clazz;
        }
    }
}
