package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import net.minecraft.client.renderer.entity.state.ItemEntityRenderState;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 27
)
@Mixin({ItemEntityRenderState.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH,
   com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   public float bobOffset;
   @Shadow
   public ItemStack item$v1_21_2;
   @Shadow
   public BakedModel itemModel$v1_21_2;
   @Unique
   private int lunar$id;
   @Unique
   private double lunar$rotationYaw;
   @Unique
   private boolean lunar$isOnGround;

   public float bridge$getBobOffset() {
      return this.bobOffset;
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getItemState() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)this.item$v1_21_2;
   }

   public int bridge$renderCount() {
      int var1 = this.item$v1_21_2.getCount();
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
      return this.item$v1_21_2.isEmpty() ? 187 : Item.getId(this.item$v1_21_2.getItem()) + this.item$v1_21_2.getDamageValue();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getBakedModel() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.itemModel$v1_21_2;
   }

   public int bridge$getEntityId() {
      return this.lunar$id;
   }

   public double bridge$getRotationYaw() {
      return this.lunar$rotationYaw;
   }

   public boolean bridge$isOnGround() {
      return this.lunar$isOnGround;
   }

   @Override
   public void lunar$extractItemState(ItemEntity var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1;
      this.lunar$id = var2.bridge$getEntityId();
      this.lunar$rotationYaw = var2.bridge$getRotationYaw();
      this.lunar$isOnGround = var2.bridge$isOnGround();
   }
}
