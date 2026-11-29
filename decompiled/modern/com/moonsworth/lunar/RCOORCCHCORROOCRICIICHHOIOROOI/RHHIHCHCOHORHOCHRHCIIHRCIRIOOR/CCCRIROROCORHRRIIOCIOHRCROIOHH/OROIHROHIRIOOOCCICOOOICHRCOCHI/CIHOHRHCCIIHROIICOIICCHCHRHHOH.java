package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.google.common.collect.Lists;
import com.mojang.blaze3d.font.GlyphInfo;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.gui.Font.GlyphVisitor;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import net.minecraft.client.gui.font.glyphs.EmptyGlyph;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.EffectInstance;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.GlyphInstance;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.network.chat.Style;
import net.minecraft.network.chat.TextColor;
import net.minecraft.util.ARGB;
import net.minecraft.util.FormattedCharSink;
import org.joml.Matrix4f;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 7,
   max = 29
)
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements FormattedCharSink {
   public final MultiBufferSource bufferSource;
   public final boolean HOIOHOCOHOCHIHHOOOOIHHOHHCCOIH;
   public final float HIOORRIRRICRCRCRHRCCCHORCCRIIR;
   public final float RCHHCRIROROIOICIHCCOOCOOHOHIIC;
   public final float HROROCCCOCIIOCICIORCROOHRCCCRH;
   public final float OHCCIOCRICOORCCOORHCRRORRHICIR;
   public final float IROICRCIIHOHRIIRORRRIRHOORRRRI;
   public final com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI ORRHOOCCOIOCOIHHOIOHICIIIROHOO;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   private DisplayMode IHHRIOORHCOCCICOIICHICOOICHIRO;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   private boolean ROHHHCHRHOIRROIOOOORCCHORHRHCC;
   public final int ORIICRRCRHRCRICHCOIHCRHICROHRC;
   public float x;
   public float y;
   @Nullable
   public List<EffectInstance> CIIOHRHHCHHRIRICHIHCCHCHCRCIHH;
   public Style CRRHOICRROROCIIHHRICROHRHHRCOO;
   public FontSet HRHRRHICRHIRIOIHOCIIHRCRHHORRO;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26
   )
   public List<GlyphInstance> HCIIIHHIRHCHHIRRRIROIHHIRCIRRO;

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(EffectInstance var1) {
      if (this.CIIOHRHHCHHRIRICHIHCCHCHCRCIHH == null) {
         this.CIIOHRHHCHHRIRICHIHCCHCHCRCIHH = Lists.newArrayList();
      }

      this.CIIOHRHHCHHRIRICHIHCCHCHCRCIHH.add(var1);
   }

   public static CIHOHRHCCIIHROIICOIICCHCHRHHOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      MultiBufferSource var0,
      float var1,
      float var2,
      int var3,
      boolean var4,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5,
      boolean var6,
      int var7
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
         ? new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0, var1, var2, var3, var4, var5, var6 ? DisplayMode.SEE_THROUGH : DisplayMode.NORMAL, var7)
         : new CIHOHRHCCIIHROIICOIICCHCHRHHOH(var0, var1, var2, var3, var4, var5, var6, var7);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      MultiBufferSource var1,
      float var2,
      float var3,
      int var4,
      boolean var5,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6,
      DisplayMode var7,
      int var8
   ) {
      this.bufferSource = var1;
      this.x = var2;
      this.y = var3;
      this.HOIOHOCOHOCHIHHOOOOIHHOHHCCOIH = var5;
      this.HIOORRIRRICRCRCRHRCCCHORCCRIIR = var5 ? 0.25F : 1.0F;
      this.RCHHCRIROROIOICIHCCOOCOOHOHIIC = (float)(var4 >> 16 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
      this.HROROCCCOCIIOCICIORCROOHRCCCRH = (float)(var4 >> 8 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
      this.OHCCIOCRICOORCCOORHCRRORRHICIR = (float)(var4 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
      this.IROICRCIIHOHRIIRORRRIRHOORRRRI = (float)(var4 >> 24 & 0xFF) / 255.0F;
      this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO = var6;
      this.IHHRIOORHCOCCICOIICHICOOICHIRO = var7;
      this.ORIICRRCRHRCRICHCOIHCRHICROHRC = var8;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         this.HCIIIHHIRHCHHIRRRIROIHHIRCIRRO = new ArrayList<>();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      MultiBufferSource var1,
      float var2,
      float var3,
      int var4,
      boolean var5,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6,
      boolean var7,
      int var8
   ) {
      this.bufferSource = var1;
      this.x = var2;
      this.y = var3;
      this.HOIOHOCOHOCHIHHOOOOIHHOHHCCOIH = var5;
      this.HIOORRIRRICRCRCRHRCCCHORCCRIIR = var5 ? 0.25F : 1.0F;
      this.RCHHCRIROROIOICIHCCOOCOOHOHIIC = (float)(var4 >> 16 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
      this.HROROCCCOCIIOCICIORCROOHRCCCRH = (float)(var4 >> 8 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
      this.OHCCIOCRICOORCCOORHCRRORRHICIR = (float)(var4 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
      this.IROICRCIIHOHRIIRORRRIRHOORRRRI = (float)(var4 >> 24 & 0xFF) / 255.0F;
      this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO = var6;
      this.ROHHHCHRHOIRROIOOOORCCHORHRHCC = var7;
      this.ORIICRRCRHRCRICHCOIHCRHICROHRC = var8;
   }

   public boolean accept(int var1, Style var2, int var3) {
      Font var4 = Minecraft.getInstance().font;
      FontSet var5 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var2);
      GlyphInfo var6;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
         var6 = var5.getGlyphInfo$v1_19_2(var3, var4.filterFishyGlyphs$v1_19_2);
      } else {
         var6 = var5.getGlyphInfo$v1_16_1(var3);
      }

      BakedSheetGlyph var7 = var2.isObfuscated() && var3 != 32 ? var5.getRandomGlyph$v1_16_1(var6) : var5.getGlyph$v1_16_1(var3);
      boolean var8 = var2.isBold();
      float var9 = this.IROICRCIIHOHRIIRORRRIRHOORRRRI;
      TextColor var10 = var2.getColor();
      float var11;
      float var12;
      float var13;
      if (var10 != null) {
         int var14 = var10.getValue();
         var11 = (float)(var14 >> 16 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
         var12 = (float)(var14 >> 8 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
         var13 = (float)(var14 & 0xFF) / 255.0F * this.HIOORRIRRICRCRCRHRCCCHORCCRIIR;
      } else {
         var11 = this.RCHHCRIROROIOICIHCCOOCOOHOHIIC;
         var12 = this.HROROCCCOCIIOCICIORCROOHRCCCRH;
         var13 = this.OHCCIOCRICOORCCOORHCRRORRHICIR;
      }

      if (!(var7 instanceof EmptyGlyph)) {
         float var15 = var8 ? var6.getBoldOffset() : 0.0F;
         float var19 = this.HOIOHOCOHOCHIHHOOOOIHHOHHCCOIH ? var6.getShadowOffset() : 0.0F;
         VertexConsumer var16 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var7);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            int var17 = ARGB.colorFromFloat(var9, var11, var12, var13);
            GlyphInstance var18;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28) {
               var18 = GlyphInstance.newInstance$v1_21_4(this.x + var19, this.y + var19, var17, 0, var7, var2, var15, 0.0F);
            } else {
               var18 = GlyphInstance.newInstance$v1_21_2(this.x + var19, this.y + var19, var17, var7, var2, var15);
            }

            this.HCIIIHHIRHCHHIRRRIROIHHIRCIRRO.add(var18);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4)
               .bridge$renderChar$v1_19_3(
                  var7,
                  var8,
                  var2.isItalic(),
                  var15,
                  this.x + var19,
                  this.y + var19,
                  (Matrix4f)this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO,
                  var16,
                  var11,
                  var12,
                  var13,
                  var9,
                  this.ORIICRRCRHRCRICHCOIHCRHICROHRC
               );
         } else {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var4)
               .bridge$renderChar$v1_16_1(
                  var7,
                  var8,
                  var2.isItalic(),
                  var15,
                  this.x + var19,
                  this.y + var19,
                  (com.mojang.math.Matrix4f)this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO,
                  var16,
                  var11,
                  var12,
                  var13,
                  var9,
                  this.ORIICRRCRHRCRICHCOIHCRHICROHRC
               );
         }
      }

      float var21 = var6.getAdvance(var8);
      float var20 = this.HOIOHOCOHOCHIHHOOOOIHHOHHCCOIH ? 1.0F : 0.0F;
      if (var2.isStrikethrough()) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.x + var20 - 1.0F, this.y + var20 + 4.5F, this.x + var20 + var21, this.y + var20 + 4.5F - 1.0F, 0.01F, var11, var12, var13, var9
            )
         );
      }

      if (var2.isUnderlined()) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               this.x + var20 - 1.0F, this.y + var20 + 9.0F, this.x + var20 + var21, this.y + var20 + 9.0F - 1.0F, 0.01F, var11, var12, var13, var9
            )
         );
      }

      this.x += var21;
      return true;
   }

   public float RHCIRCIHHHIORORHORCHCOIHCRHRHR(Font var1, boolean var2, boolean var3, int var4, float var5) {
      EffectInstance var6 = null;
      if (var4 != 0) {
         float var7 = (float)(var4 >> 24 & 0xFF) / 255.0F;
         float var8 = (float)(var4 >> 16 & 0xFF) / 255.0F;
         float var9 = (float)(var4 >> 8 & 0xFF) / 255.0F;
         float var10 = (float)(var4 & 0xFF) / 255.0F;
         float var11 = 1.0F;
         var6 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var5 - (var2 ? 1.0F : 0.0F), this.y + 9.0F, this.x + (var3 ? 1.0F : 0.0F), this.y - 1.0F, 1.0F, var8, var9, var10, var7
         );
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            GlyphVisitor.forMultiBufferSource$v26_1(
               this.bufferSource, (Matrix4f)this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO, this.IHHRIOORHCOCCICOIICHICOOICHIRO, this.ORIICRRCRHRCRICHCOIHCRHICROHRC
            ),
            var6
         );
         return this.x;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1,
            GlyphVisitor.forMultiBufferSource$v1_21_6(
               this.bufferSource, (Matrix4f)this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO, this.IHHRIOORHCOCCICOIICHICOOICHIRO, this.ORIICRRCRHRCRICHCOIHCRHICROHRC
            ),
            var6
         );
         return this.x;
      } else {
         if (var6 != null) {
            this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6);
         }

         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            this.CIRHRCOCRHOICIRCORICIRIRHROHOI();
         }

         if (this.CIIOHRHHCHHRIRICHIHCCHCHCRCIHH != null) {
            BakedSheetGlyph var12 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
               .bridge$getFontSet$v1_16_1(Style.DEFAULT_FONT$v1_16_1)
               .whiteGlyph$v1_16_1();
            VertexConsumer var13 = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var12);

            for (EffectInstance var15 : this.CIIOHRHHCHHRIRICHIHCCHCHCRCIHH) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
                  var12.renderEffect$v1_19_3(var15, (Matrix4f)this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO, var13, this.ORIICRRCRHRCRICHCOIHCRHICROHRC);
               } else {
                  var12.renderEffect$v1_16_1(var15, (com.mojang.math.Matrix4f)this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO, var13, this.ORIICRRCRHRCRICHCOIHCRHICROHRC);
               }
            }
         }

         return this.x;
      }
   }

   private EffectInstance RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      float var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? new EffectInstance(var1, var2, var3, var4, var5, ARGB.colorFromFloat(var9, var6, var7, var8))
         : new EffectInstance(var1, var2, var3, var4, var5, var6, var7, var8, var9);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Font var1, GlyphVisitor var2, EffectInstance var3) {
      BakedSheetGlyph var4 = null;
      if (var3 != null) {
         var4 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$getFontSet$v1_16_1(Style.DEFAULT_FONT$v1_16_1)
            .whiteGlyph$v1_16_1();
         var2.acceptEffect$v1_21_6(var4, var3);
      }

      for (GlyphInstance var6 : this.HCIIIHHIRHCHHIRRRIROIHHIRCIRRO) {
         var2.acceptGlyph$v1_21_6(var6);
      }

      if (this.CIIOHRHHCHHRIRICHIHCCHCHCRCIHH != null) {
         if (var4 == null) {
            var4 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
               .bridge$getFontSet$v1_16_1(Style.DEFAULT_FONT$v1_16_1)
               .whiteGlyph$v1_16_1();
         }

         for (EffectInstance var8 : this.CIIOHRHHCHHRIRICHIHCCHCHCRCIHH) {
            var2.acceptEffect$v1_21_6(var4, var8);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 29
   )
   private void CIRHRCOCRHOICIRCORICIRIRHROHOI() {
      for (GlyphInstance var2 : this.HCIIIHHIRHCHHIRRRIROIHHIRCIRRO) {
         BakedSheetGlyph var3 = var2.glyph();
         VertexConsumer var4 = this.bufferSource.getBuffer$v1_16_1(var3.renderType$v1_17_0(this.IHHRIOORHCOCCICOIICHICOOICHIRO));
         var3.renderChar$v1_21_2(var2, (Matrix4f)this.ORRHOOCCOIOCOIHHOIOHICIIIROHOO, var4, this.ORIICRRCRHRCRICHCOIHCRHICROHRC);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private VertexConsumer RHCIRCIHHHIORORHORCHCOIHCRHRHR(BakedSheetGlyph var1) {
      RenderType var2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         var2 = var1.renderType$v1_17_0(this.IHHRIOORHCOCCICOIICHICOOICHIRO);
      } else {
         var2 = var1.renderType$v1_16_1(this.ROHHHCHRHOIRROIOOOORCCHORHRHCC);
      }

      return this.bufferSource.getBuffer$v1_16_1(var2);
   }

   public FontSet RHCIRCIHHHIORORHORCHCOIHCRHRHR(Font var1, Style var2) {
      if (var2 != this.CRRHOICRROROCIIHHRICROHRHHRCOO) {
         this.CRRHOICRROROCIIHHRICROHRHHRCOO = var2;
         this.HRHRRHICRHIRIOIHOCIIHRCRHHORRO = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1)
            .bridge$getFontSet$v1_16_1(var2.getFont$v1_16_1());
      }

      return this.HRHRRHICRHIRIOIHOCIIHRCRHHORRO;
   }
}
