// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.index.qual;

import org.checkerframework.framework.qual.JavaExpression;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

@SubtypeOf({ SameLenUnknown.class })
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
public @interface SameLen {
    @JavaExpression
    String[] value();
}
