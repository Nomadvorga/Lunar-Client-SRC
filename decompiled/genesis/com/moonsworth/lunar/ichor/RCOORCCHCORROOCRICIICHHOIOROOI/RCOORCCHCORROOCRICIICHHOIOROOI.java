package com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.ichor.util.OCHHHRRCORHOOIICIROCOCIORICCOH;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.CLASS)
@Target({ElementType.TYPE, ElementType.METHOD, ElementType.FIELD})
@OCHHHRRCORHOOIICIROCOCIORICCOH
public @interface RCOORCCHCORROOCRICIICHHOIOROOI {
   String[] present() default {};

   String[] absent() default {};

   com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI available() default @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
}
