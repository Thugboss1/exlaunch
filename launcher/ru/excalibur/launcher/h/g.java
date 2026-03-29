// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import java.util.Collection;
import com.google.gson.JsonElement;

public abstract class g<T>
{
    public static final g<JsonElement> A;
    public static final g<Collection<String>> H;
    
    static {
        A = new a();
        H = new I();
    }
    
    public abstract G k(final T p0, final G p1);
}
