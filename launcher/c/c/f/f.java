// 
// Decompiled by Procyon v0.6.0
// 

package c.c.f;

import java.io.OutputStream;
import java.io.IOException;
import java.io.ObjectStreamClass;
import java.io.ObjectOutputStream;

public class f extends ObjectOutputStream
{
    @Override
    protected void writeClassDescriptor(final ObjectStreamClass a) throws IOException {
        final Class<?> forClass;
        if (c.k((Class)(forClass = a.forClass()))) {
            final Class<?> a2 = forClass;
            this.writeBoolean(true);
            final Class<?> superclass = forClass.getSuperclass();
            final Class[] interfaces = a2.getInterfaces();
            final byte[] k = c.k((Class)a2);
            this.writeObject(superclass.getName());
            this.writeInt(interfaces.length - 1);
            int n;
            int i = n = 0;
            Class[] array = interfaces;
            while (i < array.length) {
                final Class clazz;
                if ((clazz = interfaces[n]) != i.class && clazz != B.class) {
                    this.writeObject(interfaces[n].getName());
                }
                i = ++n;
                array = interfaces;
            }
            this.writeInt(k.length);
            this.write(k);
            return;
        }
        this.writeBoolean(false);
        super.writeClassDescriptor(a);
    }
    
    public static String g(final String a) {
        final int n = 5 << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x3);
        final int n4 = 5 << 4 ^ (0x3 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final char c = (char)n4;
        final int n6 = n3;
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
    
    public static String a(final String a) {
        final int n = 2 << 3 ^ (0x3 ^ 0x5);
        final int n2 = (0x2 ^ 0x5) << 3 ^ 0x3;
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
    
    public static String k(final String a) {
        final int n = 2 << 3 ^ (0x2 ^ 0x5);
        final int n2 = (0x2 ^ 0x5) << 4;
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
    
    public f(final OutputStream a) throws IOException {
        super(a);
    }
}
