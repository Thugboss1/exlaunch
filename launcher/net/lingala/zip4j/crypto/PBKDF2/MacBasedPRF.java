// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.crypto.PBKDF2;

import java.security.InvalidKeyException;
import java.security.Key;
import javax.crypto.spec.SecretKeySpec;
import java.security.NoSuchProviderException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

public class MacBasedPRF implements PRF
{
    protected Mac mac;
    protected int hLen;
    protected String macAlgorithm;
    
    public MacBasedPRF(final String macAlgorithm) {
        this.macAlgorithm = macAlgorithm;
        try {
            this.mac = Mac.getInstance(macAlgorithm);
            this.hLen = this.mac.getMacLength();
        }
        catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
    }
    
    public MacBasedPRF(final String macAlgorithm, final String provider) {
        this.macAlgorithm = macAlgorithm;
        try {
            this.mac = Mac.getInstance(macAlgorithm, provider);
            this.hLen = this.mac.getMacLength();
        }
        catch (final NoSuchAlgorithmException e) {
            throw new RuntimeException(e);
        }
        catch (final NoSuchProviderException e2) {
            throw new RuntimeException(e2);
        }
    }
    
    @Override
    public byte[] doFinal(final byte[] M) {
        final byte[] r = this.mac.doFinal(M);
        return r;
    }
    
    public byte[] doFinal() {
        final byte[] r = this.mac.doFinal();
        return r;
    }
    
    @Override
    public int getHLen() {
        return this.hLen;
    }
    
    @Override
    public void init(final byte[] P) {
        try {
            this.mac.init(new SecretKeySpec(P, this.macAlgorithm));
        }
        catch (final InvalidKeyException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void update(final byte[] U) {
        try {
            this.mac.update(U);
        }
        catch (final IllegalStateException e) {
            throw new RuntimeException(e);
        }
    }
    
    public void update(final byte[] U, final int start, final int len) {
        try {
            this.mac.update(U, start, len);
        }
        catch (final IllegalStateException e) {
            throw new RuntimeException(e);
        }
    }
}
