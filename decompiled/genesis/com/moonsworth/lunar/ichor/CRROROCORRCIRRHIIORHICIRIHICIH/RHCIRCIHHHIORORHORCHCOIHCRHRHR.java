package com.moonsworth.lunar.ichor.CRROROCORRCIRRHIIORHICIRIHICIH;

import lombok.Generated;

class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CRROROCORRCIRRHIIORHICIRIHICIH {
   protected CIHOHRHCCIIHROIICOIICCHCHRHHOH CCOIHOOOCRCCRCIRICOOOOHICRHCCH;

   @Override
   public String getDescriptor() {
      return "[".repeat(this.CCOIHOOOCRCCRCIRICOOOOHICRHCCH.depth)
         + this.CCOIHOOOCRCCRCIRICOOOOHICRHCCH.RICHIOHIORROORHIHCORRCCHHOICCI.CRCCOIRICORCIRIRRRROCIOHRIIHRI().getDescriptor();
   }

   @Generated
   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR var2)) {
         return false;
      } else if (!var2.canEqual(this)) {
         return false;
      } else {
         CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = this.CCOIHOOOCRCCRCIRICOOOOHICRHCCH;
         CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = var2.CCOIHOOOCRCCRCIRICOOOOHICRHCCH;
         return var3 == null ? var4 == null : var3.equals(var4);
      }
   }

   @Generated
   protected boolean canEqual(Object var1) {
      return var1 instanceof RHCIRCIHHHIORORHORCHCOIHCRHRHR;
   }

   @Generated
   @Override
   public int hashCode() {
      byte var1 = 59;
      byte var2 = 1;
      CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = this.CCOIHOOOCRCCRCIRICOOOOHICRHCCH;
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }
}
