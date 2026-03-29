// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.f.f;

import c.p.f.g;
import c.k.i;
import c.f.A;
import c.p.L;
import ru.excalibur.launcher.f.f.B;
import ru.excalibur.launcher.d.I;
import c.Z;
import c.f.ca;
import java.awt.image.BufferedImage;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import javax.swing.event.EventListenerList;

public abstract class K
{
    private EventListenerList H;
    
    public static String g(final String a) {
        final int n = (0x3 ^ 0x5) << 4 ^ 2 << 1;
        final int n2 = 1 << 3 ^ (0x3 ^ 0x5);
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
    
    protected void k() {
        final Object[] listenerList = this.H.getListenerList();
        ChangeEvent changeEvent = null;
        int n;
        int i = n = listenerList.length - 2;
        while (i >= 0) {
            if (listenerList[n] == ChangeListener.class) {
                if (changeEvent == null) {
                    changeEvent = new ChangeEvent(this);
                }
                ((ChangeListener)listenerList[n + 1]).stateChanged(changeEvent);
            }
            n -= 2;
            i = n;
        }
    }
    
    public K() {
        this.H = new EventListenerList();
    }
    
    public static String a(final String a) {
        final int n = 3;
        final int n2 = n << n ^ (0x2 ^ 0x5);
        final int n3 = 5 << 4 ^ (3 << 2 ^ 0x1);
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
    
    public static BufferedImage k(BufferedImage a, K... a) {
        if (a == null) {
            throw new IllegalArgumentException(I.a(Z.k(ru.excalibur.launcher.d.K.k(ca.Aa.a("\u0014P2M$ZgV*^ Zg\\&Q)P3\u001f%ZgQ2S+\u001e")))));
        }
        final int length = (a = a).length;
        int n;
        int i = n = 0;
        int n2 = length;
        while (i < n2) {
            a = a[n++].a(a);
            i = n;
            n2 = length;
        }
        return a;
    }
    
    protected static int[] k(final BufferedImage a, final int a, final int a, final int a, final int a, final int[] a) {
        final int type;
        if ((type = a.getType()) == 2 || type == 1) {
            return (int[])a.getRaster().getDataElements(a, a, a, a, a);
        }
        return a.getRGB(a, a, a, a, a, 0, a);
    }
    
    public static B k(final B a, K... a) {
        if (a == null) {
            throw new IllegalArgumentException(g.g(i.k(A.q.k(L.a("m\bK\u0015]\u0002\u001e\u0013[\u001fJ\u0012L\u0002\u001e\u0004_\tP\bJG\\\u0002\u001e\tK\u000bRF")))));
        }
        final BufferedImage k;
        if ((a = (K[])(Object)k(k = a.k(), a)) != k) {
            return B.k((BufferedImage)(Object)a);
        }
        return a;
    }
    
    public BufferedImage a(final BufferedImage a) {
        if (this.k()) {
            return this.k(a);
        }
        return a;
    }
    
    public void a(final ChangeListener a) {
        this.H.remove(ChangeListener.class, a);
    }
    
    protected static void k(final BufferedImage a, final int a, final int a, final int a, final int a, final int[] a) {
        final int type;
        if ((type = a.getType()) == 2 || type == 1) {
            a.getRaster().setDataElements(a, a, a, a, a);
            return;
        }
        a.setRGB(a, a, a, a, a, 0, a);
    }
    
    public abstract boolean k();
    
    protected abstract BufferedImage k(final BufferedImage p0);
    
    public void k(final ChangeListener a) {
        this.H.add(ChangeListener.class, a);
    }
    
    public static String k(final String a) {
        final int n = (0x2 ^ 0x5) << 4 ^ (0x2 ^ 0x5);
        final int n2 = 1 << 3 ^ 0x1;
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
}
