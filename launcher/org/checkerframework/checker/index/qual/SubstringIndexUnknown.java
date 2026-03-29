// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.index.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchy;

@DefaultQualifierInHierarchy
@SubtypeOf({})
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
public @interface SubstringIndexUnknown {
}
