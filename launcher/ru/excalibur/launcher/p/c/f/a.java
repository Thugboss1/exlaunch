// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.c.f;

import ru.excalibur.launcher.p.i;
import ru.excalibur.launcher.p.c;
import ru.excalibur.launcher.Launcher;

public class a extends ru.excalibur.launcher.p.c.a
{
    private final String[] H;
    
    public a(final String[] a) {
        this.H = a;
    }
    
    @Override
    protected boolean k() {
        final ru.excalibur.launcher.p.c k;
        if (this.H != null && this.H.length > 0 && (k = Launcher.k().k().k()) != null) {
            final i i = k.k();
            final String[] j;
            final int length = (j = this.k()).length;
            int n;
            int l = n = 0;
            int n2 = length;
            while (l < n2) {
                if (!i.k(j[n])) {
                    return false;
                }
                l = ++n;
                n2 = length;
            }
        }
        return true;
    }
    
    public String[] k() {
        return this.H;
    }
}
