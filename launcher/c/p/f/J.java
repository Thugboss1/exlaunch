// 
// Decompiled by Procyon v0.6.0
// 

package c.p.f;

import java.net.URL;
import java.applet.Applet;
import java.io.ObjectInputStream;
import java.io.InputStream;
import java.io.BufferedInputStream;
import java.io.OutputStream;
import java.io.BufferedOutputStream;
import java.net.Socket;
import c.f.c.M;
import ru.excalibur.launcher.k.a;
import c.p.c.K;
import ru.excalibur.launcher.k.f.B;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

public class J implements Serializable
{
    private static final Class[] B;
    private String a;
    protected byte[] k;
    private int G;
    private int J;
    private final byte[] l;
    private String A;
    protected byte[] H;
    
    public Object a(final String a2) {
        try {
            return this.k(a2);
        }
        catch (final i a2) {
            return null;
        }
    }
    
    private /* synthetic */ void k(final ObjectOutputStream a, final Object[] a) throws IOException {
        final int length = a.length;
        final int i = 0;
        a.writeInt(length);
        int n = i;
        int n2 = length;
        while (i < n2) {
            if (a[n] instanceof L) {
                a.writeObject(new g(((L)a[n]).k()));
            }
            else {
                a.writeObject(a[n]);
            }
            ++n;
            n2 = length;
        }
    }
    
    public J(final String a, final int a) {
        final String k = K.k(c.f.f.B.b.k(ru.excalibur.launcher.k.f.B.k("\u0014.\u00175dN6\f-A\f5\u00101kPjQ")));
        final String g = M.g(ru.excalibur.launcher.k.a.g(c.p.L.a("\u0011\u0001\u0012\u001aaa-!.%4>a\u0006\u0015\u001a\u0011ap`q")));
        final int n = 2;
        final byte[] l = new byte[n];
        l[0] = 13;
        l[1] = 10;
        this.l = l;
        this.H = c.M.g(g).getBytes();
        this.k = c.p.i.k(k).getBytes();
        this.a = a;
        this.A = a;
        this.J = a;
        this.G = a;
    }
    
    public Object k(int a, int a, Object[] a) throws l {
        boolean b = false;
        Label_0242: {
            try {
                final Socket socket = new Socket(this.a, this.J);
                final BufferedOutputStream bufferedOutputStream2;
                final BufferedOutputStream bufferedOutputStream = bufferedOutputStream2 = new BufferedOutputStream(socket.getOutputStream());
                bufferedOutputStream.write(this.k);
                bufferedOutputStream2.write(this.l);
                bufferedOutputStream2.write(this.l);
                final ObjectOutputStream a2;
                final ObjectOutputStream objectOutputStream = a2 = new ObjectOutputStream(bufferedOutputStream);
                final int n = a;
                objectOutputStream.writeInt(a);
                a2.writeInt(n);
                this.k(a2, a);
                a2.flush();
                final BufferedInputStream a3 = new BufferedInputStream(socket.getInputStream());
                this.k(a3);
                final ObjectInputStream objectInputStream;
                a = ((objectInputStream = new ObjectInputStream(a3)).readBoolean() ? 1 : 0);
                a = (int)null;
                a = null;
                ObjectInputStream objectInputStream2;
                if (a != 0) {
                    a = (int)(objectInputStream2 = objectInputStream).readObject();
                }
                else {
                    a = (Object[])(Object)(objectInputStream2 = objectInputStream).readUTF();
                }
                objectInputStream2.close();
                final int n2 = a;
                final Socket socket2 = socket;
                objectOutputStream.close();
                socket2.close();
                if (n2 instanceof g) {
                    final g g = (g)a;
                    a = (int)this.k(g.H, g.A);
                    b = (a != 0);
                    break Label_0242;
                }
            }
            catch (final ClassNotFoundException a4) {
                throw new l(a4);
            }
            catch (final IOException a5) {
                throw new l(a5);
            }
            catch (final Exception a6) {
                throw new l(a6);
            }
            b = (a != 0);
        }
        if (b) {
            return a;
        }
        throw new l((String)a);
    }
    
    public void k(final String a, final int a) {
        final String string = new StringBuilder().insert(0, c.M.g(K.k(c.f.f.B.b.k(ru.excalibur.launcher.k.f.B.k("0\u00053\u001e@\"\u0014>\u0010pOe"))))).append(this.A).append(c.p.i.k(M.g(a.g(c.p.L.a("P"))))).append(this.G).toString();
        this.H = new StringBuilder().insert(0, string).append(c.M.g(K.k(c.f.f.B.b.k(ru.excalibur.launcher.k.f.B.k("O&\u000f%\u000b?\u0010j(\u001e4\u001aO{Nz"))))).toString().getBytes();
        this.k = new StringBuilder().insert(0, string).append(c.p.i.k(M.g(a.g(c.p.L.a("E\u0018\u0007\u0003J\">>:E[DZ"))))).toString().getBytes();
        this.a = a;
        this.J = a;
    }
    
    public Object k(final String a) throws i {
        try {
            final Socket socket2;
            final Socket socket = socket2 = new Socket(this.a, this.J);
            final OutputStream outputStream2;
            final OutputStream outputStream = outputStream2 = socket.getOutputStream();
            outputStream.write(this.H);
            outputStream2.write(this.l);
            outputStream2.write(this.l);
            final ObjectOutputStream objectOutputStream = new ObjectOutputStream(outputStream);
            objectOutputStream.writeUTF(a);
            objectOutputStream.flush();
            final BufferedInputStream a2 = new BufferedInputStream(socket2.getInputStream());
            this.k(a2);
            final ObjectInputStream objectInputStream = new ObjectInputStream(a2);
            final int int1 = objectInputStream.readInt();
            final String utf = objectInputStream.readUTF();
            objectInputStream.close();
            objectOutputStream.close();
            socket.close();
            if (int1 >= 0) {
                return this.k(int1, utf);
            }
        }
        catch (final Exception a3) {
            a3.printStackTrace();
            throw new i(a, a3);
        }
        throw new i(a);
    }
    
    private /* synthetic */ Object k(final int a, final String a) throws Exception {
        return Class.forName(a).getConstructor((Class<?>[])c.p.f.J.B).newInstance(this, new Integer(a));
    }
    
    static {
        B = new Class[] { J.class, Integer.TYPE };
    }
    
    public J(Applet a) {
        final Applet applet = a;
        final String k = K.k(c.f.f.B.b.k(ru.excalibur.launcher.k.f.B.k("\u0014.\u00175dN6\f-A\f5\u00101kPjQ")));
        final String g = M.g(ru.excalibur.launcher.k.a.g(c.p.L.a("\u0011\u0001\u0012\u001aaa-!.%4>a\u0006\u0015\u001a\u0011ap`q")));
        final int n = 2;
        final byte[] l = new byte[n];
        l[0] = 13;
        l[1] = 10;
        this.l = l;
        this.H = c.M.g(g).getBytes();
        this.k = c.p.i.k(k).getBytes();
        final String host = ((URL)(a = (Applet)applet.getCodeBase())).getHost();
        this.a = host;
        this.A = host;
        final int port = ((URL)a).getPort();
        this.J = port;
        this.G = port;
    }
    
    private /* synthetic */ void k(final InputStream a) throws IOException {
        int i;
        do {
            i = 0;
            InputStream inputStream = a;
            int read;
            while ((read = inputStream.read()) >= 0 && read != 13) {
                ++i;
                inputStream = a;
            }
            a.read();
        } while (i > 0);
    }
}
