package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.text2speech.Narrator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import net.minecraft.client.GameNarrator;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({GameNarrator.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Unique
   private final ExecutorService lunar$narratorExecutor = Executors.newSingleThreadExecutor(var0 -> {
      Thread var1 = new Thread(var0, "Narrator");
      var1.setDaemon(true);
      return var1;
   });

   @WrapOperation(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/text2speech/Narrator;say(Ljava/lang/String;Z)V"
      )},
      require = 0
   )
   private void lunar$asyncSay$old(Narrator var1, String var2, boolean var3, Operation<Void> var4) {
      this.lunar$narratorExecutor.execute(() -> var4.call(new Object[]{var1, var2, var3}));
   }

   @WrapOperation(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/text2speech/Narrator;say(Ljava/lang/String;ZF)V"
      )},
      require = 0
   )
   private void lunar$asyncSay$new(Narrator var1, String var2, boolean var3, float var4, Operation<Void> var5) {
      this.lunar$narratorExecutor.execute(() -> var5.call(new Object[]{var1, var2, var3, var4}));
   }

   @WrapOperation(
      method = {"*"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/text2speech/Narrator;clear()V"
      )},
      require = 0
   )
   private void lunar$clear(Narrator var1, Operation<Void> var2) {
      this.lunar$narratorExecutor.execute(() -> var2.call(new Object[]{var1}));
   }

   @Inject(
      method = {"destroy"},
      at = {@At("HEAD")}
   )
   private void lunar$shutdownThread(CallbackInfo var1) {
      this.lunar$narratorExecutor.shutdown();

      try {
         if (!this.lunar$narratorExecutor.awaitTermination(2L, TimeUnit.SECONDS)) {
            this.lunar$narratorExecutor.shutdownNow();
         }
      } catch (InterruptedException var3) {
      }
   }
}
