package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public @interface CRORHCOICCROICICCIOHROHOCIROOR {
   String HCIRHCOCIHRCRIHOCHCIIICOHCRCHR = "";
   int HHRIRCCOIHCRRRCICCHHCCCIIOOOHO = -1;

   String value() default "";

   String namespace() default "";

   boolean required() default false;

   int index() default -1;

   String IOORCHOHCRHIHOCHIIRHCCHOCRHRIO() default "";

   CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR CIOOIHRHICCCIOIOOOHHRROHCIRIHI() default CRORHCOICCROICICCIOHROHOCIROOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.AUTO;

   public static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      AUTO,
      READ_ONLY,
      WRITE_ONLY,
      READ_WRITE;
   }
}
