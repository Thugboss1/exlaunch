// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.a;

import java.security.Key;
import javax.crypto.Cipher;
import java.nio.charset.StandardCharsets;
import javax.xml.bind.DatatypeConverter;
import c.h.E;
import c.p.c.b;
import ru.excalibur.launcher.f.f.L;
import c.M;
import javax.crypto.spec.SecretKeySpec;
import c.h.K;
import javax.crypto.SecretKey;

final class i extends B
{
    private /* synthetic */ SecretKey k(final Object a) throws l {
        byte[] bytes = null;
        byte[] array;
        if (a instanceof String) {
            array = (bytes = a.toString().getBytes());
        }
        else {
            if (a instanceof byte[]) {
                bytes = (byte[])a;
            }
            array = bytes;
        }
        if (array != null) {
            return new SecretKeySpec(bytes, c.p.c.i.k(c.p.f.K.g(ru.excalibur.launcher.d.K.k(K.c.k("3\u001f!")))));
        }
        throw new l(E.g(b.g(L.a(M.k("Frc{h\u007fc>d{v>iq}snj.")))));
    }
    
    @Override
    public String k(final String a, final Object a2) throws l {
        try {
            return new String(this.k(2, this.k(a2)).doFinal(DatatypeConverter.parseBase64Binary(a)), StandardCharsets.UTF_8);
        }
        catch (final Exception a2) {
            throw ru.excalibur.launcher.a.l.k((Exception)a2);
        }
    }
    
    private /* synthetic */ Cipher k(final int a, final SecretKey a) throws Exception {
        final Cipher instance = Cipher.getInstance(c.p.c.i.k(c.p.f.K.g(ru.excalibur.launcher.d.K.k(K.c.k("\u001b7\t]\u001f1\u0018]\n9\u0019!o\"\u001b6\u001e;\u00145")))));
        instance.init(a, a);
        return instance;
    }
    
    @Override
    public String a(final String a, final Object a2) throws l {
        try {
            return DatatypeConverter.printBase64Binary(this.k(1, this.k(a2)).doFinal(a.getBytes(StandardCharsets.UTF_8)));
        }
        catch (final Exception a2) {
            throw ru.excalibur.launcher.a.l.k((Exception)a2);
        }
    }
}
