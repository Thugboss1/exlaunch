// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p;

import java.util.HashMap;
import c.f.h.f;
import c.f.h.J;
import c.f.c;
import c.a.H;
import c.La;
import ru.excalibur.launcher.k.f.L;
import ru.excalibur.launcher.d.K;

public class i
{
    private final L H;
    
    public static String g(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x2;
        final int n3 = (0x3 ^ 0x5) << 4 ^ (0x2 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n2;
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
    
    public boolean k(String a) {
        a = (String)(Object)a(a).split(c.a.H.g(La.a(ru.excalibur.launcher.k.f.L.g(K.g("\u007f\n")))));
        Object object = this.H;
        final int length = (a = a).length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final String a2 = a[n];
            if (object.g()) {
                return true;
            }
            if ((object = object.a(a2)) == null) {
                return false;
            }
            i = ++n;
            n2 = length;
        }
        return object.a();
    }
    
    private static /* synthetic */ String a(final String a) {
        if (a == null || a.isEmpty()) {
            throw new IllegalArgumentException(f.a(c.p.h.L.g(J.a(c.g("d=@4\u0014?U2Z3@|V9\u00142A0X}")))));
        }
        return a.toUpperCase();
    }
    
    public i() {
        this.H = new Object(null) {
            private boolean l;
            private HashMap<String, L> A;
            private boolean H;
            
            public boolean g() {
                return this.l;
            }
            
            public boolean a() {
                return this.H;
            }
            
            private /* synthetic */ void g() {
                if (this.A != null) {
                    this.A.clear();
                }
                this.A = null;
            }
            
            private /* synthetic */ L k(final String a, final boolean a) {
                Object object = this.k() ? null : this.A.get(a);
                if (object == null && a) {
                    if (this.k()) {
                        this.k();
                    }
                    this.A.put(a, object = new Object() {
                        private boolean l = l;
                        private HashMap<String, L> A = a;
                        private boolean H = h;
                        
                        public boolean g() {
                            return this.l;
                        }
                        
                        public boolean a() {
                            return this.H;
                        }
                        
                        private /* synthetic */ void g() {
                            if (this.A != null) {
                                this.A.clear();
                            }
                            this.A = null;
                        }
                    });
                }
                return object;
            }
            
            public void a(final boolean a) {
                this.l = a;
            }
            
            public void k(final boolean a) {
                this.H = a;
            }
            
            public void a() {
                this.g();
            }
            
            public boolean k() {
                return this.A == null;
            }
            
            public L a(final String a) {
                return this.k(a, false);
            }
            
            public L k(final String a) {
                return this.k(a, true);
            }
        };
    }
    
    public static String k(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x4;
        final int n3 = 4;
        final int n4 = n3 << n3;
        final int n5 = 2;
        final int n6 = n4 ^ (n5 << n5 ^ 0x1);
        final int length = a.length();
        final char[] array = new char[length];
        int n7;
        int i = n7 = length - 1;
        final char[] array2 = array;
        final int n8 = n6;
        final int n9 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n10 = n7;
            final char c = (char)(a.charAt(n10) ^ n9);
            --n7;
            array3[n10] = c;
            if (n7 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n11 = n7;
            final char char1 = a.charAt(n11);
            final char c2 = (char)n8;
            --n7;
            array4[n11] = (char)(char1 ^ c2);
            i = n7;
        }
        return new String(array2);
    }
    
    public void k(String a) {
        a = (String)(Object)a(a).split(f.a(La.a(J.a(K.g("n@")))));
        Object object = this.H;
        final int length = (a = a).length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final String a2;
            if ((a2 = a[n]).equals(c.a.H.g(c.p.h.L.g(ru.excalibur.launcher.k.f.L.g(c.g("<")))))) {
                final Object object2 = object;
                object2.a(true);
                object2.a();
                return;
            }
            object = object.k(a2);
            i = ++n;
            n2 = length;
        }
        object.k(true);
    }
}
