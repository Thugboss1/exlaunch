// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.base;

import com.google.common.annotations.GwtCompatible;

@GwtCompatible
public class VerifyException extends RuntimeException
{
    public VerifyException() {
    }
    
    public VerifyException(final String message) {
        super(message);
    }
    
    public VerifyException(final Throwable cause) {
        super(cause);
    }
    
    public VerifyException(final String message, final Throwable cause) {
        super(message, cause);
    }
}
