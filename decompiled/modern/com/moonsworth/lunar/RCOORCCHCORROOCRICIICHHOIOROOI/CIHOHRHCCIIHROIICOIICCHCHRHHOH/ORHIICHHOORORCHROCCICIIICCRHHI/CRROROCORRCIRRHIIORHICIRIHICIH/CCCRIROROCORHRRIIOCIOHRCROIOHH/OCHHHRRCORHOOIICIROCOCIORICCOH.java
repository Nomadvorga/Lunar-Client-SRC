package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.FloatBuffer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.renderer.ItemModelShaper;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.ItemTransforms.TransformType;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.lwjgl.BufferUtils;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 35
)
@Mixin({ItemRenderer.class})
public abstract class OCHHHRRCORHOOIICIROCOCIORICCOH
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Shadow
   public float blitOffset$v1_16_1;
   @Final
   @Shadow
   public ItemModelShaper itemModelShaper$v1_16_1;
   @Final
   @Shadow
   public ItemModelResolver resolver$v1_21_4;
   @Unique
   private float bridge$blitOffset;
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$wrappedLayerState;
   @Unique
   private final FloatBuffer lunar$matrixBuffer = BufferUtils.createFloatBuffer(16);
   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$currentItemTransform = null;

   @Shadow
   public abstract BakedModel getModel$v1_17_0(ItemStack var1, Level var2, LivingEntity var3, int var4);

   @Shadow
   public abstract void renderAndDecorateItem$v1_16_1(ItemStack var1, int var2, int var3);

   @Shadow
   public abstract void renderGuiItemDecorations$v1_16_1(Font var1, ItemStack var2, int var3, int var4);

   @Shadow
   public abstract void render$v1_19_4(
      ItemStack var1, ItemDisplayContext var2, boolean var3, PoseStack var4, MultiBufferSource var5, int var6, int var7, BakedModel var8
   );

   @Shadow
   public abstract void render$v1_16_1(
      ItemStack var1, TransformType var2, boolean var3, PoseStack var4, MultiBufferSource var5, int var6, int var7, BakedModel var8
   );

   @Shadow
   public abstract void renderAndDecorateItem$v1_19_4(PoseStack var1, ItemStack var2, int var3, int var4);

   @Shadow
   public abstract void renderGuiItemDecorations$v1_19_4(PoseStack var1, Font var2, ItemStack var3, int var4, int var5);

   @Shadow
   public abstract void renderStatic$v1_19_4(
      ItemStack var1, ItemDisplayContext var2, int var3, int var4, PoseStack var5, MultiBufferSource var6, Level var7, int var8
   );

   @Shadow
   public abstract BakedModel getModel$v1_16_1(ItemStack var1, Level var2, LivingEntity var3);

   @Shadow
   public abstract void renderStatic$v1_16_1(ItemStack var1, TransformType var2, int var3, int var4, PoseStack var5, MultiBufferSource var6);

   @Shadow
   public abstract void renderStatic$v1_17_0(ItemStack var1, TransformType var2, int var3, int var4, PoseStack var5, MultiBufferSource var6, int var7);

   @Shadow
   public static VertexConsumer getFoilBufferDirect$v1_16_1(MultiBufferSource var0, RenderType var1, boolean var2, boolean var3) {
      return null;
   }

   @Shadow
   public static VertexConsumer getFoilBuffer$v1_16_1(MultiBufferSource var0, RenderType var1, boolean var2, boolean var3) {
      return null;
   }

   @Shadow
   public static VertexConsumer getFoilBuffer$v1_21_11(
      MultiBufferSource var0, net.minecraft.client.renderer.rendertype.RenderType var1, boolean var2, boolean var3
   ) {
      return null;
   }

   public void bridge$setZLevel(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16) {
         this.blitOffset$v1_16_1 = var1;
      } else {
         this.bridge$blitOffset = var1;
      }
   }

   public float bridge$getZLevel() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 16 ? this.blitOffset$v1_16_1 : this.bridge$blitOffset;
   }

   @Unique
   private PoseStack bridge$getPoseStack(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1
   ) {
      return var1 == null ? new PoseStack() : (PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR();
   }

   public void bridge$renderItemAndEffectIntoGUI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var2,
      int var3,
      int var4
   ) {
      this.bridge$renderItemAndEffectIntoGUI(var1, var2, var3, var4, false);
   }

   public void bridge$renderItemAndEffectIntoGUI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var2,
      int var3,
      int var4,
      boolean var5
   ) {
      var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().IRRCHCIRIRCOOOOHCROCCOOCROIIIH();
      ItemStack var6 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(
         var2
      );
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         GuiGraphics var7 = (GuiGraphics)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().OIHOHRIOIHCCHHHRCHCHICOROORROI().get();
         var7.renderItem(var6, var3, var4);
         if (var5) {
            var7.renderItemDecorations(Minecraft.getInstance().font, var6, var3, var4);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
         PoseStack var9 = this.bridge$getPoseStack(var1);
         GuiGraphics var8 = GuiGraphics.newInstance$v1_20_0(
            Minecraft.getInstance(), var9, Minecraft.getInstance().renderBuffers$v1_16_1().bufferSource$v1_16_1()
         );
         var9.translate(0.0, 0.0, (double)this.bridge$blitOffset);
         var8.renderItem(var6, var3, var4);
         if (var5) {
            var8.renderItemDecorations(Minecraft.getInstance().font, var6, var3, var4);
         }

         var9.translate(0.0, 0.0, (double)(-this.bridge$blitOffset));
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         PoseStack var10 = this.bridge$getPoseStack(var1);
         var10.translate(0.0, 0.0, (double)this.bridge$blitOffset);
         this.renderAndDecorateItem$v1_19_4(var10, var6, var3, var4);
         if (var5) {
            this.renderGuiItemDecorations$v1_19_4(var10, Minecraft.getInstance().font, var6, var3, var4);
         }

         var10.translate(0.0, 0.0, (double)(-this.bridge$blitOffset));
      } else {
         if (var1 != null && var1.IOOCOOIRRCHOHCOHRRHCIRCIIHOIHO()) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var11 = var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO()
               .HOCOHICHOHIORIOCHOCOHOIRIOIORR()
               .bridge$last()
               .bridge$pose();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .OROICCIRHHRIIOCRHOIORROHCCCOCI();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 15) {
               var11.bridge$toJoml().get(this.lunar$matrixBuffer);
            } else {
               var11.bridge$toJoml().transpose().get(this.lunar$matrixBuffer);
            }

            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.lunar$matrixBuffer);
         }

         this.renderAndDecorateItem$v1_16_1(var6, var3, var4);
         if (var5) {
            this.renderGuiItemDecorations$v1_16_1(Minecraft.getInstance().font, var6, var3, var4);
         }

         if (var1 != null && var1.IOOCOOIRRCHOHCOHRRHCIRCIIHOIHO()) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
               .IHIOHHHHCRCOIIROHHIICORHCOICIR();
         }
      }
   }

   public void bridge$renderItemInWorld(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var2
   ) {
      ItemStack var3 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OIOIRCHCIIHRRCOOHHHOOICHHRCRHI(
         var2
      );
      MultiBufferSource var4 = (MultiBufferSource)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().CCRIIOCIROOCIOOORCOHIOORHRHHCC().orElseThrow();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.renderStatic$v1_16_1(
            var3,
            TransformType.FIXED,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR(),
            OverlayTexture.NO_OVERLAY,
            (PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR(),
            var4
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 15) {
         this.renderStatic$v1_17_0(
            var3,
            TransformType.FIXED,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR(),
            OverlayTexture.NO_OVERLAY,
            (PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR(),
            var4,
            0
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32) {
         this.renderStatic$v1_19_4(
            var3,
            ItemDisplayContext.FIXED,
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR(),
            OverlayTexture.NO_OVERLAY,
            (PoseStack)var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().HOCOHICHOHIORIOCHOCOHOIRIOIORR(),
            var4,
            null,
            0
         );
      }
   }

   public void bridge$renderItemAndEffectIntoGUIImmediate(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var2,
      int var3,
      int var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         this.bridge$renderItemAndEffectIntoGUI(var1, var2, var3, var4);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
         if (!var2.bridge$isEmpty()) {
            ItemStackRenderState var5 = new ItemStackRenderState();
            Minecraft.getInstance().getItemModelResolver$v1_21_4().updateForTopItem$v1_21_5(var5, (ItemStack)var2, ItemDisplayContext.GUI, null, null, 0);
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getItemModelShaper() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()
            .getItemModelResolver$v1_21_4();
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)this.resolver$v1_21_4
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI)this.itemModelShaper$v1_16_1;
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$getModel(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var2,
      Object var3
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI var4 = this.bridge$getItemModelShaper();
         return var4 == null ? null : var4.bridge$getItemModel(var1);
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getModel$v1_17_0(
               (ItemStack)var1, (Level)var2, (LivingEntity)var3, 0
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getModel$v1_16_1(
               (ItemStack)var1, (Level)var2, (LivingEntity)var3
            );
      }
   }

   public void bridge$renderItem(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2
   ) {
      throw new UnsupportedOperationException("This operation must include a posestack!");
   }

   public void bridge$renderItem(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      throw new UnsupportedOperationException("This operation must include a posestack!");
   }

   public void bridge$renderItem(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      boolean var3,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH var4,
      Object var5,
      int var6,
      int var7,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var8
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 33) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
            if (var1 instanceof ItemStack) {
               this.renderStatic$v1_19_4(
                  (ItemStack)var1, ItemDisplayContext.valueOf(var2.getModernName()), var6, var7, (PoseStack)var4, (MultiBufferSource)var5, null, 0
               );
            } else {
               ((ItemStackRenderState)var1).render$v1_21_4((PoseStack)var4, (MultiBufferSource)var5, var6, var7);
            }
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            this.render$v1_19_4(
               (ItemStack)var1, ItemDisplayContext.valueOf(var2.getModernName()), var3, (PoseStack)var4, (MultiBufferSource)var5, var6, var7, (BakedModel)var8
            );
         } else {
            this.render$v1_16_1(
               (ItemStack)var1, TransformType.valueOf(var2.getModernName()), var3, (PoseStack)var4, (MultiBufferSource)var5, var6, var7, (BakedModel)var8
            );
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getCurrentTransform() {
      return this.lunar$currentItemTransform;
   }

   public void bridge$setCurrentTransform(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.lunar$currentItemTransform = var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getWrappedLayerState() {
      return this.lunar$wrappedLayerState;
   }

   public void bridge$setWrappedLayerState(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      this.lunar$wrappedLayerState = var1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getFoilBufferDirect(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2,
      boolean var3,
      boolean var4
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)getFoilBufferDirect$v1_16_1(
            (MultiBufferSource)var1, (RenderType)var2, var3, var4
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)getFoilBuffer$v1_21_11(
               (MultiBufferSource)var1, (net.minecraft.client.renderer.rendertype.RenderType)var2, var3, var4
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RCOORCCHCORROOCRICIICHHOIOROOI)getFoilBuffer$v1_16_1(
               (MultiBufferSource)var1, (RenderType)var2, var3, var4
            );
      }
   }
}
