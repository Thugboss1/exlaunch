// 
// Decompiled by Procyon v0.6.0
// 

package c.d;

import java.util.Set;
import java.util.HashMap;
import java.lang.ref.SoftReference;
import java.lang.ref.ReferenceQueue;
import java.util.Map;
import java.util.AbstractMap;

public class i extends AbstractMap implements Map
{
    private Map A;
    private ReferenceQueue H;
    
    public i(final Map a) {
        this(Math.max(2 * a.size(), 11), 0.75f);
        this.putAll(a);
    }
    
    private /* synthetic */ void k() {
    Label_0000:
        while (true) {
            i i = this;
            SoftReference softReference;
            while ((softReference = (c)i.H.poll()) != null) {
                final Map a = this.A;
                final SoftReference softReference2 = softReference;
                if (softReference2 != a.get(softReference2.H)) {
                    continue Label_0000;
                }
                i = this;
                this.A.remove(softReference.H);
            }
            break;
        }
    }
    
    public i() {
        this.H = new ReferenceQueue();
        this.A = new HashMap();
    }
    
    @Override
    public Object remove(final Object a) {
        this.k();
        return this.A.remove(a);
    }
    
    @Override
    public Object put(Object a, final Object a) {
        this.k();
        final Map a2 = this.A;
        final Object a3 = a;
        if ((a = a2.put(a3, k(a3, a, this.H))) != null) {
            a = ((SoftReference)a).get();
        }
        return a;
    }
    
    @Override
    public int size() {
        this.k();
        return this.A.size();
    }
    
    @Override
    public Object get(Object a) {
        this.k();
        if ((a = this.A.get(a)) != null) {
            return ((SoftReference<Object>)a).get();
        }
        return null;
    }
    
    public i(final int a, final float a) {
        this.H = new ReferenceQueue();
        this.A = new HashMap(a, a);
    }
    
    @Override
    public boolean containsKey(final Object a) {
        this.k();
        return this.A.containsKey(a);
    }
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 4;
        final int n2 = 1;
        final int n3 = n ^ n2 << n2;
        final int n4 = 5 << 4 ^ 0x5;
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
        final int n = (0x3 ^ 0x5) << 3 ^ 0x1;
        final int n2 = (0x2 ^ 0x5) << 4 ^ 0x1;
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
    
    @Override
    public Set entrySet() {
        this.k();
        return this.A.entrySet();
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ (0x3 ^ 0x5);
        final int n2 = 1 << 3 ^ (0x3 ^ 0x5);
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
    
    @Override
    public boolean isEmpty() {
        this.k();
        return this.A.isEmpty();
    }
    
    public i(final int a) {
        this.H = new ReferenceQueue();
        this.A = new HashMap(a);
    }
    
    @Override
    public void clear() {
        this.k();
        this.A.clear();
    }
}
