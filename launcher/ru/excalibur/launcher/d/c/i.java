// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.d.c;

import java.util.ArrayList;
import ru.excalibur.launcher.k.L;
import java.util.function.Predicate;
import ru.excalibur.launcher.h.j;
import java.util.Optional;
import java.util.List;
import ru.excalibur.launcher.p.c.g;

public class i
{
    private boolean a = a;
    private g k;
    private String G;
    private final List<c> J = new ArrayList<c>();
    private String l;
    private Optional<Boolean> A = Optional.of(b);
    public static final j.L<i> H;
    
    public boolean b() {
        return !this.J.isEmpty();
    }
    
    public g k() {
        return this.k;
    }
    
    public String a() {
        return this.l;
    }
    
    public List<c> k(final Predicate<c> a, final List<c> a) {
        return this.k(L.j.k((List<Object>)a).k((Predicate<Object>)a)).k();
    }
    
    public void k(final g a) {
        this.k = a;
    }
    
    static {
        H = new a();
    }
    
    public void k(final boolean a) {
        this.a = a;
    }
    
    public void k(final Optional<Boolean> a) {
        this.A = a;
    }
    
    public void a(final String a) {
        this.l = a;
    }
    
    public boolean g() {
        return this.a;
    }
    
    public c k(final Predicate<c> a) {
        return this.k(L.j.k().k((Predicate<Object>)a)).k();
    }
    
    public <T extends L<c>> T k(final T a) {
        return L.k(this.J, a);
    }
    
    public boolean a() {
        return this.k != null;
    }
    
    public String k() {
        return this.G;
    }
    
    public boolean k() {
        if (this.A.isPresent()) {
            return this.A.get();
        }
        return !this.a() || this.k().k() == g.L.A;
    }
    
    public void k(final String a) {
        this.G = a;
    }
}
