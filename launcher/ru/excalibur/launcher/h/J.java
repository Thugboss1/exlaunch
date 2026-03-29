// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.h;

final class J implements j.L<Integer>
{
    @Override
    public Integer k(final G a, j a) {
        if (!((String)(a = (j)a.a())).isEmpty()) {
            try {
                return Integer.parseInt((String)a);
            }
            catch (final NumberFormatException ex) {}
        }
        return null;
    }
}
