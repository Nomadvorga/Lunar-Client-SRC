package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI.CRROROCORRCIRRHIIORHICIRIHICIH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.core.ClientAsset_v1_21_9.ResourceTexture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.player.PlayerModelPart;
import net.minecraft.world.entity.player.PlayerModelType;
import net.minecraft.world.entity.player.PlayerSkin;
import net.minecraft.world.entity.player.PlayerSkin.Model;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({AbstractClientPlayer.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   extends Player
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public PlayerInfo playerInfo;
   @Unique
   private Identifier bridge$skinLocationOverride;
   @Unique
   private String bridge$skinTypeOverride;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Unique
   private CompletableFuture<?> bridge$skinUploaded;
   @Unique
   private boolean lunar$cancelSkinOverride;

   @Shadow
   public abstract boolean isSpectator$v1_16_1();

   @Shadow
   @Nullable
   protected abstract PlayerInfo getPlayerInfo();

   @Shadow
   public abstract PlayerSkin getSkin$v1_20_2();

   @Shadow
   public abstract Identifier getSkinTextureLocation$v1_16_1();

   public boolean bridge$isSprinting() {
      return this.isSprinting();
   }

   public String bridge$getDisplayName() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
         this.getDisplayName()
      );
   }

   public double bridge$getFallDistance() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.fallDistance$v1_21_5 : (double)this.fallDistance$v1_16_1;
   }

   public void bridge$resetFallDistance() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.fallDistance$v1_21_5 = 0.0;
      } else {
         this.fallDistance$v1_16_1 = 0.0F;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getPlayerCapabilities() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.abilities;
   }

   public boolean bridge$isSpectator() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29 ? this.isSpectator() : this.isSpectator$v1_16_1();
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getCapeLocation() {
      return this.getPlayerInfo() instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
         ? var1.bridge$getCapeLocation()
         : null;
   }

   public void bridge$setCapeLocation(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      OHOICORIHCIHIRCCHHCIRHIIICOOIH var2 = (OHOICORIHCIHIRCCHHCIRHIIICOOIH)com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(OHOICORIHCIHIRCCHHCIRHIIICOOIH.class, () -> new OHOICORIHCIHIRCCHHCIRHIIICOOIH(this));
      if (var2 == null || !var2.isCancelled()) {
         this.bridge$setCapeLocationOverride(var1);
      }
   }

   public void bridge$setCapeLocationOverride(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      if (this.getPlayerInfo() instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
         )
       {
         var2.bridge$setCapeLocation(var1);
         this.lunar$rebakeWithNewTextures();
      }
   }

   @Unique
   private void lunar$rebakeWithNewTextures() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.bridge$stopTurbo();
      }
   }

   public float bridge$getSwingProgress(float var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? this.swingState$v26_3.getAnimation(var1) : this.getAttackAnim$v1_16_1(var1);
   }

   public Optional<String> bridge$loadAndGetRealSkinType() {
      PlayerInfo var1 = this.getPlayerInfo();
      if (var1 != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            var1.getSkin$v1_20_2();
            if (var1.skinLookup$v1_20_2 == null) {
               return Optional.empty();
            } else {
               PlayerSkin var3 = (PlayerSkin)var1.skinLookup$v1_20_2.get();
               return var3
                     == DefaultPlayerSkin.get$v1_20_2(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           var1.profile
                        )
                     )
                  ? Optional.empty()
                  : Optional.ofNullable(var3.model$v1_21_9().legacyServicesId);
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            var1.getSkin$v1_20_2();
            if (var1.skinLookup$v1_20_2 == null) {
               return Optional.empty();
            } else {
               PlayerSkin var2 = (PlayerSkin)var1.skinLookup$v1_20_2.get();
               return var2
                     == DefaultPlayerSkin.get$v1_20_2(
                        com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                           var1.profile
                        )
                     )
                  ? Optional.empty()
                  : Optional.ofNullable(var2.model$v1_20_2().id());
            }
         } else {
            ((CRROROCORRCIRRHIIORHICIRIHICIH)var1).bridge$registerTextures$v1_16_1();
            return Optional.ofNullable(var1.skinModel$v1_16_1);
         }
      } else {
         return Optional.empty();
      }
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getLocationSkinDefault() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)DefaultPlayerSkin.DEFAULT_SKINS$v1_20_2[0].body$v1_21_9.texturePath();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
            ? (RROHRHCCHOHRRRCIOHHIICIRHRICCC)DefaultPlayerSkin.DEFAULT_SKINS$v1_20_2[0].texture$v1_20_2
            : (RROHRHCCHOHRRRCIOHHIICIRHRICCC)DefaultPlayerSkin.getDefaultSkin$v1_16_1(this.uuid);
      }
   }

   public boolean bridge$isSkinTextureUploaded() {
      if (!this.lunar$cancelSkinOverride && this.bridge$skinLocationOverride != null) {
         return true;
      } else {
         PlayerInfo var1 = this.getPlayerInfo();
         if (var1 == null) {
            return false;
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 && this.bridge$skinUploaded != null) {
            return this.bridge$skinUploaded.isDone();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            return (this.bridge$skinUploaded = Minecraft.getInstance().getSkinManager().get$v1_21_9(lunar$skinLookupProfile$v1_20_2(var1))).isDone();
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
            return (this.bridge$skinUploaded = Minecraft.getInstance().getSkinManager().getOrLoad$v1_21_4(lunar$skinLookupProfile$v1_20_2(var1))).isDone();
         } else {
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
               ? (this.bridge$skinUploaded = Minecraft.getInstance().getSkinManager().getOrLoad$v1_20_2(lunar$skinLookupProfile$v1_20_2(var1))).isDone()
               : var1.textureLocations$v1_16_1.get(Type.SKIN) != null;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Unique
   private static GameProfile lunar$skinLookupProfile$v1_20_2(PlayerInfo var0) {
      return var0 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? Minecraft.getInstance().getGameProfile$v1_20_2()
         : var0.getProfile();
   }

   public boolean bridge$isModelPartShown(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32
         ? ((AbstractClientPlayer)this).isModelPartShown$v1_16_1((PlayerModelPart)var1)
         : ((AbstractClientPlayer)this).isModelPartShown((PlayerModelPart)var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @Inject(
      method = {"getSkinTextureLocation$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$impl$getSkinTextureLocation(CallbackInfoReturnable<Identifier> var1) {
      if (!this.lunar$cancelSkinOverride && this.bridge$skinLocationOverride != null) {
         var1.setReturnValue(this.bridge$skinLocationOverride);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   @Inject(
      method = {"getModelName$v1_16_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void bridge$impl$getModelName(CallbackInfoReturnable<String> var1) {
      if (!this.lunar$cancelSkinOverride && this.bridge$skinTypeOverride != null) {
         var1.setReturnValue(this.bridge$skinTypeOverride);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Inject(
      method = {"getSkin$v1_20_2"},
      at = {@At("RETURN")},
      cancellable = true
   )
   private void bridge$impl$getSkin(CallbackInfoReturnable<PlayerSkin> var1) {
      if (!this.lunar$cancelSkinOverride && this.bridge$skinLocationOverride != null) {
         PlayerSkin var2 = (PlayerSkin)var1.getReturnValue();
         PlayerSkin var3;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            var3 = PlayerSkin.newInstance$v1_21_9(
               ResourceTexture.newInstance(this.bridge$skinLocationOverride, this.bridge$skinLocationOverride),
               var2.cape$v1_21_9(),
               var2.elytra$v1_21_9(),
               this.bridge$skinTypeOverride != null && !this.bridge$skinTypeOverride.equals("default") ? PlayerModelType.SLIM : PlayerModelType.WIDE,
               false
            );
         } else {
            var3 = PlayerSkin.newInstance$v1_20_2(
               this.bridge$skinLocationOverride,
               var2.textureUrl$v1_20_2(),
               var2.capeTexture$v1_20_2(),
               var2.elytraTexture$v1_20_2(),
               this.bridge$skinTypeOverride != null && !this.bridge$skinTypeOverride.equals("default") ? Model.SLIM : Model.WIDE,
               false
            );
         }

         var1.setReturnValue(var3);
      }
   }

   public void bridge$setSkinLocationOverride(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, String var2) {
      this.bridge$skinLocationOverride = (Identifier)var1;
      this.bridge$skinTypeOverride = var2;
      this.lunar$rebakeWithNewTextures();
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getLocationSkin() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.getSkin$v1_20_2().body$v1_21_9().texturePath();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
            ? (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.getSkin$v1_20_2().texture$v1_20_2()
            : (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.getSkinTextureLocation$v1_16_1();
      }
   }

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getLocationSkinNoOverride() {
      this.lunar$cancelSkinOverride = true;
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1 = this.bridge$getLocationSkin();
      this.lunar$cancelSkinOverride = false;
      return var1;
   }

   public String bridge$getSkinType() {
      if (!this.lunar$cancelSkinOverride && this.bridge$skinTypeOverride != null) {
         return this.bridge$skinTypeOverride;
      } else {
         PlayerInfo var1 = this.getPlayerInfo();
         if (var1 == null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               return DefaultPlayerSkin.get$v1_20_2(this.uuid).model$v1_21_9().legacyServicesId;
            } else {
               return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
                  ? DefaultPlayerSkin.get$v1_20_2(this.uuid).model$v1_20_2.id()
                  : DefaultPlayerSkin.getSkinModelName$v1_16_1(this.uuid);
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            return var1.getSkin$v1_20_2().model$v1_21_9().legacyServicesId;
         } else {
            return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? var1.getSkin$v1_20_2().model$v1_20_2.id() : var1.getModelName$v1_16_1();
         }
      }
   }

   public void bridge$setSkinLocation(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, String var2) {
      PlayerInfo var3 = this.getPlayerInfo();
      if (var3 != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            PlayerSkin var4 = var3.getSkin$v1_20_2();
            ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4).bridge$setBody$v1_21_9(new ResourceTexture((Identifier)var1, (Identifier)var1));
            ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var4).bridge$setModel$v1_21_9(var2.equals("default") ? PlayerModelType.WIDE : PlayerModelType.SLIM);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            PlayerSkin var5 = var3.getSkin$v1_20_2();
            ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var5).bridge$setTexture$v1_20_2((Identifier)var1);
            ((RHHIHCHCOHORHOCHRHCIIHRCIRIOOR)var5).bridge$setModel$v1_20_2(var2.equals("default") ? Model.WIDE : Model.SLIM);
         } else {
            var3.textureLocations$v1_16_1.put(Type.SKIN, (Identifier)var1);
            var3.skinModel$v1_16_1 = var2;
         }

         this.lunar$rebakeWithNewTextures();
      }
   }
}
