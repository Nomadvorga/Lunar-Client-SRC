package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Objects;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Holder;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({DamageSource.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Final
   @Shadow
   public String msgId$v1_16_1;
   @Final
   @Shadow
   public Holder<DamageType> type$v1_19_4;

   public boolean bridge$isGeneric() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16
         ? this == Minecraft.getInstance().level.damageSources$v1_19_4.generic()
         : this == DamageSource.GENERIC$v1_16_1;
   }

   public boolean bridge$isPlayerAttack() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 16 ? this.type$v1_19_4.is(DamageTypes.PLAYER_ATTACK) : Objects.equals(this.msgId$v1_16_1, "player");
   }
}
