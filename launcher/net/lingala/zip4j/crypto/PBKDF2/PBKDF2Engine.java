// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.crypto.PBKDF2;

import net.lingala.zip4j.util.Raw;

public class PBKDF2Engine
{
    protected PBKDF2Parameters parameters;
    protected PRF prf;
    
    public PBKDF2Engine() {
        this.parameters = null;
        this.prf = null;
    }
    
    public PBKDF2Engine(final PBKDF2Parameters parameters) {
        this.parameters = parameters;
        this.prf = null;
    }
    
    public PBKDF2Engine(final PBKDF2Parameters parameters, final PRF prf) {
        this.parameters = parameters;
        this.prf = prf;
    }
    
    public byte[] deriveKey(final char[] inputPassword) {
        return this.deriveKey(inputPassword, 0);
    }
    
    public byte[] deriveKey(final char[] inputPassword, int dkLen) {
        byte[] r = null;
        byte[] P = null;
        if (inputPassword == null) {
            throw new NullPointerException();
        }
        P = Raw.convertCharArrayToByteArray(inputPassword);
        this.assertPRF(P);
        if (dkLen == 0) {
            dkLen = this.prf.getHLen();
        }
        r = this.PBKDF2(this.prf, this.parameters.getSalt(), this.parameters.getIterationCount(), dkLen);
        return r;
    }
    
    public boolean verifyKey(final char[] inputPassword) {
        final byte[] referenceKey = this.getParameters().getDerivedKey();
        if (referenceKey == null || referenceKey.length == 0) {
            return false;
        }
        final byte[] inputKey = this.deriveKey(inputPassword, referenceKey.length);
        if (inputKey == null || inputKey.length != referenceKey.length) {
            return false;
        }
        for (int i = 0; i < inputKey.length; ++i) {
            if (inputKey[i] != referenceKey[i]) {
                return false;
            }
        }
        return true;
    }
    
    protected void assertPRF(final byte[] P) {
        if (this.prf == null) {
            this.prf = new MacBasedPRF(this.parameters.getHashAlgorithm());
        }
        this.prf.init(P);
    }
    
    public PRF getPseudoRandomFunction() {
        return this.prf;
    }
    
    protected byte[] PBKDF2(final PRF prf, byte[] S, final int c, final int dkLen) {
        if (S == null) {
            S = new byte[0];
        }
        final int hLen = prf.getHLen();
        final int l = this.ceil(dkLen, hLen);
        final int r = dkLen - (l - 1) * hLen;
        final byte[] T = new byte[l * hLen];
        int ti_offset = 0;
        for (int i = 1; i <= l; ++i) {
            this._F(T, ti_offset, prf, S, c, i);
            ti_offset += hLen;
        }
        if (r < hLen) {
            final byte[] DK = new byte[dkLen];
            System.arraycopy(T, 0, DK, 0, dkLen);
            return DK;
        }
        return T;
    }
    
    protected int ceil(final int a, final int b) {
        int m = 0;
        if (a % b > 0) {
            m = 1;
        }
        return a / b + m;
    }
    
    protected void _F(final byte[] dest, final int offset, final PRF prf, final byte[] S, final int c, final int blockIndex) {
        final int hLen = prf.getHLen();
        final byte[] U_r = new byte[hLen];
        byte[] U_i = new byte[S.length + 4];
        System.arraycopy(S, 0, U_i, 0, S.length);
        this.INT(U_i, S.length, blockIndex);
        for (int i = 0; i < c; ++i) {
            U_i = prf.doFinal(U_i);
            this.xor(U_r, U_i);
        }
        System.arraycopy(U_r, 0, dest, offset, hLen);
    }
    
    protected void xor(final byte[] dest, final byte[] src) {
        for (int i = 0; i < dest.length; ++i) {
            final int n = i;
            dest[n] ^= src[i];
        }
    }
    
    protected void INT(final byte[] dest, final int offset, final int i) {
        dest[offset + 0] = (byte)(i / 16777216);
        dest[offset + 1] = (byte)(i / 65536);
        dest[offset + 2] = (byte)(i / 256);
        dest[offset + 3] = (byte)i;
    }
    
    public PBKDF2Parameters getParameters() {
        return this.parameters;
    }
    
    public void setParameters(final PBKDF2Parameters parameters) {
        this.parameters = parameters;
    }
    
    public void setPseudoRandomFunction(final PRF prf) {
        this.prf = prf;
    }
}
