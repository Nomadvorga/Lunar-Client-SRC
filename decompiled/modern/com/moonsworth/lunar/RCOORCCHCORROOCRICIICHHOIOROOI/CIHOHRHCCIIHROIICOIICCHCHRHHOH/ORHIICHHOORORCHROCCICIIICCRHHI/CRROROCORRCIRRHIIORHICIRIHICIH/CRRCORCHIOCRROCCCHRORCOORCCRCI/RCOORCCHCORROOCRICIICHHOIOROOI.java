package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.Supplier;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.ItemStackRenderState.LayerRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
@Mixin({ItemStackRenderState.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Shadow
   public int activeLayerCount;
   @Shadow
   public ItemDisplayContext displayContext;
   @Shadow
   public boolean isLeftHand$v1_21_4;
   @Shadow
   public LayerRenderState[] layers;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI lunar$itemType;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH lunar$itemMaterial;
   @Unique
   private boolean lunar$hasCustomModel;
   @Unique
   private String lunar$itemRegistryName;
   @Unique
   @Nullable
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR lunar$armorState;
   @Unique
   private Supplier<String> lunar$displayName;
   @Unique
   private String lunar$cached$displayName;
   @Unique
   private boolean lunar$itemInUse;

   @Shadow
   public abstract boolean isEmpty();

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$displayContext() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.VALUES[this.displayContext
         .getId()];
   }

   public boolean bridge$isLeftHand() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.displayContext.leftHand$v1_21_5() : this.isLeftHand$v1_21_4;
   }

   public int bridge$activeLayerCount() {
      return this.activeLayerCount;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI[] bridge$layers() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI[])this.layers;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getLunarItemType() {
      return this.lunar$itemType;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getLunarItemMaterial() {
      return this.lunar$itemMaterial;
   }

   public String bridge$getItemRegistryName() {
      return this.lunar$itemRegistryName;
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getArmorState() {
      return this.lunar$armorState;
   }

   public String bridge$getDisplayName() {
      return this.lunar$cached$displayName != null ? this.lunar$cached$displayName : (this.lunar$cached$displayName = this.lunar$displayName.get());
   }

   public boolean bridge$isItemInUse() {
      return this.lunar$itemInUse;
   }

   public boolean bridge$isEmpty() {
      return this.isEmpty();
   }

   public void bridge$extractRenderStates(
      IROORICIORORHHCIRCHOCRHIOOCHHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var3 = var1.bridge$getItem();
      this.lunar$itemType = var1.bridge$getLunarItemType();
      this.lunar$itemMaterial = var1.bridge$getLunarItemMaterial();
      this.lunar$hasCustomModel = var1.bridge$hasCustomModel();
      this.lunar$itemRegistryName = var3.bridge$getRegistryName();
      this.lunar$armorState = var1.bridge$getArmorState();
      this.lunar$displayName = var1::bridge$getDisplayName;
      this.lunar$cached$displayName = null;
      this.lunar$itemInUse = var2 != null && this.lunar$isHandInUse((LivingEntity)var2);
   }

   public boolean bridge$hasCustomModel() {
      return this.lunar$hasCustomModel;
   }

   @Unique
   private boolean lunar$isHandInUse(LivingEntity var1) {
      if (!var1.isUsingItem()) {
         return false;
      } else {
         boolean var2 = this.displayContext == ItemDisplayContext.FIRST_PERSON_LEFT_HAND || this.displayContext == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;
         boolean var3 = this.displayContext == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND || this.displayContext == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND;
         if (!var2 && !var3) {
            return false;
         } else {
            HumanoidArm var4 = var1.getUsedItemHand() == InteractionHand.MAIN_HAND ? var1.getMainArm() : var1.getMainArm().getOpposite();
            return var4 == HumanoidArm.LEFT == var2;
         }
      }
   }
}
