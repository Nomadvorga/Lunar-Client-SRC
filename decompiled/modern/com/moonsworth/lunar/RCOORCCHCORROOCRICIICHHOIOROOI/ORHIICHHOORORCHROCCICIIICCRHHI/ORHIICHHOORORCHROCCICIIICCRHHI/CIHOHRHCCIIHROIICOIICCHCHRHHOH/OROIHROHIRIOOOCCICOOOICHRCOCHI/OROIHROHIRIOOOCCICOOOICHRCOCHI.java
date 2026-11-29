package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.IdentityHashMap;
import java.util.Map;
import net.minecraft.client.gui.Font.DisplayMode;
import net.minecraft.client.gui.Font.GlyphVisitor;
import net.minecraft.client.gui.font.TextRenderable;
import net.minecraft.client.gui.font.TextRenderable.Styled;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.EffectInstance;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.GlyphInstance;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import org.jetbrains.annotations.NotNull;
import org.joml.Matrix4f;
import org.joml.Matrix4fc;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30
)
@Mixin({GlyphVisitor.class})
public interface OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 35
   )
   @Inject(
      method = {"forMultiBufferSource$v1_21_6"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$forMultiBufferSource$v1_21_6(
      MultiBufferSource var0, Matrix4f var1, DisplayMode var2, int var3, CallbackInfoReturnable<GlyphVisitor> var4
   ) {
      lunar$forMultiBufferSource(var0, var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"forMultiBufferSource$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private static void lunar$forMultiBufferSource$v26_1(
      MultiBufferSource var0, Matrix4fc var1, DisplayMode var2, int var3, CallbackInfoReturnable<GlyphVisitor> var4
   ) {
      lunar$forMultiBufferSource(var0, var1, var2, var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 38
   )
   @Unique
   private static void lunar$forMultiBufferSource(
      final MultiBufferSource var0, final Matrix4fc var1, final DisplayMode var2, final int var3, CallbackInfoReturnable<GlyphVisitor> var4
   ) {
      var4.setReturnValue(
         new GlyphVisitor() {
            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               max = 34
            )
            private final Map<RenderType, VertexConsumer> IRRIHCIHHRHICOOHRRCCCORRRHROII = new IdentityHashMap<>();
            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 35,
               max = 38
            )
            private final Map<net.minecraft.client.renderer.rendertype.RenderType, VertexConsumer> CICHCIIICROCIIROCRHRICHCIRROHH = new IdentityHashMap<>();

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 30,
               max = 32
            )
            public void acceptGlyph$v1_21_6(@NotNull GlyphInstance var1x) {
               BakedSheetGlyph var2x = var1x.glyph();
               RenderType var3x = var2x.renderType$v1_17_0(var2);
               VertexConsumer var4 = this.IRRIHCIHHRHICOOHRRCCCORRRHROII.computeIfAbsent(var3x, var0::getBuffer$v1_16_1);
               if (var4 instanceof BufferBuilder var5 && !var5.building) {
                  var4 = var0.getBuffer$v1_16_1(var3x);
                  this.IRRIHCIHHRHICOOHRRCCCORRRHROII.put(var3x, var4);
               }

               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2x)
                  .bridge$renderChar$v1_21_6(var1x, (Matrix4f)var1, var4, var3, false);
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 30,
               max = 32
            )
            public void acceptEffect$v1_21_6(@NotNull BakedSheetGlyph var1x, @NotNull EffectInstance var2x) {
               RenderType var3x = var1x.renderType$v1_17_0(var2);
               VertexConsumer var4 = this.IRRIHCIHHRHICOOHRRCCCORRRHROII.computeIfAbsent(var3x, var0::getBuffer$v1_16_1);
               if (var4 instanceof BufferBuilder var5 && !var5.building) {
                  var4 = var0.getBuffer$v1_16_1(var3x);
                  this.IRRIHCIHHRHICOOHRRCCCORRRHROII.put(var3x, var4);
               }

               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1x)
                  .bridge$renderEffect$v1_21_6(var2x, (Matrix4f)var1, var4, var3, false);
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 33,
               max = 34
            )
            public void acceptGlyph$v1_21_9(@NotNull TextRenderable var1x) {
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x);
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 33,
               max = 38
            )
            public void acceptEffect$v1_21_9(@NotNull TextRenderable var1x) {
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x);
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 35,
               max = 38
            )
            public void acceptGlyph$v1_21_11(@NotNull Styled var1x) {
               this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x);
            }

            @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
               min = 33,
               max = 38
            )
            private void RHCIRCIHHHIORORHORCHCOIHCRHRHR(TextRenderable var1x) {
               VertexConsumer var2x;
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
                  net.minecraft.client.renderer.rendertype.RenderType var3x = var1x.renderType$v1_21_11(var2);
                  var2x = this.CICHCIIICROCIIROCRHRICHCIRROHH.computeIfAbsent(var3x, var0::getBuffer$v1_21_11);
                  if (var2x instanceof BufferBuilder var4 && !var4.building) {
                     var2x = var0.getBuffer$v1_21_11(var3x);
                     this.CICHCIIICROCIIROCRHRICHCIRROHH.put(var3x, var2x);
                  }
               } else {
                  RenderType var5 = var1x.renderType$v1_21_9(var2);
                  var2x = this.IRRIHCIHHRHICOOHRRCCCORRRHROII.computeIfAbsent(var5, var0::getBuffer$v1_16_1);
                  if (var2x instanceof BufferBuilder var6 && !var6.building) {
                     var2x = var0.getBuffer$v1_16_1(var5);
                     this.IRRIHCIHHRHICOOHRRCCCORRRHROII.put(var5, var2x);
                  }
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                  var1x.render$v26_1(var1, var2x, var3, false);
               } else {
                  var1x.render$v1_21_9((Matrix4f)var1, var2x, var3, false);
               }
            }
         }
      );
   }
}
