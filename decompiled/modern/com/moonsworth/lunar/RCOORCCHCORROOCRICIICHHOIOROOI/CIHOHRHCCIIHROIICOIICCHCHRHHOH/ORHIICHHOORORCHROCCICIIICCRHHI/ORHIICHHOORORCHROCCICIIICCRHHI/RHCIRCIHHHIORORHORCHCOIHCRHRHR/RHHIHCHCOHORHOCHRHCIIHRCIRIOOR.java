package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHCRRRORCCHCOCRHOIHICRHROHRHO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.SubtitleOverlay.SoundPlayedAt;
import net.minecraft.client.gui.components.SubtitleOverlay.Subtitle;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Util;
import net.minecraft.world.phys.Vec3;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({Subtitle.class})
public abstract class RHHIHCHCOHORHOCHRHCIIHRCIRIOOR implements IIHCRRRORCCHCOCRHOIHICRHROHRHO {
   @Shadow
   public long time$v1_16_1;
   @Shadow
   public Vec3 location$v1_16_1;

   @Shadow
   public abstract Component getText();

   @Shadow
   public abstract SoundPlayedAt getClosest$v1_21_0(Vec3 var1);

   @Shadow
   public abstract SoundPlayedAt getBestSubtitleCandidate$v26_3(Vec3 var1);

   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getText() {
      return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
         (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.getText()
      );
   }

   public long bridge$getAliveTime() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
         return Util.getMillis() - this.time$v1_16_1;
      } else {
         SoundPlayedAt var1 = this.bridge$getClosest();
         return var1 == null ? 0L : Util.getMillis() - var1.time;
      }
   }

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getLocation() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 23) {
         return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.location$v1_16_1;
      } else {
         SoundPlayedAt var1 = this.bridge$getClosest();
         return var1 == null ? null : (COIIHHICRRRHRRCHHOIIORHHICIOOO)var1.location;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Unique
   private SoundPlayedAt bridge$getClosest() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40
         ? this.getBestSubtitleCandidate$v26_3(Minecraft.getInstance().getSoundManager().getListenerTransform$v1_20_3().position())
         : this.getClosest$v1_21_0(Minecraft.getInstance().getSoundManager().getListenerTransform$v1_20_3().position());
   }
}
