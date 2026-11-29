package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OCHHHRRCORHOOIICIROCOCIORICCOH;

import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import net.minecraft.gizmos.GizmoStyle;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 35
)
@Mixin({GizmoStyle.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Mutable
   @Accessor("stroke")
   void bridge$setStroke(int var1);

   @Mutable
   @Accessor("strokeWidth")
   void bridge$setStrokeWidth(float var1);
}
