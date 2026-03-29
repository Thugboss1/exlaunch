// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.checker.signature.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import org.checkerframework.framework.qual.PolymorphicQualifier;
import java.lang.annotation.Documented;

@Documented
@PolymorphicQualifier(SignatureUnknown.class)
@Retention(RetentionPolicy.RUNTIME)
@Target({ ElementType.TYPE_USE, ElementType.TYPE_PARAMETER })
public @interface PolySignature {
}
