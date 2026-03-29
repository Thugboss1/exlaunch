// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.c.f;

import ru.excalibur.launcher.c.l;
import ru.excalibur.launcher.c.M;
import ru.excalibur.launcher.f.h.f.f.C;
import ru.excalibur.launcher.c.g;

public abstract class J implements g
{
    private static final C.i H;
    
    public static C.i k(final M a) {
        final l k;
        if ((k = a.k()) instanceof C.i) {
            return (C.i)k;
        }
        return J.H;
    }
    
    static {
        H = new ru.excalibur.launcher.c.f.M();
    }
}
