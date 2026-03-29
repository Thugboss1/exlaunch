// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f;

import javax.swing.ImageIcon;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.reflections.Reflections;
import org.reflections.scanners.ResourcesScanner;
import org.reflections.scanners.Scanner;
import c.c.f.M;
import c.q;
import c.f.h.f;
import c.f.Yc;
import ru.excalibur.launcher.Launcher;
import ru.excalibur.launcher.f.f.i;
import ru.excalibur.launcher.f.f.B;
import java.util.HashMap;

public class L
{
    private final String J;
    private final HashMap<String, Object> l;
    public static final L A;
    private boolean H;
    
    protected ru.excalibur.launcher.f.f.B a(final String a) {
        return i.k(this.k(a), (ru.excalibur.launcher.f.f.B)null);
    }
    
    public void k() {
        Launcher.k().info(new StringBuilder().insert(0, q.a(f.g(c.p.h.L.k(Yc.m.k("Hjeamkc%p`|qqwav$jb%wq}ia%8"))))).append(this.a()).append(c.h.f.B.a(M.k(ru.excalibur.launcher.f.p.i.b(ru.excalibur.launcher.f.p.i.g(";]+]"))))).toString());
        if (!this.H) {
            this.H = true;
            final String string = new StringBuilder().insert(0, this.k()).append(q.a(f.g(c.p.h.L.k(Yc.m.k("+"))))).toString();
            final Iterator<String> iterator2;
            Iterator<String> iterator = iterator2 = new Reflections(new StringBuilder().insert(0, c.h.f.B.a(M.k(ru.excalibur.launcher.f.p.i.b(ru.excalibur.launcher.f.p.i.g("d\u0000v\u0016q\u0000+\u0007`\u000bq\u0006w\u0016v]b\u0006l]"))))).append(this.a()).toString(), new Scanner[] { new ResourcesScanner() }).getResources(Pattern.compile(q.a(f.g(c.p.h.L.k(Yc.m.k("*/X+tkc")))))).iterator();
            while (iterator.hasNext()) {
                final String s = iterator2.next();
                Launcher.k().info(new StringBuilder().insert(0, c.h.f.B.a(M.k(ru.excalibur.launcher.f.p.i.b(ru.excalibur.launcher.f.p.i.g("S%S"))))).append(s).toString());
                iterator = iterator2;
                this.k(s.substring(string.length()));
            }
        }
    }
    
    public ImageIcon a(final String a) {
        final String string = new StringBuilder().insert(0, c.h.f.B.a(f.g(ru.excalibur.launcher.f.p.i.b(Yc.m.k("<.:#O"))))).append(a).toString();
        ImageIcon k;
        if ((k = this.l.get(string)) == null) {
            this.l.put(string, k = this.k(a));
        }
        return k;
    }
    
    static {
        A = new L(q.a(M.k(ru.excalibur.launcher.f.p.i.b(ru.excalibur.launcher.f.p.i.g("WjUnFcG")))));
    }
    
    public String a() {
        return this.J;
    }
    
    public String k(final String a) {
        return new StringBuilder().insert(0, this.k()).append(c.h.f.B.a(f.g(c.p.h.L.k(Yc.m.k("k"))))).append(a).toString();
    }
    
    protected ImageIcon k(final String a) {
        return i.k(this.k(a), (ImageIcon)null);
    }
    
    public String k() {
        return new StringBuilder().insert(0, c.h.f.B.a(f.g(c.p.h.L.k(ru.excalibur.launcher.f.p.i.g("0B\"T%B~E4I%D#T\"\u001e6D8\u001e"))))).append(this.a()).toString();
    }
    
    public ru.excalibur.launcher.f.f.B k(final String a) {
        final String string = new StringBuilder().insert(0, q.a(M.k(c.p.h.L.k(Yc.m.k("g2kM"))))).append(a).toString();
        ru.excalibur.launcher.f.f.B a2;
        if ((a2 = this.l.get(string)) == null) {
            this.l.put(string, a2 = this.a(a));
        }
        return a2;
    }
    
    protected L(final String a) {
        final boolean h = false;
        this.l = new HashMap<String, Object>();
        this.H = h;
        this.J = a;
    }
}
