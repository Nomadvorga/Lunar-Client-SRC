package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.PoseStack;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiSpriteManager;
import net.minecraft.client.gui.GuiGraphics.ScissorStack;
import net.minecraft.client.gui.navigation.ScreenRectangle;
import net.minecraft.client.gui.render.TextureSetup;
import net.minecraft.client.gui.render.state.GuiRenderState;
import net.minecraft.client.gui.screens.inventory.InventoryScreen_v1_21_2;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.item.TrackingItemStackRenderState;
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
   min = 17,
   max = 35
)
@Mixin({GuiGraphics.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Final
   @Shadow
   public GuiSpriteManager sprites$v1_20_2;
   @Final
   @Shadow
   public BufferSource bufferSource$v1_20_0;
   @Final
   @Shadow
   public TextureAtlas guiSprites$v1_21_9;
   @Final
   @Shadow
   public GuiRenderState guiRenderState$v1_21_6;
   @Final
   @Shadow
   public Matrix3x2fStack pose$v1_21_6;
   @Final
   @Shadow
   public ScissorStack scissorStack;
   @Shadow
   @Final
   public Minecraft minecraft;

   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   public abstract void blitSprite$v1_21_2(Function<Identifier, RenderType> var1, Identifier var2, int var3, int var4, int var5, int var6, int var7);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   @Shadow
   public abstract void enableScissor(int var1, int var2, int var3, int var4);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   @Shadow
   public abstract void disableScissor();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   @Shadow
   public abstract void blitSprite$v1_21_2(
      Function<Identifier, RenderType> var1,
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

   @Shadow
   public abstract void blit$v1_21_2(
      Function<Identifier, RenderType> var1, Identifier var2, int var3, int var4, float var5, float var6, int var7, int var8, int var9, int var10
   );

   @Shadow
   public abstract void fill(int var1, int var2, int var3, int var4, int var5);

   @Shadow
   public abstract int drawString$v1_20_0(Font var1, Component var2, int var3, int var4, int var5, boolean var6);

   @Shadow
   public abstract int drawString$v1_20_0(Font var1, FormattedCharSequence var2, int var3, int var4, int var5, boolean var6);

   @Shadow
   public abstract void blit$v1_20_0(Identifier var1, int var2, int var3, float var4, float var5, int var6, int var7, int var8, int var9);

   @Shadow
   public abstract void blit$v1_21_6(
      RenderPipeline var1, Identifier var2, int var3, int var4, float var5, float var6, int var7, int var8, int var9, int var10, int var11
   );

   @Shadow
   public abstract int guiWidth();

   @Shadow
   public abstract int guiHeight();

   @Shadow
   public abstract void drawString$v1_21_6(Font var1, Component var2, int var3, int var4, int var5, boolean var6);

   @Shadow
   public abstract void drawString$v1_21_6(Font var1, FormattedCharSequence var2, int var3, int var4, int var5, boolean var6);

   @Shadow
   public abstract void blit$v1_21_6(RenderPipeline var1, Identifier var2, int var3, int var4, float var5, float var6, int var7, int var8, int var9, int var10);

   @Shadow
   public abstract void blitSprite$v1_21_6(RenderPipeline var1, Identifier var2, int var3, int var4, int var5, int var6);

   @Shadow
   public abstract void blitSprite$v1_21_6(
      RenderPipeline var1, TextureAtlasSprite var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, int var10, int var11
   );

   @Shadow
   public abstract void blitSprite$v1_21_6(RenderPipeline var1, TextureAtlasSprite var2, int var3, int var4, int var5, int var6, int var7);

   @Shadow
   public abstract Matrix3x2fStack pose$v1_21_6();

   @Shadow
   public abstract PoseStack pose$v1_20_0();

   @Shadow
   public abstract void fillGradient(int var1, int var2, int var3, int var4, int var5, int var6);

   @Shadow
   public abstract void renderItem(ItemStack var1, int var2, int var3);

   @Shadow
   public abstract void setTooltipForNextFrame$v1_21_6(Font var1, ItemStack var2, int var3, int var4);

   @Shadow
   public abstract void setTooltipForNextFrame$v1_21_6(Font var1, List<? extends FormattedCharSequence> var2, int var3, int var4);

   @Shadow
   public abstract void renderDeferredTooltip$v1_21_6();

   @Shadow
   public abstract void renderDeferredElements$v1_21_9();

   @Shadow
   public abstract void renderItemDecorations(Font var1, ItemStack var2, int var3, int var4);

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
      TextureAtlasSprite var14;
      GuiSpriteScaling var15;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         var14 = this.guiSprites$v1_21_9.getSprite((Identifier)var1);
         var15 = var14.contents$v1_19_3().getAdditionalMetadata$v1_21_9(GuiMetadataSection.TYPE$v1_21_4).orElse(GuiMetadataSection.DEFAULT).scaling();
      } else {
         var14 = this.sprites$v1_20_2.getSprite((Identifier)var1);
         var15 = this.sprites$v1_20_2.getSpriteScaling(var14);
      }

      int var16 = ARGB.colorFromFloat(var13, var10, var11, var12);
      if (var15 instanceof Stretch) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.blitSprite$v1_21_6(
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
            this.blitSprite$v1_21_2(RenderType::guiTextured$v1_21_2, var14, var2, var3, var4, var5, var6, var7, var8, var9, var16);
         }
      } else {
         this.enableScissor(var6, var7, var6 + var8, var7 + var9);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.blitSprite$v1_21_6(
               (RenderPipeline)com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROICHCICIIORHIIOHOIHHIHRROCIH,
               var14,
               var6 - var4,
               var7 - var5,
               var2,
               var3,
               var16
            );
         } else {
            this.blitSprite$v1_21_2(RenderType::guiTextured$v1_21_2, (Identifier)var1, var6 - var4, var7 - var5, var2, var3, var16);
         }

         this.disableScissor();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$blit$v1_20_0(RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            this.blit$v1_21_6(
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
         } else {
            this.blit$v1_21_2(RenderType::guiTextured$v1_21_2, (Identifier)var1, var2, var3, (float)var4, (float)var5, var6, var7, var8, var9);
         }
      } else {
         this.blit$v1_20_0((Identifier)var1, var2, var3, (float)var4, (float)var5, var6, var7, var8, var9);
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
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if ((var5 & 0xFF000000) == 0) {
            var5 |= -16777216;
         }

         this.drawString$v1_21_6((Font)var1, (Component)var2, var3, var4, var5, var6);
      } else {
         this.drawString$v1_20_0((Font)var1, (Component)var2, var3, var4, var5, var6);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$drawStringNoBidi$v1_20_0(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      String var2,
      int var3,
      int var4,
      int var5,
      boolean var6
   ) {
      FormattedCharSequence var7 = FormattedCharSequence.forward(var2, Style.EMPTY);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if ((var5 & 0xFF000000) == 0) {
            var5 |= -16777216;
         }

         this.drawString$v1_21_6((Font)var1, var7, var3, var4, var5, var6);
      } else {
         this.drawString$v1_20_0((Font)var1, var7, var3, var4, var5, var6);
      }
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
      this.blit$v1_21_6((RenderPipeline)var1, (Identifier)var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getPoseStack() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)(
            new PoseStack()
         );
         var1.bridge$bindToGuiGraphics(this.pose$v1_21_6());
         return var1;
      } else {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.pose$v1_20_0();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getBufferSource() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30
         ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCRRCCIOIOHIIICHIHRCOOHRORHIOI()
            .bridge$getRenderBuffers()
            .bridge$bufferSource()
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)this.bufferSource$v1_20_0;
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
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         RenderPipelines.GUI$v1_21_5,
         TextureSetup.noTexture(),
         new Matrix3x2f(this.pose$v1_21_6),
         var1,
         var2,
         var5,
         var4,
         var6,
         var3,
         this.scissorStack.peek$v1_21_6()
      );
      this.guiRenderState$v1_21_6.submitGuiElement(var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   public void bridge$drawItem$1_20_0(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1, int var2, int var3
   ) {
      this.renderItem((ItemStack)var1, var2, var3);
   }

   public void bridge$drawItemDecorations$v1_20_0(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1, int var2, int var3
   ) {
      this.renderItemDecorations(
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
         Matrix3x2fStack var5 = this.pose$v1_21_6();
         float var6 = lunar$poseScale$v1_21_6(var5);
         if ((double)var6 <= 1.0) {
            this.renderItem(var4, var2, var3);
         } else {
            Object var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 31 ? new TrackingItemStackRenderState() : new ItemStackRenderState();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
               this.minecraft
                  .getItemModelResolver$v1_21_4()
                  .updateForTopItem$v1_21_9((ItemStackRenderState)var7, var4, ItemDisplayContext.GUI, this.minecraft.level, (ItemOwner)this.minecraft.player, 0);
            } else {
               this.minecraft
                  .getItemModelResolver$v1_21_4()
                  .updateForTopItem$v1_21_5((ItemStackRenderState)var7, var4, ItemDisplayContext.GUI, this.minecraft.level, this.minecraft.player, 0);
            }

            Object var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 31
               ? ((TrackingItemStackRenderState)var7).getModelIdentity()
               : var7.getModelIdentity$v1_21_6();
            int var9 = Math.round((float)var2 * var6);
            int var10 = Math.round((float)var3 * var6);
            int var11 = (int)Math.ceil((double)(16.0F * var6));
            Matrix3x2f var12 = new Matrix3x2f(var5).scale(1.0F / var6);
            this.guiRenderState$v1_21_6
               .submitPicturesInPictureState(
                  new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI(
                     var8, (ItemStackRenderState)var7, var9, var10, var9 + var11, var10 + var11, var12, this.scissorStack.peek$v1_21_6()
                  )
               );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Unique
   private static float lunar$poseScale$v1_21_6(Matrix3x2f var0) {
      float var1 = (float)Math.sqrt((double)(var0.m00 * var0.m00 + var0.m01 * var0.m01));
      float var2 = (float)Math.sqrt((double)(var0.m10 * var0.m10 + var0.m11 * var0.m11));
      return Math.max(var1, var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$setTooltipForNextFrame$1_21_6(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var2,
      int var3,
      int var4
   ) {
      this.setTooltipForNextFrame$v1_21_6((Font)var1, (ItemStack)var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$setTooltipForNextFrame$1_21_6(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1,
      List<com.moonsworth.lunar.lib.adventure.text.Component> var2,
      int var3,
      int var4
   ) {
      this.setTooltipForNextFrame$v1_21_6(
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$renderDeferredElements$1_21_6(int var1, int var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.renderDeferredElements$v1_21_9();
      } else {
         this.renderDeferredTooltip$v1_21_6();
      }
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Nullable
   public int[] bridge$peekScissor$v1_21_6() {
      ScreenRectangle var1 = this.scissorStack.peek$v1_21_6();
      return var1 == null ? null : new int[]{var1.left(), var1.top(), var1.right(), var1.bottom()};
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$scissorAbsolute$v1_21_6(int var1, int var2, int var3, int var4) {
      this.scissorStack.push(new ScreenRectangle(var1, var2, var3 - var1, var4 - var2));
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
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
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var12 = TextureSetup.singleTexture$v1_21_11(var13.getTextureView$v1_21_6(), var13.getSampler$v1_21_11());
         } else {
            var12 = TextureSetup.singleTexture$v1_21_6(var13.getTextureView$v1_21_6());
         }
      }

      Matrix3x2f var17 = new Matrix3x2f(this.pose$v1_21_6());
      ScreenRectangle var14 = new ScreenRectangle((int)Math.floor(var3), (int)Math.floor(var5), (int)Math.ceil(var7), (int)Math.ceil(var9));
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         var14 = var14.transformMaxBounds$v1_21_11(var17);
      } else {
         var14 = var14.transformMaxBounds$v1_21_6(var17);
      }

      ScreenRectangle var15 = this.scissorStack.peek$v1_21_6();
      var14 = var15 != null ? var15.intersection(var14) : var14;
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI var16 = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI(
         (RenderPipeline)var1, var12, var17, var11, var15, var14
      );
      this.guiRenderState$v1_21_6.submitGuiElement(var16);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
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
      InventoryScreen_v1_21_2.renderEntityInInventoryFollowsMouse$v1_21_2((GuiGraphics)this, var2, var3, var4, var5, var6, var7, var8, var9, (LivingEntity)var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$submitPictureInPicture$v1_21_6(
      Object var1,
      int var2,
      int var3,
      int var4,
      int var5,
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI> var6
   ) {
      this.guiRenderState$v1_21_6
         .submitPicturesInPictureState(
            new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI(
               var1, var6, var2, var3, var4, var5, new Matrix3x2f(this.pose$v1_21_6()), this.scissorStack.peek$v1_21_6()
            )
         );
   }
}
