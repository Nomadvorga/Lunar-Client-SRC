package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import net.minecraft.client.renderer.entity.LivingEntityRenderer_v1_21_9;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 33
)
@Mixin({LivingEntityRenderer_v1_21_9.class})
public interface IROORICIORORHHCIRCHOCRHIOOCHHR {
   @Invoker("shouldShowName")
   boolean bridge$shouldShowName(LivingEntity var1, double var2);
}
