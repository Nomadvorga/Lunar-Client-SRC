package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer_v26_1;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.texture.OverlayTexture;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
public class OROIHROHIRIOOOCCICOOOICHRCOCHI extends PictureInPictureRenderer_v26_1<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> {
   private Object CICHOOIHHCIIRHORIIIIIHCORHROOO;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   public OROIHROHIRIOOOCCICOOOICHRCOCHI(BufferSource var1) {
      super(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public OROIHROHIRIOOOCCICOOOICHRCOCHI() {
   }

   public Class<RHHIHCHCOHORHOCHRHCIIHRCIRIOOR> getRenderStateClass() {
      return RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.class;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, PoseStack var2) {
      var2.scale(1.0F, -1.0F, -1.0F);
      Minecraft.getInstance().gameRenderer.getLighting$v1_21_6().setupFor$v1_21_6(OROIHROHIRIOOOCCICOOOICHRCOCHI(var1));
      FeatureRenderDispatcher var3 = Minecraft.getInstance().gameRenderer.getFeatureRenderDispatcher$v1_21_9();
      var1.CHIRHOIRORRHIIRRIOCHCICOIIHOCC().submit$v1_21_9(var2, var3.getSubmitNodeStorage$v1_21_9(), 15728880, OverlayTexture.NO_OVERLAY, 0);
      var3.renderAllFeatures$v1_21_9();
      this.CICHOOIHHCIIRHORIIIIIHCORHROOO = var1.key();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1, PoseStack var2, SubmitNodeCollector var3) {
      var2.scale(1.0F, -1.0F, -1.0F);
      Minecraft.getInstance().gameRenderer.lighting$v26_2().setupFor$v1_21_6(OROIHROHIRIOOOCCICOOOICHRCOCHI(var1));
      var1.CHIRHOIRORRHIIRRIOCHCICOIIHOCC().submit$v1_21_9(var2, var3, 15728880, OverlayTexture.NO_OVERLAY, 0);
      this.CICHOOIHHCIIRHORIIIIIHCORHROOO = var1.key();
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1) {
      return !var1.CHIRHOIRORRHIIRRIOCHCICOIIHOCC().isAnimated$v1_21_6() && var1.key().equals(this.CICHOOIHHCIIRHORIIIIIHCORHROOO);
   }

   public float getTranslateY(int var1, int var2) {
      return (float)var1 / 2.0F;
   }

   public String getTextureLabel() {
      return "lunar item";
   }

   private static Entry OROIHROHIRIOOOCCICOOOICHRCOCHI(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var0) {
      return var0.CHIRHOIRORRHIIRRIOCHCICOIIHOCC().usesBlockLight() ? Entry.ITEMS_3D : Entry.ITEMS_FLAT;
   }
}
