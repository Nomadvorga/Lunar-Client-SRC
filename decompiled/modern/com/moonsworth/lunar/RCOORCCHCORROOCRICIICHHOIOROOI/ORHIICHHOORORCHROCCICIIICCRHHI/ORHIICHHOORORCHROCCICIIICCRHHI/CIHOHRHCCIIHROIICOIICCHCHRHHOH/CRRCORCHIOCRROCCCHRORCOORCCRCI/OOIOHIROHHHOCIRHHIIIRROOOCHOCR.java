package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import java.util.Set;
import net.minecraft.client.renderer.LevelTargetBundle;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26
)
@Mixin({LevelTargetBundle.class})
public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR {
   @Final
   @Shadow
   public static Identifier MAIN_TARGET_ID;

   @WrapOperation(
      method = {"<clinit>"},
      at = {@At(
         value = "INVOKE",
         target = "Ljava/util/Set;of(Ljava/lang/Object;)Ljava/util/Set;",
         ordinal = 0
      )}
   )
   private static Set<?> lunar$addPreviousTargetToMainTargets(Object var0, Operation<Set<?>> var1) {
      return Set.of(MAIN_TARGET_ID, Identifier.withDefaultNamespace$v1_21_0("previous"));
   }
}
