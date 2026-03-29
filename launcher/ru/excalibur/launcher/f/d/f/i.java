// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.d.f;

import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.Frame;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class i implements ActionListener
{
    @Override
    public void actionPerformed(ActionEvent a) {
        if ((a = (ActionEvent)SwingUtilities.getWindowAncestor((Component)a.getSource())) instanceof Frame) {
            ((Frame)a).setExtendedState(1);
        }
    }
}
