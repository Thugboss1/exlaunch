// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

import java.io.File;

final class K implements j.L<File>
{
    @Override
    public File k(G a, j a) {
        a = (j)new StringBuffer(j.G.k(a, a));
        G g;
        int i = (int)(g = (G)0);
        j j = a;
        while (i < ((StringBuffer)j).length()) {
            if ((a = (G)((StringBuffer)a).charAt((int)g)) == 64) {
                return null;
            }
            if (a == 47) {
                if (g < ((StringBuffer)a).length() - 1) {
                    a = g;
                    int n2;
                    int n = n2 = (int)(g + 1);
                    j k = a;
                    while (n < ((StringBuffer)k).length() && ((StringBuffer)a).charAt(n2) == '/') {
                        n = ++n2;
                        k = a;
                    }
                    ((StringBuffer)a).replace((int)a, n2, File.separator);
                }
                else {
                    ((StringBuffer)a).deleteCharAt((int)(g--));
                }
            }
            i = (int)(++g);
            j = a;
        }
        return new File(((StringBuffer)a).toString());
    }
}
