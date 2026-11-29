package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.brigadier.tree.CommandNode;
import it.unimi.dsi.fastutil.objects.Object2IntMap;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket.Entry;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket.LiteralNodeStub;
import net.minecraft.network.protocol.game.ClientboundCommandsPacket.NodeInspector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@Mixin({ClientboundCommandsPacket.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 29
   )
   @WrapOperation(
      method = {"createEntries$v1_19_pre"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/game/ClientboundCommandsPacket;createEntry$v1_19_pre(Lcom/mojang/brigadier/tree/CommandNode;Lit/unimi/dsi/fastutil/objects/Object2IntMap;)Lnet/minecraft/network/protocol/game/ClientboundCommandsPacket$Entry;"
      )}
   )
   private static Entry lunar$rewind$implementModdedEntries$v1_19_pre(CommandNode<?> var0, Object2IntMap<CommandNode<?>> var1, Operation<Entry> var2) {
      try {
         return (Entry)var2.call(new Object[]{var0, var1});
      } catch (Exception var4) {
         return lunar$serializeModdedCommandNode(var0, var1, var0.getCommand() != null, false);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @WrapOperation(
      method = {"createEntries$v1_21_6"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/network/protocol/game/ClientboundCommandsPacket;createEntry$v1_21_6(Lcom/mojang/brigadier/tree/CommandNode;Lnet/minecraft/network/protocol/game/ClientboundCommandsPacket$NodeInspector;Lit/unimi/dsi/fastutil/objects/Object2IntMap;)Lnet/minecraft/network/protocol/game/ClientboundCommandsPacket$Entry;"
      )}
   )
   private static Entry lunar$rewind$implementModdedEntries$v1_21_6(
      CommandNode<?> var0, NodeInspector var1, Object2IntMap<CommandNode<?>> var2, Operation<Entry> var3
   ) {
      try {
         return (Entry)var3.call(new Object[]{var0, var1, var2});
      } catch (Exception var5) {
         return lunar$serializeModdedCommandNode(var0, var2, var1.isExecutable(var0), var1.isRestricted(var0));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   @Unique
   private static Entry lunar$serializeModdedCommandNode(CommandNode<?> var0, Object2IntMap<CommandNode<?>> var1, boolean var2, boolean var3) {
      int var4 = 0;
      int var5;
      if (var0.getRedirect() != null) {
         var4 |= 8;
         var5 = var1.getInt(var0.getRedirect());
      } else {
         var5 = 0;
      }

      if (var2) {
         var4 |= 4;
      }

      if (var3) {
         var4 |= 32;
      }

      var4 |= 1;
      int[] var6 = var0.getChildren().stream().mapToInt(var1::getInt).toArray();
      return Entry.newInstance$v1_19_pre(LiteralNodeStub.newInstance(var0.getName()), var4, var5, var6);
   }
}
