// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.log4j;

import org.apache.logging.log4j.spi.AbstractLoggerAdapter;
import java.util.WeakHashMap;
import org.apache.logging.log4j.message.LocalizedMessage;
import org.apache.logging.log4j.core.util.NameUtil;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.message.ObjectMessage;
import org.apache.logging.log4j.message.Message;
import org.apache.log4j.helpers.NullEnumeration;
import org.apache.log4j.spi.LoggingEvent;
import java.util.Enumeration;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.log4j.spi.LoggerFactory;
import java.util.ResourceBundle;
import java.util.concurrent.ConcurrentMap;
import org.apache.logging.log4j.core.LoggerContext;
import java.util.Map;

public class Category
{
    private static PrivateAdapter adapter;
    private static final Map<LoggerContext, ConcurrentMap<String, Logger>> CONTEXT_MAP;
    private static final String FQCN;
    protected ResourceBundle bundle;
    private final org.apache.logging.log4j.core.Logger logger;
    
    protected Category(final LoggerContext context, final String name) {
        this.bundle = null;
        this.logger = context.getLogger(name);
    }
    
    protected Category(final String name) {
        this(PrivateManager.getContext(), name);
    }
    
    private Category(final org.apache.logging.log4j.core.Logger logger) {
        this.bundle = null;
        this.logger = logger;
    }
    
    public static Category getInstance(final String name) {
        return getInstance(PrivateManager.getContext(), name, Category.adapter);
    }
    
    static Logger getInstance(final LoggerContext context, final String name) {
        return getInstance(context, name, Category.adapter);
    }
    
    static Logger getInstance(final LoggerContext context, final String name, final LoggerFactory factory) {
        final ConcurrentMap<String, Logger> loggers = getLoggersMap(context);
        Logger logger = loggers.get(name);
        if (logger != null) {
            return logger;
        }
        logger = factory.makeNewLoggerInstance(name);
        final Logger prev = loggers.putIfAbsent(name, logger);
        return (prev == null) ? logger : prev;
    }
    
    static Logger getInstance(final LoggerContext context, final String name, final PrivateAdapter factory) {
        final ConcurrentMap<String, Logger> loggers = getLoggersMap(context);
        Logger logger = loggers.get(name);
        if (logger != null) {
            return logger;
        }
        logger = factory.newLogger(name, context);
        final Logger prev = loggers.putIfAbsent(name, logger);
        return (prev == null) ? logger : prev;
    }
    
    public static Category getInstance(final Class clazz) {
        return getInstance(clazz.getName());
    }
    
    static Logger getInstance(final LoggerContext context, final Class clazz) {
        return getInstance(context, clazz.getName());
    }
    
    public final String getName() {
        return this.logger.getName();
    }
    
    org.apache.logging.log4j.core.Logger getLogger() {
        return this.logger;
    }
    
    public final Category getParent() {
        final org.apache.logging.log4j.core.Logger parent = this.logger.getParent();
        if (parent == null) {
            return null;
        }
        final ConcurrentMap<String, Logger> loggers = getLoggersMap(this.logger.getContext());
        final Logger l = loggers.get(parent.getName());
        return (l == null) ? new Category(parent) : l;
    }
    
    public static Category getRoot() {
        return getInstance("");
    }
    
    static Logger getRoot(final LoggerContext context) {
        return getInstance(context, "");
    }
    
    private static ConcurrentMap<String, Logger> getLoggersMap(final LoggerContext context) {
        synchronized (Category.CONTEXT_MAP) {
            ConcurrentMap<String, Logger> map = Category.CONTEXT_MAP.get(context);
            if (map == null) {
                map = new ConcurrentHashMap<String, Logger>();
                Category.CONTEXT_MAP.put(context, map);
            }
            return map;
        }
    }
    
    @Deprecated
    public static Enumeration getCurrentCategories() {
        return LogManager.getCurrentLoggers();
    }
    
    public final Level getEffectiveLevel() {
        switch (this.logger.getLevel().getStandardLevel()) {
            case ALL: {
                return Level.ALL;
            }
            case TRACE: {
                return Level.TRACE;
            }
            case DEBUG: {
                return Level.DEBUG;
            }
            case INFO: {
                return Level.INFO;
            }
            case WARN: {
                return Level.WARN;
            }
            case ERROR: {
                return Level.ERROR;
            }
            case FATAL: {
                return Level.FATAL;
            }
            case OFF: {
                return Level.OFF;
            }
            default: {
                return Level.OFF;
            }
        }
    }
    
    public final Priority getChainedPriority() {
        return this.getEffectiveLevel();
    }
    
    public final Level getLevel() {
        return this.getEffectiveLevel();
    }
    
    public void setLevel(final Level level) {
        this.logger.setLevel(org.apache.logging.log4j.Level.toLevel(level.levelStr));
    }
    
    public final Level getPriority() {
        return this.getEffectiveLevel();
    }
    
    public void setPriority(final Priority priority) {
        this.logger.setLevel(org.apache.logging.log4j.Level.toLevel(priority.levelStr));
    }
    
