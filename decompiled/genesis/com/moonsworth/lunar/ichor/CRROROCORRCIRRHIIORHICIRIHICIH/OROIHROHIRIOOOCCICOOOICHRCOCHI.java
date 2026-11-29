package com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH;

import org.cadixdev.bombe.type.BaseType;

public record OROIHROHIRIOOOCCICOOOICHRCOCHI() implements CRROROCORRCIRRHIIORHICIRIHICIH {
   private final BaseType IIRCOHHHOCOIOIIIHCCOCOCCOCCIRI;

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(char var1) {
      this(BaseType.getFromKey(var1));
   }

   public OROIHROHIRIOOOCCICOOOICHRCOCHI(BaseType var1) {
      this.IIRCOHHHOCOIOIIIHCCOCOCCOCCIRI = var1;
   }

   @Override
   public String getDescriptor() {
      return String.valueOf(this.IIRCOHHHOCOIOIIIHCCOCOCCOCCIRI == null ? 'V' : this.IIRCOHHHOCOIOIIIHCCOCOCCOCCIRI.getKey());
   }

   public BaseType RHOICIRIICROIHOHROHCICCRRORICO() {
      return this.IIRCOHHHOCOIOIIIHCCOCOCCOCCIRI;
   }
}
