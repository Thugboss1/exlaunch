// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.DataOutputStream;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.ArrayList;
import java.io.IOException;
import java.io.DataInputStream;
import java.util.Map;

public class c
{
    protected la T;
    byte[] S;
    int V;
    
    void a(final Map a) {
    }
    
    protected c(final la a, final String a) {
        this(a, a, null);
    }
    
    static c k(final la a, final DataInputStream a) throws IOException {
        final int unsignedShort;
        final String a2;
        final char char1;
        if ((char1 = (a2 = a.a(unsignedShort = a.readUnsignedShort())).charAt(0)) < 'M') {
            if (char1 < 'E') {
                if (a2.equals("AnnotationDefault")) {
                    return new J(a, unsignedShort, a);
                }
                if (a2.equals("BootstrapMethods")) {
                    return new S(a, unsignedShort, a);
                }
                if (a2.equals("Code")) {
                    return new ca(a, unsignedShort, a);
                }
                if (a2.equals("ConstantValue")) {
                    return new y(a, unsignedShort, a);
                }
                if (a2.equals("Deprecated")) {
                    return new R(a, unsignedShort, a);
                }
            }
            else {
                if (a2.equals("EnclosingMethod")) {
                    return new va(a, unsignedShort, a);
                }
                if (a2.equals("Exceptions")) {
                    return new Q(a, unsignedShort, a);
                }
                if (a2.equals("InnerClasses")) {
                    return new z(a, unsignedShort, a);
                }
                if (a2.equals("LineNumberTable")) {
                    return new ra(a, unsignedShort, a);
                }
                if (a2.equals("LocalVariableTable")) {
                    return new ja(a, unsignedShort, a);
                }
                if (a2.equals("LocalVariableTypeTable")) {
                    return new da(a, unsignedShort, a);
                }
            }
        }
        else if (char1 < 'S') {
            if (a2.equals("MethodParameters")) {
                return new Kb(a, unsignedShort, a);
            }
            if (a2.equals("RuntimeVisibleAnnotations") || a2.equals("RuntimeInvisibleAnnotations")) {
                return new Oa(a, unsignedShort, a);
            }
            if (a2.equals("RuntimeVisibleParameterAnnotations") || a2.equals("RuntimeInvisibleParameterAnnotations")) {
                return new Oc(a, unsignedShort, a);
            }
            if (a2.equals("RuntimeVisibleTypeAnnotations") || a2.equals("RuntimeInvisibleTypeAnnotations")) {
                return new PC(a, unsignedShort, a);
            }
        }
        else {
            if (a2.equals("Signature")) {
                return new dC(a, unsignedShort, a);
            }
            if (a2.equals("SourceFile")) {
                return new Tb(a, unsignedShort, a);
            }
            if (a2.equals("Synthetic")) {
                return new ea(a, unsignedShort, a);
            }
            if (a2.equals("StackMap")) {
                return new Yc(a, unsignedShort, a);
            }
            if (a2.equals("StackMapTable")) {
                return new A(a, unsignedShort, a);
            }
        }
        return new c(a, unsignedShort, a);
    }
    
    protected c(la a, final int a, final DataInputStream a) throws IOException {
        final la t = a;
        this.T = t;
        this.V = a;
        this.S = new byte[a = (la)a.readInt()];
        if (a > 0) {
            a.readFully(this.S);
        }
    }
    
    protected c(final la a, final int a, final byte[] a) {
        this.T = a;
        this.V = a;
        this.S = a;
    }
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 3;
        final int n2 = (0x3 ^ 0x5) << 4 ^ (0x3 ^ 0x5) << 1;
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
    
    static synchronized c a(final ArrayList a, final String a) {
        if (a == null) {
            return null;
        }
        c c = null;
        final ListIterator listIterator = a.listIterator();
    Label_0017:
        while (true) {
            ListIterator listIterator2 = listIterator;
            while (listIterator2.hasNext()) {
                final c c2;
                if (!(c2 = (c)listIterator.next()).k().equals(a)) {
                    continue Label_0017;
                }
                final c c3 = c2;
                listIterator.remove();
                c = c3;
                listIterator2 = listIterator;
            }
            break;
        }
        return c;
    }
    
    public la k() {
        return this.T;
    }
    
    public byte[] k() {
        return this.S;
    }
    
    static void k(final List a, final String a, final String a) {
        final Iterator iterator2;
        Iterator iterator = iterator2 = a.iterator();
        while (iterator.hasNext()) {
            ((c)iterator2.next()).k(a, a);
            iterator = iterator2;
        }
    }
    
    static ArrayList k(final ArrayList a, final la a) {
        if (a == null) {
            return null;
        }
        final ArrayList list = new ArrayList();
        final int size = a.size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            final c c = a.get(n);
            i = ++n;
            n2 = size;
            list.add(c.k(a, (Map)null));
        }
        return list;
    }
    
    static void k(final ArrayList a, final DataOutputStream a) throws IOException {
        if (a == null) {
            return;
        }
        final int size = a.size();
        int n;
        int i = n = 0;
        int n2 = size;
        while (i < n2) {
            ((c)a.get(n)).k(a);
            i = ++n;
            n2 = size;
        }
    }
    
    void k(final Map a) {
    }
    
    static void a(final List a, final Map a) {
        final Iterator iterator2;
        Iterator iterator = iterator2 = a.iterator();
        while (iterator.hasNext()) {
            ((c)iterator2.next()).k(a);
            iterator = iterator2;
        }
    }
    
    void k(final String a, final String a) {
    }
    
    void k(final DataOutputStream a) throws IOException {
        a.writeShort(this.V);
        a.writeInt(this.S.length);
        if (this.S.length > 0) {
            a.write(this.S);
        }
    }
    
    public int k() {
        return this.S.length + 6;
    }
    
    static c k(final ArrayList a, final String a) {
        if (a == null) {
            return null;
        }
        final ListIterator listIterator = a.listIterator();
        while (listIterator.hasNext()) {
            final c c;
            if ((c = (c)listIterator.next()).k().equals(a)) {
                return c;
            }
        }
        return null;
    }
    
    static int k(final ArrayList a) {
        int n = 0;
        final int size = a.size();
        int n2;
        int i = n2 = 0;
        int n3 = size;
        while (i < n3) {
            final c c = a.get(n2);
            ++n2;
            n += c.k();
            i = n2;
            n3 = size;
        }
        return n;
    }
    
    public c(final la a, final String a, final byte[] a) {
        this(a, a.a(a), a);
    }
    
    static void k(final List a, final Map a) {
        final Iterator iterator2;
        Iterator iterator = iterator2 = a.iterator();
        while (iterator.hasNext()) {
            ((c)iterator2.next()).a(a);
            iterator = iterator2;
        }
    }
    
    public void k(final byte[] a) {
        this.S = a;
    }
    
    public c k(final la a, Map a) {
        a = this.S.length;
        final byte[] s = this.S;
        final byte[] a2 = new byte[a];
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            final byte[] array = a2;
            final byte[] array2 = s;
            final int n3 = n++;
            array[n3] = array2[n3];
            i = n;
            n2 = a;
        }
        return new c(a, this.k(), a2);
    }
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x1);
        final int n4 = (0x3 ^ 0x5) << 4 ^ 0x1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n3;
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
    
    public static String k(final String a) {
        final int n = 5 << 3 ^ 0x4;
        final int n2 = 3;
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
    
    public String k() {
        return this.T.a(this.V);
    }
}
