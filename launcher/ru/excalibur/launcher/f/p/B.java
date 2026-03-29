// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.p;

import c.p.f.l;
import c.f.La;
import c.f.TA;
import ru.excalibur.launcher.f.h.c.I;
import c.ca;
import c.f.S;
import ru.excalibur.launcher.k.d;
import java.net.URI;
import java.io.IOException;
import ru.excalibur.launcher.Launcher;
import java.awt.Desktop;
import java.io.File;
import java.lang.reflect.InvocationTargetException;
import javax.swing.SwingUtilities;

public final class B
{
    public static void a(final Runnable a) throws InterruptedException, InvocationTargetException {
        if (a != null) {
            if (SwingUtilities.isEventDispatchThread()) {
                a.run();
                return;
            }
            SwingUtilities.invokeAndWait(a);
        }
    }
    
    public static void k(final Runnable a) {
        if (a != null) {
            if (SwingUtilities.isEventDispatchThread()) {
                a.run();
                return;
            }
            SwingUtilities.invokeLater(a);
        }
    }
    
    public static String a(final String a) {
        final int n = 5 << 4 ^ (0x3 ^ 0x5) << 1;
        final int length = a.length();
        final char[] array = new char[length];
        final char c = '\u0001';
        int n2;
        int i = n2 = length - 1;
        final char[] array2 = array;
        final char c2 = c;
        final int n3 = n;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n4 = n2;
            final char char1 = a.charAt(n4);
            --n2;
            array3[n4] = (char)(char1 ^ n3);
            if (n2 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n5 = n2--;
            array4[n5] = (char)(a.charAt(n5) ^ c2);
            i = n2;
        }
        return new String(array2);
    }
    
    public static void k(final File a) {
        try {
            Desktop.getDesktop().open(a);
        }
        catch (final IOException message) {
            Launcher.k().warn(message);
        }
    }
    
    public static void k(final String a) {
        if (a != null && !a.isEmpty()) {
            try {
                if (Desktop.getDesktop().isSupported(Desktop.Action.BROWSE)) {
                    Desktop.getDesktop().browse(new URI(a));
                    return;
                }
            }
            catch (final Throwable message) {
                Launcher.k().warn(message);
            }
            try {
                switch (g.H[d.k().k().ordinal()]) {
                    case 1: {
                        final Runtime runtime = Runtime.getRuntime();
                        while (false) {}
                        while (false) {}
                        while (false) {}
                        while (false) {}
                        runtime.exec(new StringBuilder().insert(0, c.p.h.B.k(ca.k(i.b(S.Ra.k("XjD{Fs\u0019-\njXs\u0004{Fs\u0006YCsOOXp^pIpFWKqNsOm\n"))))).append(a).toString());
                        return;
                    }
                    case 2: {
                        Runtime.getRuntime().exec(new StringBuilder().insert(0, l.k(La.a(TA.o.k(I.Z.S.a("\u001bb\u0011|T"))))).append(a).toString());
                        return;
                    }
                    case 3: {
                        Runtime.getRuntime().exec(new StringBuilder().insert(0, c.p.h.B.k(ca.k(i.b(S.Ra.k("R{M2EoOq\n"))))).append(a).toString());
                        break;
                    }
                }
            }
            catch (final Exception message2) {
                Launcher.k().warn(message2);
            }
        }
    }
    
    public static String k(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 5 << 1;
        final int n3 = 4;
        final int n4 = n3 << n3;
        final int n5 = 1;
        final int n6 = n4 ^ n5 << n5;
        final int length = a.length();
        final char[] array = new char[length];
        int n7;
        int i = n7 = length - 1;
        final char[] array2 = array;
        final int n8 = n6;
        final int n9 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n10 = n7;
            final char c = (char)(a.charAt(n10) ^ n9);
            --n7;
            array3[n10] = c;
            if (n7 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n11 = n7;
            final char char1 = a.charAt(n11);
            final char c2 = (char)n8;
            --n7;
            array4[n11] = (char)(char1 ^ c2);
            i = n7;
        }
        return new String(array2);
    }
}
