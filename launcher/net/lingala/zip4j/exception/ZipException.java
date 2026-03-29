// 
// Decompiled by Procyon v0.6.0
// 

package net.lingala.zip4j.exception;

public class ZipException extends Exception
{
    private static final long serialVersionUID = 1L;
    private int code;
    
    public ZipException() {
        this.code = -1;
    }
    
    public ZipException(final String msg) {
        super(msg);
        this.code = -1;
    }
    
    public ZipException(final String message, final Throwable cause) {
        super(message, cause);
        this.code = -1;
    }
    
    public ZipException(final String msg, final int code) {
        super(msg);
        this.code = -1;
        this.code = code;
    }
    
    public ZipException(final String message, final Throwable cause, final int code) {
        super(message, cause);
        this.code = -1;
        this.code = code;
    }
    
    public ZipException(final Throwable cause) {
        super(cause);
        this.code = -1;
    }
    
    public ZipException(final Throwable cause, final int code) {
        super(cause);
        this.code = -1;
        this.code = code;
    }
    
    public int getCode() {
        return this.code;
    }
}
