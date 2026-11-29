package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.function.Supplier;
import net.minecraft.client.multiplayer.ClientChunkCache;
import net.minecraft.network.protocol.game.ClientboundForgetLevelChunkPacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkPacket;
import net.minecraft.network.protocol.game.ClientboundLevelChunkWithLightPacket;
import net.minecraft.network.protocol.game.GamePacketTypes;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.chunk.LevelChunk;

public class RORCHCRHRCIRHCHROIRCOCCICRHOIR
   extends COCRRIIORICRHHIIIIORHRCHRIOCHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCHCRHRCIRHCHROIRCOCCICRHOIR {
   public RORCHCRHRCIRHCHROIRCOCCICRHOIR(List<HCCOHCHROCCHIOOHCORCHCOORICRIO> var1) {
      super(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 10 ? ClientboundLevelChunkWithLightPacket.class : ClientboundLevelChunkPacket.class,
         OHOIRHHIIHOICOHCOCICHIOHICCCOH(() -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21 ? null : GamePacketTypes.CLIENTBOUND_LEVEL_CHUNK_WITH_LIGHT),
         var1
      );
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      Level var2 = (Level)var1;
      ArrayList var3 = new ArrayList();
      AtomicReferenceArray var4 = ((ClientChunkCache)var2.getChunkSource()).storage.chunks;

      for (int var5 = 0; var5 < var4.length(); var5++) {
         LevelChunk var6 = (LevelChunk)var4.get(var5);
         if (var6 != null) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 6) {
               var3.add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
                     new ClientboundLevelChunkPacket(var6, 65535, true)
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
               var3.add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
                     new ClientboundLevelChunkPacket(var6, 65535)
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 9) {
               var3.add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
                     new ClientboundLevelChunkPacket(var6)
                  )
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 16) {
               var3.add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
                     new ClientboundLevelChunkWithLightPacket(var6, var2.getLightEngine(), null, null, false)
                  )
               );
            } else {
               var3.add(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
                     new ClientboundLevelChunkWithLightPacket(var6, var2.getLightEngine(), null, null)
                  )
               );
            }
         }
      }

      return var3;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Supplier<Object[]> var1, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 9) {
         ClientboundLevelChunkPacket var4 = (ClientboundLevelChunkPacket)var2;
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundForgetLevelChunkPacket(var4.x, var4.z)
         );
      } else {
         ClientboundLevelChunkWithLightPacket var3 = (ClientboundLevelChunkWithLightPacket)var2;
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18
            ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new ClientboundForgetLevelChunkPacket(var3.x, var3.z)
            )
            : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new ClientboundForgetLevelChunkPacket(new ChunkPos(var3.x, var3.z))
            );
      }
   }
}
