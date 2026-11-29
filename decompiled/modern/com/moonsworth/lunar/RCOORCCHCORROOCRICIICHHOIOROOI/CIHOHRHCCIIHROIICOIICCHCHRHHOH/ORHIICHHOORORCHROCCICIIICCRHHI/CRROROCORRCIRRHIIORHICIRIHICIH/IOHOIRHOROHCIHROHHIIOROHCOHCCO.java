package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.mojang.blaze3d.IndexType;
import net.minecraft.client.renderer.StagedVertexBuffer.Draw;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
@Mixin({Draw.class})
public interface IOHOIRHOROHCIHROHHIIOROHCOHCCO {
   @Invoker("freeVertexData")
   void lunar$freeVertexData$v26_2();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   @Invoker("indexType$v26_2")
   IndexType bridge$indexType$v26_2();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Invoker("indexType$v26_3")
   com.mojang.renderpearl.api.pipeline.IndexType bridge$indexType$v26_3();
}
