// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.util.jar.JarEntry;
import java.util.zip.ZipEntry;
import java.io.InputStream;
import java.io.IOException;
import java.io.File;
import java.net.MalformedURLException;
import c.k.g;
import c.f.h.m;
import c.h.M;
import ru.excalibur.launcher.k.f.B;
import c.a.H;
import c.f.Sa;
import java.net.URL;
import java.util.jar.JarFile;

final class u implements L
{
    String A;
    JarFile H;
    
    @Override
    public URL k(String a) {
        a = new StringBuilder().insert(0, a.replace('.', '/')).append(M.a(B.g(c.a.H.k(Sa.b("\u001e\u0006\\\u0004C\u0016"))))).toString();
        if (this.H.getJarEntry(a) != null) {
            try {
                return new URL(new StringBuilder().insert(0, ru.excalibur.launcher.f.c.c.L.b(g.g(m.b(n.a(",?4d"))))).append(this.A).append(M.a(B.g(c.a.H.k(Sa.b("\u0011J"))))).append(a).toString());
            }
            catch (final MalformedURLException ex) {}
        }
        return null;
    }
    
    @Override
    public String toString() {
        if (this.H == null) {
            return ru.excalibur.launcher.f.c.c.L.b(g.g(m.b(n.a("z032*`"))));
        }
        return this.H.toString();
    }
    
    u(final String a) throws ca {
        try {
            this.H = new JarFile(a);
            this.A = new File(a).getCanonicalFile().toURI().toURL().toString();
        }
        catch (final IOException ex) {
            throw new ca(a);
        }
    }
    
    @Override
    public InputStream k(String a2) throws ca {
        try {
            a2 = new StringBuilder().insert(0, a2.replace('.', '/')).append(M.a(g.g(m.b(Sa.b("Bw\u0000u\u001fg"))))).toString();
            final JarEntry jarEntry;
            if ((jarEntry = this.H.getJarEntry(a2)) != null) {
                return this.H.getInputStream(jarEntry);
            }
            return null;
        }
        catch (final IOException a2) {
            throw new ca(new StringBuilder().insert(0, ru.excalibur.launcher.f.c.c.L.b(B.g(c.a.H.k(n.a("x]uD\u007fA:E{]:IsC\u007f\u0010 \u000f"))))).append(this.H.getName()).toString());
        }
    }
    
    @Override
    public void k() {
        try {
            final JarFile h = null;
            this.H.close();
            this.H = h;
        }
        catch (final IOException ex) {}
    }
}
