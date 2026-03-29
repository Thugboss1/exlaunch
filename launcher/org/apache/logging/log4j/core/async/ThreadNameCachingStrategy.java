// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.logging.log4j.core.async;

import org.apache.logging.log4j.util.PropertiesUtil;
import org.apache.logging.log4j.status.StatusLogger;

public enum ThreadNameCachingStrategy
{
    CACHED {
        public String getThreadName() {
            String result = ThreadNameCachingStrategy.THREADLOCAL_NAME.get();
            if (result == null) {
                result = Thread.currentThread().getName();
                ThreadNameCachingStrategy.THREADLOCAL_NAME.set(result);
            }
            return result;
        }
    }, 
    UNCACHED {
        public String getThreadName() {
            return Thread.currentThread().getName();
        }
    };
    
    private static final StatusLogger LOGGER;
    private static final ThreadLocal<String> THREADLOCAL_NAME;
    
    abstract String getThreadName();
    
    public static ThreadNameCachingStrategy create() {
        final String defaultStrategy = (System.getProperty("java.version").compareTo("1.8.0_102") < 0) ? "CACHED" : "UNCACHED";
        final String name = PropertiesUtil.getProperties().getStringProperty("AsyncLogger.ThreadNameStrategy");
        try {
            final ThreadNameCachingStrategy result = valueOf((name != null) ? name : defaultStrategy);
            ThreadNameCachingStrategy.LOGGER.debug("AsyncLogger.ThreadNameStrategy={} (user specified {}, default is {})", result, name, defaultStrategy);
            return result;
        }
        catch (final Exception ex) {
            ThreadNameCachingStrategy.LOGGER.debug("Using AsyncLogger.ThreadNameStrategy.{}: '{}' not valid: {}", defaultStrategy, name, ex.toString());
            return valueOf(defaultStrategy);
        }
    }
    
    static {
        LOGGER = StatusLogger.getLogger();
        THREADLOCAL_NAME = new ThreadLocal<String>();
    }
}
