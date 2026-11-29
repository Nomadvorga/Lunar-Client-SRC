package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Consumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiGraphicsExtractor.ScissorStack;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_21_2;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
import net.minecraft.client.renderer.state.gui.GuiElementRenderState;
import net.minecraft.client.renderer.state.gui.GuiRenderState;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureAtlas;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.metadata.gui.GuiMetadataSection;
import net.minecraft.client.resources.metadata.gui.GuiSpriteScaling;
import net.minecraft.client.resources.metadata.gui.GuiSpriteScaling.Stretch;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.entity.ItemOwner;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import org.joml.Matrix3x2f;
import org.joml.Matrix3x2fStack;
import org.jspecify.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 36
)
@Mixin({GuiGraphicsExtractor.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   @Final
   @Shadow
   public TextureAtlas guiSprites;
   @Final
   @Shadow
   public GuiRenderState guiRenderState;
   @Final
   @Shadow
   public Matrix3x2fStack pose;
   @Final
   @Shadow
   public ScissorStack scissorStack;
   @Shadow
   @Final
   public Minecraft minecraft;

   @Shadow
   public abstract void enableScissor(int var1, int var2, int var3, int var4);

   @Shadow
   public abstract void disableScissor();

   @Shadow
   public abstract void fill(int var1, int var2, int var3, int var4, int var5);

   @Shadow
   public abstract void blit$v26_1(
      RenderPipeline var1, Identifier var2, int var3, int var4, float var5, float var6, int var7, int var8, int var9, int var10, int var11
   );

   @Shadow
   public abstract int guiWidth();

   @Shadow
   public abstract int guiHeight();

   @Shadow
   public abstract void text(Font var1, Component var2, int var3, int var4, int var5, boolean var6);

   @Shadow
   public abstract void blit$v26_1(RenderPipeline var1, Identifier var2, int var3, int var4, float var5, float var6, int var7, int var8, int var9, int var10);

   @Shadow
   public abstract void blitSprite$v26_1(
      RenderPipeline var1, TextureAtlasSprite var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11
   );

   @Shadow
   public abstract void blitSprite$v26_1(RenderPipeline var1, TextureAtlasSprite var2, int var3, int var4, int var5, int var6, int var7);

   @Shadow
   public abstract Matrix3x2fStack pose();

   @Shadow
   public abstract void fillGradient(int var1, int var2, int var3, int var4, int var5, int var6);

   @Shadow
   public abstract void item(ItemStack var1, int var2, int var3);

   @Shadow
   public abstract void text(Font var1, FormattedCharSequence var2, int var3, int var4, int var5, boolean var6);

   @Shadow
   public abstract void setTooltipForNextFrame(Font var1, ItemStack var2, int var3, int var4);

   @Shadow
   public abstract void setTooltipForNextFrame(Font var1, List<? extends FormattedCharSequence> var2, int var3, int var4);

   @Shadow
   public abstract void extractDeferredElements(int var1, int var2, float var3);

   @Shadow
   public abstract void itemDecorations(Font var1, ItemStack var2, int var3, int var4);

   @Shadow
   public abstract void blit$v26_3(
      com.mojang.renderpearl.api.pipeline.RenderPipeline var1,
      Identifier var2,
      int var3,
      int var4,
      float var5,
      float var6,
      int var7,
      int var8,
      int var9,
      int var10
   );

   @Shadow
   public abstract void blit$v26_3(
      com.mojang.renderpearl.api.pipeline.RenderPipeline var1,
      Identifier var2,
      int var3,
      int var4,
      float var5,
      float var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11
   );

   @Shadow
   public abstract void blitSprite$v26_3(
      com.mojang.renderpearl.api.pipeline.RenderPipeline var1, TextureAtlasSprite var2, int var3, int var4, int var5, int var6, int var7
   );

   @Shadow
   public abstract void blitSprite$v26_3(
      com.mojang.renderpearl.api.pipeline.RenderPipeline var1,
      TextureAtlasSprite var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11
   );

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public int bridge$guiWidth() {
      return this.guiWidth();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public int bridge$guiHeight() {
      return this.guiHeight();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   public void bridge$blitGuiSprite$v1_21_2(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      int var7,
      int var8,
      int var9,
      float var10,
      float var11,
      float var12,
      float var13
   ) {
      TextureAtlasSprite var14 = this.guiSprites.getSprite((Identifier)var1);
      GuiSpriteScaling var15 = var14.contents$v1_19_3()
         .getAdditionalMetadata$v1_21_9(GuiMetadataSection.TYPE$v1_21_4)
         .orElse(GuiMetadataSection.DEFAULT)
         .scaling();
      int var16 = ARGB.colorFromFloat(var13, var10, var11, var12);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (var15 instanceof Stretch) {
            this.blitSprite$v26_3(
               (com.mojang.renderpearl.api.pipeline.RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
               var14,
               var2,
               var3,
               var4,
               var5,
               var6,
               var7,
               var8,
               var9,
               var16
            );
         } else {
            this.enableScissor(var6, var7, var6 + var8, var7 + var9);
            this.blitSprite$v26_3(
               (com.mojang.renderpearl.api.pipeline.RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
               var14,
               var6 - var4,
               var7 - var5,
               var2,
               var3,
               var16
            );
            this.disableScissor();
         }
      } else if (var15 instanceof Stretch) {
         this.blitSprite$v26_1(
            (RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
            var14,
            var2,
            var3,
            var4,
            var5,
            var6,
            var7,
            var8,
            var9,
            var16
         );
      } else {
         this.enableScissor(var6, var7, var6 + var8, var7 + var9);
         this.blitSprite$v26_1(
            (RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
            var14,
            var6 - var4,
            var7 - var5,
            var2,
            var3,
            var16
         );
         this.disableScissor();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$blit$v1_20_0(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.blit$v26_3(
            (com.mojang.renderpearl.api.pipeline.RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
            (Identifier)var1,
            var2,
            var3,
            (float)var4,
            (float)var5,
            var6,
            var7,
            var8,
            var9
         );
      } else {
         this.blit$v26_1(
            (RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
            (Identifier)var1,
            var2,
            var3,
            (float)var4,
            (float)var5,
            var6,
            var7,
            var8,
            var9
         );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$fill$v1_20_0(int var1, int var2, int var3, int var4, int var5) {
      this.fill(var1, var2, var3, var4, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$drawString$v1_20_0(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      int var3,
      int var4,
      int var5,
      boolean var6
   ) {
      if ((var5 & 0xFF000000) == 0) {
         var5 |= -16777216;
      }

      this.text((Font)var1, (Component)var2, var3, var4, var5, var6);
   }

   public void bridge$drawStringNoBidi$v1_20_0(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      String var2,
      int var3,
      int var4,
      int var5,
      boolean var6
   ) {
      FormattedCharSequence var7 = FormattedCharSequence.forward(var2, Style.EMPTY);
      if ((var5 & 0xFF000000) == 0) {
         var5 |= -16777216;
      }

      this.text((Font)var1, var7, var3, var4, var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$blit$v1_21_6(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var2,
      int var3,
      int var4,
      float var5,
      float var6,
      int var7,
      int var8,
      int var9,
      int var10,
      int var11
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.blit$v26_3((com.mojang.renderpearl.api.pipeline.RenderPipeline)var1, (Identifier)var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      } else {
         this.blit$v26_1((RenderPipeline)var1, (Identifier)var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getPoseStack() {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
         new PoseStack()
      );
      var1.bridge$bindToGuiGraphics(this.pose());
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getBufferSource() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
         .bridge$getRenderBuffers()
         .bridge$bufferSource();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$fillGradient$v1_20_0(int var1, int var2, int var3, int var4, int var5, int var6) {
      this.fillGradient(var1, var2, var3, var4, var5, var6);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$submitGraph$v1_21_6(int var1, int var2, int[] var3, int var4, int var5, int var6) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderPipelines.GUI$v26_3;
      } else {
         var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)RenderPipelines.GUI$v1_21_5;
      }

      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         var7, TextureSetup.noTexture(), new Matrix3x2f(this.pose), var1, var2, var5, var4, var6, var3, this.scissorStack.peek()
      );
      this.guiRenderState.addGuiElement(var8);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$drawItem$1_20_0(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1, int var2, int var3
   ) {
      this.item((ItemStack)var1, var2, var3);
   }

   public void bridge$drawItemDecorations$v1_20_0(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1, int var2, int var3
   ) {
      this.itemDecorations(
         Minecraft.getInstance().font,
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(
            var1
         ),
         var2,
         var3
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$drawItemSharp$v1_21_6(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1, int var2, int var3
   ) {
      ItemStack var4 = (ItemStack)var1;
      if (!var4.isEmpty()) {
         float var5 = lunar$poseScale(this.pose);
         if (var5 <= 1.0F) {
            this.item(var4, var2, var3);
         } else {
            TrackingItemStackRenderState var6 = new TrackingItemStackRenderState();
            this.minecraft
               .getItemModelResolver$v1_21_4()
               .updateForTopItem$v1_21_9(var6, var4, ItemDisplayContext.GUI, this.minecraft.level, (ItemOwner)this.minecraft.player, 0);
            int var7 = Math.round((float)var2 * var5);
            int var8 = Math.round((float)var3 * var5);
            int var9 = (int)Math.ceil((double)(16.0F * var5));
            Matrix3x2f var10 = new Matrix3x2f(this.pose).scale(1.0F / var5);
            this.guiRenderState
               .addPicturesInPictureState(
                  new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
                     var6.getModelIdentity(), var6, var7, var8, var7 + var9, var8 + var9, var10, this.scissorStack.peek()
                  )
               );
         }
      }
   }

   @Unique
   private static float lunar$poseScale(Matrix3x2f var0) {
      float var1 = (float)Math.sqrt((double)(var0.m00 * var0.m00 + var0.m01 * var0.m01));
      float var2 = (float)Math.sqrt((double)(var0.m10 * var0.m10 + var0.m11 * var0.m11));
      return Math.max(var1, var2);
   }

   public void bridge$setTooltipForNextFrame$1_21_6(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var2,
      int var3,
      int var4
   ) {
      this.setTooltipForNextFrame((Font)var1, (ItemStack)var2, var3, var4);
   }

   public void bridge$setTooltipForNextFrame$1_21_6(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      List<com.moonsworth.lunar.lib.adventure.text.Component> var2,
      int var3,
      int var4
   ) {
      this.setTooltipForNextFrame(
         (Font)var1,
         var2.stream()
            .map(
               var0 -> (Component)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(
                     var0
                  )
            )
            .map(Component::getVisualOrderText$v1_16_5)
            .toList(),
         var3,
         var4
      );
   }

   public void bridge$renderDeferredElements$1_21_6(int var1, int var2) {
      this.extractDeferredElements(var1, var2, 0.0F);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$scissor$1_20_0(int var1, int var2, int var3, int var4) {
      this.enableScissor(var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$stopScissor$1_20_0() {
      this.disableScissor();
   }

   @Nullable
   public int[] bridge$peekScissor$v1_21_6() {
      ScreenRectangle var1 = this.scissorStack.peek();
      return var1 == null ? null : new int[]{var1.left(), var1.top(), var1.right(), var1.bottom()};
   }

   public void bridge$scissorAbsolute$v1_21_6(int var1, int var2, int var3, int var4) {
      ScreenRectangle var5 = new ScreenRectangle(var1, var2, var3 - var1, var4 - var2);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         this.scissorStack.push$v26_2(var5);
      } else {
         this.scissorStack.push$v26_1(var5);
      }
   }

   public void bridge$submitDynamic$v1_21_6(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var2,
      double var3,
      double var5,
      double var7,
      double var9,
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> var11
   ) {
      TextureSetup var12;
      if (var2 == null) {
         var12 = TextureSetup.noTexture();
      } else {
         AbstractTexture var13 = this.minecraft.getTextureManager().getTexture((Identifier)var2);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var12 = TextureSetup.singleTexture$v26_3(var13.getTextureView$v26_3(), var13.getSampler$v26_3());
         } else {
            var12 = TextureSetup.singleTexture$v1_21_11(var13.getTextureView$v1_21_6(), var13.getSampler$v1_21_11());
         }
      }

      Matrix3x2f var17 = new Matrix3x2f(this.pose);
      ScreenRectangle var14 = new ScreenRectangle((int)Math.floor(var3), (int)Math.floor(var5), (int)Math.ceil(var7), (int)Math.ceil(var9))
         .transformMaxBounds$v1_21_11(var17);
      ScreenRectangle var15 = this.scissorStack.peek();
      var14 = var15 != null ? var15.intersection(var14) : var14;
      Object var16;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var16 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH(
            (com.mojang.renderpearl.api.pipeline.RenderPipeline)var1, var12, var17, var11, var15, var14
         );
      } else {
         var16 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH(
            (RenderPipeline)var1, var12, var17, var11, var15, var14
         );
      }

      this.guiRenderState.addGuiElement((GuiElementRenderState)var16);
   }

   public void bridge$submitEntity$v1_21_6(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      int var2,
      int var3,
      int var4,
      int var5,
      int var6,
      float var7,
      float var8,
      float var9
   ) {
      InventoryScreen_v1_21_2.extractEntityInInventoryFollowsMouse$v26_1(
         (GuiGraphicsExtractor)this, var2, var3, var4, var5, var6, var7, var8, var9, (LivingEntity)var1
      );
   }

   public void bridge$submitPictureInPicture$v1_21_6(
      Object var1,
      int var2,
      int var3,
      int var4,
      int var5,
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var6
   ) {
      this.guiRenderState
         .addPicturesInPictureState(
            new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH(
               var1, var6, var2, var3, var4, var5, new Matrix3x2f(this.pose), this.scissorStack.peek()
            )
         );
   }
}
