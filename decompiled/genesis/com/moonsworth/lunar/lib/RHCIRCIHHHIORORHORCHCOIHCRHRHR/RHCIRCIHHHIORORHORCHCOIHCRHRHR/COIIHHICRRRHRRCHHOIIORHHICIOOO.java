package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public @interface COIIHHICRRRHRRCHHOIIORHHICIOOO {
   COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI OIOCHCOICIRICCICHCHIHHOORRICIC();

   COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR HOROHCCCIHHOCIIROHCHRHRRCIIOCR() default COIIHHICRRRHRRCHHOIIORHHICIOOO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.PROPERTY;

   String OHCHOOHCCCCHIRRHCHCROOCRIICOHR() default "";

   Class<?> RHHIROHOHOOOOHCORRRCHCHIIIOCOI() default COIIHHICRRRHRRCHHOIIORHHICIOOO.class;

   boolean HOHRCRROHIOROOHHIOIOHCHRCORRRC() default false;

   @Deprecated
   public abstract static class ORHIICHHOORORCHROCCICIIICCRHHI {
   }

   public static enum OROIHROHIRIOOOCCICOOOICHRCOCHI {
      NONE(null),
      CLASS("@class"),
      MINIMAL_CLASS("@c"),
      NAME("@type"),
      DEDUCTION(null),
      CUSTOM(null);

      private final String _defaultPropertyName;

      private OROIHROHIRIOOOCCICOOOICHRCOCHI(String var3) {
         this._defaultPropertyName = var3;
      }

      public String getDefaultPropertyName() {
         return this._defaultPropertyName;
      }
   }

   public static enum RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      PROPERTY,
      WRAPPER_OBJECT,
      WRAPPER_ARRAY,
      EXTERNAL_PROPERTY,
      EXISTING_PROPERTY;
   }
}
