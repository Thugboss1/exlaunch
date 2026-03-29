// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import c.p.f.i;
import c.La;
import c.f.dC;
import ru.excalibur.launcher.f.d.f.g;

public class G
{
    private final j H;
    
    public void k() {
        this.k().k();
    }
    
    public String k(final String a, final String a) {
        return this.k(B.k(a), a);
    }
    
    public G k() {
        final G g = new G();
        g.k(this);
        return g;
    }
    
    public static String g(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x5;
        final int n3 = 4;
        final int n4 = n3 << n3 ^ (0x3 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n2;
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
    
    public j g(final B a) {
        j j = null;
        if (a != null) {
            j = this.k();
            if (!a.k()) {
                int a2;
                int i = a2 = 0;
                B b = a;
                while (i < b.k()) {
                    j = j.a(a.k(a2));
                    i = ++a2;
                    b = a;
                }
            }
        }
        return j;
    }
    
    public j a(final B a) {
        j k = null;
        if (a != null && !a.k() && (k = this.k(a)) != null) {
            k.k().k(k);
        }
        return k;
    }
    
    public j k() {
        return this.H;
    }
    
    public void k(final String a, final String a) {
        this.k(B.k(a), a);
    }
    
    public void k(B a, final String a) {
        if ((a = (B)this.g(a)) != null) {
            ((j)a).k(a);
        }
    }
    
    public j k(final B a) {
        j j = null;
        if (a != null) {
            j = this.k();
            if (!a.k()) {
                int a2;
                int n = a2 = 0;
                B b = a;
                while (n < b.k() && j != null) {
                    j = j.k(a.k(a2));
                    n = ++a2;
                    b = a;
                }
            }
        }
        return j;
    }
    
    public static String a(final String a) {
        final int n = 5 << 4;
        final int n2 = 1;
        final int n3 = n ^ n2 << n2;
        final int n4 = 4 << 3 ^ 0x1;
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
    
    public G() {
        this.H = new j() {
            @Override
            public B k() {
                return ru.excalibur.launcher.h.B.k();
            }
            
            @Override
            public boolean a() {
                return true;
            }
        };
    }
    
    public String k(final String a) {
        return this.k(a, "");
    }
    
    public <T> T k(final String a, final j.L<T> a, final T a) {
        return this.k(B.k(a), a, a);
    }
    
    public <T> T k(final String a, final j.L<T> a) {
        return this.k(a, a, (T)null);
    }
    
    @Override
    public String toString() {
        final StringBuilder sb = new StringBuilder();
        final j k = this.k();
        int a;
        int i = a = 0;
        j j = k;
        while (i < j.k()) {
            if (a > 0) {
                sb.append('\n');
            }
            sb.append(k.k(a));
            i = ++a;
            j = k;
        }
        return sb.toString();
    }
    
    public j g(final String a) {
        return this.a(B.k(a));
    }
    
    public <T> T k(final B a, final j.L<T> a) {
        return this.k(a, a, (T)null);
    }
    
    public j a(final String a) {
        return this.k(B.k(a));
    }
    
    public <T> T k(B a, final j.L<T> a, final T a) {
        T k = null;
        if ((a = (B)this.k(a)) != null) {
            k = ((j)a).k(this, a);
        }
        if (k == null && a != null) {
            k = a;
        }
        return k;
    }
    
    public void k(final G a) {
        if (a != null) {
            this.k().g(a.k());
        }
    }
    
    public String k(final B a, final String a) {
        return this.k(a, j.G, a);
    }
    
    public j k(final String a) {
        return this.g(B.k(a));
    }
    
    public String k(final B a) {
        return this.k(a, "");
    }
}
