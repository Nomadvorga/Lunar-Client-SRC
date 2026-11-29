package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import it.unimi.dsi.fastutil.floats.Float2FloatFunction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AbstractChestBlock;
import net.minecraft.world.level.block.ChestBlock;
import net.minecraft.world.level.block.DoubleBlockCombiner.NeighborCombineResult;
import net.minecraft.world.level.block.entity.BaseContainerBlockEntity;
import net.minecraft.world.level.block.entity.ChestBlockEntity;
import net.minecraft.world.level.block.entity.ChestLidController;
import net.minecraft.world.level.block.entity.LidBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.ChestType;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({ChestBlockEntity.class})
public abstract class CCCRIROROCORHRRIIOCIOHRCROIOHH
   extends BaseContainerBlockEntity
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Final
   @Shadow
   public ChestLidController chestLidController$v1_17_0;
   @Shadow
   public float oOpenness$v1_16_1;
   @Shadow
   public float openness$v1_16_1;

   public boolean lunar$supportsTurbo() {
      return true;
   }

   public boolean bridge$canTurbo() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         try {
            BlockState var1 = this.getBlockState();
            ChestType var2 = (ChestType)var1.getOptionalValue(ChestBlock.TYPE).orElse(null);
            if (var2 == null) {
               return false;
            } else if (var2 != ChestType.SINGLE) {
               if (var1.getBlock() instanceof AbstractChestBlock var3) {
                  NeighborCombineResult var7 = var3.combine(
                     var1, (Level)OHOIRHHIIHOICOHCOCICHIOHICCCOH.OHHCIORHRIIHICHIROOICRRCRHRHOC(), this.worldPosition, true
                  );
                  float var5 = ((Float2FloatFunction)var7.apply(ChestBlock.opennessCombiner((LidBlockEntity)this))).get(0.0F);
                  return var5 == 0.0F;
               } else {
                  return false;
               }
            } else {
               return this.chestLidController$v1_17_0.oOpenness == 0.0F && this.chestLidController$v1_17_0.openness == 0.0F;
            }
         } catch (Exception var6) {
            com.moonsworth.lunar.client.IOCOIHRIHHRHORIIHRHHRRHRRIIOOI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var6, "Chest canTurbo");
            return false;
         }
      } else {
         return this.oOpenness$v1_16_1 == 0.0F && this.openness$v1_16_1 == 0.0F;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @WrapOperation(
      method = {"lidAnimateTick$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/level/block/entity/ChestLidController;tickLid()V"
      )}
   )
   private static void lunar$shouldRebuild$v1_17_0(
      ChestLidController var0, Operation<Void> var1, @Local(argsOnly = true) Level var2, @Local(argsOnly = true) ChestBlockEntity var3
   ) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var0, var1, var2, var3
      );
   }
}
