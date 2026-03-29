// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.framework.util;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import org.checkerframework.framework.qual.DefaultQualifierInHierarchy;
import org.checkerframework.framework.qual.SubtypeOf;
import org.checkerframework.framework.qual.InvisibleQualifier;

@InvisibleQualifier
@SubtypeOf({})
@DefaultQualifierInHierarchy
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
public @interface PurityUnqualified {
}
