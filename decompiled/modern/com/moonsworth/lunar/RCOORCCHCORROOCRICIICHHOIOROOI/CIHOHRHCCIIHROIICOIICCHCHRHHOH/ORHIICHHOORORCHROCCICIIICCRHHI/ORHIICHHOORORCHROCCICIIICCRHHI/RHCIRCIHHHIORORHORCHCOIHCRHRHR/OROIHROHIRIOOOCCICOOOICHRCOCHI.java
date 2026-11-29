package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.Window;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractSelectionList;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.Slice;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({AbstractSelectionList.class})
public class OROIHROHIRIOOOCCICOOOICHRCOCHI implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   public boolean renderBackground$v1_16_5;
   @Shadow
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   public boolean renderTopAndBottom$v1_16_5;
   @Shadow
   public int x0$v1_16_1;
   @Shadow
   public int y0$v1_16_1;
   @Shadow
   public int x1$v1_16_1;
   @Shadow
   public int y1$v1_16_1;
   @Unique
   private boolean lunar$renderBackground = true;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "com/mojang/blaze3d/vertex/BufferBuilder.vertex (DDD)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )},
      slice = {@Slice(
         to = @At(
            value = "INVOKE",
            target = "net/minecraft/client/gui/components/AbstractSelectionList.getMaxScroll ()I"
         )
      )}
   )
   private VertexConsumer impl$discardBackgroundElements_v1_16_1$vertex(BufferBuilder var1, double var2, double var4, double var6) {
      return this.lunar$renderBackground ? ((VertexConsumer)var1).vertex$v1_16_1(var2, var4, var6) : (VertexConsumer)var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "com/mojang/blaze3d/vertex/VertexConsumer.uv (FF)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )},
      slice = {@Slice(
         to = @At(
            value = "INVOKE",
            target = "net/minecraft/client/gui/components/AbstractSelectionList.getMaxScroll ()I"
         )
      )}
   )
   private VertexConsumer impl$discardBackgroundElements_v1_16_1$uv(VertexConsumer var1, float var2, float var3) {
      return this.lunar$renderBackground ? var1.uv$v1_16_1(var2, var3) : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @Redirect(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "com/mojang/blaze3d/vertex/VertexConsumer.color (IIII)Lcom/mojang/blaze3d/vertex/VertexConsumer;"
      )},
      slice = {@Slice(
         to = @At(
            value = "INVOKE",
            target = "net/minecraft/client/gui/components/AbstractSelectionList.getMaxScroll ()I"
         )
      )}
   )
   private VertexConsumer impl$discardBackgroundElements_v1_16_1$color(VertexConsumer var1, int var2, int var3, int var4, int var5) {
      return this.lunar$renderBackground ? var1.color$v1_16_1(var2, var3, var4, var5) : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @WrapWithCondition(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "com/mojang/blaze3d/vertex/VertexConsumer.endVertex ()V"
      )},
      slice = {@Slice(
         to = @At(
            value = "INVOKE",
            target = "net/minecraft/client/gui/components/AbstractSelectionList.getMaxScroll ()I"
         )
      )}
   )
   private boolean impl$discardBackgroundElements_v1_16_1$endVertex(VertexConsumer var1) {
      return this.lunar$renderBackground;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 22,
      max = 35
   )
   @Inject(
      method = {"renderListBackground$v1_20_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void impl$renderBackground$v1_20_0(GuiGraphics var1, CallbackInfo var2) {
      if (!this.lunar$renderBackground) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36
   )
   @Inject(
      method = {"extractListBackground$v26_1"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void impl$renderBackground$v26_1(GuiGraphicsExtractor var1, CallbackInfo var2) {
      if (!this.lunar$renderBackground) {
         var2.cancel();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 15
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/AbstractSelectionList;getRowLeft()I"
      )}
   )
   private int lunar$preRender(AbstractSelectionList var1, Operation<Integer> var2) {
      if (!this.lunar$renderBackground) {
         int var3 = this.x1$v1_16_1 - this.x0$v1_16_1;
         int var4 = this.y1$v1_16_1 - this.y0$v1_16_1;
         Window var5 = Minecraft.getInstance().getWindow();
         int var6 = var5.getHeight();
         double var7 = var5.getGuiScale$v1_16_1();
         double var9 = (double)this.x0$v1_16_1 * var7;
         double var11 = (double)var6 - (double)this.y1$v1_16_1 * var7;
         double var13 = (double)var3 * var7;
         double var15 = (double)var4 * var7;
         RenderSystem.enableScissor$v1_16_5((int)var9, (int)var11, Math.max(0, (int)var13), Math.max(0, (int)var15));
      }

      return (Integer)var2.call(new Object[]{var1});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7,
      max = 15
   )
   @WrapOperation(
      method = {"render$v1_16_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/components/AbstractSelectionList;getMaxScroll$v1_16_1()I"
      )}
   )
   private int lunar$postRender(AbstractSelectionList var1, Operation<Integer> var2) {
      if (!this.lunar$renderBackground) {
         RenderSystem.disableScissor$v1_16_5();
      }

      return (Integer)var2.call(new Object[]{var1});
   }

   @Override
   public void ext$setRenderBackgrounds(boolean var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
         this.lunar$renderBackground = var1;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         this.renderBackground$v1_16_5 = var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 18) {
            this.renderTopAndBottom$v1_16_5 = var1;
         }
      }

      this.lunar$renderBackground = var1;
   }
}
