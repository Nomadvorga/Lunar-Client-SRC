package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import javax.annotation.Nullable;
import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({LivingEntityRenderState.class})
public abstract class CRROROCORRCIRRHIIORHICIRIHICIH
   extends EntityRenderState
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI,
   com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public boolean isInvisibleToPlayer;
   @Shadow
   @Nullable
   public Direction bedOrientation;
   @Shadow
   public float deathTime;
   @Shadow
   public float bodyRot;
   @Shadow
   public float scale;
   @Shadow
   public float ageScale;
   @Shadow
   public boolean isBaby;
   @Shadow
   public boolean isInWater;
   @Shadow
   public boolean isAutoSpinAttack;
   @Shadow
   public boolean appearsGlowing$v1_21_2;
   @Shadow
   public ItemStack headItem$v1_21_2;
   @Shadow
   public boolean hasRedOverlay;
   @Shadow
   public Component customName$v1_21_2;
   @Unique
   private int lunar$hurtTime;
   @Unique
   private float lunar$scale = 1.0F;
   @Unique
   private boolean lunar$isInLava;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Unique
   public com.moonsworth.lunar.lib.adventure.text.Component lunar$customName;

   public boolean bridge$isInvisibleToPlayer() {
      return this.isInvisibleToPlayer;
   }

   public boolean bridge$isSleeping() {
      return this.bedOrientation != null;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getBedOrientation() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.byId(
         this.bedOrientation.ordinal()
      );
   }

   public float bridge$getDeathTime() {
      return this.deathTime;
   }

   public int bridge$getHurtTime() {
      return this.lunar$hurtTime;
   }

   public float bridge$getBodyRot() {
      return this.bodyRot;
   }

   public float bridge$getScale() {
      return this.scale;
   }

   public float bridge$getAgeScale() {
      return this.ageScale;
   }

   public void bridge$setLunarScale(float var1) {
      this.lunar$scale = var1;
   }

   public float bridge$getLunarScale() {
      return this.lunar$scale;
   }

   public boolean bridge$isBaby() {
      return this.isBaby;
   }

   public boolean bridge$isInWater() {
      return this.isInWater;
   }

   public boolean bridge$isInLava() {
      return this.lunar$isInLava;
   }

   public boolean bridge$isAutoSpinAttack() {
      return this.isAutoSpinAttack;
   }

   public boolean bridge$isGlowing() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.appearsGlowing$v1_21_9() : this.appearsGlowing$v1_21_2;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 27
   )
   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getHeadItem() {
      return (IROORICIORORHHCIRCHOCRHIOOCHHR)this.headItem$v1_21_2;
   }

   public boolean bridge$hasRedOverlay() {
      return this.hasRedOverlay;
   }

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getCustomName() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return this.lunar$customName;
      } else {
         return this.customName$v1_21_2 == null
            ? null
            : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.customName$v1_21_2
            );
      }
   }

   @Override
   public void lunar$extractLivingEntity(LivingEntity var1) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var2 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var1;
      this.lunar$hurtTime = var2.bridge$getHurtTime();
      this.lunar$isInLava = var2.bridge$isInLava();
      com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var2, this.scale
               )
         );
      if (var3 != null) {
         this.bridge$setLunarScale(var3.getScale() / this.scale);
         this.scale = var3.getScale();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
         this.bridge$setLunarScale(1.0F);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.lunar$customName = var2.bridge$getCustomName();
      }
   }
}
