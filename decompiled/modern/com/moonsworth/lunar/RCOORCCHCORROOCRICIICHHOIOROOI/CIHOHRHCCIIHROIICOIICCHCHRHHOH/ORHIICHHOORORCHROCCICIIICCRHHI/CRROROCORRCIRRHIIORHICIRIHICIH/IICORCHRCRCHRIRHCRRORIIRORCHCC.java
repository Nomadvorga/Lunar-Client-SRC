package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.blaze3d.vertex.VertexFormat.Mode;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.RenderType.CompositeRenderType;
import net.minecraft.client.renderer.RenderType.CompositeState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 34
)
@Mixin({RenderType.class})
public interface IICORCHRCRCHRIRHCRRORIIRORCHCC {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 28
   )
   @Invoker("create$v1_17_0")
   static CompositeRenderType bridge$create$v1_17_0(String var0, VertexFormat var1, Mode var2, int var3, CompositeState var4) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 28
   )
   @Invoker("create$v1_17_0")
   static CompositeRenderType bridge$create$v1_17_0(String var0, VertexFormat var1, Mode var2, int var3, boolean var4, boolean var5, CompositeState var6) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Invoker("create$v1_21_5")
   static CompositeRenderType bridge$create$v1_21_5(String var0, int var1, RenderPipeline var2, CompositeState var3) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Invoker("create$v1_21_5")
   static CompositeRenderType bridge$create$v1_21_5(String var0, int var1, boolean var2, boolean var3, RenderPipeline var4, CompositeState var5) {
      throw new AssertionError();
   }
}
