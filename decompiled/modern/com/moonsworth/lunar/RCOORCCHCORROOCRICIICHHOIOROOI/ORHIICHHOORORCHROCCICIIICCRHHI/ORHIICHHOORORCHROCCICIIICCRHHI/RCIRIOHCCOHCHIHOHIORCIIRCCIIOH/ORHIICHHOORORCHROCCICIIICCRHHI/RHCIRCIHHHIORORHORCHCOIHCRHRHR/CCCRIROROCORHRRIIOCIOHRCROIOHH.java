package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.BushBlock;
import net.minecraft.world.level.block.LeafLitterBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.ShortDryGrassBlock;
import net.minecraft.world.level.block.TallDryGrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import org.spongepowered.asm.mixin.Mixin;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29
)
@Mixin({BushBlock.class, ShortDryGrassBlock.class, TallDryGrassBlock.class, LeafLitterBlock.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH extends Block {
   private CCCRIROROCORHRRIIOCIOHRCROIOHH(Properties var1) {
      super(var1);
   }

   public RenderShape getRenderShape(BlockState var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHOCRCIHCHCHHCHICHHIOHIHRCHIHR() ? RenderShape.INVISIBLE : super.getRenderShape(var1);
   }
}
