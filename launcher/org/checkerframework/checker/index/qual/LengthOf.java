// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.index.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;

@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER, ElementType.METHOD })
public @interface LengthOf {
    String[] value();
}
