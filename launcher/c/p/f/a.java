// 
// Decompiled by Procyon v0.6.0
// 

package c.p.f;

import java.io.DataInput;
import java.io.DataInputStream;
import c.q;
import ru.excalibur.launcher.f.h.c.I;
import java.io.InvalidClassException;
import java.io.NotSerializableException;
import java.io.ObjectOutputStream;
import java.io.ObjectInputStream;
import java.io.OutputStream;
import java.io.InputStream;
import c.M;
import c.ca;
import java.io.IOException;
import c.i;
import c.y;
import java.util.Hashtable;
import java.util.Vector;
import c.p.h.g;

public class a extends g
{
    private Vector J = new Vector();
    private c l;
    private static final byte[] A;
    private Hashtable H = new Hashtable();
    
    private /* synthetic */ void k(InputStream a, final OutputStream a) throws IOException {
        final InputStream inputStream = a = new ObjectInputStream(a);
        final int int1 = ((ObjectInputStream)inputStream).readInt();
        final int int2 = ((ObjectInputStream)inputStream).readInt();
        Exception ex = null;
        Object k = null;
        OutputStream outputStream;
        try {
            final B b = this.J.elementAt(int1);
            k = this.k(b.A[int2].invoke(b.H, this.k((ObjectInputStream)a)));
            outputStream = a;
        }
        catch (final Exception ex2) {
            ex = ex2;
            outputStream = a;
            this.a(ex2.toString());
        }
        outputStream.write(a.A);
        final ObjectOutputStream objectOutputStream = new ObjectOutputStream(a);
        ObjectOutputStream objectOutputStream3;
        if (ex != null) {
            final Exception ex3 = ex;
            final ObjectOutputStream objectOutputStream2 = objectOutputStream3 = objectOutputStream;
            objectOutputStream2.writeBoolean(false);
            objectOutputStream2.writeUTF(ex3.toString());
        }
        else {
            try {
                final ObjectOutputStream objectOutputStream4 = objectOutputStream;
                final Object o = k;
                objectOutputStream.writeBoolean(true);
                objectOutputStream4.writeObject(o);
                objectOutputStream3 = objectOutputStream;
            }
            catch (final NotSerializableException ex4) {
                objectOutputStream3 = objectOutputStream;
                this.a(ex4.toString());
            }
            catch (final InvalidClassException ex5) {
                objectOutputStream3 = objectOutputStream;
                this.a(ex5.toString());
            }
        }
        objectOutputStream3.flush();
        final InputStream inputStream2 = a;
        objectOutputStream.close();
        ((ObjectInputStream)inputStream2).close();
    }
    
    @Override
    public void k(final InputStream a, final OutputStream a, final String a) throws IOException, c.p.h.B {
        if (a.startsWith(c.c.f.M.g(ru.excalibur.launcher.k.f.B.g(c.c.f.M.b(I.Z.S.a("h'k<\u0018GJ\u0005QH")))))) {
            this.k(a, a);
            return;
        }
        if (a.startsWith(a.b(q.k(c.h.f.B.g(ru.excalibur.launcher.j.B.k("\u000eU\rN~52u1q+j~")))))) {
            this.k(a, a, a);
            return;
        }
        super.k(a, a, a);
    }
    
    public synchronized int k(final String a2, final Object a) throws M {
        final Class<?> class1 = a.getClass();
        final B b = new B();
        final String s = a2;
        final B b2 = b;
        final Class<?> clazz = class1;
        b.H = a;
        b2.A = clazz.getMethods();
        this.J.addElement(b);
        b2.l = this.J.size() - 1;
        if (s != null) {
            this.H.put(a2, b);
        }
        B b3;
        try {
            this.l.k((Class)class1);
            b3 = b;
        }
        catch (final ca a2) {
            throw new M((ca)a2);
        }
        return b3.l;
    }
    
    public a(final String a) throws IOException, ca, M {
        this(Integer.parseInt(a));
    }
    
    private /* synthetic */ void k(String a, InputStream a, OutputStream a) throws IOException {
        a = (InputStream)DataInputStream.readUTF((DataInput)(a = (String)new ObjectInputStream(a)));
        final B b = this.H.get(a);
        a.write(a.A);
        a = new ObjectOutputStream(a);
        OutputStream outputStream2;
        if (b == null) {
            final OutputStream outputStream = a;
            this.a((String)a + c.c.f.M.g(ru.excalibur.launcher.k.f.B.g(c.c.f.M.b(I.Z.S.a("V\u0007LH^\u0007M\u0006\\F")))));
            final String k = q.k(c.h.f.B.g(ru.excalibur.launcher.j.B.k(";h,u,")));
            ((ObjectOutputStream)(outputStream2 = a)).writeInt(-1);
            ((ObjectOutputStream)outputStream).writeUTF(a.b(k));
        }
        else {
            this.a((String)a);
            final B b2 = b;
            final OutputStream outputStream3 = outputStream2 = a;
            ((ObjectOutputStream)outputStream3).writeInt(b.l);
            ((ObjectOutputStream)outputStream3).writeUTF(b2.H.getClass().getName());
        }
        ((ObjectOutputStream)outputStream2).flush();
        final String s = a;
        ((ObjectOutputStream)a).close();
        ((ObjectInputStream)s).close();
    }
    
    @Override
    public void k() {
        super.k();
    }
    
    public a(final int a) throws IOException, ca, M {
        this(y.k(), new c(), a);
    }
    
    public a(final int a, final y a) throws IOException, ca, M {
        this(new y(a), new c(), a);
    }
    
    static {
        A = c.c.f.M.g(ru.excalibur.launcher.k.f.B.g(c.h.f.B.g(I.Z.S.a("TtHp3\u00112\u0010<\u0012,\u0010<oW-\u0016-\u0016")))).getBytes();
    }
}
