package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.platform.Lighting.Entry;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.render.pip.PictureInPictureRenderer_v1_21_6;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.feature.FeatureRenderDispatcher;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 35
)
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends PictureInPictureRenderer_v1_21_6<RCOORCCHCORROOCRICIICHHOIOROOI> {
   private Object CICHOOIHHCIIRHORIIIIIHCORHROOO;

   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(BufferSource var1) {
      super(var1);
   }

   public Class<RCOORCCHCORROOCRICIICHHOIOROOI> getRenderStateClass() {
      return RCOORCCHCORROOCRICIICHHOIOROOI.class;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCOORCCHCORROOCRICIICHHOIOROOI var1, PoseStack var2) {
      var2.scale(1.0F, -1.0F, -1.0F);
      ItemStackRenderState var3 = var1.OICIHCOCHHOCHHIROOCICRROOOHOIO();
      Entry var4 = var3.usesBlockLight() ? Entry.ITEMS_3D : Entry.ITEMS_FLAT;
      Minecraft.getInstance().gameRenderer.getLighting$v1_21_6().setupFor$v1_21_6(var4);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         FeatureRenderDispatcher var5 = Minecraft.getInstance().gameRenderer.getFeatureRenderDispatcher$v1_21_9();
         var3.submit$v1_21_9(var2, var5.getSubmitNodeStorage$v1_21_9(), 15728880, OverlayTexture.NO_OVERLAY, 0);
         var5.renderAllFeatures$v1_21_9();
      } else {
         var3.render$v1_21_4(var2, this.bufferSource, 15728880, OverlayTexture.NO_OVERLAY);
      }

      this.CICHOOIHHCIIRHORIIIIIHCORHROOO = var1.key();
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      return !var1.OICIHCOCHHOCHHIROOCICRROOOHOIO().isAnimated$v1_21_6() && var1.key().equals(this.CICHOOIHHCIIRHORIIIIIHCORHROOO);
   }

   public float getTranslateY(int var1, int var2) {
      return (float)var1 / 2.0F;
   }

   public String getTextureLabel() {
      return "lunar item";
   }
}
