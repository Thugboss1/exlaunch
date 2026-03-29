// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.crypto.PBKDF2;

public class PBKDF2Parameters
{
    protected byte[] salt;
    protected int iterationCount;
    protected String hashAlgorithm;
    protected String hashCharset;
    protected byte[] derivedKey;
    
    public PBKDF2Parameters() {
        this.hashAlgorithm = null;
        this.hashCharset = "UTF-8";
        this.salt = null;
        this.iterationCount = 1000;
        this.derivedKey = null;
    }
    
    public PBKDF2Parameters(final String hashAlgorithm, final String hashCharset, final byte[] salt, final int iterationCount) {
        this.hashAlgorithm = hashAlgorithm;
        this.hashCharset = hashCharset;
        this.salt = salt;
        this.iterationCount = iterationCount;
        this.derivedKey = null;
    }
    
    public PBKDF2Parameters(final String hashAlgorithm, final String hashCharset, final byte[] salt, final int iterationCount, final byte[] derivedKey) {
        this.hashAlgorithm = hashAlgorithm;
        this.hashCharset = hashCharset;
        this.salt = salt;
        this.iterationCount = iterationCount;
        this.derivedKey = derivedKey;
    }
    
    public int getIterationCount() {
        return this.iterationCount;
    }
    
    public void setIterationCount(final int iterationCount) {
        this.iterationCount = iterationCount;
    }
    
    public byte[] getSalt() {
        return this.salt;
    }
    
    public void setSalt(final byte[] salt) {
        this.salt = salt;
    }
    
    public byte[] getDerivedKey() {
        return this.derivedKey;
    }
    
    public void setDerivedKey(final byte[] derivedKey) {
        this.derivedKey = derivedKey;
    }
    
    public String getHashAlgorithm() {
        return this.hashAlgorithm;
    }
    
    public void setHashAlgorithm(final String hashAlgorithm) {
        this.hashAlgorithm = hashAlgorithm;
    }
    
    public String getHashCharset() {
        return this.hashCharset;
    }
    
    public void setHashCharset(final String hashCharset) {
        this.hashCharset = hashCharset;
    }
}
