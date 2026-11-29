package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({ServerEntity.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public ServerLevel level;

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapWithCondition(
      method = {"sendPairingData$v1_20_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/world/entity/Entity;updateDataBeforeSync$v1_21_11()V"
      )}
   )
   private boolean lunar$rewindPreventDataSync(Entity var1) {
      boolean var2 = this.level == null;
      return !var2;
   }
}
