// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.logging.log4j.core.appender.db;

import org.apache.logging.log4j.core.appender.AppenderLoggingException;

public class DbAppenderLoggingException extends AppenderLoggingException
{
    private static final long serialVersionUID = 1L;
    
    public DbAppenderLoggingException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
