package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.Optional;
import java.util.function.Function;
import net.minecraft.client.StringSplitter;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.gui.Font.GlyphVisitor;
import net.minecraft.client.gui.Font.PreparedText;
import net.minecraft.client.gui.Font.PreparedTextBuilder;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.MutableComponent_v1_16_1;
import net.minecraft.network.chat.MutableComponent_v1_19_pre;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.Nullable;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({Font.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Final
   @Shadow
   public StringSplitter splitter;
   @Unique
   private Function<Float, Integer> lunar$color = null;
   @Unique
   private boolean lunar$shadow = false;

   @Shadow
   public abstract int width(FormattedText var1);

   @Shadow
   public abstract int width(String var1);

   @Shadow
   public abstract int drawInBatch$v1_16_5(
      Component var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract int drawInBatch$v1_16_1(
      FormattedText var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract int drawInBatch$v1_16_1(
      String var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract int drawInBatch$v1_19_3(
      String var1, float var2, float var3, int var4, boolean var5, org.joml.Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract int drawInBatch$v1_19_3(
      Component var1, float var2, float var3, int var4, boolean var5, org.joml.Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract int drawInBatch$v1_19_4(
      String var1, float var2, float var3, int var4, boolean var5, org.joml.Matrix4f var6, MultiBufferSource var7, DisplayMode var8, int var9, int var10
   );

   @Shadow
   public abstract int drawInBatch$v1_19_4(
      Component var1, float var2, float var3, int var4, boolean var5, org.joml.Matrix4f var6, MultiBufferSource var7, DisplayMode var8, int var9, int var10
   );

   @Shadow
   public abstract float renderText$v1_19_4(
      FormattedCharSequence var1,
      float var2,
      float var3,
      int var4,
      boolean var5,
      org.joml.Matrix4f var6,
      MultiBufferSource var7,
      DisplayMode var8,
      int var9,
      int var10
   );

   @Shadow
   public abstract float renderText$v1_19_3(
      FormattedCharSequence var1,
      float var2,
      float var3,
      int var4,
      boolean var5,
      org.joml.Matrix4f var6,
      MultiBufferSource var7,
      boolean var8,
      int var9,
      int var10
   );

   @Shadow
   public abstract float renderText$v1_16_5(
      FormattedCharSequence var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract float renderText$v1_16_1(
      FormattedText var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract float renderText$v1_19_4(
      String var1, float var2, float var3, int var4, boolean var5, org.joml.Matrix4f var6, MultiBufferSource var7, DisplayMode var8, int var9, int var10
   );

   @Shadow
   public abstract float renderText$v1_19_3(
      String var1, float var2, float var3, int var4, boolean var5, org.joml.Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract float renderText$v1_16_1(
      String var1, float var2, float var3, int var4, boolean var5, Matrix4f var6, MultiBufferSource var7, boolean var8, int var9, int var10
   );

   @Shadow
   public abstract float renderText$v1_21_2(
      String var1,
      float var2,
      float var3,
      int var4,
      boolean var5,
      org.joml.Matrix4f var6,
      MultiBufferSource var7,
      DisplayMode var8,
      int var9,
      int var10,
      boolean var11
   );

   @Shadow
   public abstract float renderText$v1_21_2(
      FormattedCharSequence var1,
      float var2,
      float var3,
      int var4,
      boolean var5,
      org.joml.Matrix4f var6,
      MultiBufferSource var7,
      DisplayMode var8,
      int var9,
      int var10,
      boolean var11
   );

   @Shadow
   public abstract PreparedText prepareText$v1_21_6(FormattedCharSequence var1, float var2, float var3, int var4, boolean var5, int var6);

   @Shadow
   public abstract PreparedText prepareText$v1_21_6(String var1, float var2, float var3, int var4, boolean var5, int var6);

   @Shadow
   public abstract void drawInBatch$v1_21_6(
      Component var1, float var2, float var3, int var4, boolean var5, org.joml.Matrix4f var6, MultiBufferSource var7, DisplayMode var8, int var9, int var10
   );

   @Shadow
   public abstract void drawInBatch$v1_21_6(
      String var1, float var2, float var3, int var4, boolean var5, org.joml.Matrix4f var6, MultiBufferSource var7, DisplayMode var8, int var9, int var10
   );

   @Shadow
   public abstract PreparedText prepareText$v1_21_11(FormattedCharSequence var1, float var2, float var3, int var4, boolean var5, boolean var6, int var7);

   @Shadow
   public abstract void drawInBatch$v26_1(
      Component var1, float var2, float var3, int var4, boolean var5, Matrix4fc var6, MultiBufferSource var7, DisplayMode var8, int var9, int var10
   );

   @Shadow
   public abstract void drawInBatch$v26_1(
      String var1, float var2, float var3, int var4, boolean var5, Matrix4fc var6, MultiBufferSource var7, DisplayMode var8, int var9, int var10
   );

   public void lunar$setColorHolder(@Nullable Function<Float, Integer> var1) {
      this.lunar$color = var1;
   }

   @Nullable
   public Function<Float, Integer> lunar$getColorHolder() {
      return this.lunar$color;
   }

   public void lunar$setShadowState(boolean var1) {
      this.lunar$shadow = var1;
   }

   public boolean lunar$getShadowState() {
      return this.lunar$shadow;
   }

   public float bridge$getStringWidth(String var1) {
      return (float)this.width(var1);
   }

   @Unique
   private PoseStack lunar$getPoseStack(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1
   ) {
      return var1 == null
         ? new PoseStack()
         : (PoseStack)((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR)var1)
            .HOCOHICHOHIORIOCHOCOHOIRIOIORR();
   }

   @Unique
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI lunar$getBufferSource(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1
   ) {
      if (var1 != null) {
         Optional var2 = var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().CCRIIOCIROOCIOOORCOHIOORHRHHCC();
         if (var2.isPresent()) {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2.get();
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
         return new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
            256
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 24
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)MultiBufferSource.immediate$v1_21_0(
               Tesselator.getInstance().buffer$v1_21_0
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI)MultiBufferSource.immediate$v1_16_1(
               Tesselator.getInstance().getBuilder$v1_16_1()
            );
      }
   }

   @Unique
   private void lunar$endBufferSource(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      if (var1.IOOCOOIRRCHOHCOHRRHCIRCIIHOIHO() && var1.OCIIRCIIRRIOCCHRHIICIIOROHCOCO().CCRIIOCIROOCIOOORCOHIOORHRHHCC().isEmpty()) {
         var2.bridge$endBatch();
      }
   }

   public float bridge$drawShadow(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      String var2,
      float var3,
      float var4,
      int var5
   ) {
      PoseStack var6 = this.lunar$getPoseStack(var1);
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = this.lunar$getBufferSource(
         var1
      );
      int var8 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if ((var5 & 0xFF000000) == 0) {
            var5 |= -16777216;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            PreparedText var11 = this.prepareText$v1_21_6(var2, var3, var4, var5, true, 0);
            var11.visit(
               new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var7, var6.last().pose$v1_19_3, DisplayMode.NORMAL, var8
               )
            );
         } else {
            this.drawInBatch$v26_1(var2, var3, var4, var5, true, var6.last().pose$v1_19_3, (MultiBufferSource)var7, DisplayMode.NORMAL, 0, var8);
         }

         this.lunar$endBufferSource(var1, var7);
         return var3;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if ((var5 & 0xFF000000) == 0) {
            var5 |= -16777216;
         }

         this.drawInBatch$v1_21_6(var2, var3, var4, var5, true, var6.last().pose$v1_19_3, (MultiBufferSource)var7, DisplayMode.NORMAL, 0, var8);
         this.lunar$endBufferSource(var1, var7);
         return var3;
      } else {
         var5 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$adjustColor$v1_16_1(var5);
         float var9;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            var9 = this.renderText$v1_21_2(var2, var3, var4, var5, true, var6.last().pose$v1_19_3, (MultiBufferSource)var7, DisplayMode.NORMAL, 0, var8, false);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            var9 = this.renderText$v1_19_4(var2, var3, var4, var5, true, var6.last().pose$v1_19_3, (MultiBufferSource)var7, DisplayMode.NORMAL, 0, var8);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            var9 = this.renderText$v1_19_3(var2, var3, var4, var5, true, var6.last().pose$v1_19_3, (MultiBufferSource)var7, false, 0, var8);
         } else {
            var9 = this.renderText$v1_16_1(var2, var3, var4, var5, true, var6.last().pose$v1_16_1, (MultiBufferSource)var7, false, 0, var8);
         }

         this.lunar$endBufferSource(var1, var7);
         return var9;
      }
   }

   public float bridge$drawShadow(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      float var3,
      float var4,
      int var5
   ) {
      PoseStack var6 = this.lunar$getPoseStack(var1);
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var7 = this.lunar$getBufferSource(
         var1
      );
      int var8 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if ((var5 & 0xFF000000) == 0) {
            var5 |= -16777216;
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            PreparedText var11 = this.prepareText$v1_21_11(((Component)var2).getVisualOrderText$v1_16_5(), var3, var4, var5, true, false, 0);
            var11.visit(
               new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var7, var6.last().pose$v1_19_3, DisplayMode.NORMAL, var8
               )
            );
         } else {
            this.drawInBatch$v26_1((Component)var2, var3, var4, var5, true, var6.last().pose$v1_19_3, (MultiBufferSource)var7, DisplayMode.NORMAL, 0, var8);
         }

         this.lunar$endBufferSource(var1, var7);
         return var3;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if ((var5 & 0xFF000000) == 0) {
            var5 |= -16777216;
         }

         this.drawInBatch$v1_21_6((Component)var2, var3, var4, var5, true, var6.last().pose$v1_19_3, (MultiBufferSource)var7, DisplayMode.NORMAL, 0, var8);
         this.lunar$endBufferSource(var1, var7);
         return var3;
      } else {
         var5 = RHCIRCIHHHIORORHORCHCOIHCRHRHR.bridge$adjustColor$v1_16_1(var5);
         float var9;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            var9 = this.renderText$v1_21_2(
               ((Component)var2).getVisualOrderText$v1_16_5(),
               var3,
               var4,
               var5,
               true,
               var6.last().pose$v1_19_3,
               (MultiBufferSource)var7,
               DisplayMode.NORMAL,
               0,
               var8,
               false
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
            var9 = this.renderText$v1_19_4(
               ((Component)var2).getVisualOrderText$v1_16_5(),
               var3,
               var4,
               var5,
               true,
               var6.last().pose$v1_19_3,
               (MultiBufferSource)var7,
               DisplayMode.NORMAL,
               0,
               var8
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            var9 = this.renderText$v1_19_3(
               ((Component)var2).getVisualOrderText$v1_16_5(), var3, var4, var5, true, var6.last().pose$v1_19_3, (MultiBufferSource)var7, false, 0, var8
            );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
            var9 = this.renderText$v1_16_5(
               ((Component)var2).getVisualOrderText$v1_16_5(), var3, var4, var5, true, var6.last().pose$v1_16_1, (MultiBufferSource)var7, false, 0, var8
            );
         } else {
            var9 = this.renderText$v1_16_1((Component)var2, var3, var4, var5, true, var6.last().pose$v1_16_1, (MultiBufferSource)var7, false, 0, var8);
         }

         this.lunar$endBufferSource(var1, var7);
         return var9;
      }
   }

   public float bridge$drawShadow(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.adventure.text.Component var2,
      float var3,
      float var4,
      int var5
   ) {
      return this.bridge$drawShadow(
         var1,
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var2),
         var3,
         var4,
         var5 == -1 && var2.color() != null ? var2.color().value() : var5
      );
   }

   public float bridge$drawString(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      String var2,
      float var3,
      float var4,
      int var5,
      boolean var6
   ) {
      PoseStack var7 = this.lunar$getPoseStack(var1);
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = this.lunar$getBufferSource(
         var1
      );
      int var9 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR();
      int var10;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if ((var5 & 0xFF000000) == 0) {
            var5 |= -16777216;
         }

         PreparedText var11 = this.prepareText$v1_21_6(var2, var3, var4, var5, var6, 0);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            var11.visit(GlyphVisitor.forMultiBufferSource$v1_21_6((MultiBufferSource)var8, var7.last().pose$v1_19_3, DisplayMode.NORMAL, var9));
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
            var11.visit(GlyphVisitor.forMultiBufferSource$v26_1((MultiBufferSource)var8, var7.last().pose$v1_19_3, DisplayMode.NORMAL, var9));
         } else {
            var11.visit(
               new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var8, var7.last().pose$v1_19_3, DisplayMode.NORMAL, var9
               )
            );
         }

         if (var11 instanceof PreparedTextBuilder var12) {
            var10 = Mth.ceil(var12.x) + (var6 ? 1 : 0);
         } else {
            var10 = this.width(var2) + (var6 ? 1 : 0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         var10 = this.drawInBatch$v1_19_4(var2, var3, var4, var5, var6, var7.last().pose$v1_19_3, (MultiBufferSource)var8, DisplayMode.NORMAL, 0, var9);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 15) {
         var10 = this.drawInBatch$v1_19_3(var2, var3, var4, var5, var6, var7.last().pose$v1_19_3, (MultiBufferSource)var8, false, 0, var9);
      } else {
         var10 = this.drawInBatch$v1_16_1(var2, var3, var4, var5, var6, var7.last().pose$v1_16_1, (MultiBufferSource)var8, false, 0, var9);
      }

      this.lunar$endBufferSource(var1, var8);
      return (float)var10;
   }

   public float bridge$drawString(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      String var2,
      float var3,
      float var4,
      Function<Float, Integer> var5,
      boolean var6
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 28) {
         return super.bridge$drawString(var1, var2, var3, var4, var5, var6);
      } else {
         this.lunar$setColorHolder(var5);
         float var7 = this.bridge$drawString(var1, var2, var3, var4, (Integer)var5.apply(var3 + var4), var6);
         this.lunar$setColorHolder(null);
         return var7;
      }
   }

   public float bridge$drawString(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      float var3,
      float var4,
      Function<Float, Integer> var5,
      boolean var6
   ) {
      this.lunar$setColorHolder(var5);
      float var7 = this.bridge$drawString(var1, var2, var3, var4, (Integer)var5.apply(var3 + var4), var6);
      this.lunar$setColorHolder(null);
      return var7;
   }

   public float bridge$drawString(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      float var3,
      float var4,
      int var5,
      boolean var6
   ) {
      PoseStack var7 = this.lunar$getPoseStack(var1);
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI var8 = this.lunar$getBufferSource(
         var1
      );
      int var9 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OHRIOHRHIHHIIHRCICRCCHHHCHRRRR();
      Component var10 = (Component)var2;
      int var11;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         if ((var5 & 0xFF000000) == 0) {
            var5 |= -16777216;
         }

         PreparedText var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35
            ? this.prepareText$v1_21_11(var10.getVisualOrderText$v1_16_5(), var3, var4, var5, var6, false, 0)
            : this.prepareText$v1_21_6(var10.getVisualOrderText$v1_16_5(), var3, var4, var5, var6, 0);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            var12.visit(GlyphVisitor.forMultiBufferSource$v1_21_6((MultiBufferSource)var8, var7.last().pose$v1_19_3, DisplayMode.NORMAL, var9));
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 38) {
            var12.visit(GlyphVisitor.forMultiBufferSource$v26_1((MultiBufferSource)var8, var7.last().pose$v1_19_3, DisplayMode.NORMAL, var9));
         } else {
            var12.visit(
               new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var8, var7.last().pose$v1_19_3, DisplayMode.NORMAL, var9
               )
            );
         }

         if (var12 instanceof PreparedTextBuilder var13) {
            var11 = Mth.ceil(var13.x) + (var6 ? 1 : 0);
         } else {
            var11 = this.width(var10) + (var6 ? 1 : 0);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16) {
         var11 = this.drawInBatch$v1_19_4(var10, var3, var4, var5, var6, var7.last().pose$v1_19_3, (MultiBufferSource)var8, DisplayMode.NORMAL, 0, var9);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 15) {
         var11 = this.drawInBatch$v1_19_3(var10, var3, var4, var5, var6, var7.last().pose$v1_19_3, (MultiBufferSource)var8, false, 0, var9);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         var11 = this.drawInBatch$v1_16_5(var10, var3, var4, var5, var6, var7.last().pose$v1_16_1, (MultiBufferSource)var8, false, 0, var9);
      } else {
         var11 = this.drawInBatch$v1_16_1(var10, var3, var4, var5, var6, var7.last().pose$v1_16_1, (MultiBufferSource)var8, false, 0, var9);
      }

      this.lunar$endBufferSource(var1, var8);
      return (float)var11;
   }

   public float bridge$drawString(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.adventure.text.Component var2,
      float var3,
      float var4,
      Function<Float, Integer> var5,
      boolean var6
   ) {
      return this.bridge$drawString(
         var1,
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var2),
         var3,
         var4,
         var2.color() == null ? var5 : var1x -> var2.color().value(),
         var6
      );
   }

   public float bridge$drawString(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1,
      com.moonsworth.lunar.lib.adventure.text.Component var2,
      float var3,
      float var4,
      int var5,
      boolean var6
   ) {
      return this.bridge$drawString(
         var1,
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var2),
         var3,
         var4,
         var5 == -1 && var2.color() != null ? var2.color().value() : var5,
         var6
      );
   }

   public void tick() {
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR> bridge$wrapLines(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      int var2
   ) {
      return this.splitter
         .splitLines((FormattedText)var1, var2, Style.EMPTY)
         .stream()
         .map(
            var0 -> {
               Component var1x = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                  .HOHCICRCRCCOIHRHIRCRROIORCCHII("");
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
                  MutableComponent_v1_19_pre var3 = (MutableComponent_v1_19_pre)var1x;
                  var0.visit(
                     (var1xx, var2xx) -> {
                        var3.append(
                           ((MutableComponent_v1_19_pre)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                                 .HOHCICRCRCCOIHRHIRCRROIORCCHII(var2xx))
                              .setStyle(var1xx)
                        );
                        return Optional.empty();
                     },
                     Style.EMPTY
                  );
                  return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3;
               } else {
                  MutableComponent_v1_16_1 var2x = (MutableComponent_v1_16_1)var1x;
                  var0.visit(
                     (var1xx, var2xx) -> {
                        var2x.append(
                           ((MutableComponent_v1_16_1)com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                                 .HOHCICRCRCCOIHRHIRCRROIORCCHII(var2xx))
                              .setStyle(var1xx)
                        );
                        return Optional.empty();
                     },
                     Style.EMPTY
                  );
                  return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2x;
               }
            }
         )
         .toList();
   }

   public void clearCaches() {
   }

   public float bridge$getStringWidth(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      return (float)this.width((Component)var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @WrapMethod(
      method = {"renderChar$v1_16_1"}
   )
   private void lunar$renderChar$v1_16_1(
      BakedSheetGlyph var1,
      boolean var2,
      boolean var3,
      float var4,
      float var5,
      float var6,
      Matrix4f var7,
      VertexConsumer var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      Operation<Void> var14
   ) {
      if (this.lunar$color == null) {
         var14.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13});
      } else {
         int var15 = this.lunar$color.apply(var5 + var6);
         if (this.lunar$shadow) {
            var15 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.ROOHOOOOHHHCHCIIHCCROCRHHHIORC(var15);
         }

         var12 = (float)(var15 >> 24 & 0xFF) / 255.0F;
         var9 = (float)(var15 >> 16 & 0xFF) / 255.0F;
         var11 = (float)(var15 >> 8 & 0xFF) / 255.0F;
         var10 = (float)(var15 & 0xFF) / 255.0F;
         var14.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 25
   )
   @WrapMethod(
      method = {"renderChar$v1_19_3"}
   )
   private void lunar$renderChar$v1_19_3(
      BakedSheetGlyph var1,
      boolean var2,
      boolean var3,
      float var4,
      float var5,
      float var6,
      org.joml.Matrix4f var7,
      VertexConsumer var8,
      float var9,
      float var10,
      float var11,
      float var12,
      int var13,
      Operation<Void> var14
   ) {
      if (this.lunar$color == null) {
         var14.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13});
      } else {
         int var15 = this.lunar$color.apply(var5 + var6);
         if (this.lunar$shadow) {
            var15 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.ROOHOOOOHHHCHCIIHCCROCRHHHIORC(var15);
         }

         var12 = (float)(var15 >> 24 & 0xFF) / 255.0F;
         var9 = (float)(var15 >> 16 & 0xFF) / 255.0F;
         var11 = (float)(var15 >> 8 & 0xFF) / 255.0F;
         var10 = (float)(var15 & 0xFF) / 255.0F;
         var14.call(new Object[]{var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13});
      }
   }
}
