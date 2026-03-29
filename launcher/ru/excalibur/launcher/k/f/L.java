// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.k.f;

import java.io.FileInputStream;
import java.io.InputStream;
import org.apache.commons.io.IOUtils;
import java.io.IOException;
import java.io.OutputStream;
import java.io.FileOutputStream;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.io.FilenameFilter;
import java.io.File;
import java.util.List;

public final class L
{
    public static List<File> k(List<File> a, final File a, final FilenameFilter a, final boolean a) {
        if (a == null) {
            a = new ArrayList<File>();
        }
        if (a != null) {
            final File[] listFiles;
            final File[] array;
            final int length = (array = (listFiles = a.listFiles())).length;
            int n;
            int i = n = 0;
            int n2 = length;
            while (i < n2) {
                final File file;
                if ((file = array[n]).isFile() && (a == null || a.accept(a, file.getName()))) {
                    a.add(file);
                }
                i = ++n;
                n2 = length;
            }
            if (a) {
                final File[] array2;
                final int length2 = (array2 = listFiles).length;
                int n3;
                int j = n3 = 0;
                int n4 = length2;
                while (j < n4) {
                    final File a2;
                    if ((a2 = array2[n3]).isDirectory()) {
                        a = k(a, a2, a, a);
                    }
                    j = ++n3;
                    n4 = length2;
                }
            }
        }
        return a;
    }
    
    public static void k(final File a, final String a, final Charset a) throws IOException {
        k(new FileOutputStream(a), a, a);
    }
    
    public static String g(final String a) {
        final int n = 4;
        final int n2 = n << n ^ 4 << 1;
        final int n3 = 4;
        final int n4 = n3 << n3 ^ 3 << 1;
        final int length = a.length();
        final char[] array = new char[length];
        int n5;
        int i = n5 = length - 1;
        final char[] array2 = array;
        final int n6 = n4;
        final int n7 = n2;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n8 = n5;
            final char c = (char)(a.charAt(n8) ^ n7);
            --n5;
            array3[n8] = c;
            if (n5 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n9 = n5;
            final char char1 = a.charAt(n9);
            final char c2 = (char)n6;
            --n5;
            array4[n9] = (char)(char1 ^ c2);
            i = n5;
        }
        return new String(array2);
    }
    
    public static void k(final OutputStream a, final String a, final Charset a) throws IOException {
        IOUtils.write(a, a, a);
    }
    
    public static String k(final InputStream a, final Charset a) throws IOException {
        return IOUtils.toString(a, a);
    }
    
    public static List<File> k(final List<File> a, final File a, final boolean a) {
        return k(a, a, null, a);
    }
    
    public static String a(final String a) {
        final int n = (0x2 ^ 0x5) << 3;
        final char c = '\u0003';
        final int n2 = n ^ c;
        final int length = a.length();
        final char[] array = new char[length];
        int n3;
        int i = n3 = length - 1;
        final char[] array2 = array;
        final int n4 = n2;
        final char c2 = c;
        while (i >= 0) {
            final char[] array3 = array2;
            final int n5 = n3;
            final char c3 = (char)(a.charAt(n5) ^ c2);
            --n3;
            array3[n5] = c3;
            if (n3 < 0) {
                break;
            }
            final char[] array4 = array2;
            final int n6 = n3;
            final char char1 = a.charAt(n6);
            final char c4 = (char)n4;
            --n3;
            array4[n6] = (char)(char1 ^ c4);
            i = n3;
        }
        return new String(array2);
    }
    
    public static boolean k(final File a) {
        try {
            final File parentFile;
            if ((parentFile = a.getParentFile()) != null) {
                return parentFile.mkdirs();
            }
        }
        catch (final Exception ex) {
            ex.printStackTrace();
        }
        return false;
    }
    
    public static String k(final String a) {
        final int n = 2 << 3 ^ 0x5;
        final int n2 = 3;
        final int n3 = n2 << n2 ^ 0x4;
        final int length = a.length();
        final char[] array = new char[length];
        int n4;
        int i = n4 = length - 1;
        final char[] array2 = array;
        final char c = (char)n3;
        final int n5 = n;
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
    
    public static String k(final File a, final Charset a) throws IOException {
        return k(new FileInputStream(a), a);
    }
}
