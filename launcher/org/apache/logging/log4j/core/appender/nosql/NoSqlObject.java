// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.logging.log4j.core.appender.nosql;

public interface NoSqlObject<W>
{
    void set(final String p0, final Object p1);
    
    void set(final String p0, final NoSqlObject<W> p1);
    
    void set(final String p0, final Object[] p1);
    
    void set(final String p0, final NoSqlObject<W>[] p1);
    
    W unwrap();
}
