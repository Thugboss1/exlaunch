// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.index.qual;

import org.checkerframework.framework.qual.JavaExpression;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.SubtypeOf;

@SubtypeOf({ SubstringIndexUnknown.class })
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
public @interface SubstringIndexFor {
    @JavaExpression
    String[] value();
    
    @JavaExpression
    String[] offset();
}
