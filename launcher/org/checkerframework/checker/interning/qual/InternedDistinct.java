// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.interning.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;
import org.checkerframework.framework.qual.LiteralKind;
import org.checkerframework.framework.qual.ImplicitFor;
import org.checkerframework.framework.qual.TypeUseLocation;
import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.SubtypeOf;

@SubtypeOf({ Interned.class })
@DefaultFor({ TypeUseLocation.LOWER_BOUND })
@ImplicitFor(literals = { LiteralKind.NULL }, typeNames = { Void.class })
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
public @interface InternedDistinct {
}
