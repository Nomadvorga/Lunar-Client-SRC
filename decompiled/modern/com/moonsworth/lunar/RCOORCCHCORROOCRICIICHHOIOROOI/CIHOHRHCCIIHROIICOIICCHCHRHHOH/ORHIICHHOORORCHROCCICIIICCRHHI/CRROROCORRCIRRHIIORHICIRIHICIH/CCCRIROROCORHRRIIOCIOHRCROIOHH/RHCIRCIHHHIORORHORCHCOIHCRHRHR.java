package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.HitboxRenderState;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin({EntityRenderDispatcher.class})
public interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @Invoker("renderHitbox$v1_16_1")
   void bridge$renderHitbox$v1_16_1(PoseStack var1, VertexConsumer var2, Entity var3, float var4);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 23
   )
   @Invoker("renderHitbox$v1_17_0")
   static void bridge$renderHitbox$v1_17_0(PoseStack var0, VertexConsumer var1, Entity var2, float var3) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24,
      max = 28
   )
   @Invoker("renderHitbox$v1_21_0")
   static void bridge$renderHitbox$v1_21_0(PoseStack var0, VertexConsumer var1, Entity var2, float var3, float var4, float var5, float var6) {
      throw new AssertionError();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29,
      max = 32
   )
   @Invoker("renderHitbox$v1_21_5")
   static void bridge$renderHitbox$v1_21_5(PoseStack var0, VertexConsumer var1, HitboxRenderState var2) {
      throw new AssertionError();
   }
}
