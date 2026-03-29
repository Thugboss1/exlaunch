// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.logging.log4j.util;

import java.util.Stack;

public final class StackLocatorUtil
{
    private static StackLocator stackLocator;
    
    private StackLocatorUtil() {
    }
    
    @PerformanceSensitive
    public static Class<?> getCallerClass(final int depth) {
        return StackLocatorUtil.stackLocator.getCallerClass(depth + 1);
    }
    
    public static StackTraceElement getStackTraceElement(final int depth) {
        return StackLocatorUtil.stackLocator.getStackTraceElement(depth + 1);
    }
    
    @PerformanceSensitive
    public static Class<?> getCallerClass(final String fqcn) {
        return getCallerClass(fqcn, "");
    }
    
    @PerformanceSensitive
    public static Class<?> getCallerClass(final String fqcn, final String pkg) {
        return StackLocatorUtil.stackLocator.getCallerClass(fqcn, pkg);
    }
    
    @PerformanceSensitive
    public static Class<?> getCallerClass(final Class<?> anchor) {
        return StackLocatorUtil.stackLocator.getCallerClass(anchor);
    }
    
    @PerformanceSensitive
    public static Stack<Class<?>> getCurrentStackTrace() {
        return StackLocatorUtil.stackLocator.getCurrentStackTrace();
    }
    
    public static StackTraceElement calcLocation(final String fqcnOfLogger) {
        return StackLocatorUtil.stackLocator.calcLocation(fqcnOfLogger);
    }
    
    static {
        StackLocatorUtil.stackLocator = null;
        StackLocatorUtil.stackLocator = StackLocator.getInstance();
    }
}
