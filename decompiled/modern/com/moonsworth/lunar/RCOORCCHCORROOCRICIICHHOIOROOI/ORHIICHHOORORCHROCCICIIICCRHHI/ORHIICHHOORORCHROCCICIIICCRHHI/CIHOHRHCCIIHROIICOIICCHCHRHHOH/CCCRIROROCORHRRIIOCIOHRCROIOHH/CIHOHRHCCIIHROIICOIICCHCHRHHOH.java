package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.authlib.GameProfile;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.UUID;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.ClientAsset_v1_21_9.ResourceTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.entity.player.PlayerSkin.Model;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({PlayerInfo.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public abstract GameProfile getProfile();

   @Shadow
   public abstract String getModelName$v1_16_1();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @Inject(
      method = {"getSkinLocation$v1_16_1"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$modifySkinLocation(CallbackInfoReturnable<Identifier> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && !(
            this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RIOHICIIRHCOIHIIORIOROIOOIOHRC();
         if (var2 != null) {
            var1.setReturnValue(
               (Identifier)var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getProfile()),
                  this.getModelName$v1_16_1(),
                  (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1.getReturnValue()
               )
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @Inject(
      method = {"getModelName$v1_16_1"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void lunar$modifySkinType(CallbackInfoReturnable<String> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && !(
            this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RIOHICIIRHCOIHIIORIOROIOOIOHRC();
         if (var2 != null) {
            var1.setReturnValue(
               var2.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getProfile()), (String)var1.getReturnValue()
               )
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @ModifyReturnValue(
      method = {"getSkin$v1_20_2"},
      at = {@At("RETURN")}
   )
   private PlayerSkin lunar$modifySkinTypeAndLocation(PlayerSkin var1) {
      Identifier var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var1.body$v1_21_9().texturePath() : var1.texture$v1_20_2();
      String var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var1.model$v1_21_9().legacyServicesId : var1.model$v1_20_2().id();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && !(
            this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         )) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HOCRCRHOOOHCHHHCCROIOOCRHHOCCR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .RIOHICIIRHCOIHIIORIOROIOOIOHRC();
         if (var4 != null) {
            UUID var5 = RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.getProfile());
            var2 = (Identifier)var4.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var5, var3, (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var2);
            var3 = var4.OROIHROHIRIOOOCCICOOOICHRCOCHI(var5, var3);
            if (var3 == null) {
               return var1;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               return PlayerSkin.newInstance$v1_21_9(
                  ResourceTexture.newInstance(var2, var2),
                  var1.cape$v1_21_9(),
                  var1.elytra$v1_21_9(),
                  PlayerModelType.byLegacyServicesName(var3),
                  var1.secure()
               );
            }

            return PlayerSkin.newInstance$v1_20_2(
               var2, var1.textureUrl$v1_20_2(), var1.capeTexture$v1_20_2(), var1.elytraTexture$v1_20_2(), Model.byName(var3), var1.secure()
            );
         }
      }

      return var1;
   }
}
