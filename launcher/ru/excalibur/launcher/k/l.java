// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import c.f.c;
import c.p.c.i;
import c.p.f.K;
import c.ea;
import java.util.HashMap;

public final class l
{
    private static final HashMap<String, String> H;
    
    static {
        H = new HashMap<String, String>();
    }
    
    public static String k(final String a) {
        return k(a, a);
    }
    
    private static /* synthetic */ void k(final String a) {
        if (a == null || a.isEmpty()) {
            throw new IllegalArgumentException(c.a(i.g(K.a(ea.a("\u0017\u000f~\b?\u00050\u0004*K<\u000e~\u0005+\u00072J")))));
        }
    }
    
    public static void k(final String a, final String a) {
        k(a);
        if (a == null) {
            l.H.remove(a);
            return;
        }
        l.H.put(a, a);
    }
    
    public static String k(final String a, final String a) {
        k(a);
        final String s;
        if ((s = l.H.get(a)) == null) {
            return a;
        }
        return s;
    }
}
