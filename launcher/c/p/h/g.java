// 
// Decompiled by Procyon v0.6.0
// 

package c.p.h;

import c.f;
import c.ca;
import java.io.BufferedOutputStream;
import java.util.Date;
import java.io.BufferedInputStream;
import java.net.Socket;
import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.File;
import java.io.InputStream;
import java.io.IOException;
import java.io.OutputStream;
import c.h.M;
import c.q;
import c.f.f.B;
import c.Z;
import c.h.D;
import c.f.c;
import java.net.ServerSocket;
import c.i;
import c.y;

public class g
{
    private static final byte[] E;
    private static final int K = 1;
    private static final int D = 5;
    private y B;
    protected i a;
    private static final int k = 2;
    public String G;
    private ServerSocket J;
    private static final int l = 3;
    public String A;
    private static final int H = 4;
    
    public void k(final y a) {
        this.B = a;
    }
    
    public void a(final String a) {
        System.out.print(Z.g(c.h.D.k(c.k.i.a(c.g("dWdW")))));
        System.out.println(a);
    }
    
    public void k(final String a, final String a, final String a) {
        System.out.print(a);
        System.out.print(Z.g(q.k(c.k.i.a(c.f.f.B.g(")")))));
        System.out.print(a);
        System.out.print(Z.g(c.h.D.k(M.k(c.g(">")))));
        System.out.println(a);
    }
    
    private /* synthetic */ boolean k(final OutputStream a, String a, int a2) throws IOException, c.p.h.B {
        if (this.B == null) {
            return false;
        }
        a2 = (int)a.substring(0, a2 - 6).replace('/', '.');
        g g = null;
        OutputStream a3 = null;
        String s = null;
        Label_0119: {
            try {
                if (this.a != null) {
                    this.a.k(this.B, (String)a2);
                }
                a = (String)(Object)((f)(a2 = (int)this.B.b((String)a2))).k();
                if (this.G != null) {
                    ((f)a2).k(this.G);
                    g = this;
                    a3 = a;
                    s = a;
                    break Label_0119;
                }
            }
            catch (final Exception a2) {
                throw new c.p.h.B((Exception)a2);
            }
            g = this;
            a3 = a;
            s = a;
        }
        g.k(a3, s.length, 2);
        final boolean b = true;
        a.write((byte[])(Object)a);
        return b;
    }
    
    public void k(final String a, final String a) {
        System.out.print(a);
        System.out.print(Z.g(q.k(M.k(c.f.f.B.g("@")))));
        System.out.println(a);
    }
    
    public void a() throws IOException {
        this.J.close();
    }
    
    private /* synthetic */ String k(final InputStream a) throws IOException {
        final StringBuffer sb = new StringBuffer();
        InputStream inputStream = a;
        int read;
        while ((read = inputStream.read()) >= 0 && read != 13) {
            inputStream = a;
            sb.append((char)read);
        }
        a.read();
        return sb.toString();
    }
    
    public g(final int a) throws IOException {
        final i a2 = null;
        final y y = null;
        final String g = null;
        this.G = g;
        this.A = (String)y;
        this.J = new ServerSocket(a);
        this.B = y;
        this.a = a2;
    }
    
    public g(final String a) throws IOException {
        this(Integer.parseInt(a));
    }
    
    static {
        E = new byte[] { 13, 10 };
    }
    
