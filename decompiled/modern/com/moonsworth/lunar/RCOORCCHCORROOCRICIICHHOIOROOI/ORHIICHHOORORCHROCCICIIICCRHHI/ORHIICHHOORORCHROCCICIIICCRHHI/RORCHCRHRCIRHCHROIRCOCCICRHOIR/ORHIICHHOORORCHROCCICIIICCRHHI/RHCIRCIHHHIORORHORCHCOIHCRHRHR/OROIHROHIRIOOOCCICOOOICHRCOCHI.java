package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.debug.NeighborsUpdateRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.network.protocol.common.custom.BeeDebugPayload.BeeInfo;
import net.minecraft.network.protocol.common.custom.BrainDebugPayload.BrainDump;
import net.minecraft.network.protocol.common.custom.GoalDebugPayload.DebugGoal;
import net.minecraft.network.protocol.common.custom.HiveDebugPayload.HiveInfo;
import net.minecraft.network.protocol.common.custom.StructuresDebugPayload.PieceInfo;
import net.minecraft.network.protocol.game.DebugPackets;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.goal.GoalSelector;
import net.minecraft.world.entity.ai.goal.WrappedGoal;
import net.minecraft.world.entity.animal.bee.Bee;
import net.minecraft.world.entity.raid.Raid;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.StructurePiece;
import net.minecraft.world.level.levelgen.structure.StructureStart_v1_16_1;
import net.minecraft.world.level.levelgen.structure.StructureStart_v1_18_2;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 32
)
@Mixin({DebugPackets.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Inject(
      method = {"sendPathFindingPacket"},
      at = {@At("HEAD")}
   )
   private static void lunar$onPathFinding(Level var0, Mob var1, Path var2, float var3, CallbackInfo var4) {
      if (!var0.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var5 != null && var5.isEnabled() && (Boolean)var5.IRCCCIRHRCOCOHIOIIRHIOCRCHHHCR().get()) {
            Minecraft var6 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            var6.execute(() -> var6.debugRenderer$v1_16_1.pathfindingRenderer$v1_16_1.addPath$v1_16_1(var1.getId(), var2, var3));
         }
      }
   }

   @Inject(
      method = {"sendNeighborsUpdatePacket"},
      at = {@At("HEAD")}
   )
   private static void lunar$onDebugNeighborUpdate(Level var0, BlockPos var1, CallbackInfo var2) {
      if (!var0.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var3 != null && var3.isEnabled() && (Boolean)var3.HROCHIRHCCCHHHHORORHHOIROCOCRH().get()) {
            Minecraft var4 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            long var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? var0.getGameTime$v1_21_11() : var0.getGameTime$v1_16_1();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               var4.execute(() -> var4.debugRenderer$v1_16_1.neighborsUpdateRenderer$v1_21_2.addUpdate$v1_16_1(var5, var1.immutable()));
            } else {
               var4.execute(
                  () -> ((NeighborsUpdateRenderer)var4.debugRenderer$v1_16_1.neighborsUpdateRenderer$v1_16_1).addUpdate$v1_16_1(var5, var1.immutable())
               );
            }
         }
      }
   }

   @Inject(
      method = {"sendGoalSelector"},
      at = {@At("HEAD")}
   )
   private static void lunar$onGoalSelector(Level var0, Mob var1, GoalSelector var2, CallbackInfo var3) {
      if (!var0.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var4 != null && var4.isEnabled() && (Boolean)var4.ROORRHHROIIRORICIORHOIIIOHOCHC().get()) {
            Minecraft var5 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            ArrayList var6 = new ArrayList();

            for (WrappedGoal var8 : var2.availableGoals) {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                  var6.add(new DebugGoal(var8.getPriority(), var8.isRunning, var8.goal.toString()));
               } else {
                  var6.add(
                     new net.minecraft.client.renderer.debug.GoalSelectorDebugRenderer.DebugGoal(
                        var1.blockPosition, var8.getPriority(), var8.goal.toString(), var8.isRunning
                     )
                  );
               }
            }

            var5.execute(() -> {
               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                  var5.debugRenderer$v1_16_1.goalSelectorRenderer$v1_16_1.addGoalSelector$v1_20_2(var1.getId(), var1.blockPosition, var6);
               } else {
                  var5.debugRenderer$v1_16_1.goalSelectorRenderer$v1_16_1.addGoalSelector$v1_16_1(var1.getId(), var6);
               }
            });
         }
      }
   }

   @Inject(
      method = {"sendRaids"},
      at = {@At("HEAD")}
   )
   private static void lunar$onRaids(ServerLevel var0, Collection<Raid> var1, CallbackInfo var2) {
      if (!var0.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var3 != null && var3.isEnabled() && (Boolean)var3.RRCCHOCRCOCHOCHHROIOHHIIRICRRO().get()) {
            Minecraft var4 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            var4.execute(() -> {
               ArrayList var2x = new ArrayList();

               for (Raid var4x : var1) {
                  var2x.add(var4x.center);
               }

               var4.debugRenderer$v1_16_1.raidDebugRenderer$v1_16_1.setRaidCenters$v1_16_1(var2x);
            });
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Inject(
      method = {"sendEntityBrain"},
      at = {@At("HEAD")}
   )
   private static void lunar$onEntityBrain(LivingEntity var0, CallbackInfo var1) {
      if (!var0.level.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var2 != null && var2.isEnabled() && (Boolean)var2.HIIIHCRHIHHCRIRIRHICIOICHRIHRH().get()) {
            Minecraft var3 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            var3.execute(
               () -> {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                     BrainDump var2x = BrainDump.newInstance(
                        var0.getUUID(),
                        var0.getId(),
                        var0.getName().getString(),
                        "",
                        0,
                        var0.getHealth(),
                        var0.getMaxHealth(),
                        var0.position(),
                        "",
                        null,
                        false,
                        0,
                        List.of(),
                        List.of(),
                        List.of(),
                        List.of(),
                        Set.of(),
                        Set.of()
                     );
                     var3.debugRenderer$v1_16_1.brainDebugRenderer$v1_16_1.addOrUpdateBrainDump$v1_20_2(var2x);
                  } else {
                     net.minecraft.client.renderer.debug.BrainDebugRenderer.BrainDump var3x;
                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
                        var3x = net.minecraft.client.renderer.debug.BrainDebugRenderer.BrainDump.newInstance$v1_19_pre(
                           var0.getUUID(),
                           var0.getId(),
                           var0.getName().getString(),
                           "",
                           0,
                           var0.getHealth(),
                           var0.getMaxHealth(),
                           var0.position(),
                           "",
                           null,
                           false,
                           0
                        );
                     } else {
                        var3x = net.minecraft.client.renderer.debug.BrainDebugRenderer.BrainDump.newInstance$v1_16_1(
                           var0.getUUID(),
                           var0.getId(),
                           var0.getName().getString(),
                           "",
                           0,
                           var0.getHealth(),
                           var0.getMaxHealth(),
                           var0.position(),
                           "",
                           null,
                           false
                        );
                     }

                     var3.debugRenderer$v1_16_1.brainDebugRenderer$v1_16_1.addOrUpdateBrainDump$v1_16_1(var3x);
                  }
               }
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Inject(
      method = {"sendBeeInfo"},
      at = {@At("HEAD")}
   )
   private static void lunar$onBeeInfo(Bee var0, CallbackInfo var1) {
      if (!var0.level.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var2 != null && var2.isEnabled() && (Boolean)var2.CROICHCICCOHCIHHIHROHCRICOOIRO().get()) {
            Minecraft var3 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            int var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8
               ? Math.max(var0.goToHiveGoal.travellingTicks, var0.goToKnownFlowerGoal.travellingTicks)
               : var0.getTravellingTicks$v1_17_0();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
               BeeInfo var5 = BeeInfo.newInstance(
                  var0.getUUID(),
                  var0.getId(),
                  var0.position(),
                  var0.getNavigation().path,
                  var0.getHivePos(),
                  var0.getSavedFlowerPos(),
                  var4,
                  Set.of(),
                  var0.getBlacklistedHives$v1_17_0()
               );
               var3.execute(() -> var3.debugRenderer$v1_16_1.beeDebugRenderer$v1_16_1.addOrUpdateBeeInfo$v1_20_2(var5));
            } else {
               net.minecraft.client.renderer.debug.BeeDebugRenderer.BeeInfo var6 = net.minecraft.client.renderer.debug.BeeDebugRenderer.BeeInfo.newInstance(
                  var0.getUUID(), var0.getId(), var0.position(), var0.getNavigation().path, var0.getHivePos(), var0.getSavedFlowerPos(), var4
               );
               var3.execute(() -> var3.debugRenderer$v1_16_1.beeDebugRenderer$v1_16_1.addOrUpdateBeeInfo$v1_16_1(var6));
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"sendHiveInfo$v1_17_0"},
      at = {@At("HEAD")}
   )
   private static void lunar$onHiveInfo(Level var0, BlockPos var1, BlockState var2, BeehiveBlockEntity var3, CallbackInfo var4) {
      if (!var0.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var5 != null && var5.isEnabled() && (Boolean)var5.CROICHCICCOHCIHHIHROHCRICOOIRO().get()) {
            Minecraft var6 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            long var8 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? var0.getGameTime$v1_21_11() : var0.getGameTime$v1_16_1();
            Object var7;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
               var7 = new HiveInfo(var1, var3.getType().toString(), var3.getOccupantCount(), (Integer)var2.getValue(BeehiveBlock.HONEY_LEVEL), var3.isSedated());
            } else {
               var7 = new net.minecraft.client.renderer.debug.BeeDebugRenderer.HiveInfo(
                  var1, var3.getType().toString(), var3.getOccupantCount(), (Integer)var2.getValue(BeehiveBlock.HONEY_LEVEL), var3.isSedated(), var8
               );
            }

            var6.execute(
               () -> {
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
                     var6.debugRenderer$v1_16_1.beeDebugRenderer$v1_16_1.addOrUpdateHiveInfo$v1_20_2((HiveInfo)var7, var8);
                  } else {
                     var6.debugRenderer$v1_16_1
                        .beeDebugRenderer$v1_16_1
                        .addOrUpdateHiveInfo$v1_16_1((net.minecraft.client.renderer.debug.BeeDebugRenderer.HiveInfo)var7);
                  }
               }
            );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 10
   )
   @Inject(
      method = {"sendStructurePacket$v1_16_5"},
      at = {@At("HEAD")}
   )
   private static void lunar$onStructure$v1_16(WorldGenLevel var0, StructureStart_v1_16_1<?> var1, CallbackInfo var2) {
      lunar$onStructure(var0, var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 11
   )
   @Inject(
      method = {"sendStructurePacket$v1_18_2"},
      at = {@At("HEAD")}
   )
   private static void lunar$onStructure$v1_18(WorldGenLevel var0, StructureStart_v1_18_2 var1, CallbackInfo var2) {
      lunar$onStructure(var0, var1);
   }

   @Unique
   private static void lunar$onStructure(WorldGenLevel var0, Object var1) {
      if (var0 instanceof ServerLevel var2 && !var2.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var3 != null && var3.isEnabled() && (Boolean)var3.IRIRCCOCRHCHRIRIHCROCRCRCOIOOR().get()) {
            Minecraft var4 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            ArrayList var5 = new ArrayList();
            ArrayList var6 = new ArrayList();
            List var7 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11
               ? ((StructureStart_v1_18_2)var1).getPieces()
               : ((StructureStart_v1_16_1)var1).getPieces();

            for (StructurePiece var9 : var7) {
               var6.add(var9.boundingBox);
               var5.add(false);
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
               ArrayList var11 = new ArrayList();

               for (StructurePiece var10 : var7) {
                  var11.add(lunar$onStructure$mapInfo$v1_20_2(var10));
               }

               var4.execute(() -> lunar$onStructure$addBoundingBox$v1_20_2(((StructureStart_v1_18_2)var1).getBoundingBox(), var2, var4, var11));
            } else {
               BoundingBox var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 11
                  ? ((StructureStart_v1_18_2)var1).getBoundingBox()
                  : ((StructureStart_v1_16_1)var1).getBoundingBox();
               var4.execute(() -> lunar$onStructure$addBoundingBox$v1_16(var12, var2, var4, var6, var5));
            }
         }
      }
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   private static void lunar$onStructure$addBoundingBox$v1_20_2(BoundingBox var0, ServerLevel var1, Minecraft var2, ArrayList<PieceInfo> var3) {
      var2.debugRenderer$v1_16_1.structureRenderer$v1_16_1.addBoundingBox$v1_20_2(var0, var3, var1.dimension());
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 18
   )
   private static void lunar$onStructure$addBoundingBox$v1_16(BoundingBox var0, ServerLevel var1, Minecraft var2, List<BoundingBox> var3, List<Boolean> var4) {
      var2.debugRenderer$v1_16_1.structureRenderer$v1_16_1.addBoundingBox$v1_16_1(var0, var3, var4, var1.dimensionType());
   }

   @Unique
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   private static PieceInfo lunar$onStructure$mapInfo$v1_20_2(StructurePiece var0) {
      return new PieceInfo(var0.getBoundingBox(), false);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 11
   )
   @Inject(
      method = {"sendGameEventInfo$v1_17_0"},
      at = {@At("HEAD")}
   )
   private static void lunar$onGameEvent$v1_17_0(Level var0, GameEvent var1, BlockPos var2, CallbackInfo var3) {
      if (!var0.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var4 != null && var4.isEnabled() && (Boolean)var4.OCIHRIRCHROHHHORHRRCCOIRCHOCHC().get()) {
            Minecraft var5 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            var5.execute(() -> var5.debugRenderer$v1_16_1.gameEventListenerRenderer$v1_17_0.trackGameEvent$v1_17_0(var1, var2));
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 21
   )
   @Inject(
      method = {"sendGameEventInfo$v1_19_pre"},
      at = {@At("HEAD")}
   )
   private static void lunar$onGameEvent$v1_19_0(Level var0, GameEvent var1, Vec3 var2, CallbackInfo var3) {
      if (!var0.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var4 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var4 != null && var4.isEnabled() && (Boolean)var4.OCIHRIRCHROHHHORHRRCCOIRCHOCHC().get()) {
            Minecraft var5 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
               var5.execute(
                  () -> var5.debugRenderer$v1_16_1.gameEventListenerRenderer$v1_17_0.trackGameEvent$v1_20_2(var1.builtInRegistryHolder$v1_18_2.key(), var2)
               );
            } else {
               var5.execute(() -> var5.debugRenderer$v1_16_1.gameEventListenerRenderer$v1_17_0.trackGameEvent$v1_19_pre(var1, var2));
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"sendGameEventListenerInfo$v1_17_0"},
      at = {@At("HEAD")}
   )
   private static void lunar$onGameEventListener(Level var0, GameEventListener var1, CallbackInfo var2) {
      if (!var0.isClientSide) {
         IHCOHCICCORIIRCIRIORIICICHOIRC var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOHCIOHOCHICIOIHIHCCHHCROOIOII();
         if (var3 != null && var3.isEnabled() && (Boolean)var3.OCIHRIRCHROHHHORHRRCCOIRCHOCHC().get()) {
            Minecraft var4 = (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO();
            var4.execute(
               () -> var4.debugRenderer$v1_16_1.gameEventListenerRenderer$v1_17_0.trackListener$v1_17_0(var1.getListenerSource(), var1.getListenerRadius())
            );
         }
      }
   }
}
