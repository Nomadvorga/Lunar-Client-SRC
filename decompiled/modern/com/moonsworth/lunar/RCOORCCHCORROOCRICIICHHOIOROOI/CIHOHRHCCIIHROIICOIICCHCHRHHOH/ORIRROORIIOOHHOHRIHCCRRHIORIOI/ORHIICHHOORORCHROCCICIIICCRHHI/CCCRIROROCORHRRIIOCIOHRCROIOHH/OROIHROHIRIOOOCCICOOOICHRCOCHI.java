package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ItemEntity.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Final
   @Shadow
   public float bobOffs;

   @Shadow
   public abstract ItemStack getItem();

   public float bridge$getBobOffset() {
      return this.bobOffs;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getItemState() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)this.getItem();
   }

   public int bridge$renderCount() {
      int var1 = this.getItem().getCount();
      if (var1 <= 1) {
         return 1;
      } else if (var1 <= 16) {
         return 2;
      } else if (var1 <= 32) {
         return 3;
      } else {
         return var1 <= 48 ? 4 : 5;
      }
   }

   public int bridge$renderSeed() {
      return this.getItem().isEmpty() ? 187 : Item.getId(this.getItem().getItem()) + this.getItem().getDamageValue();
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getItemStack() {
      return this.bridge$getItemState();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBakedModel() {
      RCOORCCHCORROOCRICIICHHOIOROOI var1 = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
         .bridge$getRenderItem();
      return var1.bridge$getItemModelShaper().bridge$getItemModel((IROORICIORORHHCIRCHOCRHIOOCHHR)this.getItem());
   }
}
