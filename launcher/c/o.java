// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.io.IOException;
import java.net.MalformedURLException;
import ru.excalibur.launcher.d.g;
import ru.excalibur.launcher.f.c.f.B;
import c.c.f.M;
import java.net.URL;
import java.io.FileNotFoundException;
import java.io.FileInputStream;
import c.k.i;
import ru.excalibur.launcher.a.l;
import c.f.aa;
import ru.excalibur.launcher.d.K;
import java.io.File;
import java.io.InputStream;

final class o implements L
{
    String H;
    
    @Override
    public void k() {
    }
    
    @Override
    public InputStream k(String a) {
        try {
            final char separatorChar = File.separatorChar;
            a = new StringBuilder().insert(0, this.H).append(separatorChar).append(a.replace('.', separatorChar)).append(i.g(l.a(aa.a(K.g("p-2/-="))))).toString();
            return new FileInputStream(a.toString());
        }
        catch (final FileNotFoundException ex) {}
        catch (final SecurityException ex2) {}
        return null;
    }
    
    o(final String a) {
        this.H = a;
    }
    
    @Override
    public String toString() {
        return this.H;
    }
    
    @Override
    public URL k(String a2) {
        final char separatorChar = File.separatorChar;
        a2 = new StringBuilder().insert(0, this.H).append(separatorChar).append(a2.replace('.', separatorChar)).append(g.a(B.g(M.b(K.g("i +\"40"))))).toString();
        if (((File)(a2 = (String)new File(a2))).exists()) {
            try {
                return ((File)a2).getCanonicalFile().toURI().toURL();
            }
            catch (final MalformedURLException a2) {}
            catch (final IOException ex) {}
        }
        return null;
    }
}
