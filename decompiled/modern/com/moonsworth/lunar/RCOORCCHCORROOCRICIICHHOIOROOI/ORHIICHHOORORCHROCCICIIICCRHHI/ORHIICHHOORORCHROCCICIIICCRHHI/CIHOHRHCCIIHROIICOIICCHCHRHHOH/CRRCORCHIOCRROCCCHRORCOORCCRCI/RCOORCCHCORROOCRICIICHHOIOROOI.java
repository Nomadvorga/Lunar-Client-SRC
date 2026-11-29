package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.renderer.RenderType.CompositeState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 34
)
@Mixin({CompositeState.class})
public class RCOORCCHCORROOCRICIICHHOIOROOI {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 23
   )
   @ModifyArg(
      method = {"<init>"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/google/common/collect/ImmutableList;of(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;)Lcom/google/common/collect/ImmutableList;"
      )}
   )
   private Object[] lunar$expandStatesList(Object[] var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 23) {
         return var1;
      } else {
         String[] var2;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 16) {
            var2 = new String[]{"cancel_shader_blend"};
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            var2 = new String[]{"color_logic", "cancel_shader_blend"};
         } else {
            var2 = new String[]{"color_logic", "lunar_legacy_shader"};
         }

         Object[] var3 = new Object[var1.length + var2.length];
         System.arraycopy(var1, 0, var3, 0, var1.length);

         for (int var4 = 0; var4 < var2.length; var4++) {
            if (var2[var4].equals("lunar_legacy_shader")) {
               var3[var4 + var1.length] = new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI();
            } else {
               var3[var4 + var1.length] = com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
                  .OROIIOCHIICCIICRRRIOORRHCOCHOH(var2[var4]);
            }
         }

         return var3;
      }
   }
}
