package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.gen.Accessor;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 28
)
@Mixin({GpuBuffer.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Mutable
   @Accessor("handle$v1_21_2")
   void bridge$setHandle$v1_21_2(int var1);
}
