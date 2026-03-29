// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.signature.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;

@SubtypeOf({ SignatureUnknown.class })
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
public @interface MethodDescriptor {
}
