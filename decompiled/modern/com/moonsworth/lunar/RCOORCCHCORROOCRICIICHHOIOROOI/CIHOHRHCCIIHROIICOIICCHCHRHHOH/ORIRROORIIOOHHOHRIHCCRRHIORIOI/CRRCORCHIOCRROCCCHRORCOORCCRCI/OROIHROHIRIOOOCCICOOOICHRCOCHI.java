package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.COIIHHICRRRHRRCHHOIIORHHICIOOO;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import net.minecraft.core.BlockPos;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraft.world.phys.HitResult.Type;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin({HitResult.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements CRORHCOICCROICICCIOHROHOCIROOR {
   @Final
   @Shadow
   public Vec3 location;

   @Shadow
   public abstract Type getType();

   public COIIHHICRRRHRRCHHOIIORHHICIOOO bridge$getHitLocation() {
      return (COIIHHICRRRHRRCHHOIIORHHICIOOO)this.location;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getEntityHit() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)((EntityHitResult)this)
         .getEntity();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI bridge$getBlockPosition() {
      HitResult var2 = (HitResult)this;
      return var2 instanceof BlockHitResult var1
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)var1.blockPos
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.ORHIICHHOORORCHROCCICIIICCRHHI)(
            new BlockPos(this.location.x, this.location.y, this.location.z)
         );
   }

   public boolean bridge$isTypeOfHit(IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var1) {
      return var1.ordinal() == this.getType().ordinal();
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getSideHit() {
      return (HitResult)this instanceof BlockHitResult
         ? com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.byId(
            ((BlockHitResult)this).direction.ordinal()
         )
         : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.UP;
   }
}
