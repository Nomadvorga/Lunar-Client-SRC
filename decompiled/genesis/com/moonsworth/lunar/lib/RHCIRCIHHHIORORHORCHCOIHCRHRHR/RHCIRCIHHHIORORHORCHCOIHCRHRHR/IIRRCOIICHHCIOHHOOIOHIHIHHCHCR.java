package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public @interface IIRRCOIICHHCIOHHOOIOHIHIHHCHCR {
   String[] value() default {};

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements OROIHROHIRIOOOCCICOOOICHRCOCHI<IIRRCOIICHHCIOHHOOIOHIHIHHCHCR>, Serializable {
      private static final long HOCORHHIIRCOCCCCROCOHOCHOCHHCC = 1L;
      protected static final IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR ICRRRCHCCRORHOORCOCCRIRCHOHCOO = new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         null
      );
      protected final Set<String> IRHCIICOIOHRCHIHIOROOHRRHRRCRR;

      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(Set<String> var1) {
         this.IRHCIICOIOHRCHIHIOROOHRRHRRCRR = var1;
      }

      public static IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(IIRRCOIICHHCIOHHOOIOHIHIHHCHCR var0) {
         return var0 == null
            ? ICRRRCHCCRORHOORCOCCRIRCHOHCOO
            : new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(OOIORHOIHRHICOHHCCCRHHICRORRII(var0.value()));
      }

      public static IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR IIOOORCIIRCHIOCHOICIICORCHCRIC() {
         return ICRRRCHCCRORHOORCOCCRIRCHOHCOO;
      }

      @Override
      public Class<IIRRCOIICHHCIOHHOOIOHIHIHHCHCR> HIOICCHCICIIICCRCOCIOOCIOOCROI() {
         return IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.class;
      }

      public Set<String> OIOHOHOORCHORIHROHORCRCICOHOHR() {
         return this.IRHCIICOIOHRCHIHIOROOHRRHRRCRR;
      }

      public IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
      ) {
         Set var2;
         if (var1 != null && (var2 = var1.OIOHOHOORCHORIHROHORCRCICOHOHR()) != null) {
            if (this.IRHCIICOIOHRCHIHIOROOHRRHRRCRR == null) {
               return var1;
            } else {
               HashSet var3 = new HashSet();

               for (String var5 : var2) {
                  if (this.IRHCIICOIOHRCHIHIOROOHRRHRRCRR.contains(var5)) {
                     var3.add(var5);
                  }
               }

               return new IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var3);
            }
         } else {
            return this;
         }
      }

      @Override
      public String toString() {
         return String.format("JsonIncludeProperties.Value(included=%s)", this.IRHCIICOIOHRCHIHIOROOHRRHRRCRR);
      }

      @Override
      public int hashCode() {
         return this.IRHCIICOIOHRCHIHIOROOHRRHRRCRR == null ? 0 : this.IRHCIICOIOHRCHIHIOROOHRRHRRCRR.size();
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else {
            return var1 == null
               ? false
               : var1.getClass() == this.getClass()
                  && CRRCORCHIOCRROCCCHRORCOORCCRCI(
                     this.IRHCIICOIOHRCHIHIOROOHRRHRRCRR, ((IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1).IRHCIICOIOHRCHIHIOROOHRRHRRCRR
                  );
         }
      }

      private static boolean CRRCORCHIOCRROCCCHRORCOORCCRCI(Set<String> var0, Set<String> var1) {
         return var0 == null ? var1 == null : var0.equals(var1);
      }

      private static Set<String> OOIORHOIHRHICOHHCCCRHHICRORRII(String[] var0) {
         if (var0 != null && var0.length != 0) {
            HashSet var1 = new HashSet(var0.length);

            for (String var5 : var0) {
               var1.add(var5);
            }

            return var1;
         } else {
            return Collections.emptySet();
         }
      }
   }
}
