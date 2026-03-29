// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.crypto.PBKDF2;

interface PRF
{
    void init(final byte[] p0);
    
    byte[] doFinal(final byte[] p0);
    
    int getHLen();
}
