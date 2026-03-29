// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.f.d.f;

import java.awt.AWTEvent;
import java.awt.Window;
import java.awt.event.WindowEvent;
import javax.swing.SwingUtilities;
import java.awt.Component;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

final class L implements ActionListener
{
    @Override
    public void actionPerformed(ActionEvent a) {
        if ((a = (ActionEvent)SwingUtilities.getWindowAncestor((Component)a.getSource())) != null) {
            final ActionEvent actionEvent = a;
            ((Component)actionEvent).dispatchEvent(new WindowEvent((Window)actionEvent, 201));
        }
    }
}