    public void k(InputStream a, final OutputStream a, String a) throws IOException, c.p.h.B {
        if (!a.startsWith(Z.g(c.h.D.k(M.k(c.g("Y|J\u00191")))))) {
            throw new c.p.h.B();
        }
        final int n = 5;
        final String s = a;
        final String substring;
        String s2;
        String s3;
        if ((s2 = (substring = s.substring(n, s.indexOf(32, 5)))).endsWith(Z.g(q.k(c.k.i.a(c.f.f.B.g("(jjhuz")))))) {
            a = (String)2;
            s3 = s2;
        }
        else if (s2.endsWith(Z.g(c.h.D.k(M.k(c.g("0QjTr"))))) || s2.endsWith(Z.g(q.k(c.k.i.a(c.f.f.B.g("(ard")))))) {
            a = (String)1;
            s3 = s2;
        }
        else if (s2.endsWith(Z.g(c.h.D.k(M.k(c.g("\u0017yPx")))))) {
            a = (String)3;
            s3 = s2;
        }
        else if (s2.endsWith(Z.g(q.k(c.k.i.a(c.f.f.B.g("(cvn")))))) {
            a = (String)4;
            s3 = s2;
        }
        else {
            a = (String)5;
            s3 = s2;
        }
        a = (InputStream)s3.length();
        if (a == 2 && this.k(a, s2, (int)a)) {
            return;
        }
        this.k(s2, (int)a);
        if (this.A != null) {
            s2 = new StringBuilder().insert(0, this.A).append(s2).toString();
        }
        if (File.separatorChar != '/') {
            s2 = s2.replace('/', File.separatorChar);
        }
        final File file;
        if ((file = new File(s2)).canRead()) {
            this.k(a, file.length(), (int)a);
            final FileInputStream fileInputStream = new FileInputStream(file);
            final byte[] array = new byte[4096];
            FileInputStream fileInputStream2 = fileInputStream;
            byte[] array2 = array;
            while ((a = (InputStream)fileInputStream2.read(array2)) > 0) {
                a.write(array, 0, (int)a);
                fileInputStream2 = fileInputStream;
                array2 = array;
            }
            fileInputStream.close();
            return;
        }
        final InputStream resourceAsStream;
        if (a == 2 && (resourceAsStream = this.getClass().getResourceAsStream(new StringBuilder().insert(0, Z.g(c.h.D.k(M.k(c.g("1"))))).append(substring).toString())) != null) {
            final ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            a = (String)(Object)new byte[4096];
            InputStream inputStream = resourceAsStream;
            String s4 = a;
            while ((a = (InputStream)inputStream.read((byte[])(Object)s4)) > 0) {
                byteArrayOutputStream.write((byte[])(Object)a, 0, (int)a);
                inputStream = resourceAsStream;
                s4 = a;
            }
            a = (InputStream)(Object)byteArrayOutputStream.toByteArray();
            this.k(a, a.length, 2);
            final InputStream inputStream2 = resourceAsStream;
            a.write((byte[])(Object)a);
            inputStream2.close();
            return;
        }
        throw new c.p.h.B();
    }
    
    private /* synthetic */ void k(final OutputStream a, final long a, final int a) throws IOException {
        final String k = c.h.D.k(c.k.i.a(c.f.f.B.g("?6\u0012-\u00197\bt0<\u0012>\b1Fy")));
        a.write(Z.g(q.k(M.k(c.g("\u0006\u0017\u001a\u0013ar`snq~sn\f\u0005")))).getBytes());
        a.write(g.E);
        a.write(Z.g(k).getBytes());
        a.write(Long.toString(a).getBytes());
        a.write(g.E);
        OutputStream outputStream;
        if (a == 2) {
            outputStream = a;
            a.write(Z.g(c.h.D.k(c.k.i.a(c.f.f.B.g("?6\u0012-\u00197\bt( \f<Fy\u001d)\f5\u0015:\u001d-\u00156\u0012v\u0013:\b<\bt\u000f-\u000e<\u001d4")))).getBytes());
        }
        else if (a == 1) {
            outputStream = a;
            a.write(Z.g(q.k(M.k(c.g("\r, 7+-:n\u001a:>&tc:&67a+:.\"")))).getBytes());
        }
        else if (a == 3) {
            outputStream = a;
            a.write(Z.g(c.h.D.k(c.k.i.a(c.f.f.B.g("\u001a\u00137\b<\u0012-Q\r\u0005)\u0019c\\0\u00118\u001b<S>\u0015?")))).getBytes());
        }
        else if (a == 4) {
            outputStream = a;
            a.write(Z.g(q.k(M.k(c.g("\r, 7+-:n\u001a:>&tc'./$+l$3)")))).getBytes());
        }
        else {
            if (a == 5) {
                a.write(Z.g(c.h.D.k(c.k.i.a(c.f.f.B.g("?6\u0012-\u00197\bt( \f<Fy\b<\u0004-S)\u00108\u00157")))).getBytes());
            }
            outputStream = a;
        }
        outputStream.write(g.E);
        a.write(g.E);
    }
    
