package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC;

import java.util.Set;
import net.minecraft.client.GraphicsPreset;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.world.entity.player.PlayerModelPart;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 11
)
@Mixin({Options.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public double gamma$v1_16_1;
   @Shadow
   public int renderDistance$v1_16_1;
   @Shadow
   public GraphicsPreset graphicsMode$v1_16_1;
   @Shadow
   public double chatScale$v1_16_1;
   @Shadow
   public boolean toggleSprint$v1_16_1;
   @Shadow
   public boolean toggleCrouch$v1_16_1;
   @Shadow
   public int framerateLimit$v1_16_1;
   @Shadow
   public Minecraft minecraft;
   @Final
   @Shadow
   public Set<PlayerModelPart> modelParts;

   public void bridge$setToggleSprint(boolean var1) {
      this.toggleSprint$v1_16_1 = var1;
   }

   public void bridge$setToggleSneak(boolean var1) {
      this.toggleCrouch$v1_16_1 = var1;
   }

   public boolean bridge$getToggleSprint() {
      return this.toggleSprint$v1_16_1;
   }

   public boolean bridge$getToggleSneak() {
      return this.toggleCrouch$v1_16_1;
   }

   public void bridge$setFancyGraphics(boolean var1) {
      this.graphicsMode$v1_16_1 = var1 ? GraphicsPreset.FANCY : GraphicsPreset.FAST;
   }

   public float bridge$getChatScale() {
      return (float)this.chatScale$v1_16_1;
   }

   public boolean bridge$showHat() {
      return this.modelParts.contains(PlayerModelPart.HAT);
   }

   public boolean bridge$showJacket() {
      return this.modelParts.contains(PlayerModelPart.JACKET);
   }

   public boolean bridge$showLeftSleeve() {
      return this.modelParts.contains(PlayerModelPart.LEFT_SLEEVE);
   }

   public boolean bridge$showRightSleeve() {
      return this.modelParts.contains(PlayerModelPart.RIGHT_SLEEVE);
   }

   public boolean bridge$showLeftPant() {
      return this.modelParts.contains(PlayerModelPart.LEFT_PANTS_LEG);
   }

   public boolean bridge$showRightPant() {
      return this.modelParts.contains(PlayerModelPart.RIGHT_PANTS_LEG);
   }

   public int bridge$getRenderDistance() {
      return this.renderDistance$v1_16_1;
   }

   public void bridge$setGamma(float var1) {
      if (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IHOIIOCHORCOCRRRHIRORHRHOIHIRO
         )
       {
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CORHCHRCCHRIOICROIRRHIIOICORHO = (double)var1;
      } else {
         this.gamma$v1_16_1 = (double)var1;
      }
   }

   public void bridge$setGammaOverride(float var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (Options)this, (double)var1
      );
   }

   public void bridge$removeGammaOverride() {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
         (Options)this
      );
   }

   public boolean bridge$isSettingGamma() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RCHHOIRCRORIIHRHHHORHIRHCCRHIC;
   }

   public void bridge$postSetGammaByUser() {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (Options)this
      );
   }

   public int bridge$getFrameRateLimit() {
      return this.framerateLimit$v1_16_1;
   }
}
