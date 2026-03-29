// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.crypto;

import net.lingala.zip4j.exception.ZipException;

public interface IDecrypter
{
    int decryptData(final byte[] p0, final int p1, final int p2) throws ZipException;
    
    int decryptData(final byte[] p0) throws ZipException;
}
