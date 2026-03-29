// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.log4j;

public class BasicConfigurator
{
    protected BasicConfigurator() {
    }
    
    public static void configure() {
        LogManager.reconfigure();
    }
    
    public static void configure(final Appender appender) {
    }
    
    public static void resetConfiguration() {
    }
}
