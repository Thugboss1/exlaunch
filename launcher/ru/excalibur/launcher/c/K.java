// 
// Decompiled by Procyon v0.6.0
// 

package ru.excalibur.launcher.c;

public interface K
{
    Object k();
    
    default boolean g() {
        return !this.a();
    }
    
    k k();
    
    default boolean a() {
        return this.k() != null;
    }
    
    default boolean k() {
        return !this.g();
    }
}
