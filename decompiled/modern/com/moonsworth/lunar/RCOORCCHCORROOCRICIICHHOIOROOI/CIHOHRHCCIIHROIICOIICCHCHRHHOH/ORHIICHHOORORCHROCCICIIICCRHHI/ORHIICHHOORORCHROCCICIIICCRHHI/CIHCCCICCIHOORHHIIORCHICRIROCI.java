package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.function.Function;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.Font.GlyphVisitor;
import net.minecraft.client.gui.Font.PreparedTextBuilder;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.gui.font.TextRenderable.Styled;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.GlyphInstance;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({PreparedTextBuilder.class})
public abstract class CIHCCCICCIHOORHHIIORCHICRIROCI implements IRHHIIIRICCRCHHCHHIRHIIOOOIRRI {
   @Final
   @Shadow
   public Font this$0;
   @Final
   @Shadow
   public List<GlyphInstance> glyphs$v1_21_6;
   @Final
   @Shadow
   public List<TextRenderable> glyphs$v1_21_9;
   @Final
   @Shadow
   public List<Styled> glyphs$v1_21_11;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 29
   )
   @WrapOperation(
      method = {"renderCharacters$v1_21_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/font/glyphs/BakedSheetGlyph;renderChar$v1_21_2(Lnet/minecraft/client/gui/font/glyphs/BakedSheetGlyph$GlyphInstance;Lorg/joml/Matrix4f;Lcom/mojang/blaze3d/vertex/VertexConsumer;I)V"
      )}
   )
   private void lunar$wrap$renderCharacters$v1_21_2(
      BakedSheetGlyph var1, GlyphInstance var2, Matrix4f var3, VertexConsumer var4, int var5, Operation<Void> var6
   ) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var7 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.this$0;
      Function var8 = var7.lunar$getColorHolder();
      if (var8 == null) {
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      } else {
         int var9 = (Integer)var8.apply(var2.x + var2.y);
         if (var7.lunar$getShadowState()) {
            var9 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.ROOHOOOOHHHCHCIIHCCROCRHHHIORC(var9);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 28
            && ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
               .bridge$hasShadow$v1_21_4()) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
               .bridge$setShadowColor(com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.ROOHOOOOHHHCHCIIHCCROCRHHHIORC(var9));
         }

         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
            .bridge$setColor(var9);
         var6.call(new Object[]{var1, var2, var3, var4, var5});
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Inject(
      method = {"visit$v1_21_6", "visit"},
      at = {@At("HEAD")}
   )
   private void lunar$visit(GlyphVisitor var1, CallbackInfo var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.this$0;
      Function var4 = var3.lunar$getColorHolder();
      if (var4 != null) {
         this.lunar$recolor(var4, var3.lunar$getShadowState());
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @Override
   public void lunar$recolor(Function<Float, Integer> var1) {
      this.lunar$recolor(var1, false);
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   private void lunar$recolor(Function<Float, Integer> var1, boolean var2) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         for (Styled var4 : this.glyphs$v1_21_11) {
            if (var4 instanceof GlyphInstance var5) {
               this.lunar$colorGlyph(var1, var2, var5);
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         for (TextRenderable var9 : this.glyphs$v1_21_9) {
            if (var9 instanceof GlyphInstance var11) {
               this.lunar$colorGlyph(var1, var2, var11);
            }
         }
      } else {
         for (GlyphInstance var10 : this.glyphs$v1_21_6) {
            this.lunar$colorGlyph(var1, var2, var10);
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   private void lunar$colorGlyph(Function<Float, Integer> var1, boolean var2, GlyphInstance var3) {
      int var4 = (Integer)var1.apply(var3.x + var3.y);
      if (var2) {
         var4 = com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.ROOHOOOOHHHCHCIIHCCROCRHHHIORC(var4);
      } else if (((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3)
         .bridge$hasShadow$v1_21_4()) {
         ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3)
            .bridge$setShadowColor(com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.ROOHOOOOHHHCHCIIHCCROCRHHHIORC(var4));
      }

      ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3)
         .bridge$setColor(var4);
   }
}
