// 
// Decompiled by Procyon v0.6.0
// 

package c.p.h;

import java.io.IOException;
import java.net.Socket;

class i extends Thread
{
    Socket A;
    g H;
    
    @Override
    public void run() {
        try {
            this.H.k(this.A);
        }
        catch (final IOException ex) {}
    }
    
    public i(final g a, final Socket a) {
        this.H = a;
        this.A = a;
    }
}
