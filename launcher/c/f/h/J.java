// 
// Decompiled by Procyon v0.6.0
// 

package c.f.h;

import c.f.la;
import c.f.U;
import c.f.T;
import c.f;
import c.ca;
import c.f.aa;
import c.f.Ua;
import c.f.Za;
import ru.excalibur.launcher.f.c.f.B;
import c.p.i;
import c.f.TA;
import c.La;
import c.Da;
import java.io.PrintStream;

public final class J
{
    private final PrintStream H;
    
    private /* synthetic */ String k(final Da a2) {
        try {
            return new StringBuilder().insert(0, La.k(a2.k())).append(Za.a(B.g(i.g(TA.Ca.k("&"))))).append(a2.g().k()).append(aa.k(m.g(Da.K.k(Ua.RA.a("O"))))).append(a2.a()).append(aa.b(a2.g())).append(Za.a(B.g(i.g(TA.Ca.k("="))))).toString();
        }
        catch (final ca a2) {
            throw new RuntimeException((Throwable)a2);
        }
    }
    
    private /* synthetic */ void a(final K a) {
        this.H.print(aa.k(m.g(Da.K.k(Ua.RA.a("\u0013\u0000\u001c\u000e\u0013\u001c_4")))));
        final int k = a.k();
        int a2;
        int i = a2 = 0;
        int n = k;
        while (i < n) {
            if (a2 > 0) {
                this.H.print(Za.a(B.g(c.p.i.g(TA.Ca.k("$&")))));
            }
            final I j = a.k(a2);
            this.H.print((j == null) ? aa.k(m.g(Da.K.k(Ua.RA.a("\n\u0012\u001f\u000b\u0016")))) : j.toString());
            i = ++a2;
            n = k;
        }
        this.H.println(Za.a(B.g(c.p.i.g(TA.Ca.k("[")))));
    }
    
    public void k(f a) {
        a = (f)(Object)a.k();
        int n;
        int i = n = 0;
        f f = a;
        while (i < f.length) {
            this.k(a[n]);
            i = ++n;
            f = a;
        }
    }
    
    public static String b(final String a) {
        final int n = (0x2 ^ 0x5) << 4;
        final int n2 = 2;
        final int n3 = n ^ (n2 << n2 ^ 0x3);
        final int n4 = 4;
        final int n5 = n4 << n4 ^ 0x1;
        final int length = a.length();
        final char[] array = new char[length];
        int n6;
        int i = n6 = length - 1;
        final char[] array2 = array;
        final char c = (char)n5;
        final int n7 = n3;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n8 = n6;
            final char char1 = a.charAt(n8);
            --n6;
            array3[n8] = (char)(char1 ^ n7);
            if (n6 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n9 = n6--;
            array4[n9] = (char)(a.charAt(n9) ^ c);
            i = n6;
        }
        return new String(array2);
    }
    
    private /* synthetic */ void k(int a) {
        int n = a;
        while (true) {
            --a;
            if (n <= 0) {
                break;
            }
            n = a;
            this.H.print(' ');
        }
    }
    
    public static String g(final String a) {
        final int n = 2 << 3 ^ 0x5;
        final int n2 = 5 << 3 ^ 0x1;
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
        final int n2 = n << n ^ (0x2 ^ 0x5);
        final int n3 = (0x2 ^ 0x5) << 3 ^ (0x3 ^ 0x5);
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
    
    public J(final PrintStream a) {
        this.H = a;
    }
    
    public void k(Da a) {
        final Da da = a;
        this.H.println(new StringBuilder().insert(0, aa.k(m.g(Da.K.k(Ua.RA.a("e"))))).append(this.k(a)).toString());
        final U k;
        final U u = k = da.k();
        final la i = u.k();
        final c.f.ca j;
        if ((j = u.k()) == null) {
            return;
        }
        c.f.ca ca;
        try {
            a = (Da)(Object)new c.f.h.B().k(a.k(), k);
            ca = j;
        }
        catch (final c.f.La la) {
            throw new RuntimeException(la);
        }
        final int length = String.valueOf(ca.g()).length();
        final Ua l;
        Ua ua = l = j.k();
        while (ua.k()) {
            int m;
            try {
                m = l.k();
            }
            catch (final c.f.La la2) {
                throw new RuntimeException(la2);
            }
            this.H.println(m + Za.a(B.g(c.p.i.g(TA.Ca.k("2&")))) + T.k(l, m, i));
            final Da da2 = a;
            final int n = m;
            this.k(length + 3);
            final K a2;
            if ((a2 = da2[n]) == null) {
                ua = l;
                this.H.println(aa.k(c.f.h.m.g(Da.K.k(Ua.RA.a("BR+:.;O< ;*RB")))));
            }
            else {
                final K a3 = a2;
                final int n2 = length;
                this.k(a2);
                this.k(n2 + 3);
                this.a(a3);
                ua = l;
            }
        }
    }
    
    private /* synthetic */ void k(final K a) {
        this.H.print(aa.k(B.g(i.g(TA.Ca.k("TKF\\L\u001f|")))));
        final int a2 = a.a();
        int n;
        int i = n = 0;
        int n2 = a2;
        while (i <= n2) {
            if (n > 0) {
                this.H.print(Za.a(m.g(Da.K.k(Ua.RA.a("dn")))));
            }
            final I a3 = a.a(n++);
            i = n;
            n2 = a2;
            this.H.print(a3);
        }
        this.H.println(aa.k(B.g(c.p.i.g(TA.Ca.k("z")))));
    }
    
    public static void k(final f a, final PrintStream a) {
        new J(a).k(a);
    }
    
    public static String k(final String a) {
        final int n = 5 << 3 ^ 0x1;
        final int n2 = 3;
        final int n3 = n2 << n2 ^ (0x3 ^ 0x5);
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
}
