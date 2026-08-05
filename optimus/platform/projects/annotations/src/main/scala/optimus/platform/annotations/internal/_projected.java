package optimus.platform.annotations.internal;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface _projected {
  boolean queryable() default false;
}
