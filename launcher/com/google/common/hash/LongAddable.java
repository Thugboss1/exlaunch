// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.hash;

interface LongAddable
{
    void increment();
    
    void add(final long p0);
    
    long sum();
}
