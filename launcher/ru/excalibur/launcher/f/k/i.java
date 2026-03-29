// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.k;

import java.awt.FontFormatException;
import java.io.IOException;
import c.q;
import c.h.f.B;
import c.h.f;
import ru.excalibur.launcher.d.K;
import ru.excalibur.launcher.Launcher;
import c.f.Sa;
import c.Z;
import ru.excalibur.launcher.p.g;
import java.awt.Font;

public final class i
{
    public static final Font H;
    
    static {
        H = k(L.A, Sa.a(ru.excalibur.launcher.f.p.i.k(Z.b(g.a("}FoPhF3Ss[hF3cuPr[}vs[jPrAuZr\u00012ZhS")))));
    }
    
    private static /* synthetic */ Font k(final L a, final String a) {
        try {
            return Font.createFont(a.k(), i.class.getClassLoader().getResourceAsStream(a));
        }
        catch (final IOException | FontFormatException t) {
            Launcher.k().warn(new StringBuilder().insert(0, Sa.a(B.k(f.k(K.g("\u0016j9g5op\u007f?+<d1opm?e$+l"))))).append(a).append(q.a(ru.excalibur.launcher.f.p.i.k(Z.b(g.a("n"))))).toString(), (Throwable)t);
            return null;
        }
    }
}
