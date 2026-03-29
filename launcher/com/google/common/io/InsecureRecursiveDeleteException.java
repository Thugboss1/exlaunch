// 
// Decompiled by Procyon v0.6.0
// 

package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.Beta;
import java.nio.file.FileSystemException;

@Beta
@GwtIncompatible
public final class InsecureRecursiveDeleteException extends FileSystemException
{
    public InsecureRecursiveDeleteException(final String file) {
        super(file, null, "unable to guarantee security of recursive delete");
    }
}
