package com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import lombok.Generated;
import lombok.NonNull;

public class CRRCORCHIOCRROCCCHRORCOORCCRCI {
   public static final CRRCORCHIOCRROCCCHRORCOORCCRCI CIOCHOCIORCIIRRIHIRCHHICHHIOCC = new CRRCORCHIOCRROCCCHRORCOORCCRCI(
      new OROIHROHIRIOOOCCICOOOICHRCOCHI('V')
   );
   @NonNull
   CRROROCORRCIRRHIIORHICIRIHICIH CHOIOIRHIHCCOIOIORCOIHCOHROOOH;
   @Nullable
   List<CRRCORCHIOCRROCCCHRORCOORCCRCI> params = null;

   public void ORHIICHHOORORCHROCCICIIICCRHHI(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      if (this.params == null) {
         this.params = new ArrayList<>();
      }

      this.params.add(var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      if (this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH instanceof ORHIICHHOORORCHROCCICIIICCRHHI var2) {
         var1.append("L").append(var2.name());
      } else {
         var1.append(this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH.getDescriptor());
      }

      if (this.params != null && !this.params.isEmpty()) {
         var1.append('<');

         for (CRRCORCHIOCRROCCCHRORCOORCCRCI var6 : this.params) {
            if (var6 != this) {
               if (var6 instanceof RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var4) {
                  var1.append("T").append(var4.OHHHCRCCIRIORHCRHCOIOOHRRICCRO).append(";");
               } else {
                  var1.append(var6);
               }
            }
         }

         var1.append(">");
      }

      if (this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH instanceof ORHIICHHOORORCHROCCICIIICCRHHI) {
         var1.append(';');
      }

      return var1.toString();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 instanceof CRRCORCHIOCRROCCCHRORCOORCCRCI var2) {
         if (!this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH.equals(var2.CHOIOIRHIHCCOIOIORCOIHCOHROOOH)) {
            return false;
         } else if (this.params == null) {
            return var2.params == null;
         } else if (var2.params == null) {
            return false;
         } else if (this.params.size() != var2.params.size()) {
            return false;
         } else {
            for (int var3 = 0; var3 < this.params.size(); var3++) {
               CRRCORCHIOCRROCCCHRORCOORCCRCI var4 = this.params.get(var3);
               CRRCORCHIOCRROCCCHRORCOORCCRCI var5 = var2.params.get(var3);
               if (var4 != this && var5 != var2 && var4 != var5 && !var4.equals(var5)) {
                  return false;
               }
            }

            return true;
         }
      } else {
         return false;
      }
   }

   @NonNull
   @Generated
   public CRROROCORRCIRRHIIORHICIRIHICIH CRCCOIRICORCIRIRRRROCIOHRIIHRI() {
      return this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH;
   }

   @Nullable
   @Generated
   public List<CRRCORCHIOCRROCCCHRORCOORCCRCI> getParams() {
      return this.params;
   }

   @Generated
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(@NonNull CRROROCORRCIRRHIIORHICIRIHICIH var1) {
      if (var1 == null) {
         throw new NullPointerException("typeDesc is marked non-null but is null");
      } else {
         this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH = var1;
      }
   }

   @Generated
   public void setParams(@Nullable List<CRRCORCHIOCRROCCCHRORCOORCCRCI> var1) {
      this.params = var1;
   }

   @Generated
   public CRRCORCHIOCRROCCCHRORCOORCCRCI(@NonNull CRROROCORRCIRRHIIORHICIRIHICIH var1) {
      if (var1 == null) {
         throw new NullPointerException("typeDesc is marked non-null but is null");
      } else {
         this.CHOIOIRHIHCCOIOIORCOIHCOHROOOH = var1;
      }
   }
}
