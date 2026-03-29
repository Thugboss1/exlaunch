// 
// Decompiled by Procyon v0.6.0
// 

package c.a;

import c.f.Ja;
import c.f.Ua;
import c.f.ca;
import c.f.La;
import c.f.U;
import c.f;
import c.M;

public class H
{
    public void k(final c a) throws M {
    }
    
    public static String b(final String a) {
        final int n = (0x2 ^ 0x5) << 3 ^ (0x3 ^ 0x5);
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
    
    public void k(final i a) throws M {
    }
    
    public void k(final I a) throws M {
    }
    
    public void k(final A a) throws M {
    }
    
    public static String g(final String a) {
        final int n = 2 << 3 ^ 0x2;
        final int n2 = (0x3 ^ 0x5) << 4 ^ 4 << 1;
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
    
    public static String a(final String a) {
        final int n = 3;
        final int n2 = n << n ^ 0x3;
        final int n3 = 5 << 4;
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
    
    public void k(final g a) throws M {
    }
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n ^ (0x3 ^ 0x5) << 1;
        final int n3 = (0x3 ^ 0x5) << 4 ^ 5 << 1;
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
    
    public void k(final J a) throws M {
    }
    
    public void k(final b a) throws M {
    }
    
    public boolean k(final f a, final U a) throws M {
        final ca k;
        if ((k = a.k()) == null) {
            return false;
        }
        final Ua i = k.k();
        boolean b = false;
        final Object a2 = new Object(k.b()) {
            int l = a;
            int A = a2;
            L H = h;
            
            void k(final int a, final int a) {
                if (this.l < a) {
                    this.l = a;
                }
                if (this.A < a) {
                    this.A = a;
                }
            }
        };
    Label_0043:
        while (true) {
            Ua ua = i;
            while (ua.k()) {
                if (!this.k(i, a, a, a2)) {
                    continue Label_0043;
                }
                b = true;
                ua = i;
            }
            break;
        }
        final Ja l;
        final int j = (l = k.k()).k();
        int a3;
        int n = a3 = 0;
        int n2 = j;
        while (n < n2) {
            final i a4;
            final i m = a4 = new i(l, a3, i, a, a);
            this.k(a4);
            if (a4.a()) {
                b = true;
                a2.k(m.b(), m.g());
            }
            n = ++a3;
            n2 = j;
        }
        if (k.b() < a2.l) {
            k.k(a2.l);
        }
        final ca ca = k;
        ca.a(ca.a() + a2.A);
        try {
            if (b) {
                a.k(a.k(), a.k());
                return b;
            }
        }
        catch (final La a5) {
            throw new M(a5.getMessage(), a5);
        }
        return b;
    }
    
    public void k(final l a) throws M {
    }
    
    boolean k(final f a, final U a, final j a, final Ua a, int a) throws M {
        boolean b = false;
    Label_0006:
        while (true) {
            Ua ua = a;
            while (ua.k() && a.C() < a) {
                final int a2 = a.a();
                if (!this.k(a, a, a, a)) {
                    continue Label_0006;
                }
                b = true;
                final int a3 = a.a();
                if (a2 == a3) {
                    continue Label_0006;
                }
                a += a3 - a2;
                ua = a;
            }
            break;
        }
        return b;
    }
    
    final boolean k(final Ua a, final f a, final U a, final j a) throws M {
        try {
            B b = null;
            B b2 = null;
            Label_0546: {
                final int k;
                final int i;
                if ((i = a.I(k = a.k())) < 178) {
                    b2 = b;
                }
                else {
                    if (i < 188) {
                        if (i == 184 || i == 185 || i == 182) {
                            b = new b(k, a, a, a);
                            this.k((b)b);
                            b2 = b;
                            break Label_0546;
                        }
                        if (i == 180 || i == 178 || i == 181 || i == 179) {
                            b = new l(k, a, a, a, i);
                            this.k((l)b);
                            b2 = b;
                            break Label_0546;
                        }
                        if (i == 187) {
                            b2 = b;
                            a.H = new Object(a.H, k, a.k().l(a.b(k + 1))) {
                                L l = a;
                                int A = a;
                                String H = a;
                            };
                            break Label_0546;
                        }
                        if (i == 183) {
                            final Object h;
                            if ((h = a.H) != null && a.k().k(h.H, a.b(k + 1)) > 0) {
                                final int a2 = k;
                                final Object object = h;
                                b = new I(a2, a, a, a, object.H, object.A);
                                this.k((I)b);
                                b2 = b;
                                a.H = h.l;
                                break Label_0546;
                            }
                            final b a3;
                            if ((a3 = new b(k, a, a, a)).a().equals("<init>")) {
                                this.k((A)(b = (b2 = new A(k, a, a, a))));
                                break Label_0546;
                            }
                            b2 = (b = a3);
                            this.k(a3);
                            break Label_0546;
                        }
                    }
                    else {
                        if (i == 188 || i == 189 || i == 197) {
                            b = new c(k, a, a, a, i);
                            this.k((c)b);
                            b2 = b;
                            break Label_0546;
                        }
                        if (i == 193) {
                            b = new J(k, a, a, a);
                            this.k((J)b);
                            b2 = b;
                            break Label_0546;
                        }
                        if (i == 192) {
                            b = new g(k, a, a, a);
                            this.k((g)b);
                        }
                    }
                    b2 = b;
                }
            }
            if (b2 != null && b.a()) {
                a.k(b.b(), b.g());
                return true;
            }
            return false;
        }
        catch (final La a4) {
            throw new M(a4);
        }
    }
}
