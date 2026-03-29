// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.lock.qual;

import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.DefaultInUncheckedCodeFor;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchyInUncheckedCode;
import org.checkerframework.framework.qual.TypeUseLocation;
import org.checkerframework.framework.qual.DefaultFor;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import java.lang.annotation.Documented;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.InvisibleQualifier;

@InvisibleQualifier
@SubtypeOf({})
@Documented
@DefaultQualifierInHierarchy
@DefaultFor({ TypeUseLocation.LOWER_BOUND })
@DefaultQualifierInHierarchyInUncheckedCode
@DefaultInUncheckedCodeFor({ TypeUseLocation.PARAMETER, TypeUseLocation.LOWER_BOUND })
@Retention(RetentionPolicy.RUNTIME)
@Target({})
public @interface LockPossiblyHeld {
}
