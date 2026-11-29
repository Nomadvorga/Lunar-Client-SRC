package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.vertex.VertexConsumer;
import java.util.Stack;
import java.util.function.Consumer;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.MultiBufferSource.BufferSource;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 38
)
@Mixin({BufferSource.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CIICOCHROOOORCCICIOIOHIOCCROHR {
   @Unique
   private Stack<Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH>> lunar$trackers;

   public void bridge$pushTracker(
      Consumer<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH> var1
   ) {
      if (this.lunar$trackers == null) {
         this.lunar$trackers = new Stack<>();
      }

      this.lunar$trackers.push(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapMethod(
      method = {"getBuffer$v1_16_1"}
   )
   private VertexConsumer lunar$getBuffer(RenderType var1, Operation<VertexConsumer> var2) {
      if (this.lunar$trackers != null && !this.lunar$trackers.empty()) {
         this.lunar$trackers
            .peek()
            .accept(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var1
            );
      }

      return (VertexConsumer)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapMethod(
      method = {"getBuffer$v1_21_11"}
   )
   private VertexConsumer lunar$getBuffer(net.minecraft.client.renderer.rendertype.RenderType var1, Operation<VertexConsumer> var2) {
      if (this.lunar$trackers != null && !this.lunar$trackers.empty()) {
         this.lunar$trackers
            .peek()
            .accept(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH)var1
            );
      }

      return (VertexConsumer)var2.call(new Object[]{var1});
   }

   public void bridge$popTracker() {
      if (this.lunar$trackers != null) {
         this.lunar$trackers.pop();
      }
   }
}
