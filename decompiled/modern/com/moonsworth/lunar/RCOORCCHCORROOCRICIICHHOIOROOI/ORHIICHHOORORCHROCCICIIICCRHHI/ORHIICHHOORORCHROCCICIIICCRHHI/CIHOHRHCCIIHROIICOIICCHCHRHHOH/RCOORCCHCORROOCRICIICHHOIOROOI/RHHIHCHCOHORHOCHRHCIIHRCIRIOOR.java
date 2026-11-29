package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.particle.SingleQuadParticle;
import net.minecraft.client.particle.TerrainParticle;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.util.LightCoordsUtil;
import net.minecraft.world.level.BlockAndLightGetter;
import net.minecraft.world.level.LevelReader;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({TerrainParticle.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR extends SingleQuadParticle {
   @Final
   @Shadow
   public BlockPos pos;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   public int getLightCoords$v26_1(float var1) {
      int var2 = super.getLightCoords$v26_1(var1);
      if (var2 != 0
         || (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .OICIRRRHHCHIOORCICHRRHIIIIIIRR()
            .get()
         || !((LevelReader)this.level).hasChunkAt(this.pos)) {
         return var2;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39
            ? LightCoordsUtil.getLightCoords$v26_2((BlockAndLightGetter)this.level, this.pos)
            : LevelRenderer.getLightCoords$v26_1((BlockAndLightGetter)this.level, this.pos);
      }
   }
}
