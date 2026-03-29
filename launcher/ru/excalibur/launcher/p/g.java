// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p;

import com.google.gson.JsonPrimitive;
import com.google.gson.JsonObject;
import com.google.gson.JsonElement;
import org.apache.log4j.Logger;
import c.a.H;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonParser;
import c.p.f.l;
import ru.excalibur.launcher.f.f.L;
import c.f.Sa;
import c.f.Yc;
import ru.excalibur.launcher.Launcher;
import java.util.Optional;
import java.io.File;

public class g
{
    private boolean B;
    private boolean a;
    private File k;
    private File G;
    private final File J;
    private Optional<Integer> l;
    private boolean A;
    private c H;
    
    public void g(final boolean a) {
        this.a = a;
    }
    
    public boolean b() {
        return this.A;
    }
    
    public g(final File a) {
        final boolean a2 = true;
        final boolean a3 = false;
        this.a = a3;
        this.A = a2;
        this.l = Optional.ofNullable(ru.excalibur.launcher.p.B.k() ? null : Integer.valueOf(ru.excalibur.launcher.p.B.k()));
        this.B = false;
        this.J = a;
    }
    
    public void a(final boolean a) {
        this.B = a;
    }
    
    public static String b(final String a) {
        final int n = 5 << 4 ^ 0x1;
        final int n2 = 5 << 4;
        final int n3 = 2;
        final int n4 = n2 ^ (n3 << n3 ^ 0x3);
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
    
    public boolean g() {
        return this.H != null;
    }
    
    public static String g(final String a) {
        final int n = 1 << 3 ^ 0x2;
        final int n2 = (0x3 ^ 0x5) << 4;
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
    
    public void k(final boolean a) {
        this.A = a;
    }
    
    public void a() {
        final Logger k = Launcher.k();
        final boolean a = false;
        k.info(c.p.f.l.k(L.g(Sa.k(Yc.b.k("hiEbMhC&TtK`MjA(\n(")))));
        this.a(a);
        if (this.J.exists() && this.J.isFile()) {
            try {
                final JsonElement parse;
                if (!(parse = new JsonParser().parse(ru.excalibur.launcher.a.L.A.a(ru.excalibur.launcher.k.f.L.k(this.J, StandardCharsets.UTF_8)))).isJsonObject()) {
                    return;
                }
                final JsonObject asJsonObject;
                if ((asJsonObject = parse.getAsJsonObject()).has(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k("x\"x8x-}%k)u")))))) {
                    this.a(asJsonObject.get(c.p.f.l.k(L.g(Sa.k(Yc.b.k("oJoPoEjM|Ab"))))).getAsBoolean());
                }
                if (asJsonObject.has(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k("f#c'b<p/t")))))) {
                    this.k(new File(asJsonObject.get(c.p.f.l.k(L.g(Sa.k(Yc.b.k("qKtOuTgGc"))))).getAsString()));
                }
                JsonObject jsonObject;
                if (asJsonObject.has(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k("|)|ad?p+t")))))) {
                    jsonObject = asJsonObject;
                    this.k(Math.min(ru.excalibur.launcher.p.B.g(), Math.max(ru.excalibur.launcher.p.B.a(), asJsonObject.get(c.p.f.l.k(L.g(Sa.k(Yc.b.k("kAk\tsWgCc"))))).getAsInt())));
                }
                else {
                    if (ru.excalibur.launcher.p.B.k()) {
                        this.k((Integer)null);
                    }
                    jsonObject = asJsonObject;
                }
                if (jsonObject.has(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k("<t>w#c!p\"r)<!~(t")))))) {
                    this.k(asJsonObject.get(c.p.f.l.k(L.g(Sa.k(Yc.b.k("TcV`KtIgJeA+Ii@c"))))).getAsBoolean());
                }
                if (!asJsonObject.has(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k("}-b8<9b)c")))))) {
                    return;
                }
                try {
                    final JsonObject asJsonObject2;
                    final String asString = (asJsonObject2 = asJsonObject.getAsJsonObject(c.p.f.l.k(L.g(Sa.k(Yc.b.k("jEuP+QuAt")))))).get(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k("}#v%\u007f"))))).getAsString();
                    final String a2 = k().a(asJsonObject2.get(c.p.f.l.k(L.g(Sa.k(Yc.b.k("TgWuSiVb"))))).getAsString());
                    if (!asString.isEmpty()) {
                        this.k(new c(asString, a2));
                    }
                }
                catch (final ru.excalibur.launcher.a.l t) {
                    k.warn(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k("\np%})ule#1 ~-uld?t>0")))), t);
                }
                if (this.g() && asJsonObject.has(c.p.f.l.k(L.g(Sa.k(Yc.b.k("VcIcIdAt")))))) {
                    this.g(asJsonObject.get(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k(">t!t!s)c"))))).getAsBoolean());
                }
                return;
            }
            catch (final Exception t2) {
                k.warn(c.p.f.l.k(L.g(Sa.k(Yc.b.k("@EoHc@&Pi\u0004jKg@&TtK`MjA'")))), t2);
                return;
            }
        }
        k.info(c.a.H.g(c.a.H.a(c.a.H.k(Yc.b.k("\u001cc#w%})1/p/y)1\"~81*~9\u007f(0")))));
    }
    
    private static /* synthetic */ ru.excalibur.launcher.a.L k() {
        return new ru.excalibur.launcher.a.L().k(ru.excalibur.launcher.a.B.A).k((Object)H.g(L.g(H.k(Yc.b.k("WsM\u0001`\u0012m=S\u001dU!`\u0014C\u0003")))));
    }
    
    public File g() {
        return this.G;
    }
    
    public boolean a() {
        return this.a;
    }
    
    public boolean k() {
        return this.B;
    }
    
    public File a() {
        return this.k;
    }
    
    public File k() {
        return this.J;
    }
    
    public void k(final Integer a) {
        this.l = Optional.ofNullable(a);
    }
    
    public int k() {
        return this.l.orElse(ru.excalibur.launcher.p.B.k());
    }
    
    public void k(final c a) {
        this.H = a;
    }
    
    public Optional<Integer> k() {
        return this.l;
    }
    
    public static String a(final String a) {
        final int n = 1 << 3 ^ 0x3;
        final int n2 = 2 << 3 ^ (0x2 ^ 0x5);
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
    
    public void a(final File a) {
        this.k = a;
        if (this.G == null) {
            this.k(a);
        }
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ (0x2 ^ 0x5);
        final int n2 = (0x3 ^ 0x5) << 4;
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
    
    public c k() {
        return this.H;
    }
    
    public void k() {
        final Logger k;
        (k = Launcher.k()).info(c.a.H.g(L.g(c.a.H.k(Yc.b.k("\u0017u2}*sdd6{\"}(qj:j")))));
        try {
            final JsonObject jsonObject = new JsonObject();
            jsonObject.add(c.p.f.l.k(c.a.H.a(Sa.k(Yc.b.k(":\u0012:\b:\u001d?\u0015)\u00197")))), new JsonPrimitive(this.k()));
            if (this.k().isPresent()) {
                jsonObject.add(c.a.H.g(L.g(c.a.H.k(Yc.b.k(")q)91g%s!")))), new JsonPrimitive(this.k().get()));
            }
            jsonObject.add(c.p.f.l.k(c.a.H.a(Sa.k(Yc.b.k("\f6\u000e5\u0013!\u00112\u00120\u0019~\u0011<\u00186")))), new JsonPrimitive(this.b()));
            if (!this.a().equals(this.g())) {
                jsonObject.add(c.a.H.g(L.g(c.a.H.k(Yc.b.k("3{6\u007f7d%w!")))), new JsonPrimitive(this.g().getAbsolutePath()));
            }
            if (this.g()) {
                jsonObject.add(c.p.f.l.k(c.a.H.a(Sa.k(Yc.b.k("\u000e6\u00116\u00111\u0019!")))), new JsonPrimitive(this.a()));
                final c i = this.k();
                final JsonObject value = new JsonObject();
                final String g = L.g(c.a.H.k(Yc.b.k("\u0014&\u00174\u0013(\u0016#")));
                final JsonObject jsonObject2 = value;
                jsonObject2.add(c.a.H.g(c.a.H.a(Sa.k(Yc.b.k("<c7e>")))), new JsonPrimitive(i.a()));
                jsonObject2.add(c.p.f.l.k(g), new JsonPrimitive(k().k(this.a() ? i.b() : "")));
                jsonObject.add(c.a.H.g(L.g(c.a.H.k(Yc.b.k("(u7`ia7q6")))), value);
            }
            final String j = ru.excalibur.launcher.a.L.A.k(jsonObject.toString());
            ru.excalibur.launcher.k.f.L.k(this.J);
            ru.excalibur.launcher.k.f.L.k(this.J, j, StandardCharsets.UTF_8);
        }
        catch (final Exception t) {
            k.warn(c.p.f.l.k(c.a.H.a(Sa.k(Yc.b.k("\u0015\u001d:\u00106\u0018s\b<\\ \u001d%\u0019s\f!\u00135\u0015?\u0019r")))), t);
        }
    }
    
    public void k(final File a) {
        this.G = a;
    }
}
