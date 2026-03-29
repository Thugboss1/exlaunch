// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.common.aliasing.qual;

import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.LiteralKind;
import org.checkerframework.framework.qual.ImplicitFor;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.TypeUseLocation;
import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import java.lang.annotation.Documented;

@Documented
@DefaultQualifierInHierarchy
@DefaultFor({ TypeUseLocation.UPPER_BOUND, TypeUseLocation.LOWER_BOUND })
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE_PARAMETER, ElementType.TYPE_USE })
@ImplicitFor(literals = { LiteralKind.NULL }, typeNames = { Void.class })
@SubtypeOf({})
public @interface MaybeAliased {
}
