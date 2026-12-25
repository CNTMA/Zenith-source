package org.zenith;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface ModuleInfo {
   String name();

   ModuleCategory category();

   String description();

   boolean ll111IlI111lllIIIlIl() default false;

   String llIlIll11111lIllllIIlIII1() default "";

   boolean llIIl1lllllII() default false;
}
