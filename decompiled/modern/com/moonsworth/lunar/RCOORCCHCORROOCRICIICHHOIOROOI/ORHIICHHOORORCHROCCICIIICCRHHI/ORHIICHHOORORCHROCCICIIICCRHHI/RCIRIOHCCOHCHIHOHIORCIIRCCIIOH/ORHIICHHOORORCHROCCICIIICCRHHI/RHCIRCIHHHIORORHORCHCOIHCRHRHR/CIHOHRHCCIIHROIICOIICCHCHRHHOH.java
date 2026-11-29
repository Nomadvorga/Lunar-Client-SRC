package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.NetherRootsBlock;
import net.minecraft.world.level.block.NetherSproutsBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.RootsBlock;
import net.minecraft.world.level.block.SeagrassBlock;
import net.minecraft.world.level.block.TallGrassBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

@Pseudo
@Mixin({DoublePlantBlock.class, TallGrassBlock.class, SeagrassBlock.class, RootsBlock.class, NetherRootsBlock.class, NetherSproutsBlock.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH extends Block {
   private CIHOHRHCCIIHROIICOIICCHCHRHHOH(Properties var1) {
      super(var1);
   }

   public RenderShape getRenderShape(BlockState var1) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHOCRCIHCHCHHCHICHHIOHIHRCHIHR() ? RenderShape.INVISIBLE : super.getRenderShape(var1);
   }
}
