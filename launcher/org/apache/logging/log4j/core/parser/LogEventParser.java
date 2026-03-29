// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.logging.log4j.core.parser;

import org.apache.logging.log4j.core.LogEvent;

public interface LogEventParser
{
    LogEvent parseFrom(final byte[] p0) throws ParseException;
    
    LogEvent parseFrom(final byte[] p0, final int p1, final int p2) throws ParseException;
}
