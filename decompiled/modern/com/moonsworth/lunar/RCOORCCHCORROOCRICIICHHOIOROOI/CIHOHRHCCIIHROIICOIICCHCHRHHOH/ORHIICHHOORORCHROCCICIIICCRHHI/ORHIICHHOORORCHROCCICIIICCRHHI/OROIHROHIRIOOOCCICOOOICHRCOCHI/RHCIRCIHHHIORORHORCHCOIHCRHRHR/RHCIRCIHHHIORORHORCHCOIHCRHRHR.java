package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.EffectInstance;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph.GlyphInstance;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({BakedSheetGlyph.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Invoker("renderChar$v1_21_6")
   void bridge$renderChar$v1_21_6(GlyphInstance var1, Matrix4f var2, VertexConsumer var3, int var4, boolean var5);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Invoker("renderEffect$v1_21_6")
   void bridge$renderEffect$v1_21_6(EffectInstance var1, Matrix4f var2, VertexConsumer var3, int var4, boolean var5);
}
