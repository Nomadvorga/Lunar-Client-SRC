package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import net.minecraft.client.renderer.RenderStateShard.AlphaStateShard;
import net.minecraft.client.renderer.RenderStateShard.CullStateShard;
import net.minecraft.client.renderer.RenderStateShard.DepthTestStateShard;
import net.minecraft.client.renderer.RenderStateShard.DiffuseLightingStateShard;
import net.minecraft.client.renderer.RenderStateShard.EmptyTextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.LayeringStateShard;
import net.minecraft.client.renderer.RenderStateShard.LightmapStateShard;
import net.minecraft.client.renderer.RenderStateShard.LineStateShard;
import net.minecraft.client.renderer.RenderStateShard.OutputStateShard;
import net.minecraft.client.renderer.RenderStateShard.OverlayStateShard;
import net.minecraft.client.renderer.RenderStateShard.ShaderStateShard;
import net.minecraft.client.renderer.RenderStateShard.TextureStateShard;
import net.minecraft.client.renderer.RenderStateShard.TexturingStateShard;
import net.minecraft.client.renderer.RenderStateShard.TransparencyStateShard;
import net.minecraft.client.renderer.RenderStateShard.WriteMaskStateShard;
import net.minecraft.client.renderer.RenderType.CompositeState;
import net.minecraft.client.renderer.RenderType.OutlineProperty;
import net.minecraft.client.renderer.RenderType.CompositeState.CompositeStateBuilder;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 34
)
@Mixin({CompositeStateBuilder.class})
public interface CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Invoker("setLightmapState")
   CompositeStateBuilder bridge$setLightmapState(LightmapStateShard var1);

   @Invoker("setOverlayState")
   CompositeStateBuilder bridge$setOverlayState(OverlayStateShard var1);

   @Invoker("setLayeringState")
   CompositeStateBuilder bridge$setLayeringState(LayeringStateShard var1);

   @Invoker("setOutputState")
   CompositeStateBuilder bridge$setOutputState(OutputStateShard var1);

   @Invoker("setTexturingState")
   CompositeStateBuilder bridge$setTexturingState(TexturingStateShard var1);

   @Invoker("setLineState")
   CompositeStateBuilder bridge$setLineState(LineStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Invoker("setTextureState$v1_16_1")
   CompositeStateBuilder bridge$setTextureState$v1_16_1(TextureStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Invoker("setAlphaState$v1_16_1")
   CompositeStateBuilder bridge$setAlphaState$v1_16_1(AlphaStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Invoker("setDiffuseLightingState$v1_16_1")
   CompositeStateBuilder bridge$setDiffuseLightingState$v1_16_1(DiffuseLightingStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Invoker("setTextureState$v1_17_0")
   CompositeStateBuilder bridge$setTextureState$v1_17_0(EmptyTextureStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 28
   )
   @Invoker("setShaderState$v1_17_0")
   CompositeStateBuilder bridge$setShaderState$v1_17_0(ShaderStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Invoker("setWriteMaskState$v1_16_1")
   CompositeStateBuilder bridge$setWriteMaskState$v1_16_1(WriteMaskStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Invoker("setCullState$v1_16_1")
   CompositeStateBuilder bridge$setCullState$v1_16_1(CullStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Invoker("setTransparencyState$v1_16_1")
   CompositeStateBuilder bridge$setTransparencyState$v1_16_1(TransparencyStateShard var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Invoker("setDepthTestState$v1_16_1")
   CompositeStateBuilder bridge$setDepthTestState$v1_16_1(DepthTestStateShard var1);

   @Invoker("createCompositeState")
   CompositeState bridge$createCompositeState(boolean var1);

   @Invoker("createCompositeState")
   CompositeState bridge$createCompositeState(OutlineProperty var1);
}
