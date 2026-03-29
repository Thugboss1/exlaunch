// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.c.h;

import java.awt.Component;
import c.T;
import c.f.f.B;
import c.M;
import ru.excalibur.launcher.f.c.x;
import ru.excalibur.launcher.f.f.c.L;
import java.awt.Graphics;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicPopupMenuUI;

public class K extends BasicPopupMenuUI
{
    @Override
    public void installUI(final JComponent a) {
        final boolean opaque = false;
        super.installUI(a);
        a.setOpaque(opaque);
    }
    
    @Override
    public void paint(final Graphics a, final JComponent a) {
        final ru.excalibur.launcher.f.f.B k;
        if ((k = ((x)a).a().get(T.k(M.a(B.i.a(M.k("\tc\bi\fp\u0004w\u0005f"))))).k()) != null) {
            k.paintIcon(a, a, 0, 0);
        }
    }
}
