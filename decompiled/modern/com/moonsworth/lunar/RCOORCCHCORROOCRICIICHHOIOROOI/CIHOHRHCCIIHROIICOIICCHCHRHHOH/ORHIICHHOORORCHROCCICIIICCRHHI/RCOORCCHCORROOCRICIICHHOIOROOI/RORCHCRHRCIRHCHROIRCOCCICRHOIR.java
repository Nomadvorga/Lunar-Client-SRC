package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import com.mojang.authlib.GameProfile;
import com.mojang.authlib.minecraft.MinecraftProfileTexture.Type;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import java.util.UUID;
import java.util.function.Supplier;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.core.ClientAsset_v1_21_9.ResourceTexture;
import net.minecraft.core.ClientAsset_v1_21_9.Texture;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerSkin;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin({PlayerInfo.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public Map<Type, Identifier> textureLocations$v1_16_1;
   @Shadow
   public Supplier<PlayerSkin> skinLookup$v1_20_2;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Unique
   private PlayerSkin bridge$lastPlayerSkin;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Unique
   private PlayerSkin bridge$playerSkinOverride;

   @Shadow
   public abstract GameProfile getProfile();

   @Shadow
   public abstract PlayerSkin getSkin$v1_20_2();

   public void bridge$setCapeLocation(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         this.lunar$updatePlayerSkinOverride((Identifier)var1);
      } else {
         this.textureLocations$v1_16_1.put(Type.CAPE, (Identifier)var1);
      }
   }

   @Nullable
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getCapeLocation() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         Texture var1 = this.getSkin$v1_20_2().cape$v1_21_9();
         return var1 != null ? (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var1.texturePath() : null;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19
            ? (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.getSkin$v1_20_2().capeTexture$v1_20_2()
            : (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.textureLocations$v1_16_1.get(Type.CAPE);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19,
      max = 32
   )
   @ModifyArg(
      method = {"<init>(Lcom/mojang/authlib/GameProfile;Z)V"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/google/common/base/Suppliers;memoize(Lcom/google/common/base/Supplier;)Lcom/google/common/base/Supplier;"
      )}
   )
   private com.google.common.base.Supplier<Supplier<PlayerSkin>> lunar$usePlayerSkinForDummyPlayer(com.google.common.base.Supplier<Supplier<PlayerSkin>> var1) {
      return this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? () -> CRROROCORRCIRRHIIORHICIRIHICIH.bridge$createSkinLookup$v1_20_2(Minecraft.getInstance().getGameProfile$v1_20_2())
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @ModifyArg(
      method = {"getSkin$v1_20_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/PlayerInfo;createSkinLookup$v1_20_2(Lcom/mojang/authlib/GameProfile;)Ljava/util/function/Supplier;"
      )}
   )
   private GameProfile lunar$usePlayerSkinForDummyPlayer(GameProfile var1) {
      return this instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR
         ? Minecraft.getInstance().getGameProfile$v1_20_2()
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @ModifyReturnValue(
      method = {"getSkin$v1_20_2"},
      at = {@At("RETURN")}
   )
   private PlayerSkin lunar$overrideCapeTexture(PlayerSkin var1) {
      if (this.bridge$playerSkinOverride == null) {
         return var1;
      } else if (var1 == this.bridge$lastPlayerSkin) {
         return this.bridge$playerSkinOverride;
      } else if (this.skinLookup$v1_20_2 == null) {
         return var1;
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            Texture var2 = this.bridge$playerSkinOverride.cape$v1_21_9();
            if (var2 != null) {
               this.lunar$updatePlayerSkinOverride(var2.texturePath());
            }
         } else {
            this.lunar$updatePlayerSkinOverride(this.bridge$playerSkinOverride.capeTexture$v1_20_2());
         }

         return this.bridge$playerSkinOverride;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Unique
   private void lunar$updatePlayerSkinOverride(@Nullable Identifier var1) {
      if (this.skinLookup$v1_20_2 != null) {
         PlayerSkin var2 = this.bridge$lastPlayerSkin = this.skinLookup$v1_20_2.get();
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
            this.bridge$playerSkinOverride = PlayerSkin.newInstance$v1_21_9(
               var2.body$v1_21_9(), var1 == null ? null : new ResourceTexture(var1), var2.elytra$v1_21_9(), var2.model$v1_21_9(), var2.secure()
            );
         } else {
            this.bridge$playerSkinOverride = PlayerSkin.newInstance$v1_20_2(
               var2.texture$v1_20_2(), var2.textureUrl$v1_20_2(), var1, var2.elytraTexture$v1_20_2(), var2.model$v1_20_2(), var2.secure()
            );
         }
      }
   }

   public UUID bridge$getUniqueId() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.getProfile()
      );
   }
}
