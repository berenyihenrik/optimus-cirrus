package optimus.platform.annotations.internal;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface EntityMetaDataAnnotation {
  boolean isStorable() default false;
  boolean isTrait() default false;
  boolean isObject() default false;
  boolean projected() default false;
  boolean fullTextSearch() default false;
  boolean monoTemporal() default false;
  int slotNumber() default -1;
  boolean explicitSlotNumber() default false;
}
