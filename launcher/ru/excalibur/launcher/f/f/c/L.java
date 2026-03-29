// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.c;

import ru.excalibur.launcher.f.f.B;
import c.f.ka;
import c.f.aa;
import ru.excalibur.launcher.h.G;
import c.p.f.g;
import c.f.h.m;
import ru.excalibur.launcher.Launcher;
import ru.excalibur.launcher.f.f.f.K;

public interface L
{
    default <T extends K> T k(final Class<T> a) {
        K k = null;
        if (a != null) {
            try {
                this.a(k = a.newInstance());
                return (T)k;
            }
            catch (final Exception ex) {
                Launcher.k().warn(new StringBuilder().insert(0, G.g(g.a(ru.excalibur.launcher.d.K.k(m.k("vdYiUa\u0010q_%SwUdD`\u0010kUr\u0010l^vDd^fU%_c\u0010cYiD`B%\f"))))).append(a).append(c.p.c.K.a(ka.a(K.k(aa.D("\u000b"))))).toString());
            }
        }
        return (T)k;
    }
    
    boolean a();
    
    L a(final K p0);
    
    boolean k();
    
    B a();
    
    L k(final K p0);
    
    B k();
    
    L k(final B p0);
}
