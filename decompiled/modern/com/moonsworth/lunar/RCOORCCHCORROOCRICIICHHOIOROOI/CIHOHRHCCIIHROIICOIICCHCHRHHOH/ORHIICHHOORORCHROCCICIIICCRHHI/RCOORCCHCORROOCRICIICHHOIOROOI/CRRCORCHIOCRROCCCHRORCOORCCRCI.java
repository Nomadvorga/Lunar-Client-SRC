package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.multiplayer.MultiPlayerGameMode;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult_v1_16_1;
import net.minecraft.world.InteractionResult_v1_21_2;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.GameType;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3d;
import org.joml.Vector3i;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({MultiPlayerGameMode.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public GameType localPlayerMode;
   @Shadow
   public int destroyDelay;
   @Shadow
   public boolean isDestroying;
   @Shadow
   public float destroyProgress;
   @Shadow
   public BlockPos destroyBlockPos;

   @Shadow
   public abstract InteractionResult_v1_16_1 useItemOn$v1_19_pre(LocalPlayer var1, InteractionHand var2, BlockHitResult var3);

   @Shadow
   public abstract InteractionResult_v1_16_1 useItemOn$v1_16_1(LocalPlayer var1, ClientLevel var2, InteractionHand var3, BlockHitResult var4);

   @Shadow
   public abstract void releaseUsingItem(Player var1);

   @Shadow
   public abstract InteractionResult_v1_21_2 useItemOn$v1_21_2(LocalPlayer var1, InteractionHand var2, BlockHitResult var3);

   @Shadow
   public abstract void attack(Player var1, Entity var2);

   public boolean bridge$isSpectator() {
      return this.localPlayerMode == GameType.SPECTATOR;
   }

   public int bridge$destroyDelay() {
      return this.destroyDelay;
   }

   public void bridge$attack() {
      Minecraft var1 = Minecraft.getInstance();
      if (var1.crosshairPickEntity != null) {
         this.attack(var1.player, var1.crosshairPickEntity);
      }
   }

   public void bridge$useItemOn(Vector3i var1, int var2, int var3, Vector3d var4, boolean var5, boolean var6) {
      Minecraft var7 = Minecraft.getInstance();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
         this.useItemOn$v1_16_1(
            var7.player,
            var7.level,
            InteractionHand.values()[var2],
            BlockHitResult.newInstance$v1_16_1(
               var5, new Vec3(var4.x, var4.y, var4.z), Direction.values()[var3], new BlockPos(var1.x(), var1.y(), var1.z()), var6
            )
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         this.useItemOn$v1_19_pre(
            var7.player,
            InteractionHand.values()[var2],
            BlockHitResult.newInstance$v1_16_1(
               var5, new Vec3(var4.x, var4.y, var4.z), Direction.values()[var3], new BlockPos(var1.x(), var1.y(), var1.z()), var6
            )
         );
      } else {
         this.useItemOn$v1_21_2(
            var7.player,
            InteractionHand.values()[var2],
            BlockHitResult.newInstance$v1_21_2(
               var5, new Vec3(var4.x, var4.y, var4.z), Direction.values()[var3], new BlockPos(var1.x(), var1.y(), var1.z()), var6, false
            )
         );
      }
   }

   public void bridge$useItem(int var1) {
      Minecraft var2 = Minecraft.getInstance();
      InteractionHand var3 = InteractionHand.values()[var1];
      Object var4;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11) {
         var4 = var2.gameMode.useItem$v1_16_1(var2.player, var2.level, var3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         var4 = var2.gameMode.useItem$v1_19_pre(var2.player, var3);
      } else {
         var4 = var2.gameMode.useItem$v1_21_2(var2.player, var3);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         if (((InteractionResult_v1_16_1)var4).consumesAction()) {
            var2.gameRenderer.itemInHandRenderer$v1_16_1.itemUsed(var3);
         }
      } else if (((InteractionResult_v1_21_2)var4).consumesAction()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var2.player.itemUsed$v26_3(var3);
         } else {
            var2.gameRenderer.itemInHandRenderer$v1_16_1.itemUsed(var3);
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getBlockBeingDestroyed() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)this.destroyBlockPos;
   }

   public float bridge$getBlockDestroyProgress() {
      return this.destroyProgress;
   }

   public boolean bridge$isHittingBlock() {
      return this.isDestroying;
   }
}
