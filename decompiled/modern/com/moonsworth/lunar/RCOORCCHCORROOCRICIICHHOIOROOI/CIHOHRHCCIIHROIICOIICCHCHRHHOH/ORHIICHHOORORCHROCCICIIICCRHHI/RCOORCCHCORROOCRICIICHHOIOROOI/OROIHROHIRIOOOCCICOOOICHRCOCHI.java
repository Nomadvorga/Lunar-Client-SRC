package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import net.minecraft.world.level.lighting.LevelLightEngine;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({ClientChunkCache.class})
public interface OROIHROHIRIOOOCCICOOOICHRCOCHI {
   @Mutable
   @Accessor("level")
   void bridge$setLevel(ClientLevel var1);

   @Mutable
   @Accessor("emptyChunk")
   void bridge$setEmptyChunk(LevelChunk var1);

   @Mutable
   @Accessor("lightEngine")
   void bridge$setLightEngine(LevelLightEngine var1);

   @Invoker("calculateStorageRange")
   static int bridge$calculateStorageRange(int var0) {
      throw new AssertionError();
   }
}
