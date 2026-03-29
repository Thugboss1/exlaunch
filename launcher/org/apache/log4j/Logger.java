// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.log4j;

import org.apache.logging.log4j.LogManager;
import org.apache.log4j.spi.LoggerFactory;
import org.apache.logging.log4j.core.LoggerContext;

public class Logger extends Category
{
    protected Logger(final String name) {
        super(PrivateManager.getContext(), name);
    }
    
    Logger(final LoggerContext context, final String name) {
        super(context, name);
    }
    
    public static Logger getLogger(final String name) {
        return Category.getInstance(PrivateManager.getContext(), name);
    }
    
    public static Logger getLogger(final Class<?> clazz) {
        return Category.getInstance(PrivateManager.getContext(), clazz);
    }
    
    public static Logger getRootLogger() {
        return Category.getRoot(PrivateManager.getContext());
    }
    
    public static Logger getLogger(final String name, final LoggerFactory factory) {
        return Category.getInstance(PrivateManager.getContext(), name, factory);
    }
    
    private static class PrivateManager extends LogManager
    {
        private static final String FQCN;
        
        public static LoggerContext getContext() {
            return (LoggerContext)LogManager.getContext(PrivateManager.FQCN, false);
        }
        
        public static org.apache.logging.log4j.Logger getLogger(final String name) {
            return LogManager.getLogger(PrivateManager.FQCN, name);
        }
        
        static {
            FQCN = Logger.class.getName();
        }
    }
}
