// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.logging.log4j.message;

public interface ThreadInformation
{
    void printThreadInfo(final StringBuilder p0);
    
    void printStack(final StringBuilder p0, final StackTraceElement[] p1);
}
