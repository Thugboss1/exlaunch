// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.p;

import java.awt.event.ActionEvent;
import c.p.f.l;
import c.f.aa;
import java.util.concurrent.atomic.AtomicBoolean;
import java.awt.event.ActionListener;

public class a
{
    private final long J;
    private l l;
    private final long A;
    private final ActionListener H;
    
    public synchronized void a() {
        if (this.l == null) {
            (this.l = new Thread() {
                final /* synthetic */ a A = null;
                private final AtomicBoolean H = new AtomicBoolean(true);
                
                @Override
                public void run() {
                    try {
                        if (this.A.k() > 0L) {
                            Thread.sleep(this.A.k());
                        }
                        while (this.H.get()) {
                            final long currentTimeMillis = System.currentTimeMillis();
                            final long n = 1L;
                            final long n2 = currentTimeMillis;
                            this.A.k().actionPerformed(new ActionEvent(this.A, 0, c.p.f.l.k(a.k(aa.a(c.h.f.L.g("wBnNq")))), currentTimeMillis, 0));
                            Thread.sleep(Math.max(n, n2 + this.A.a() - System.currentTimeMillis()));
                        }
                    }
                    catch (final Exception ex) {
                        ex.printStackTrace();
                    }
                }
            }).start();
        }
    }
    
    public long a() {
        return this.J;
    }
    
    public static String a(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 0x5;
        final int n2 = 4 << 3 ^ 0x5;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final int n4 = n2;
        final int n5 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n3;
            final char c = (char)(a.charAt(n6) ^ n5);
            --n3;
            array3[n6] = c;
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n3;
            final char char1 = a.charAt(n7);
            final char c2 = (char)n4;
            --n3;
            array4[n7] = (char)(char1 ^ c2);
            i = n3;
        }
        return new String(array2);
    }
    
    public a(final long a, final ActionListener a) {
        this(a, a, a);
    }
    
    public a(final long a, final long a, final ActionListener a) {
        final Thread l = null;
        this.l = l;
        this.J = a;
        this.A = a;
        this.H = a;
    }
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 5 << 1;
        final int n3 = (0x2 ^ 0x5) << 3 ^ 0x2;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n6 = n4;
            final char char1 = a.charAt(n6);
            --n4;
            array3[n6] = (char)(char1 ^ n5);
            if (n4 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n7 = n4--;
            array4[n7] = (char)(a.charAt(n7) ^ c);
            i = n4;
        }
        return new String(array2);
    }
    
    public long k() {
        return this.A;
    }
    
    public void k() {
        this.k(false);
    }
    
    public synchronized void k(final boolean a2) {
        if (this.l != null) {
            this.l.H.set(false);
            a a3 = null;
            Label_0046: {
                if (a2) {
                    try {
                        this.l.join();
                        a3 = this;
                        break Label_0046;
                    }
                    catch (final Exception a2) {
                        ((Throwable)a2).printStackTrace();
                    }
                }
                a3 = this;
            }
            a3.l = null;
        }
    }
    
    public ActionListener k() {
        return this.H;
    }
    
    public synchronized boolean k() {
        return this.l != null;
    }
}
