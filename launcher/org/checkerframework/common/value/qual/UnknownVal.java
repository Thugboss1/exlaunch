// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.common.value.qual;

import org.checkerframework.framework.qual.TypeUseLocation;
import org.checkerframework.framework.qual.DefaultInUncheckedCodeFor;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.SubtypeOf;

@SubtypeOf({})
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE_PARAMETER, ElementType.TYPE_USE })
@DefaultQualifierInHierarchy
@DefaultInUncheckedCodeFor({ TypeUseLocation.PARAMETER })
public @interface UnknownVal {
}
