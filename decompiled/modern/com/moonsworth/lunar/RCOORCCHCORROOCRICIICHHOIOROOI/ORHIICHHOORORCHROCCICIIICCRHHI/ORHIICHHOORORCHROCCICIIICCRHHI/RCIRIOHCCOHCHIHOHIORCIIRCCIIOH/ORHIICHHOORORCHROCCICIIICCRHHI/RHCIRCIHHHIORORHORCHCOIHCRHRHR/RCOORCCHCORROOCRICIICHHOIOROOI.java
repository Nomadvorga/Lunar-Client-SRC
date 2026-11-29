package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.LecternBlock;
import net.minecraft.world.level.block.entity.LecternBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({LecternBlock.class})
public abstract class RCOORCCHCORROOCRICIICHHOIOROOI
   extends Block
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   public void bridge$onStateChange(
      OOCOCHORHCRCROHCICCHIIRCHCOIIR var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3
   ) {
      BlockState var4 = (BlockState)var2;
      BlockState var5 = (BlockState)var3;
      if (var4.getBlock().equals(var5.getBlock())) {
         if ((Boolean)var4.getValue(LecternBlock.HAS_BOOK)) {
            if (!(Boolean)var5.getValue(LecternBlock.HAS_BOOK)
               && ((ClientLevel)OHOIRHHIIHOICOHCOCICHIOHICCCOH.OHHCIORHRIIHICHIROOICRRCRHRHOC()).getBlockEntity((BlockPos)var1) instanceof LecternBlockEntity var7
               )
             {
               ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var7).bridge$stopTurbo();
            }
         } else if ((Boolean)var5.getValue(LecternBlock.HAS_BOOK)
            && ((ClientLevel)OHOIRHHIIHOICOHCOCICHIOHICCCOH.OHHCIORHRIIHICHIROOICRRCRHRHOC()).getBlockEntity((BlockPos)var1) instanceof LecternBlockEntity var9
            )
          {
            ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var9)
               .bridge$triggerRebuild(true);
         }
      }
   }
}
