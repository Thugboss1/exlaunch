// 
// Decompiled by Procyon v0.6.0
// 

package org.checkerframework.common.value.qual;

import java.lang.annotation.ElementType;
import java.lang.annotation.Target;
import java.lang.annotation.Inherited;

@Inherited
@Target({ ElementType.TYPE })
public @interface MinLenFieldInvariant {
    int[] minLen();
    
    String[] field();
}
