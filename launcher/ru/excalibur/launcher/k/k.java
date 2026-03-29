// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import c.d.i;
import c.q;
import c.p.h.L;
import java.io.File;

enum k
{
    @Override
    public File k() {
        final String getenv;
        if ((getenv = System.getenv(ru.excalibur.launcher.f.c.c.L.b(i.g(q.g(L.b("&i\u0017]\u0006m\u0006")))))) != null && !getenv.isEmpty()) {
            return new File(getenv);
        }
        return super.k();
    }
    
    k(final String a, final int a2) {
    }
}
