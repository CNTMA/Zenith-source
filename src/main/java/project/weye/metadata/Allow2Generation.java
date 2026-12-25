package project.weye.metadata;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.CONSTRUCTOR})
public @interface Allow2Generation {
    GenerationLevel level() default GenerationLevel.FAST;
    boolean ignoreVirtualization() default false;

    enum GenerationLevel {
        FAST, BALANCED, MAX, RAW
    }
}
