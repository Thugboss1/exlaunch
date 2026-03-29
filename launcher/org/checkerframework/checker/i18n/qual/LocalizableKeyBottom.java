// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.i18n.qual;

import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.LiteralKind;
import org.checkerframework.framework.qual.ImplicitFor;
import org.checkerframework.framework.qual.TypeUseLocation;
import org.checkerframework.framework.qual.TargetLocations;
import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;
import org.checkerframework.framework.qual.SubtypeOf;

@SubtypeOf({ LocalizableKey.class })
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
@TargetLocations({ TypeUseLocation.EXPLICIT_LOWER_BOUND, TypeUseLocation.EXPLICIT_UPPER_BOUND })
@ImplicitFor(typeNames = { Void.class }, literals = { LiteralKind.NULL })
@DefaultFor({ TypeUseLocation.LOWER_BOUND })
public @interface LocalizableKeyBottom {
}
