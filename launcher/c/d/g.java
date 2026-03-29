// 
// Decompiled by Procyon v0.6.0
// 

package c.d;

import c.C;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.Map;
import c.y;

public class g implements L
{
    boolean k;
    protected y G;
    protected Map J = Collections.synchronizedMap(new WeakHashMap<Object, Object>());
    protected B l = new l();
    private boolean A = a;
    private static final g H;
    
    @Override
    public B k() {
        return this.l;
    }
    
    @Override
    public y k(final ClassLoader a) {
        if (a == null) {
            return this.a(ClassLoader.getSystemClassLoader());
        }
        return this.a(a);
    }
    
    @Override
    public y a(final ClassLoader a) {
        synchronized (this.J) {
            if (this.J.containsKey(a)) {
                return this.J.get(a);
            }
            final a k = this.k(a, this.G);
            this.J.put(a, k);
            return k;
        }
    }
    
    @Override
    public void k(ClassLoader a) {
        synchronized (this.J) {
            if ((a = (ClassLoader)this.J.remove(a)) != null) {
                ((a)a).g();
            }
        }
    }
    
    public static L k() {
        return g.H;
    }
    
    @Override
    public void k(final boolean a) {
        this.A = a;
    }
    
    public void k(final L a) {
    }
    
    @Override
    public Map k() {
        this.k();
        return this.J;
    }
    
    @Override
    public a k(final ClassLoader a, final y a) {
        return this.l.k(a, a, this);
    }
    
    @Override
    public void k() {
        ArrayList<ClassLoader> list = null;
        synchronized (this.J) {
            final Iterator iterator = this.J.values().iterator();
        Label_0024:
            while (true) {
                Iterator iterator2 = iterator;
                while (iterator2.hasNext()) {
                    final a a;
                    if (!(a = (a)iterator.next()).k()) {
                        continue Label_0024;
                    }
                    final a a2 = a;
                    iterator.remove();
                    final ClassLoader a3;
                    if ((a3 = a2.a()) == null) {
                        continue Label_0024;
                    }
                    if (list == null) {
                        list = new ArrayList<ClassLoader>();
                    }
                    list.add(a3);
                    iterator2 = iterator;
                }
                break;
            }
            if (list != null) {
                int n;
                int i = n = 0;
                ArrayList<ClassLoader> list2 = list;
                while (i < list2.size()) {
                    this.k((ClassLoader)list.get(n));
                    i = ++n;
                    list2 = list;
                }
            }
        }
    }
    
    @Override
    public boolean k() {
        return this.A;
    }
    
    @Override
    public void k(final B a) {
        this.l = a;
    }
    
    static {
        H = new g();
    }
}
