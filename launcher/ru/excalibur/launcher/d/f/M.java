// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d.f;

import ru.excalibur.launcher.p.c;
import org.apache.commons.io.FileUtils;
import java.util.Iterator;
import java.util.Collection;
import ru.excalibur.launcher.k.d;
import ru.excalibur.launcher.Launcher;
import java.util.ArrayList;
import ru.excalibur.launcher.h.G;
import c.f.h.J;
import c.q;
import c.f.Yc;
import java.io.File;
import org.apache.log4j.LogManager;
import c.p.i;
import ru.excalibur.launcher.k.f.B;
import ru.excalibur.launcher.d.g;
import java.util.List;
import ru.excalibur.launcher.h.j;
import org.apache.log4j.Logger;

public abstract class M
{
    private static final Logger l;
    public static j.L<List<String>> A;
    private final g H;
    
    static {
        l = LogManager.getLogger(c.M.g(ru.excalibur.launcher.f.d.f.g.a(i.g(ru.excalibur.launcher.k.f.B.k("WEHTBDT")))));
        M.A = new m();
    }
    
    public File k() {
        return this.k().k().k(J.g(ru.excalibur.launcher.f.d.f.g.a(q.g(Yc.m.k("PWT^.QA[E")))), j.H);
    }
    
    protected abstract void k(final ProcessBuilder p0) throws Exception;
    
    public abstract void a();
    
    public g k() {
        return this.H;
    }
    
    protected void k(final G a) throws Exception {
        final List<String> list = a.k(J.g(ru.excalibur.launcher.f.d.f.g.a(q.g(ru.excalibur.launcher.k.f.B.k("\tD\u0003M\u0004\\dZ\u001fFdK\u0006I\u0019[gX\u000b\\\u0002")))), M.A);
        final List<String> a2 = a.k(c.M.g(c.p.f.i.k(i.g(Yc.m.k("]iW`Pq0wKk0oHh3dLbKh[kJv")))), M.A);
        final List<String> a3 = a.k(J.g(ru.excalibur.launcher.f.d.f.g.a(q.g(ru.excalibur.launcher.k.f.B.k("\tD\u0003M\u0004\\dZ\u001fFdK\u0006%\u000bZ\r]\u0007M\u0004\\\u0019")))), M.A);
        final String k = a.k(c.M.g(c.p.f.i.k(i.g(Yc.m.k("fRl[kJ\u000bLpP\u000bSdWk3fRdMv")))), (String)null);
        final File file = a.k(J.g(ru.excalibur.launcher.f.d.f.g.a(q.g(ru.excalibur.launcher.k.f.B.k("K\u0006A\u000fF\u001e&\u0018]\u0004&\u001dG\u0018C\u0019X\u000bK\u000f")))), j.H, null);
        final ArrayList a4 = new ArrayList();
        List<String> list2;
        if (a.k(c.M.g(c.p.f.i.k(i.g(Yc.m.k("NdJm0o_s_z\\lPdL|")))), j.H).exists()) {
            list2 = a2;
            a4.add(a.k(J.g(ru.excalibur.launcher.f.d.f.g.a(q.g(ru.excalibur.launcher.k.f.B.k("X\u000b\\\u0002&\u0000I\u001cI\u0015J\u0003F\u000bZ\u0013"))))));
        }
        else {
            Launcher.k().warn(c.M.g(c.p.f.i.k(i.g(Yc.m.k("TDhD>GwK\u007fWg\u0005iDm\u0005pJj\u0005xJkKz\u0004>ql\\wKy\u0005jJ>I\u007fPpFv\u0005iLjM>Ul@wKmQ\u007fIr@z\u0005h@lVwJp\u0004")))));
            a4.add((d.k().k() == d.f.H) ? J.g(ru.excalibur.launcher.f.d.f.g.a(q.g(ru.excalibur.launcher.k.f.B.k(" i<i=")))) : c.M.g(c.p.f.i.k(i.g(Yc.m.k("tDhD")))));
            list2 = a2;
        }
        if (list2 != null) {
            k(a4, a2);
        }
        if (list != null) {
            k(a4, J.g(ru.excalibur.launcher.f.d.f.g.a(q.g(ru.excalibur.launcher.k.f.B.k("gk:")))), String.join(System.getProperty(c.M.g(c.p.f.i.k(i.g(Yc.m.k("nDjM0V{U\u007fW\u007fQqW"))))), list));
        }
        if (k != null) {
            a4.add(k);
        }
        if (a3 != null) {
            k(a4, a3);
        }
        if (Launcher.k().k().k().k().k(J.g(ru.excalibur.launcher.f.d.f.g.a(q.g(ru.excalibur.launcher.k.f.B.k(".m<&8}$&)g'e+f.")))))) {
            Launcher.k().info(new StringBuilder().insert(0, c.M.g(c.p.f.i.k(i.g(Yc.m.k("_QjWwGkQ{V$/"))))).append(a).toString());
        }
        this.k(a4, new Object[] { file });
    }
    
