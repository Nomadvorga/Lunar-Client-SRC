package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRenderer_v1_16_1;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({EntityRenderer_v1_16_1.class})
public interface CCCRIROROCORHRRIIOCIOHRCROIOHH {
   @Invoker("shouldShowName")
   boolean bridge$shouldShowName(Entity var1);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 21
   )
   @Invoker("renderNameTag$v1_16_1")
   void bridge$renderNameTag$v1_16_1(Entity var1, Component var2, PoseStack var3, MultiBufferSource var4, int var5);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22
   )
   @Invoker("renderNameTag$v1_20_5")
   void bridge$renderNameTag$v1_20_5(Entity var1, Component var2, PoseStack var3, MultiBufferSource var4, int var5, float var6);
}
