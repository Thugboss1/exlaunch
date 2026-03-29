// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.log4j;

import java.net.URL;
import java.io.InputStream;
import java.util.Properties;
import org.apache.log4j.spi.LoggerRepository;

public class PropertyConfigurator
{
    public void doConfigure(final String configFileName, final LoggerRepository hierarchy) {
    }
    
    public void doConfigure(final Properties properties, final LoggerRepository hierarchy) {
    }
    
    public void doConfigure(final InputStream inputStream, final LoggerRepository hierarchy) {
    }
    
    public void doConfigure(final URL configURL, final LoggerRepository hierarchy) {
    }
    
    public static void configure(final String configFileName) {
    }
    
    public static void configure(final URL configURL) {
    }
    
    public static void configure(final InputStream inputStream) {
    }
    
    public static void configure(final Properties properties) {
    }
    
    public static void configureAndWatch(final String configFilename) {
    }
    
    public static void configureAndWatch(final String configFilename, final long delay) {
    }
}
