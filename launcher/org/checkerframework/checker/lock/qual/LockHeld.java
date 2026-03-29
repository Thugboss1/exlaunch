// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.lock.qual;

import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import java.lang.annotation.Documented;
import org.checkerframework.framework.qual.InvisibleQualifier;
import org.checkerframework.framework.qual.SubtypeOf;

@SubtypeOf({ LockPossiblyHeld.class })
@InvisibleQualifier
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({})
public @interface LockHeld {
}
