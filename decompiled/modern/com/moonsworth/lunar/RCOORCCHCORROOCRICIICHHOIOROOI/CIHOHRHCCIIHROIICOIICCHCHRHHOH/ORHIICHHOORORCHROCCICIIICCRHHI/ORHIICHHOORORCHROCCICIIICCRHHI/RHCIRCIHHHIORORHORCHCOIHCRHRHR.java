package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Matrix4f;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.font.FontSet;
import net.minecraft.client.gui.font.glyphs.BakedSheetGlyph;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.Identifier;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({Font.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({6})
   @Invoker("drawInternal$v1_16_1")
   int bridge$drawInternal$v1_16_1(FormattedText var1, float var2, float var3, int var4, Matrix4f var5, boolean var6);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Invoker("renderChar$v1_16_1")
   void bridge$renderChar$v1_16_1(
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
      int var13
   );

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 14
   )
   @Invoker("drawInternal$v1_16_5")
   int bridge$drawInternal$v1_16_5(FormattedCharSequence var1, float var2, float var3, int var4, Matrix4f var5, boolean var6);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 16
   )
   @Invoker("drawInternal$v1_19_3")
   int bridge$drawInternal$v1_19_3(FormattedCharSequence var1, float var2, float var3, int var4, org.joml.Matrix4f var5, boolean var6);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      max = 25
   )
   @Invoker("renderChar$v1_19_3")
   void bridge$renderChar$v1_19_3(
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
      int var13
   );

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @Invoker("adjustColor$v1_16_1")
   static int bridge$adjustColor$v1_16_1(int var0) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @Invoker("getFontSet$v1_16_1")
   FontSet bridge$getFontSet$v1_16_1(Identifier var1);
}
