package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Map;
import net.minecraft.network.protocol.game.ClientboundMapItemDataPacket;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraft.world.level.saveddata.maps.MapDecoration;
import net.minecraft.world.level.saveddata.maps.MapId;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData;
import net.minecraft.world.level.saveddata.maps.MapItemSavedData.MapPatch;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({MapItemSavedData.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI
   extends SavedData
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Mutable
   @Final
   @Shadow
   public Map<String, MapDecoration> decorations;
   @Shadow
   public byte[] colors;
   @Final
   @Shadow
   public byte scale;
   @Final
   @Shadow
   public boolean trackingPosition;
   @Final
   @Shadow
   public boolean locked;

   public Map<String, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI> bridge$getMapDecorations() {
      return this.decorations;
   }

   public void bridge$setMapDecorations(
      Map<String, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.COIIHHICRRRHRRCHHOIIORHHICIOOO.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI> var1
   ) {
      this.decorations = var1;
   }

   public byte[] bridge$getColors() {
      return this.colors;
   }

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getMapPacket(Object var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         return (CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
            new ClientboundMapItemDataPacket(
               (Integer)var1, this.scale, this.trackingPosition, this.locked, this.decorations.values(), this.colors, 0, 0, 128, 128
            )
         );
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 21
            ? (CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new ClientboundMapItemDataPacket((Integer)var1, this.scale, this.locked, this.decorations.values(), new MapPatch(0, 0, 128, 128, this.colors))
            )
            : (CIHOHRHCCIIHROIICOIICCHCHRHHOH)(
               new ClientboundMapItemDataPacket((MapId)var1, this.scale, this.locked, this.decorations.values(), new MapPatch(0, 0, 128, 128, this.colors))
            );
      }
   }
}
