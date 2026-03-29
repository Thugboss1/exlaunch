// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.log4j;

import org.apache.log4j.spi.LoggingEvent;

public class ConsoleAppender extends AppenderSkeleton
{
    @Override
    public void close() {
    }
    
    @Override
    public boolean requiresLayout() {
        return false;
    }
    
    @Override
    protected void append(final LoggingEvent theEvent) {
    }
}