    private /* synthetic */ void k(final String a, final int a) throws c.p.h.B {
        int n;
        int i = n = 0;
        int n2 = a;
        while (i < n2) {
            final char char1;
            if (!Character.isJavaIdentifierPart(char1 = a.charAt(n)) && char1 != '.' && char1 != '/') {
                throw new c.p.h.B();
            }
            i = ++n;
            n2 = a;
        }
        if (a.indexOf(Z.g(q.k(c.k.i.a(c.g("\u0010\t"))))) >= 0) {
            throw new c.p.h.B();
        }
    }
    
    final void k(final Socket a) throws IOException {
        final BufferedInputStream bufferedInputStream = new BufferedInputStream(a.getInputStream());
        g g = this;
        final String k = this.k((InputStream)bufferedInputStream);
        this.k(a.getInetAddress().getHostName(), new Date().toString(), k);
        BufferedInputStream a2 = bufferedInputStream;
        while (g.k((InputStream)a2) > 0) {
            g = this;
            a2 = bufferedInputStream;
        }
        final BufferedOutputStream a3 = new BufferedOutputStream(a.getOutputStream());
        BufferedOutputStream bufferedOutputStream;
        try {
            this.k(bufferedInputStream, a3, k);
            bufferedOutputStream = a3;
        }
        catch (final c.p.h.B a4) {
            this.k(bufferedOutputStream = a3, a4);
        }
        bufferedOutputStream.flush();
        final BufferedOutputStream bufferedOutputStream2 = a3;
        bufferedInputStream.close();
        bufferedOutputStream2.close();
        a.close();
    }
    
    private /* synthetic */ void k(final OutputStream a, final c.p.h.B a) throws IOException {
        this.a(Z.g(q.k(c.k.i.a(c.f.f.B.g("kgm&{cxslu}<)")))) + a.toString());
        a.write(Z.g(c.h.D.k(M.k(c.g("qJmN\u0016/\u0017.\u0019*\t.\u0019\\Xz\u0019L\\oL{Jj")))).getBytes());
        a.write(g.E);
        a.write(g.E);
        a.write(Z.g(q.k(c.k.i.a(c.f.f.B.g(":A77Dhb)Tlw|czr5)A77")))).getBytes());
    }
    
    public void k(final y a, final i a) throws ca, c.M {
        this.B = a;
        (this.a = a).k(this.B);
    }
    
    public static void main(final String[] a) throws IOException {
        if (a.length == 1) {
            new g(a[0]).k();
            return;
        }
        System.err.println(Z.g(c.h.D.k(M.k(c.g("KJ\u007f^{\u0003>S\u007fO\u007f\u0019tXhXmJwJj\u0017jVqUm\u0017i\\|\u0017I\\|J{Kh\\l\u0019\"IqKj\u0019pLs[{K ")))));
    }
    
    public void k(final String a) {
        System.out.println(a);
    }
    
    private /* synthetic */ int k(final InputStream a) throws IOException {
        int n = 0;
        InputStream inputStream = a;
        int read;
        while ((read = inputStream.read()) >= 0 && read != 13) {
            ++n;
            inputStream = a;
        }
        a.read();
        return n;
    }
    
    public void k() {
        System.err.println(Z.g(q.k(M.k(c.f.f.B.g("\u0012\u001e\u0001\u001f\u0019[\u0014\u0014@\b\u0005\t\u0016\u0012\u0003\u001eNUN")))));
    Label_0021_Outer:
        while (true) {
            while (true) {
                try {
                    while (true) {
                        new c.p.h.i(this, this.J.accept()).start();
                    }
                }
                catch (final IOException ex) {
                    this.k(ex.toString());
                    continue Label_0021_Outer;
                }
                continue;
            }
        }
    }
}
