package com.moonsworth.lunar.modern.optifine.mixin;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import javax.annotation.Nullable;
import net.minecraft.client.multiplayer.PlayerInfo;
import net.minecraft.client.player.AbstractClientPlayer;
import net.minecraft.resources.ResourceLocation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({AbstractClientPlayer.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   public ResourceLocation locationOfCape;

   @Shadow
   @Nullable
   public abstract PlayerInfo getPlayerInfo();

   public boolean bridge$isOptifineCape() {
      return this.locationOfCape != null;
   }

   @org.jetbrains.annotations.Nullable
   public RROHRHCCHOHRRRCIOHHIICIRHRICCC bridge$getCapeLocation() {
      if (this.locationOfCape != null) {
         return (RROHRHCCHOHRRRCIOHHIICIRHRICCC)this.locationOfCape;
      } else {
         return this.getPlayerInfo() instanceof com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
            ? var1.bridge$getCapeLocation()
            : null;
      }
   }
}
