// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.h.c;

import java.awt.event.MouseEvent;
import java.awt.event.MouseAdapter;

class a extends MouseAdapter
{
    final /* synthetic */ I.Z.p H;
    
    @Override
    public void mouseExited(final MouseEvent a) {
        this.H.k(a.getComponent());
    }
    
    @Override
    public void mouseEntered(final MouseEvent a) {
        this.H.a(a.getComponent());
    }
    
    a(final I.Z.p a) {
        this.H = a;
    }
}
