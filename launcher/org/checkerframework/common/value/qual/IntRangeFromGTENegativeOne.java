// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.common.value.qual;

import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.SubtypeOf;

@SubtypeOf({ UnknownVal.class })
@Retention(RetentionPolicy.SOURCE)
@Target({})
public @interface IntRangeFromGTENegativeOne {
}
