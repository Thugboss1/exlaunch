// 
// Decompiled by Procyon v0.6.0
// 

package c;

import java.net.MalformedURLException;
import java.net.URL;
import java.io.InputStream;
import java.net.URLConnection;
import java.io.IOException;
import c.p.f.l;
import c.f.c.M;
import c.p.i;
import c.f.Sa;
import c.h.D;
import c.f.Ja;

public class c implements L
{
    protected int J;
    protected String l;
    protected String A;
    protected String H;
    
    @Override
    public String toString() {
        return new StringBuilder().insert(0, this.l).append(i.k(Sa.g(D.g(Ja.a("\u0006"))))).append(this.J).append(this.H).toString();
    }
    
    public static byte[] k(final String a, int a, String a, final String a) throws IOException {
        final URLConnection k = k(a, a, a + a.replace('.', '/') + i.k(La.a(D.g(M.a("=|\u007f~`l")))));
        a = (String)k.getContentLength();
        final InputStream inputStream = k.getInputStream();
        try {
            InputStream inputStream2;
            if (a <= 0) {
                a = (int)(Object)F.k(inputStream2 = inputStream);
            }
            else {
                a = (int)(Object)new byte[a];
                int n = 0;
                int read;
                do {
                    final InputStream inputStream3 = inputStream;
                    final int n2 = a;
                    final String s = a;
                    final String s2 = (String)n;
                    if ((read = inputStream3.read((byte[])(Object)n2, (int)s2, (int)(s - s2))) < 0) {
                        throw new IOException(new StringBuilder().insert(0, ru.excalibur.launcher.f.f.i.a(Sa.g(l.g(Ja.a("TmE%SqR`Ah\u0000rAv\u0000fLjS`D?\u0000"))))).append(a).toString());
                    }
                } while ((n += read) < a);
                inputStream2 = inputStream;
            }
            inputStream2.close();
            return (byte[])(Object)a;
        }
        finally {
            inputStream.close();
        }
    }
    
    @Override
    public InputStream k(String a) {
        try {
            if ((a = (String)this.k(a)) != null) {
                return ((URLConnection)a).getInputStream();
            }
        }
        catch (final IOException ex) {}
        return null;
    }
    
    private /* synthetic */ URLConnection k(String a) throws IOException {
        if (this.A == null || a.startsWith(this.A)) {
            a = new StringBuilder().insert(0, this.H).append(a.replace('.', '/')).append(ru.excalibur.launcher.f.f.i.a(La.a(c.p.f.l.g(M.a("\u0011`SbLp"))))).toString();
            return k(this.l, this.J, a);
        }
        return null;
    }
    
    private static /* synthetic */ URLConnection k(final String a, int a, String a2) throws IOException {
        URL url;
        try {
            a = (int)(url = new URL(ru.excalibur.launcher.f.f.i.a(Sa.g(D.g(Ja.a("\\K@O")))), a, a, a2));
        }
        catch (final MalformedURLException a2) {
            throw new IOException(i.k(La.a(l.g(M.a("KnTaNiF wRn?")))));
        }
        final URLConnection urlConnection = (URLConnection)(a2 = (String)url.openConnection());
        urlConnection.connect();
        return urlConnection;
    }
    
    public c(final String a, final int a, final String a, final String a) {
        this.l = a;
        this.J = a;
        this.H = a;
        this.A = a;
    }
    
    @Override
    public URL k(String a) {
        try {
            final InputStream inputStream;
            if ((inputStream = ((URLConnection)(a = (String)this.k(a))).getInputStream()) != null) {
                final String s = a;
                inputStream.close();
                return ((URLConnection)s).getURL();
            }
        }
        catch (final IOException ex) {}
        return null;
    }
    
    @Override
    public void k() {
    }
}
