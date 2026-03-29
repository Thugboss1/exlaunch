// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.log4j;

import org.apache.log4j.spi.LoggingEvent;

public class PatternLayout extends Layout
{
    public PatternLayout(final String pattern) {
    }
    
    @Override
    public String format(final LoggingEvent event) {
        return "";
    }
    
    @Override
    public boolean ignoresThrowable() {
        return true;
    }
}
