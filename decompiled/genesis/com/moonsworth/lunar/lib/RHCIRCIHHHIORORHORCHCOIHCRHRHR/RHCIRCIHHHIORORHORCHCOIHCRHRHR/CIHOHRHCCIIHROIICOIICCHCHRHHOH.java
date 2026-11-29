package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
public @interface CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   String value() default "";

   IOHOIRHOROHCIHROHHIIOROHCOHCCO CIRIRHHOICRCCICOOOCCOOOCHCCIIC() default IOHOIRHOROHCIHROHHIIOROHCOHCCO.DEFAULT;

   public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements OROIHROHIRIOOOCCICOOOICHRCOCHI<CIHOHRHCCIIHROIICOIICCHCHRHHOH>, Serializable {
      private static final long RRHOCRCIHIIRROHCRIHORIICIIHHHC = 1L;
      protected static final CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR HCRCHHICCOCOORCCRHHOIOHICROIIC = new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         null, null
      );
      protected final Object ORRCHOOHIIHCRRORORHHHOORRHICCI;
      protected final Boolean IOIOICIOCHRHIICROIRCHIRCHIHOOO;

      protected RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, Boolean var2) {
         this.ORRCHOOHIIHCRRORORHHHOORRHICCI = var1;
         this.IOIOICIOCHRHIICROIRCHIRCHIHOOO = var2;
      }

      @Override
      public Class<CIHOHRHCCIIHROIICOIICCHCHRHHOH> HIOICCHCICIIICCRCOCIOOCIOOCROI() {
         return CIHOHRHCCIIHROIICOIICCHCHRHHOH.class;
      }

      public static CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RIICRIIRHCCRIORHRCHIRRCCIHOROO() {
         return HCRCHHICCOCOORCCRHHOIOHICROIIC;
      }

      public static CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var0, Boolean var1) {
         if ("".equals(var0)) {
            var0 = null;
         }

         return OROIHROHIRIOOOCCICOOOICHRCOCHI(var0, var1)
            ? HCRCHHICCOCOORCCRHHOIOHICROIIC
            : new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1);
      }

      public static CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIHOHRHCCIIHROIICOIICCHCHRHHOH var0) {
         return var0 == null ? HCRCHHICCOCOORCCRHHOIOHICROIIC : RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0.value(), var0.CIRIRHHOICRCCICOOOCCOOOCHCCIIC().asBoolean());
      }

      public static CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR IHHRCHCHIHOHRCHICRICRRIHHICOII(Object var0) {
         return RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, null);
      }

      public CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR OORIRROCORORHCOOOOIRHHCHOHHICI(Object var1) {
         if (var1 == null) {
            if (this.ORRCHOOHIIHCRRORORHHHOORRHICCI == null) {
               return this;
            }
         } else if (var1.equals(this.ORRCHOOHIIHCRRORORHHHOORRHICCI)) {
            return this;
         }

         return new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, this.IOIOICIOCHRHIICROIRCHIRCHIHOOO);
      }

      public CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR CICIRIHIHICHRCICCCHORCIHCORROO(Boolean var1) {
         if (var1 == null) {
            if (this.IOIOICIOCHRHIICROIRCHIRCHIHOOO == null) {
               return this;
            }
         } else if (var1.equals(this.IOIOICIOCHRHIICROIRCHIRCHIHOOO)) {
            return this;
         }

         return new CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.ORRCHOOHIIHCRRORORHHHOORRHICCI, var1);
      }

      public Object IHICHORIRHORRHCOIIIHRICHRCOIHH() {
         return this.ORRCHOOHIIHCRRORORHHHOORRHICCI;
      }

      public Boolean OCCHRHHRCCHRHCIIOOICIOHCRHHIHI() {
         return this.IOIOICIOCHRHIICROIRCHIRCHIHOOO;
      }

      public boolean hasId() {
         return this.ORRCHOOHIIHCRRORORHHHOORRHICCI != null;
      }

      public boolean IIHIOIOROOORCRHICOHOCORHCORCCR(boolean var1) {
         return this.IOIOICIOCHRHIICROIRCHIRCHIHOOO == null ? var1 : this.IOIOICIOCHRHIICROIRCHIRCHIHOOO;
      }

      @Override
      public String toString() {
         return String.format("JacksonInject.Value(id=%s,useInput=%s)", this.ORRCHOOHIIHCRRORORHHHOORRHICCI, this.IOIOICIOCHRHIICROIRCHIRCHIHOOO);
      }

      @Override
      public int hashCode() {
         int var1 = 1;
         if (this.ORRCHOOHIIHCRRORORHHHOORRHICCI != null) {
            var1 += this.ORRCHOOHIIHCRRORORHHHOORRHICCI.hashCode();
         }

         if (this.IOIOICIOCHRHIICROIRCHIRCHIHOOO != null) {
            var1 += this.IOIOICIOCHRHIICROIRCHIRCHIHOOO.hashCode();
         }

         return var1;
      }

      @Override
      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (var1 == null) {
            return false;
         } else {
            if (var1.getClass() == this.getClass()) {
               CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = (CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
               if (IOHOIRHOROHCIHROHHIIOROHCOHCCO.equals(this.IOIOICIOCHRHIICROIRCHIRCHIHOOO, var2.IOIOICIOCHRHIICROIRCHIRCHIHOOO)) {
                  if (this.ORRCHOOHIIHCRRORORHHHOORRHICCI == null) {
                     return var2.ORRCHOOHIIHCRRORORHHHOORRHICCI == null;
                  }

                  return this.ORRCHOOHIIHCRRORORHHHOORRHICCI.equals(var2.ORRCHOOHIIHCRRORORHHHOORRHICCI);
               }
            }

            return false;
         }
      }

      private static boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(Object var0, Boolean var1) {
         return var0 == null && var1 == null;
      }
   }
}
