package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.core.BlockPos;
import net.minecraft.core.SectionPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.world.item.component.ResolvableProfile;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.SkullBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({SkullBlockEntity.class})
public abstract class OOIOHIROHHHOCIRHHIIIRROOOCHOCR
   extends BlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI,
   com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public boolean isAnimating$v1_19_3;
   @Shadow
   public boolean isMovingMouth$v1_16_1;
   @Shadow
   public ResolvableProfile owner$v1_20_5;
   @Shadow
   public GameProfile owner$v1_16_1;

   public boolean lunar$supportsTurbo() {
      return true;
   }

   public boolean bridge$canTurbo() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15 ? !this.isAnimating$v1_19_3 : !this.isMovingMouth$v1_16_1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"dragonHeadAnimation$v1_17_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/SkullBlockEntity;isMovingMouth$v1_16_1:Z",
         ordinal = 0
      )}
   )
   private static void lunar$onAnimateEnable$v1_17_0(Level var0, BlockPos var1, BlockState var2, SkullBlockEntity var3, CallbackInfo var4) {
      if (var0.isClientSide && !var3.isMovingMouth$v1_16_1) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3).bridge$stopTurbo();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 14
   )
   @Inject(
      method = {"dragonHeadAnimation$v1_17_0"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/SkullBlockEntity;isMovingMouth$v1_16_1:Z",
         ordinal = 1
      )}
   )
   private static void lunar$onAnimateDisable$v1_17_0(Level var0, BlockPos var1, BlockState var2, SkullBlockEntity var3, CallbackInfo var4) {
      if (var0.isClientSide && var3.isMovingMouth$v1_16_1) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3).bridge$triggerRebuild(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"animation$v1_19_3"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/SkullBlockEntity;isAnimating$v1_19_3:Z",
         ordinal = 0
      )}
   )
   private static void lunar$onAnimateEnable$v1_19_3(Level var0, BlockPos var1, BlockState var2, SkullBlockEntity var3, CallbackInfo var4) {
      if (var0.isClientSide && !var3.isAnimating$v1_19_3) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3).bridge$stopTurbo();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15
   )
   @Inject(
      method = {"animation$v1_19_3"},
      at = {@At(
         value = "FIELD",
         target = "Lnet/minecraft/world/level/block/entity/SkullBlockEntity;isAnimating$v1_19_3:Z",
         ordinal = 1
      )}
   )
   private static void lunar$onAnimateDisable$v1_19_3(Level var0, BlockPos var1, BlockState var2, SkullBlockEntity var3, CallbackInfo var4) {
      if (var0.isClientSide && var3.isAnimating$v1_19_3) {
         ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3).bridge$triggerRebuild(true);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public void setChanged() {
      super.setChanged();
      this.lunar$scheduleSkinGatedRebuild();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Inject(
      method = {"applyImplicitComponents$v1_21_5"},
      at = {@At("TAIL")}
   )
   private void lunar$onApplyComponents$v1_21_5(DataComponentGetter var1, CallbackInfo var2) {
      this.lunar$scheduleSkinGatedRebuild();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"loadAdditional$v1_21_6"},
      at = {@At("TAIL")}
   )
   private void lunar$onLoadAdditional$v1_21_6(ValueInput var1, CallbackInfo var2) {
      this.lunar$scheduleSkinGatedRebuild();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Unique
   private void lunar$scheduleSkinGatedRebuild() {
      if (this.level != null
         && this.level.isClientSide
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().IRIRIHOHHHIOICICHHICOHROHRCOII().CRHHOCCICHCIOOHROCCIRCHHCRHRRR() != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
            .bridge$schedule(
               () -> {
                  if (this.lunar$isOwnerSkinLoaded()) {
                     this.bridge$triggerRebuild(true);
                  } else {
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
                        .IRIRIHOHHHIOICICHHICOHROHRCOII()
                        .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.BLOCK_ENTITIES,
                           this,
                           2
                        );
                  }
               }
            );
      }
   }

   public int bridge$attemptTurbo() {
      return this.lunar$isOwnerSkinLoaded() ? -1 : 10;
   }

   @Unique
   private boolean lunar$isOwnerSkinLoaded() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.owner$v1_20_5
         );
      } else {
         GameProfile var1 = this.owner$v1_16_1;
         return var1 == null
            || OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
               .bridge$getSkinManager()
               .bridge$isSkinLoaded((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1);
      }
   }

   public <ID> ID bridge$getId() {
      return (ID)SectionPos.of(this.worldPosition);
   }
}