    public void debug(final Object message) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.DEBUG, message, null);
    }
    
    public void debug(final Object message, final Throwable t) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.DEBUG, message, t);
    }
    
    public boolean isDebugEnabled() {
        return this.logger.isDebugEnabled();
    }
    
    public void error(final Object message) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.ERROR, message, null);
    }
    
    public void error(final Object message, final Throwable t) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.ERROR, message, t);
    }
    
    public boolean isErrorEnabled() {
        return this.logger.isErrorEnabled();
    }
    
    public void warn(final Object message) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.WARN, message, null);
    }
    
    public void warn(final Object message, final Throwable t) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.WARN, message, t);
    }
    
    public boolean isWarnEnabled() {
        return this.logger.isWarnEnabled();
    }
    
    public void fatal(final Object message) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.FATAL, message, null);
    }
    
    public void fatal(final Object message, final Throwable t) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.FATAL, message, t);
    }
    
    public boolean isFatalEnabled() {
        return this.logger.isFatalEnabled();
    }
    
    public void info(final Object message) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.INFO, message, null);
    }
    
    public void info(final Object message, final Throwable t) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.INFO, message, t);
    }
    
    public boolean isInfoEnabled() {
        return this.logger.isInfoEnabled();
    }
    
    public void trace(final Object message) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.TRACE, message, null);
    }
    
    public void trace(final Object message, final Throwable t) {
        this.maybeLog(Category.FQCN, org.apache.logging.log4j.Level.TRACE, message, t);
    }
    
    public boolean isTraceEnabled() {
        return this.logger.isTraceEnabled();
    }
    
    public boolean isEnabledFor(final Priority level) {
        final org.apache.logging.log4j.Level lvl = org.apache.logging.log4j.Level.toLevel(level.toString());
        return this.isEnabledFor(lvl);
    }
    
    public void addAppender(final Appender appender) {
    }
    
    public void callAppenders(final LoggingEvent event) {
    }
    
    public Enumeration getAllAppenders() {
        return NullEnumeration.getInstance();
    }
    
    public Appender getAppender(final String name) {
        return null;
    }
    
    public boolean isAttached(final Appender appender) {
        return false;
    }
    
    public void removeAllAppenders() {
    }
    
    public void removeAppender(final Appender appender) {
    }
    
    public void removeAppender(final String name) {
    }
    
    public static void shutdown() {
    }
    
    public void forcedLog(final String fqcn, final Priority level, final Object message, final Throwable t) {
        final org.apache.logging.log4j.Level lvl = org.apache.logging.log4j.Level.toLevel(level.toString());
        final Message msg = (message instanceof Message) ? ((Message)message) : new ObjectMessage(message);
        this.logger.logMessage(fqcn, lvl, null, msg, t);
    }
    
    public boolean exists(final String name) {
        return PrivateManager.getContext().hasLogger(name);
    }
    
    public boolean getAdditivity() {
        return this.logger.isAdditive();
    }
    
    public void setAdditivity(final boolean additivity) {
        this.logger.setAdditive(additivity);
    }
    
    public void setResourceBundle(final ResourceBundle bundle) {
        this.bundle = bundle;
    }
    
    public ResourceBundle getResourceBundle() {
        if (this.bundle != null) {
            return this.bundle;
        }
        String name = this.logger.getName();
        final ConcurrentMap<String, Logger> loggers = getLoggersMap(this.logger.getContext());
        while ((name = NameUtil.getSubName(name)) != null) {
            final Logger subLogger = loggers.get(name);
            if (subLogger != null) {
                final ResourceBundle rb = subLogger.bundle;
                if (rb != null) {
                    return rb;
                }
                continue;
            }
        }
        return null;
    }
    
    public void assertLog(final boolean assertion, final String msg) {
        if (!assertion) {
            this.error(msg);
        }
    }
    
    public void l7dlog(final Priority priority, final String key, final Throwable t) {
        if (this.isEnabledFor(priority)) {
            final Message msg = new LocalizedMessage(this.bundle, key, null);
            this.forcedLog(Category.FQCN, priority, msg, t);
        }
    }
    
    public void l7dlog(final Priority priority, final String key, final Object[] params, final Throwable t) {
        if (this.isEnabledFor(priority)) {
            final Message msg = new LocalizedMessage(this.bundle, key, params);
            this.forcedLog(Category.FQCN, priority, msg, t);
        }
    }
    
    public void log(final Priority priority, final Object message, final Throwable t) {
        if (this.isEnabledFor(priority)) {
            final Message msg = new ObjectMessage(message);
            this.forcedLog(Category.FQCN, priority, msg, t);
        }
    }
    
    public void log(final Priority priority, final Object message) {
        if (this.isEnabledFor(priority)) {
            final Message msg = new ObjectMessage(message);
            this.forcedLog(Category.FQCN, priority, msg, null);
        }
    }
    
    public void log(final String fqcn, final Priority priority, final Object message, final Throwable t) {
        if (this.isEnabledFor(priority)) {
            final Message msg = new ObjectMessage(message);
            this.forcedLog(fqcn, priority, msg, t);
        }
    }
    
    private void maybeLog(final String fqcn, final org.apache.logging.log4j.Level level, final Object message, final Throwable throwable) {
        if (this.logger.isEnabled(level, null, message, throwable)) {
            this.logger.logMessage(Category.FQCN, level, null, new ObjectMessage(message), throwable);
        }
    }
    
    private boolean isEnabledFor(final org.apache.logging.log4j.Level level) {
        return this.logger.isEnabled(level, null, null);
    }
    
    static {
        Category.adapter = new PrivateAdapter();
        CONTEXT_MAP = new WeakHashMap<LoggerContext, ConcurrentMap<String, Logger>>();
        FQCN = Category.class.getName();
    }
    
    private static class PrivateAdapter extends AbstractLoggerAdapter<Logger>
    {
        @Override
        protected Logger newLogger(final String name, final org.apache.logging.log4j.spi.LoggerContext context) {
            return new Logger((LoggerContext)context, name);
        }
        
        @Override
        protected org.apache.logging.log4j.spi.LoggerContext getContext() {
            return PrivateManager.getContext();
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
            FQCN = Category.class.getName();
        }
    }
}
