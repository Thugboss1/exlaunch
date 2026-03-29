// 
// Decompiled by Procyon v0.6.0
// 

package f.f;

import f.f.f.c;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Retention;
import f.f.f.a;
import java.lang.annotation.Documented;

@Documented
@a(applicableTo = Number.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface C {
    c k() default c.ALWAYS;
}
