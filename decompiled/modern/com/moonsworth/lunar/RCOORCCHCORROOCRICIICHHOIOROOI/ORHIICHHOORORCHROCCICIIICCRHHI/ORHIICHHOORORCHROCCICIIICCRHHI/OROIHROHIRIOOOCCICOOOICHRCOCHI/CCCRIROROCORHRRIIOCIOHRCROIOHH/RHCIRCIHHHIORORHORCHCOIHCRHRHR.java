package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.preprocessor.GlslPreprocessor;
import com.mojang.blaze3d.shaders.Program;
import com.mojang.blaze3d.shaders.Program.Type;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import java.util.List;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 25
)
@Mixin({Program.class})
public class RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 21
   )
   @WrapOperation(
      method = {"compileShaderInternal$v1_17_0"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/preprocessor/GlslPreprocessor;process(Ljava/lang/String;)Ljava/util/List;"
      )}
   )
   private static List<String> lunar$trackMHudShaders(
      GlslPreprocessor var0, String var1, Operation<List<String>> var2, @Local(argsOnly = true) Type var3, @Local(argsOnly = true,ordinal = 0) String var4
   ) {
      if (var3 == Type.VERTEX && "rendertype_text".equals(var4) && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OHIHOIOCRIHOCIRIIIIHRIORIHOIRO().RCRHIOCICOHCCORRHCRIHOCHCCCRHO(var1);
      }

      return (List<String>)var2.call(new Object[]{var0, var1});
   }
}
