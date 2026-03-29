// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.p.c;

import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;

public class J extends g implements Iterable<g>
{
    private final List<g> H;
    
    public J a(final g a) {
        if (a != null) {
            this.H.add(a);
        }
        return this;
    }
    
    public J k(final g a) {
        if (a != null) {
            this.H.remove(a);
        }
        return this;
    }
    
    public J() {
        this.H = new ArrayList<g>();
    }
    
    public int k() {
        return this.H.size();
    }
    
    @Override
    public L k() {
        return this.k().k();
    }
    
    @Override
    public Iterator<g> iterator() {
        return this.H.iterator();
    }
    
    @Override
    public c k() {
        Object k = c.k();
        final Iterator<g> iterator = this.iterator();
    Label_0009:
        while (true) {
            Iterator<g> iterator2 = iterator;
            while (iterator2.hasNext()) {
                final Object i;
                if ((i = iterator.next().k()).k().ordinal() <= k.k().ordinal()) {
                    continue Label_0009;
                }
                k = i;
                iterator2 = iterator;
            }
            break;
        }
        return k;
    }
}
