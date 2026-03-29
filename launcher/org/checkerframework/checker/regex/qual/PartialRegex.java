// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.regex.qual;

import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.InvisibleQualifier;

@InvisibleQualifier
@SubtypeOf({ UnknownRegex.class })
@Target({})
public @interface PartialRegex {
    String value() default "";
}
