package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI.ORHIICHHOORORCHROCCICIIICCRHHI;

import net.minecraft.world.entity.Display;
import net.minecraft.world.entity.Display.BillboardConstraints;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 16
)
@Mixin({Display.class})
public interface CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @Invoker("getBillboardConstraints")
   BillboardConstraints bridge$getBillboardConstraints();
}
