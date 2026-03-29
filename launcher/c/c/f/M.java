// 
// Decompiled by Procyon v0.6.0
// 

package c.c.f;

import java.io.ObjectStreamClass;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;

public class M extends ObjectInputStream
{
    private ClassLoader H;
    
    public static String b(final String a) {
        final int n = 5 << 3 ^ (0x2 ^ 0x5);
        final int n2 = 5 << 4 ^ (3 << 2 ^ 0x3);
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
    
    public static String g(final String a) {
        final int n = 4 << 3 ^ 0x4;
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
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
        final int n2 = 4;
        final int n3 = n2 << n2;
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
    
    public static String k(final String a) {
        final int n = 1 << 3 ^ 0x1;
        final int n2 = 5 << 4;
        final int n3 = 1;
        final int n4 = n2 ^ n3 << n3;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c = (char)n4;
        final int n6 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n7 = n5;
            final char char1 = a.charAt(n7);
            --n5;
            array3[n7] = (char)(char1 ^ n6);
            if (n5 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n8 = n5--;
            array4[n8] = (char)(a.charAt(n8) ^ c);
            i = n5;
        }
        return new String(array2);
    }
    
    public void k(ClassLoader a) {
        if (a != null) {
            this.H = a;
            return;
        }
        a = ClassLoader.getSystemClassLoader();
    }
    
    public M(final InputStream a) throws IOException {
        super(a);
        this.H = Thread.currentThread().getContextClassLoader();
        if (this.H == null) {
            this.H = ClassLoader.getSystemClassLoader();
        }
    }
    
    @Override
    protected ObjectStreamClass readClassDescriptor() throws IOException, ClassNotFoundException {
        if (this.readBoolean()) {
            final Class<?> loadClass = this.H.loadClass((String)this.readObject());
            final int int1;
            final Class[] array = new Class[int1 = this.readInt()];
            int n;
            int i = n = 0;
            int n2 = int1;
            while (i < n2) {
                array[n++] = this.H.loadClass((String)this.readObject());
                i = n;
                n2 = int1;
            }
            final byte[] a;
            this.read(a = new byte[this.readInt()]);
            final c c = new c();
            final Class[] a2 = array;
            final c c2 = c;
            final Class<?> a3 = loadClass;
            final boolean a4 = false;
            final c c3 = c;
            c3.k(true);
            c3.a(a4);
            c2.k((Class)a3);
            c2.k(a2);
            return ObjectStreamClass.lookup(c.k(a));
        }
        return super.readClassDescriptor();
    }
}
