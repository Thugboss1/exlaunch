// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.common.aliasing.qual;

import org.checkerframework.framework.qual.InvisibleQualifier;
import org.checkerframework.framework.qual.SubtypeOf;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import java.lang.annotation.Documented;

@Documented
@DefaultQualifierInHierarchy
@Retention(RetentionPolicy.RUNTIME)
@Target({})
@SubtypeOf({ LeakedToResult.class })
@InvisibleQualifier
public @interface MaybeLeaked {
}
