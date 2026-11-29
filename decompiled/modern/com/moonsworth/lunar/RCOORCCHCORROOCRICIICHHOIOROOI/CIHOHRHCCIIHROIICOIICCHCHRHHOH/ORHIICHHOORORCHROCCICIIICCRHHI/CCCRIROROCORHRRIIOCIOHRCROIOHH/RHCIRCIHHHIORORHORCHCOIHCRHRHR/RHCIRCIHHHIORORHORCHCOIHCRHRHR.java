package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({ModelPart.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public float xRot;
   @Shadow
   public float yRot;
   @Shadow
   public float zRot;
   @Shadow
   public boolean visible;
   @Shadow
   public float x;
   @Shadow
   public float y;
   @Shadow
   public float z;

   @Shadow
   public abstract void render(PoseStack var1, VertexConsumer var2, int var3, int var4);

   @Shadow
   public abstract void translateAndRotate(PoseStack var1);

   public void bridge$setTextureOffsetX(int var1) {
   }

   public void bridge$setTextureOffsetY(int var1) {
   }

   public void bridge$setRotateAngleX(float var1) {
      this.xRot = var1;
   }

   public void bridge$setRotateAngleY(float var1) {
      this.yRot = var1;
   }

   public void bridge$setRotateAngleZ(float var1) {
      this.zRot = var1;
   }

   public float bridge$getRotateAngleX() {
      return this.xRot;
   }

   public float bridge$getRotateAngleY() {
      return this.yRot;
   }

   public float bridge$getRotateAngleZ() {
      return this.zRot;
   }

   public void bridge$setRotatePointX(float var1) {
      this.x = var1;
   }

   public void bridge$setRotatePointY(float var1) {
      this.y = var1;
   }

   public void bridge$setRotatePointZ(float var1) {
      this.z = var1;
   }

   public float bridge$getRotatePointX() {
      return this.x;
   }

   public float bridge$getRotatePointY() {
      return this.y;
   }

   public float bridge$getRotatePointZ() {
      return this.z;
   }

   public boolean bridge$isVisible() {
      return this.visible;
   }

   public void bridge$setVisible(boolean var1) {
      this.visible = var1;
   }

   public void bridge$translateAndRotate(CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      this.translateAndRotate((PoseStack)var1);
   }

   public void bridge$render(float var1, RROHRHCCHOHRRRCIOHHIICIRHRICCC var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var6 = new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(256);
         RenderType var8 = RenderTypes.entitySolid((Identifier)var2);
         VertexConsumer var10 = (VertexConsumer)var6.bridge$getBuffer((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var8).orElseThrow();
         this.render(new PoseStack(), var10, 0, OverlayTexture.NO_OVERLAY);
         var6.bridge$endBatch();
      } else {
         VertexConsumer var3;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            BufferSource var4 = Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1();
            RenderType var5 = RenderTypes.entitySolid((Identifier)var2);
            var3 = var4.getBuffer$v1_21_11(var5);
         } else {
            BufferSource var7 = Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1();
            net.minecraft.client.renderer.RenderType var9 = net.minecraft.client.renderer.RenderType.entitySolid((Identifier)var2);
            var3 = var7.getBuffer$v1_16_1(var9);
         }

         this.render(new PoseStack(), var3, 0, OverlayTexture.NO_OVERLAY);
      }
   }

   public void bridge$render(CCCRIROROCORHRRIIOCIOHRCROIOHH var1, float var2, RROHRHCCHOHRRRCIOHHIICIRHRICCC var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         OOIOHIROHHHOCIRHHIIIRROOOCHOCR var7 = new OOIOHIROHHHOCIRHHIIIRROOOCHOCR(256);
         RenderType var9 = RenderTypes.entitySolid((Identifier)var3);
         VertexConsumer var11 = (VertexConsumer)var7.bridge$getBuffer((HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var9).orElseThrow();
         this.render((PoseStack)var1, var11, 0, OverlayTexture.NO_OVERLAY);
         var7.bridge$endBatch();
      } else {
         VertexConsumer var4;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            BufferSource var5 = Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1();
            RenderType var6 = RenderTypes.entitySolid((Identifier)var3);
            var4 = var5.getBuffer$v1_21_11(var6);
         } else {
            BufferSource var8 = Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1();
            net.minecraft.client.renderer.RenderType var10 = net.minecraft.client.renderer.RenderType.entitySolid((Identifier)var3);
            var4 = var8.getBuffer$v1_16_1(var10);
         }

         this.render((PoseStack)var1, var4, 0, OverlayTexture.NO_OVERLAY);
      }
   }
}
