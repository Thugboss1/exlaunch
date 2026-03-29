// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import java.util.Iterator;
import com.google.common.collect.Iterables;
import com.google.common.base.Splitter;
import java.util.Collection;

final class I extends g<Collection<String>>
{
    private final Splitter H;
    
    I() {
        final char separator = '=';
        this.H = Splitter.on(separator).limit(2);
    }
    
    @Override
    public G k(Collection<String> a, G a) {
        if (a == null) {
            a = new G();
        }
        a = ((Collection<String>)a).iterator();
    Label_0019:
        while (true) {
            Iterator<String> iterator = a;
            while (iterator.hasNext()) {
                final String sequence;
                final String[] array;
                if ((sequence = a.next()).isEmpty() || sequence.charAt(0) == '#' || (array = Iterables.toArray(this.H.split(sequence), String.class)) == null || array.length <= 0) {
                    continue Label_0019;
                }
                a.k(array[0], (array.length > 1) ? array[1] : null);
                iterator = a;
            }
            break;
        }
        return a;
    }
}
