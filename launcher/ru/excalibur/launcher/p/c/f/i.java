// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.c.f;

import ru.excalibur.launcher.k.d;
import ru.excalibur.launcher.p.c.a;

public class i extends a
{
    private final d.f[] H;
    
    @Override
    protected boolean k() {
        if (this.H != null && this.H.length > 0) {
            final Enum<d.f> k = d.k().k();
            final Enum<d.f> h;
            final int length = (h = this.H).length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                if (k == h[n]) {
                    return true;
                }
                i = ++n;
                n2 = length;
            }
        }
        return false;
    }
    
    public d.f[] k() {
        return this.H;
    }
    
    public i(final d.f[] a) {
        this.H = a;
    }
}
