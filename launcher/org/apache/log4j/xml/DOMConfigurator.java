// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.log4j.xml;

import org.apache.log4j.config.PropertySetter;
import java.util.Properties;
import org.w3c.dom.Element;
import java.io.Reader;
import javax.xml.parsers.FactoryConfigurationError;
import java.io.InputStream;
import java.net.URL;
import org.apache.log4j.spi.LoggerRepository;

public class DOMConfigurator
{
    public void doConfigure(final String filename, final LoggerRepository repository) {
    }
    
    public void doConfigure(final URL url, final LoggerRepository repository) {
    }
    
    public void doConfigure(final InputStream inputStream, final LoggerRepository repository) throws FactoryConfigurationError {
    }
    
    public void doConfigure(final Reader reader, final LoggerRepository repository) throws FactoryConfigurationError {
    }
    
    public void doConfigure(final Element element, final LoggerRepository repository) {
    }
    
    public static void configure(final Element element) {
    }
    
    public static void configureAndWatch(final String configFilename) {
    }
    
    public static void configureAndWatch(final String configFilename, final long delay) {
    }
    
    public static void configure(final String filename) throws FactoryConfigurationError {
    }
    
    public static void configure(final URL url) throws FactoryConfigurationError {
    }
    
    public static String subst(final String value, final Properties props) {
        return value;
    }
    
    public static void setParameter(final Element elem, final PropertySetter propSetter, final Properties props) {
    }
    
    public static Object parseElement(final Element element, final Properties props, final Class expectedClass) throws Exception {
        return null;
    }
}