    protected M(final g a) {
        this.H = a;
    }
    
    public static Logger k() {
        return M.l;
    }
    
    public static M k(final g a) {
        return new ru.excalibur.launcher.d.f.G(a);
    }
    
    private static /* synthetic */ void k(final List<String> a, String... a) {
        final int length = (a = a).length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            final String a2 = a[n++];
            i = n;
            n2 = length;
            a.add(a2);
        }
    }
    
    private static /* synthetic */ void k(final List<String> a, Collection<String> a) {
        Object o = a = ((Collection<Object>)a).iterator();
        while (((Iterator)o).hasNext()) {
            final String a2 = a.next();
            o = a;
            a.add(a2);
        }
    }
    
    protected void k(final List<String> a, Object... a) throws Exception {
        a = (Object[])(Object)a[0];
        if (Launcher.k().k().k().k().k(c.M.g(c.p.f.i.k(q.g(ru.excalibur.launcher.k.f.B.k("c8qsu(isd2j0f3c")))))) {
            Launcher.k().info(J.g(ru.excalibur.launcher.f.d.f.g.a(i.g(Yc.m.k("\n\u001a,\u001d&\r%\u001c8R")))));
            final Iterator<String> iterator2;
            Iterator<String> iterator = iterator2 = a.iterator();
            while (iterator.hasNext()) {
                Launcher.k().info(new StringBuilder().insert(0, c.M.g(c.p.f.i.k(q.g(ru.excalibur.launcher.k.f.B.k("'}'"))))).append(iterator2.next()).toString());
                iterator = iterator2;
            }
            Launcher.k().info(new StringBuilder().insert(0, J.g(ru.excalibur.launcher.f.d.f.g.a(i.g(Yc.m.k("+$\u0005&\t%\fqb"))))).append(String.join(c.M.g(c.p.f.i.k(q.g(ru.excalibur.launcher.k.f.B.k("'")))), a)).toString());
        }
        final ProcessBuilder processBuilder = new ProcessBuilder(a);
        if (a != null) {
            processBuilder.directory((File)a);
        }
        this.k(processBuilder);
    }
    
    public void k() throws Exception {
        final G k = this.k().k().k();
        final ru.excalibur.launcher.p.g j;
        final c i = (j = Launcher.k().k()).k();
        final String l = c.p.f.i.k(q.g(Yc.m.k("\u001d\u0011\u0002\u0005\u0004\u000f\bm\u001f\u0002\u0000")));
        final G g = k;
        final String a = ru.excalibur.launcher.f.d.f.g.a(c.p.i.g(ru.excalibur.launcher.k.f.B.k("r\u0007m\u0013k\u0019g{w\u0006g\u0007\f\u0000w\u001cf")));
        final String m = c.p.f.i.k(q.g(Yc.m.k("\u0013\u001f\f\u000b\n\u0001\u0006c\u0016\u001e\u0006\u001fm\u001e\u0006\u001e\u0010\u0004\f\u0003")));
        final G g2 = k;
        g2.k(J.g(ru.excalibur.launcher.f.d.f.g.a(c.p.i.g(ru.excalibur.launcher.k.f.B.k("r\u0007m\u0013k\u0019g{w\u0006g\u0007\f\u001bc\u0018g")))), i.k());
        g2.k(c.M.g(m), i.g());
        g.k(J.g(a), i.C());
        g.k(c.M.g(l), String.format(J.g(c.p.f.i.k(q.g(Yc.m.k("mR\u0005")))), j.k()));
        final List<String> list;
        if (!(list = k.k(c.M.g(ru.excalibur.launcher.f.d.f.g.a(c.p.i.g(ru.excalibur.launcher.k.f.B.k("tk~bys\u0019ubi\u0019srjghefe~")))), ru.excalibur.launcher.h.j.f)).isEmpty()) {
            final Iterator<String> iterator = list.iterator();
        Label_0203:
            while (true) {
                Iterator<String> iterator2 = iterator;
                while (iterator2.hasNext()) {
                    final String s = iterator.next();
                    try {
                        final File directory;
                        if (!(directory = new File(s)).exists()) {
                            continue Label_0203;
                        }
                        if (directory.isFile()) {
                            directory.delete();
                            continue Label_0203;
                        }
                        FileUtils.deleteDirectory(directory);
                        iterator2 = iterator;
                    }
                    catch (final Exception ex) {
                        Launcher.k().warn(new StringBuilder().insert(0, J.g(c.p.f.i.k(q.g(Yc.m.k("g)H$D,\u0001<NhS-L'W-\u0001<D%Q'S)S1\u0001t"))))).append(s).append(c.M.g(ru.excalibur.launcher.f.d.f.g.a(c.p.i.g(ru.excalibur.launcher.k.f.B.k("\u0019"))))).toString());
                        iterator2 = iterator;
                    }
                }
                break;
            }
        }
        this.k(k);
    }
}
