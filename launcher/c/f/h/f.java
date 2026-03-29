// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import java.util.Collection;
import c.h.M;
import ru.excalibur.launcher.f.c.h.a;
import c.f.S;
import c.p.c.i;
import ru.excalibur.launcher.c.k;
import c.f.Ja;
import c.f.aa;
import java.util.HashSet;
import java.util.ArrayList;
import java.util.Set;
import java.util.List;

public class f
{
    private List l;
    private int A;
    private Set H;
    
    public static String g(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ 5 << 1;
        final int n2 = (0x3 ^ 0x5) << 4 ^ 2 << 1;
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
        final int n = 1 << 3 ^ (0x2 ^ 0x5);
        final int length = a.length();
        final char[] array = new char[length];
        final char c = '\u0001';
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final char c2 = c;
        final char c3 = (char)n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n3 = n2;
            final char c4 = (char)(a.charAt(n3) ^ c3);
            --n2;
            array3[n3] = c4;
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n4 = n2;
            final char char1 = a.charAt(n4);
            final char c5 = c2;
            --n2;
            array4[n4] = (char)(char1 ^ c5);
            i = n2;
        }
        return new String(array2);
    }
    
    public boolean k(final int a) {
        return this.H.contains(new Integer(a));
    }
    
    public void a(final int a) {
        this.l.add(new Integer(a));
    }
    
    public int k() {
        return this.A;
    }
    
    public f(final int a, final int a) {
        this.l = new ArrayList();
        this.H = new HashSet();
        this.A = a;
        this.l.add(new Integer(a));
    }
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, i.k(k.k(Ja.b(aa.ia.k(":S(U=\u0007t\u0007"))))).append(this.A).append(M.a(Ja.g(a.L.k(S.Ra.k("18p7}>c(1f1"))))).append(this.l.toString()).toString();
    }
    
    public Collection a() {
        return this.l;
    }
    
    public Collection k() {
        return this.H;
    }
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (0x2 ^ 0x5);
        final int n3 = 5 << 3 ^ 0x1;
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
    
    public void k(final int a) {
        this.H.add(new Integer(a));
    }
}
