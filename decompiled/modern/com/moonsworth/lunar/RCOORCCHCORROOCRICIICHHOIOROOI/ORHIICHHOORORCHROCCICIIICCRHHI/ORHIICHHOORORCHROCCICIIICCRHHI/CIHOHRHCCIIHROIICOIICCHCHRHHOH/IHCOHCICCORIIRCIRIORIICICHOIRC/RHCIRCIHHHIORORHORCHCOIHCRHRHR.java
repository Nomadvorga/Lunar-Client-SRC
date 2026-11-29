package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.IHCOHCICCORIIRCIRIORIICICHOIRC;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTextureView;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.texture.DynamicTexture;
import net.minecraft.client.renderer.texture.OverlayTexture;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin({OverlayTexture.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements IHCOHCICCORIIRCIRIORIICICHOIRC {
   @Final
   @Shadow
   public DynamicTexture texture;
   @Unique
   private static final int lunar$DEFAULT_HIT_COLOR = -1308622593;
   @Unique
   private int lunar$lastHitColor = -1308622593;
   @Unique
   private int lunar$lastHeldItemColor = -1308622593;

   @Override
   public void lunar$updateOverlayTextureHitColor() {
      int var1 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HOHCIIORCRCOOHROHHCICROHIIIHIR(
         -1308622593
      );
      int var2 = com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HCCOHCHROCCHIOOHCORCHCOORICRIO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IORIOHRIRCHHOROIIIRIHHOIROIHRO(
         -1308622593
      );
      if (var1 != this.lunar$lastHitColor || var2 != this.lunar$lastHeldItemColor) {
         this.lunar$lastHitColor = var1;
         this.lunar$lastHeldItemColor = var2;
         NativeImage var3 = this.texture.getPixels();

         for (int var4 = 0; var4 < 8; var4++) {
            int var5 = var4 < OverlayTexture.v(true) ? this.lunar$lastHeldItemColor : this.lunar$lastHitColor;

            for (int var6 = 0; var6 < 16; var6++) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
                  var3.setPixelABGR$v1_21_2(var6, var4, var5);
               } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3)
                     .bridge$setPixelABGR$v1_21_2(var6, var4, var5);
               } else {
                  var3.setPixelRGBA$v1_16_1(var6, var4, var5);
               }
            }
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            GpuTexture var10 = this.texture.texture$v26_3;
            RenderSystem.getDevice$v26_3().createCommandEncoder().writeToTexture(var10, var3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            com.mojang.blaze3d.textures.GpuTexture var9 = this.texture.texture$v1_21_5;
            RenderSystem.getDevice$v26_1().createCommandEncoder().writeToTexture(var9, var3);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            com.mojang.blaze3d.textures.GpuTexture var8 = this.texture.texture$v1_21_5;
            RenderSystem.getDevice$v1_21_5().createCommandEncoder().writeToTexture(var8, var3);
         } else {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
               int var7 = GlStateManager.TEXTURES[GlStateManager.activeTexture].binding;
               this.texture.bind$v1_16_1();
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
                  var3.upload$v1_21_4(0, 0, 0, 0, 0, var3.getWidth(), var3.getHeight(), false);
               } else {
                  var3.upload$v1_16_1(0, 0, 0, 0, 0, var3.getWidth(), var3.getHeight(), false, true, false, false);
               }

               RenderSystem.bindTexture$v1_16_1(var7);
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Inject(
      method = {"setupOverlayColor$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onSetupOverlayColor(CallbackInfo var1) {
      this.lunar$updateOverlayTextureHitColor();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35,
      max = 39
   )
   @Inject(
      method = {"getTextureView$v1_21_11"},
      at = {@At("RETURN")}
   )
   private void lunar$onSetupOverlayColor(CallbackInfoReturnable<GpuTextureView> var1) {
      this.lunar$updateOverlayTextureHitColor();
   }
}
