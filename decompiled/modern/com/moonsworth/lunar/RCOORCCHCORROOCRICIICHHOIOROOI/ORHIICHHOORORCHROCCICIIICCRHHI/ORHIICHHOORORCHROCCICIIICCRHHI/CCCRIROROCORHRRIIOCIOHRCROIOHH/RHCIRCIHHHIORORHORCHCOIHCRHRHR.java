package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.brigadier.CommandDispatcher;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.commands.CommandBuildContext_v1_19_3;
import net.minecraft.commands.CommandBuildContext_v1_19_pre;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.Commands.CommandSelection;
import net.minecraft.server.commands.ChaseCommand;
import net.minecraft.server.commands.DebugMobSpawningCommand;
import net.minecraft.server.commands.DebugPathCommand;
import net.minecraft.server.commands.RaidCommand;
import net.minecraft.server.commands.ResetChunksCommand;
import net.minecraft.server.commands.WardenSpawnTrackerCommand;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({Commands.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public CommandDispatcher<CommandSourceStack> dispatcher;

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 11,
      devOnly = true
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/commands/Commands$CommandSelection;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addCommands(CommandSelection var1, CallbackInfo var2) {
      this.lunar$addDevCommands(null);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 14,
      devOnly = true
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/commands/Commands$CommandSelection;Lnet/minecraft/commands/CommandBuildContext_v1_19_pre;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addCommands(CommandSelection var1, CommandBuildContext_v1_19_pre var2, CallbackInfo var3) {
      this.lunar$addDevCommands(var2);
   }

   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 15,
      devOnly = true
   )
   @Inject(
      method = {"<init>(Lnet/minecraft/commands/Commands$CommandSelection;Lnet/minecraft/commands/CommandBuildContext_v1_19_3;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$addCommands(CommandSelection var1, CommandBuildContext_v1_19_3 var2, CallbackInfo var3) {
      this.lunar$addDevCommands(var2);
   }

   @Unique
   private void lunar$addDevCommands(@Nullable Object var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         DebugMobSpawningCommand.register(this.dispatcher);
         DebugPathCommand.register(this.dispatcher);
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
            RaidCommand.register$v1_20_5(this.dispatcher, (CommandBuildContext_v1_19_3)var1);
         } else {
            RaidCommand.register$v1_17_0(this.dispatcher);
         }
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         WardenSpawnTrackerCommand.register(this.dispatcher);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
            ResetChunksCommand.register(this.dispatcher);
         }

         ChaseCommand.register(this.dispatcher);
      }
   }
}
