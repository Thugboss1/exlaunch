// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.net.URL;
import java.security.ProtectionDomain;
import ru.excalibur.launcher.c.k;
import ru.excalibur.launcher.f.p.i;
import c.c.f.M;
import c.p.c.b;
import c.f.Ja;
import ru.excalibur.launcher.k.a;
import ru.excalibur.launcher.f.d.f.g;
import java.security.PrivilegedExceptionAction;

final class J implements PrivilegedExceptionAction
{
    @Override
    public Object run() throws Exception {
        final Class<?> forName;
        y.L = (forName = Class.forName(a.b(Ja.g(a.g(g.k("8y$y|t3v56\u0011t3k!T=y6} ")))))).getDeclaredMethod(k.a(i.k(M.b(b.a(",D.H&D\u000bM)R;")))), String.class, byte[].class, Integer.TYPE, Integer.TYPE);
        y.D = forName.getDeclaredMethod(a.b(Ja.g(a.g(g.k("6}4q<}\u0011t3k!")))), String.class, byte[].class, Integer.TYPE, Integer.TYPE, ProtectionDomain.class);
        y.H = forName.getDeclaredMethod(k.a(i.k(M.b(b.a(",D.H&D\u0018@+J)F-")))), String.class, String.class, String.class, String.class, String.class, String.class, String.class, URL.class);
        return null;
    }
}
