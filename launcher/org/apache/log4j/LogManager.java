// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.log4j;

import org.apache.log4j.spi.HierarchyEventListener;
import org.apache.log4j.spi.RepositorySelector;
import org.apache.log4j.helpers.NullEnumeration;
import java.util.Enumeration;
import org.apache.logging.log4j.core.LoggerContext;
import org.apache.log4j.spi.LoggerFactory;
import org.apache.log4j.spi.LoggerRepository;

public final class LogManager
{
    @Deprecated
    public static final String DEFAULT_CONFIGURATION_FILE = "log4j.properties";
    @Deprecated
    public static final String DEFAULT_CONFIGURATION_KEY = "log4j.configuration";
    @Deprecated
    public static final String CONFIGURATOR_CLASS_KEY = "log4j.configuratorClass";
    @Deprecated
    public static final String DEFAULT_INIT_OVERRIDE_KEY = "log4j.defaultInitOverride";
    static final String DEFAULT_XML_CONFIGURATION_FILE = "log4j.xml";
    private static final LoggerRepository REPOSITORY;
    
    private LogManager() {
    }
    
    public static Logger getRootLogger() {
        return Category.getInstance(PrivateManager.getContext(), "");
    }
    
    public static Logger getLogger(final String name) {
        return Category.getInstance(PrivateManager.getContext(), name);
    }
    
    public static Logger getLogger(final Class<?> clazz) {
        return Category.getInstance(PrivateManager.getContext(), clazz.getName());
    }
    
    public static Logger getLogger(final String name, final LoggerFactory factory) {
        return Category.getInstance(PrivateManager.getContext(), name);
    }
    
    public static Logger exists(final String name) {
        final LoggerContext ctx = PrivateManager.getContext();
        if (!ctx.hasLogger(name)) {
            return null;
        }
        return Logger.getLogger(name);
    }
    
    public static Enumeration getCurrentLoggers() {
        return NullEnumeration.getInstance();
    }
    
    static void reconfigure() {
        final LoggerContext ctx = PrivateManager.getContext();
        ctx.reconfigure();
    }
    
    public static void shutdown() {
    }
    
    public static void resetConfiguration() {
    }
    
    public static void setRepositorySelector(final RepositorySelector selector, final Object guard) throws IllegalArgumentException {
    }
    
    public static LoggerRepository getLoggerRepository() {
        return LogManager.REPOSITORY;
    }
    
    static {
        REPOSITORY = new Repository();
    }
    
    private static class Repository implements LoggerRepository
    {
        @Override
        public void addHierarchyEventListener(final HierarchyEventListener listener) {
        }
        
        @Override
        public boolean isDisabled(final int level) {
            return false;
        }
        
        @Override
        public void setThreshold(final Level level) {
        }
        
        @Override
        public void setThreshold(final String val) {
        }
        
        @Override
        public void emitNoAppenderWarning(final Category cat) {
        }
        
        @Override
        public Level getThreshold() {
            return Level.OFF;
        }
        
        @Override
        public Logger getLogger(final String name) {
            return Category.getInstance(PrivateManager.getContext(), name);
        }
        
        @Override
        public Logger getLogger(final String name, final LoggerFactory factory) {
            return Category.getInstance(PrivateManager.getContext(), name);
        }
        
        @Override
        public Logger getRootLogger() {
            return Category.getRoot(PrivateManager.getContext());
        }
        
        @Override
        public Logger exists(final String name) {
            return LogManager.exists(name);
        }
        
        @Override
        public void shutdown() {
        }
        
        @Override
        public Enumeration getCurrentLoggers() {
            return NullEnumeration.getInstance();
        }
        
        @Override
        public Enumeration getCurrentCategories() {
            return NullEnumeration.getInstance();
        }
        
        @Override
        public void fireAddAppenderEvent(final Category logger, final Appender appender) {
        }
        
        @Override
        public void resetConfiguration() {
        }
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
            FQCN = LogManager.class.getName();
        }
    }
}
