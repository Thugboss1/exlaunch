// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import java.util.regex.Matcher;
import c.f.Ja;
import c.p.h.L;
import ru.excalibur.launcher.f.p.B;
import c.f.c;
import c.f.aa;
import c.f.Yc;
import java.util.regex.Pattern;

final class i implements j.L<String>
{
    private final Pattern H;
    
    i() {
        final String k = c.k(aa.a(Yc.m.k("\u0017'\fS Sy\"\n$~O")));
        this.H = Pattern.compile(ru.excalibur.launcher.f.p.B.k(k));
    }
    
    @Override
    public String k(final G a, final j a) {
        if (a == null) {
            return a.a();
        }
        if (!a.B) {
            String s = a.a();
            a.B = true;
            StringBuffer sb = null;
            Matcher matcher2;
            final Matcher matcher = matcher2 = this.H.matcher(s);
            while (matcher2.find()) {
                if (sb == null) {
                    sb = new StringBuffer();
                }
                matcher2 = matcher;
                final StringBuffer sb2 = sb;
                final Matcher matcher3 = matcher;
                matcher3.appendReplacement(sb2, a.k(matcher3.group(1)));
            }
            if (sb != null) {
                s = matcher.appendTail(sb).toString();
            }
            a.B = false;
            return s;
        }
        return new StringBuilder().insert(0, ru.excalibur.launcher.f.p.B.k(ru.excalibur.launcher.f.p.B.a(Ja.b(c.p.h.L.b("I"))))).append(a.k() ? a.k().k() : a.k()).append(aa.k(c.k(aa.a(Yc.m.k("\u000e"))))).toString();
    }
}
