// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.fenum.qual;

import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.LiteralKind;
import org.checkerframework.framework.qual.ImplicitFor;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.TypeUseLocation;
import org.checkerframework.framework.qual.TargetLocations;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Documented;

@Documented
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
@TargetLocations({ TypeUseLocation.EXPLICIT_LOWER_BOUND, TypeUseLocation.EXPLICIT_UPPER_BOUND })
@SubtypeOf({})
@Retention(RetentionPolicy.RUNTIME)
@ImplicitFor(literals = { LiteralKind.NULL }, typeNames = { Void.class })
@DefaultFor({ TypeUseLocation.LOWER_BOUND })
public @interface FenumBottom {
}
