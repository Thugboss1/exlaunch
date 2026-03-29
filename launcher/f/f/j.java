// 
// Decompiled by Procyon v0.6.0
// 

package f.f;

import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import f.f.f.a;
import java.lang.annotation.Documented;

@Documented
@a(applicableTo = String.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface j {
    int k() default 0;
    
    @H
    String k();
}
