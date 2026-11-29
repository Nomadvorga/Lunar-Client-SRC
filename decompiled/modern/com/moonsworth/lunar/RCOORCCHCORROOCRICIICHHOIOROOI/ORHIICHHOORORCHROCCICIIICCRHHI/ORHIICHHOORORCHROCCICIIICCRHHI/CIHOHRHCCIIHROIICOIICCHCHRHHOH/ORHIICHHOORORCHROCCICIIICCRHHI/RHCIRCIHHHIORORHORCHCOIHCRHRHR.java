package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.sugar.Local;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OOCOCHORHCRCROHCICCHIIRCHCOIIR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CRRCORCHIOCRROCCCHRORCOORCCRCI;
import com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EntityTypes;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkSource;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Dynamic;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({ClientLevel.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends Level implements CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Shadow
   @NotNull
   public abstract ChunkSource getChunkSource();

   @Shadow
   public abstract void addEntity$v1_20_2(Entity var1);

   @Shadow
   public abstract void putNonPlayerEntity$v1_16_1(int var1, Entity var2);

   @Shadow
   public abstract void playLocalSound(double var1, double var3, double var5, SoundEvent var7, SoundSource var8, float var9, float var10, boolean var11);

   @Inject(
      method = {"disconnect$v1_16_1", "disconnect$v1_21_6"},
      at = {@At("HEAD")}
   )
   private void lunar$sendQuittingDisconnectingPacket(CallbackInfo var1) {
      CIHOHRHCCIIHROIICOIICCHCHRHHOH.RIHOHOCOOIIIOCICOIICCROOCHHORH();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Inject(
      method = {"addEntity$v1_20_2"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;removeEntity$v1_17_0(ILnet/minecraft/world/entity/Entity$RemovalReason;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postEventEntityJoinWorld$v1_20_2(Entity var1, CallbackInfo var2) {
      this.lunar$postEventEntityJoinWorld(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 18
   )
   @Inject(
      method = {"addEntity$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;removeEntity$v1_17_0(ILnet/minecraft/world/entity/Entity$RemovalReason;)V",
         shift = Shift.AFTER
      )}
   )
   private void lunar$postEventEntityJoinWorld$v1_17(int var1, Entity var2, CallbackInfo var3) {
      this.lunar$postEventEntityJoinWorld(var2);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"addEntity$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;removeEntity$v1_16_1(I)V",
         shift = Shift.AFTER
      )}
   )
   @Dynamic
   private void lunar$postEventEntityJoinWorld$v1_16(int var1, Entity var2, CallbackInfo var3) {
      this.lunar$postEventEntityJoinWorld(var2);
   }

   @Unique
   private void lunar$postEventEntityJoinWorld(Entity var1) {
      ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            CRRCORCHIOCRROCCCHRORCOORCCRCI.class,
            () -> new CRRCORCHIOCRROCCCHRORCOORCCRCI(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var1, this
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"removeEntity$v1_16_1(I)V"},
      at = {@At("TAIL")}
   )
   private void lunar$onEntityRemove$v1_16_1(int var1, CallbackInfo var2, @Local Entity var3) {
      if (var3 != null) {
         if (var3 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var4
            )
          {
            ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(CIORRIHHOHCOOOHRIIRORCORIIOIRH.class, () -> new CIORRIHHOHCOOOHRIIRORCORIIOIRH(var4));
         } else if (var3 instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var5
            )
          {
            ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.ORHIICHHOORORCHROCCICIIICCRHHI.class,
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR.ORHIICHHOORORCHROCCICIIICCRHHI(
                        var5
                     )
               );
         } else {
            ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH.class,
                  () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIORRIHHOHCOOOHRIIRORCORIIOIRH(
                        (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var3
                     )
               );
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Inject(
      method = {"onChunkLoaded$v1_16_1"},
      at = {@At("RETURN")}
   )
   private void lunar$onChunkLoad$v1_16_1(int var1, int var2, CallbackInfo var3) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getChunkSource()
         .getChunkNow(var1, var2);
      if (var4 != null) {
         var4.bridge$setLoaded(true);
         ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var4
                  )
            );
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8
   )
   @Inject(
      method = {"onChunkLoaded$v1_17_0"},
      at = {@At("RETURN")}
   )
   private void lunar$onChunkLoad$v1_17_0(ChunkPos var1, CallbackInfo var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getChunkSource()
         .getChunkNow(var1.x, var1.z);
      if (var3 != null) {
         var3.bridge$setLoaded(true);
         ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
            .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.class,
               () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     var3
                  )
            );
      }
   }

   @Inject(
      method = {"unload"},
      at = {@At("RETURN")}
   )
   private void lunar$onChunkUnload(LevelChunk var1, CallbackInfo var2) {
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1;
      if (var3 != null) {
         var3.bridge$setLoaded(false);
      }

      ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var3
               )
         );
   }

   @Inject(
      method = {"unload"},
      at = {@At("HEAD")}
   )
   private void lunar$onChunkUnloadAllBlockEntities(LevelChunk var1, CallbackInfo var2) {
      if (var1 != null) {
         Map var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 9 ? var1.blockEntities$v1_16_1 : var1.blockEntities;
         if (!var3.isEmpty()) {
            ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
               .ORHIICHHOORORCHROCCICIIICCRHHI(
                  com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
                  var1x -> {
                     for (Entry var3x : var3.entrySet()) {
                        var1x.accept(
                           new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                              (OOCOCHORHCRCROHCICCHIIRCHCOIIR)var3x.getKey(),
                              (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HORHHICRICRIRORRRICCCOOHOHHIHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3x.getValue()
                           )
                        );
                     }
                  }
               );
         }
      }
   }

   @Inject(
      method = {"setBlocksDirty"},
      at = {@At("RETURN")}
   )
   private void lunar$onBlockChanged(BlockPos var1, BlockState var2, BlockState var3, CallbackInfo var4) {
      ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.ORHIICHHOORORCHROCCICIIICCRHHI(
                  (OOCOCHORHCRCROHCICCHIIRCHCOIIR)var1,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var2,
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   @Inject(
      method = {"levelEvent$v1_16_1"},
      at = {@At("HEAD")}
   )
   private void lunar$worldEffectEvent$v1_16_1(Player var1, int var2, BlockPos var3, int var4, CallbackInfo var5) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     CRORHCOICCROICICCIOHROHOCIROOR.class,
                     () -> new CRORHCOICCROICICCIOHROHOCIROOR(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var1,
                           var2,
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var3,
                           var4
                        )
                  )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   @Inject(
      method = {"levelEvent$v1_21_5"},
      at = {@At("HEAD")}
   )
   private void lunar$worldEffectEvent$v1_21_5(Entity var1, int var2, BlockPos var3, int var4, CallbackInfo var5) {
      OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO()
         .bridge$submit(
            () -> ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
                  .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                     CRORHCOICCROICICCIOHROHOCIROOR.class,
                     () -> new CRORHCOICCROICICCIOHROHOCIROOR(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI)var1,
                           var2,
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var3,
                           var4
                        )
                  )
         );
   }

   @Inject(
      method = {"animateTick"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$rewindSkipUpdate$animate(int var1, int var2, int var3, CallbackInfo var4) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L)) {
         var4.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   @WrapWithCondition(
      method = {"tickEntities"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/multiplayer/ClientLevel;tickBlockEntities()V"
      )}
   )
   private boolean lunar$rewindSkipCompute(ClientLevel var1) {
      return !OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .OCCIROIIRHHCICOOOIIHROHIHRCICI()
         .CRROROCORRCIRRHIIORHICIRIHICIH(var0 -> var0.CHRHIIHRRRHOIHICIOICHCRIRRRHOR().HOHIICORIRHCICIOROOIIHIIIRIRRO() / 50L > 20L);
   }

   @Inject(
      method = {"tickEntities"},
      at = {@At("RETURN")}
   )
   private void lunar$tickEntities(CallbackInfo var1) {
      if (this.isClientSide()) {
         com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .HOICRHIIHIORCOIORIHIHORROROCHC();
         if (var2.isEnabled()) {
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.ORHIICHHOORORCHROCCICIIICCRHHI var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.IRICCRRCHIHRRHICRHCOIHCIHOIROI();
            if ((Boolean)var2.OHRIIOCCHCHROOCHIHCHRHRCIRORCC().get() && var3 != null) {
               ThreadLocalRandom var4 = ThreadLocalRandom.current();
               if (var4.nextFloat() < 0.002F * (Float)var2.CICRICRRRHOIOHCCCCOOCROHCCHHHR().get()) {
                  float var5 = (Float)var2.OHORCHRRCRRCCIRRCHROHRCCORROCI().get();
                  float var6 = (Float)var2.CRIRORROIRHCIRCOIHRCHCHHHHHOHH().get();
                  double var7 = var3.bridge$getPosX() + (double)((var4.nextFloat() - 0.5F) * 2.0F * var5);
                  double var9 = var3.bridge$getPosY() + (double)((var4.nextFloat() - 0.5F) * 2.0F * var6);
                  double var11 = var3.bridge$getPosZ() + (double)((var4.nextFloat() - 0.5F) * 2.0F * var5);
                  LightningBolt var13 = new LightningBolt(
                     OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39 ? EntityTypes.LIGHTNING_BOLT : EntityType.LIGHTNING_BOLT$v1_16_1, this
                  );
                  var13.setPosRaw(var7, var9, var11);
                  var13.xo = var13.xOld = var7;
                  var13.yo = var13.yOld = var9;
                  var13.zo = var13.zOld = var11;
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var13)
                     .bridge$reapplyPosition();
                  ((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var13).bridge$setAddedByWeatherChanger(true);
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 19) {
                     this.putNonPlayerEntity$v1_16_1(var13.getId(), var13);
                  } else {
                     this.addEntity$v1_20_2(var13);
                  }

                  if ((Boolean)var2.IRIHORRHCCORICRHRIRRIRIIOOCOOO().get()) {
                     float var14 = 0.8F + var4.nextFloat() * 0.2F;
                     float var15 = 0.5F + var4.nextFloat() * 0.2F;
                     this.playLocalSound(var7, var9, var11, SoundEvents.LIGHTNING_BOLT_THUNDER, SoundSource.WEATHER, 10000.0F, var14, false);
                     this.playLocalSound(var7, var9, var11, SoundEvents.LIGHTNING_BOLT_IMPACT, SoundSource.WEATHER, 2.0F, var15, false);
                  }
               }
            }
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"addDestroyBlockEffect$v1_17_0"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideDestroyBlockEffects$v1_21_9(CallbackInfo var1) {
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.BLOCK
         .isHidden()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"addBreakingBlockEffect$v1_21_9", "addBreakingBlockEffects$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$hideBlockBreakEffects$v1_21_9(CallbackInfo var1) {
      if (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.BLOCK
         .isHidden()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   @Inject(
      method = {"addDestroyBlockEffect$v1_17_0", "addBreakingBlockEffect$v1_21_9", "addBreakingBlockEffects$v26_3"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$cancelDigParticles(CallbackInfo var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .IRICIHOORCHCCCIIROOHHHCCCHHIHR()
         .OHRRICROICCCRHHHIHRCRRCICOHHCH()) {
         var1.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"destroyBlockProgress"},
      at = {@At("HEAD")}
   )
   private void lunar$sendBlockBreakProgress(int var1, BlockPos var2, int var3, CallbackInfo var4) {
      ORHIICHHOORORCHROCCICIIICCRHHI.RCIRRRHCRHHOIOOICCIHHOCIORRIRR()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.class,
            () -> new com.moonsworth.lunar.client.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OCHHHRRCORHOOIICIROCOCIORICCOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                  var1, (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var2, var3
               )
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 39
   )
   @Inject(
      method = {"tickWeatherEffects$v26_2"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$addRainParticles(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOICRHIIHIORCOIORIHIHORROROCHC();
      if (var2.isEnabled()
         && var2.ORHIHROOCHHIOCRHICCHCIHCICCCOH().get()
            == com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OICIIHCRCRRRIRICIOOOCRIICHRIRO.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CLEAR
         )
       {
         var1.cancel();
      }
   }
}
