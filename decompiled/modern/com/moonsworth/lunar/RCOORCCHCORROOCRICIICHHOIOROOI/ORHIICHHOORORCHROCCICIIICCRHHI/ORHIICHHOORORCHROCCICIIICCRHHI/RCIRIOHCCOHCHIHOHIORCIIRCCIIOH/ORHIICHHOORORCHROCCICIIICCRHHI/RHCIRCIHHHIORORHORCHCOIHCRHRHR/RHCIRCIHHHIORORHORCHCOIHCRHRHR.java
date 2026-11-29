package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.level.block.BarrierBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({BarrierBlock.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends Block {
   public RenderShape getRenderShape(BlockState var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
               .HIHCHHHOCIRHIIROCRRCIHICHHRCCC()
         ? RenderShape.MODEL
         : RenderShape.INVISIBLE;
   }
}
