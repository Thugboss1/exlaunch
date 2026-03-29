// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k;

import java.util.prefs.Preferences;
import c.h.D;
import c.f.Za;
import c.h.M;
import java.util.Locale;
import ru.excalibur.launcher.f.p.B;
import ru.excalibur.launcher.f.f.L;
import c.f.A;
import ru.excalibur.launcher.p.g;
import java.lang.management.ManagementFactory;
import com.sun.management.OperatingSystemMXBean;
import java.util.UUID;

public class d
{
    private f a;
    private int k;
    private M G;
    private String J;
    private UUID l;
    private static d A;
    private int H;
    
    static {
        d.A = new d();
    }
    
    public static d k() {
        return d.A;
    }
    
    public String k() {
        return this.J;
    }
    
    public int a() {
        return this.H;
    }
    
    public UUID k() {
        return this.l;
    }
    
    public f k() {
        return this.a;
    }
    
    public M k() {
        return this.G;
    }
    
    public int k() {
        return this.k;
    }
}
