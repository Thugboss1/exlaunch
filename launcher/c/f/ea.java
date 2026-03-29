// 
// Decompiled by Procyon v0.6.0
// 

package c.f;

import java.io.IOException;
import java.io.DataInputStream;
import java.util.Map;

public class ea extends c
{
    public static final String H = "Synthetic";
    
    @Override
    public c k(final la a, final Map a) {
        return new ea(a);
    }
    
    ea(final la a, final int a, final DataInputStream a) throws IOException {
        super(a, a, a);
    }
    
    public ea(final la a) {
        super(a, "Synthetic", new byte[0]);
    }
}
