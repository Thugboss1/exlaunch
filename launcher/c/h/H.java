// 
// Decompiled by Procyon v0.6.0
// 

package c.h;

import ru.excalibur.launcher.k.L;
import c.M;
import c.f.La;
import c.f.Ja;

public class H implements B
{
    private StringBuffer K;
    private G D;
    private int B;
    private static final f a;
    private static final int[] k;
    private int G;
    private String J;
    private G l;
    private int A;
    private int H;
    
    private /* synthetic */ int b(final G a) {
        final int g;
        if ((g = this.g()) < 0) {
            return g;
        }
        if (g == 10) {
            final int n = 10;
            ++this.H;
            return n;
        }
        if (g == 39) {
            return this.k(a);
        }
        if (g == 34) {
            return this.g(a);
        }
        if (48 <= g && g <= 57) {
            return this.a(g, a);
        }
        if (g == 46) {
            final int c = this.C();
            if (48 <= c && c <= 57) {
                final StringBuffer k = this.K;
                final int a2 = c;
                final StringBuffer a3 = k;
                final char c2 = '.';
                k.setLength(0);
                a3.append(c2);
                return this.k(a3, a2, a);
            }
            final int a4 = 46;
            this.k(c);
            return this.a(a4);
        }
        else {
            if (Character.isJavaIdentifierStart((char)g)) {
                return this.k(g, a);
            }
            return this.a(g);
        }
    }
    
    public int b() {
        if (this.l == null) {
            return this.a(this.D);
        }
        final G g = this.D = this.l;
        this.l = this.l.l;
        return g.G;
    }
    
    public long k() {
        return this.D.J;
    }
    
    public int k() {
        return this.k(0);
    }
    
    private /* synthetic */ int a(final G a) {
        int b;
        while ((b = this.b(a)) == 10) {}
        return a.G = b;
    }
    
    public String a() {
        int n;
        if ((n = this.A - 10) < 0) {
            n = 0;
        }
        int g;
        if ((g = this.A + 10) > this.G) {
            g = this.G;
        }
        return this.J.substring(n, g);
    }
    
    public String k() {
        return this.D.H;
    }
    
    public double k() {
        return this.D.A;
    }
    
    static {
        k = new int[] { 350, 0, 0, 0, 351, 352, 0, 0, 0, 353, 354, 0, 355, 0, 356, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 357, 358, 359, 0 };
        (a = new f()).k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("3\u0011!\u0007 \u00121\u0007")))), 300);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("r}\u007f~us~")))), 301);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u0011 \u00163\u0018")))), 302);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("pifu")))), 303);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("1\u0012!\u0016")))), 304);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("ssdqx")))), 305);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("1\u001b3\u0001")))), 306);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("s~qac")))), 307);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u0010=\u001d!\u0007")))), 308);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("q\u007f|d{~gu")))), 309);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u00177\u00153\u0006>\u0007")))), 310);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("v\u007f")))), 311);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("6\u001c'\u0011>\u0016")))), 312);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("w|au")))), 313);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u0016*\u00077\u001d6\u0000")))), 314);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("vs|au")))), 411);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u0015;\u001d3\u001f")))), 315);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("v{~s|~i")))), 316);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u0015>\u001c3\u0007")))), 317);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("v}b")))), 318);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("5\u001c&\u001c")))), 319);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("{v")))), 320);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k(";\u001e\"\u001f7\u001e7\u001d&\u0000")))), 321);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("{}b\u007f`d")))), 322);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k(";\u001d!\u00073\u001d1\u0016=\u0015")))), 323);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("y|d")))), 324);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u001a<\u00077\u00014\u00121\u0016")))), 325);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("~\u007f|w")))), 326);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("<\u0012&\u001a$\u0016")))), 327);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("~wg")))), 328);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("<\u0006>\u001f")))), 412);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("`ssyquu")))), 329);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u0003 \u001a$\u0012&\u0016")))), 330);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("``\u007ffuqdwt")))), 331);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\"\u00060\u001f;\u0010")))), 332);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("`ufe`~")))), 333);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u0000:\u001c \u0007")))), 334);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("adsd{s")))), 335);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("!\u0007 \u001a1\u00074\u0003")))), 347);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("cg`wb")))), 336);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("!\u0004;\u00071\u001b")))), 337);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("ai|szb}~{jwt")))), 338);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("&\u001b;\u0000")))), 339);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("dzb}g")))), 340);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("&\u001b \u001c%\u0000")))), 341);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("d`q|c{u|d")))), 342);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("&\u0001'\u0016")))), 410);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("d`i")))), 343);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("$\u001c;\u0017")))), 344);
        H.a.k(L.a(M.a(c.f.f.B.b.k(c.h.a.F.k("d\u007f~qfy~u")))), 345);
        H.a.k(La.k(ru.excalibur.launcher.f.p.B.a(Ja.b(K.c.k("\u0004:\u001a>\u0016")))), 346);
    }
    
    public H(final String a) {
        final int h = 0;
        final int a2 = 0;
        final G l = null;
        final int b = -1;
        this.B = b;
        this.K = new StringBuffer();
        this.D = new G();
        this.l = l;
        this.J = a;
        this.A = a2;
        this.G = a.length();
        this.H = h;
    }
    
    public int k(int a) {
        G d;
        if ((d = this.l) == null) {
            final G a2;
            d = (a2 = (this.l = this.D));
            a2.l = null;
            this.a(a2);
        }
        int n = a;
        while (true) {
            --a;
            if (n <= 0) {
                break;
            }
            if (d.l == null) {
                this.a(d.l = new G());
            }
            d = d.l;
            n = a;
        }
        this.D = d;
        return d.G;
    }
}
