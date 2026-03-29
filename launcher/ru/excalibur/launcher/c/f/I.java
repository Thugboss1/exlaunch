// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.c.f;

import c.f.c.K;
import c.f.Ja;
import ru.excalibur.launcher.d.c.L;
import ru.excalibur.launcher.f.f.f.b;
import java.util.function.Predicate;

final class I implements Predicate<String>
{
    public boolean k(final String a) {
        return K.a(Ja.g(L.k(b.g.k("R")))).equals(a.trim());
    }
}
