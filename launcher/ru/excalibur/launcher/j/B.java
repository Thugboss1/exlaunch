// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.j;

import com.google.gson.JsonParser;
import org.apache.log4j.Logger;
import java.nio.charset.StandardCharsets;
import com.google.gson.JsonArray;
import java.util.ArrayList;
import com.google.gson.JsonElement;
import com.google.gson.JsonPrimitive;
import c.f.ca;
import com.google.gson.JsonObject;
import ru.excalibur.launcher.d.g;
import c.f.c.K;
import ru.excalibur.launcher.k.a;
import ru.excalibur.launcher.Launcher;
import javax.swing.ImageIcon;
import java.io.File;
import ru.excalibur.launcher.f.L;

public class B
{
    private L G;
    private int J;
    private final File l;
    private int A;
    private int H;
    
    public static int k(final int a, final int a) {
        final int g = ru.excalibur.launcher.j.L.g();
        final int a2 = ru.excalibur.launcher.j.L.a();
        int n = 1;
        int n2 = g;
        int n3 = n;
        while (n2 / (n3 + 1) >= a && a2 / (n + 1) >= a) {
            ++n;
            n2 = g;
            n3 = n;
        }
        return n;
    }
    
    public int g() {
        return this.H;
    }
    
    public int a() {
        return this.A;
    }
    
    public File k() {
        return this.l;
    }
    
    public void k(final int a) {
        this.A = a;
        ru.excalibur.launcher.j.L.k((a == 0) ? this.g() : a);
    }
    
    public static String b(final String a) {
        final int n = 1 << 3 ^ 0x1;
        final int n2 = 5 << 4 ^ (3 << 2 ^ 0x3);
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
    
    public B(final File a) {
        final int a2 = 0;
        final int a3 = 1300;
        final int a4 = 1920;
        this.G = L.A;
        this.H = k(a4, 1080);
        this.J = k(a3, 1000);
        this.A = a2;
        this.l = a;
    }
    
    public void k(String... a) {
        L a2 = L.A;
        final int length = (a = a).length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final String a3 = a[n];
            ++n;
            a2 = new L(a3, a2) {
                private final L H = a;
                
                @Override
                protected ImageIcon k(final String a) {
                    ImageIcon imageIcon;
                    if ((imageIcon = super.k(a)) == null) {
                        imageIcon = this.k().a(a);
                    }
                    return imageIcon;
                }
                
                @Override
                protected ru.excalibur.launcher.f.f.B a(final String a) {
                    ru.excalibur.launcher.f.f.B b;
                    if ((b = super.a(a)) == null) {
                        b = this.k().k(a);
                    }
                    return b;
                }
                
                @Override
                public void k() {
                    this.k().k();
                    super.k();
                }
                
                public L k() {
                    return this.H;
                }
            };
            i = n;
            n2 = length;
        }
        this.k(a2);
    }
    
    public int k() {
        return this.J;
    }
    
    public L k() {
        return this.G;
    }
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 3 << 1;
        final int n2 = (0x2 ^ 0x5) << 4;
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
        final int n = (0x3 ^ 0x5) << 3 ^ (0x3 ^ 0x5);
        final int n2 = 3;
        final int n3 = n2 << n2 ^ 0x1;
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
    
    public void k(final L a) {
        this.G = a;
    }
    
    public void a() {
        final Logger k;
        (k = Launcher.k()).info(g.a(K.k(a.g(c.f.f.B.i.k("6,\u0013$\u000b*E)\f>\u0015!\u00044KcK")))));
        try {
            final JsonObject jsonObject = new JsonObject();
            if (this.k() > 1) {
                jsonObject.add(ru.excalibur.launcher.f.c.c.L.b(ru.excalibur.launcher.d.K.a(ca.Aa.k(ru.excalibur.launcher.f.d.f.g.k("\u001b?\t0\r")))), new JsonPrimitive(this.a()));
            }
            final ArrayList list = new ArrayList();
            L i;
            L l = i = this.k();
            while (l instanceof L.B) {
                final ArrayList list2 = list;
                final L j = i;
                list2.add(j.a());
                l = (i = ((L.B)j).k());
            }
            if (list.size() > 0) {
                final JsonArray value = new JsonArray();
                int n2;
                int n = n2 = list.size() - 1;
                while (n >= 0) {
                    value.add(new JsonPrimitive((String)list.get(n2)));
                    n = --n2;
                }
                jsonObject.add(g.a(K.k(a.g(c.f.f.B.i.k(">\u00114\t(\u0016")))), value);
            }
            final String m = ru.excalibur.launcher.a.L.A.k(jsonObject.toString());
            ru.excalibur.launcher.k.f.L.k(this.l);
            ru.excalibur.launcher.k.f.L.k(this.l, m, StandardCharsets.UTF_8);
        }
        catch (final Exception t) {
            k.warn(ru.excalibur.launcher.f.c.c.L.b(ru.excalibur.launcher.d.K.a(ca.Aa.k(ru.excalibur.launcher.f.d.f.g.k(".=\u00010\r8H(\u0007|\u001b=\u001e9H8\u0001/\u00180\t%I")))), t);
        }
    }
    
    public static String k(final String a) {
        final int n = 1 << 3 ^ 0x2;
        final int n2 = (0x2 ^ 0x5) << 4 ^ (0x2 ^ 0x5);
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
    
    public void k() {
        final Logger k = Launcher.k();
        k.info(g.a(K.k(a.g(c.f.f.B.i.k("\u0001\n,\u0001$\u000b*E)\f>\u0015!\u00044KcK")))));
        if (this.l.exists() && this.l.isFile()) {
            try {
                final JsonObject asJsonObject = new JsonParser().parse(ru.excalibur.launcher.a.L.A.a(ru.excalibur.launcher.k.f.L.k(this.l, StandardCharsets.UTF_8))).getAsJsonObject();
                if (this.k() > 1 && asJsonObject.has(ru.excalibur.launcher.f.c.c.L.b(ru.excalibur.launcher.d.K.a(ca.Aa.k(ru.excalibur.launcher.f.d.f.g.k("\u001b?\t0\r")))))) {
                    this.k(Math.min(this.k(), asJsonObject.get(g.a(K.k(a.g(c.f.f.B.i.k("\u0016.\u0004!\u0000"))))).getAsInt()));
                }
                if (asJsonObject.has(ru.excalibur.launcher.f.c.c.L.b(ru.excalibur.launcher.d.K.a(ca.Aa.k(ru.excalibur.launcher.f.d.f.g.k("/\u001c%\u00049\u001b")))))) {
                    final JsonArray asJsonArray;
                    final String[] a = new String[(asJsonArray = asJsonObject.get(g.a(K.k(ru.excalibur.launcher.k.a.g(c.f.f.B.i.k(">\u00114\t(\u0016"))))).getAsJsonArray()).size()];
                    int n;
                    int i = n = 0;
                    while (i < a.length) {
                        final String[] array = a;
                        final JsonArray jsonArray = asJsonArray;
                        final int j = n++;
                        array[j] = jsonArray.get(j).getAsString();
                        i = n;
                    }
                    this.k(a);
                }
            }
            catch (final Exception t) {
                k.warn(ru.excalibur.launcher.f.c.c.L.b(ru.excalibur.launcher.d.K.a(ca.Aa.k(ru.excalibur.launcher.f.d.f.g.k(".=\u00010\r8H(\u0007|\u00043\t8H8\u0001/\u00180\t%I")))), t);
            }
        }
    }
}
