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
@a(applicableTo = CharSequence.class)
@Retention(RetentionPolicy.RUNTIME)
public @interface M {
    String k();
    
    c k() default c.ALWAYS;
}
