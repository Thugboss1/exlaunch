// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.a;

import c.f.TA;
import c.h.f;
import c.f.Ua;

final class g extends B
{
    @Override
    public String k(final String a, final Object a) throws l {
        return g.A.k(a, this.k(a));
    }
    
    private /* synthetic */ Object k(Object a) {
        if (a instanceof String) {
            if (((String)(a = a)).length() > 16) {
                final StringBuilder sb = new StringBuilder();
                final Object o = a;
                final int n = 0;
                final StringBuilder insert = sb.insert(n, ((String)o).substring(n, 8));
                final Object o2 = a;
                a = insert.append(((String)o2).substring(((String)o2).length() - 8)).toString();
            }
            return a;
        }
        throw new l(c.p.c.l.k(TA.a(f.k(Ua.RA.a(">s\u001bz\u0010~\u001b?\u001cz\u000e?\u0011p\u0005r\u0016kV")))));
    }
    
    @Override
    public String a(final String a, final Object a) throws l {
        return g.A.a(a, this.k(a));
    }
}
