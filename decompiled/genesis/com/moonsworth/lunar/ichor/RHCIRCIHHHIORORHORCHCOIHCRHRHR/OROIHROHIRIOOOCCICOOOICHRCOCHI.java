package com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Documented
@Retention(RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.ichor.util.OCHHHRRCORHOOIICIROCOCIORICCOH
public @interface OROIHROHIRIOOOCCICOOOICHRCOCHI {
   int[] value() default {};

   int min() default -1;

   int max() default -1;

   boolean inverted() default false;

   boolean onReturn() default false;

   boolean devOnly() default false;
}
