package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.renderpearl.api.pipeline.ShaderType;
import com.mojang.renderpearl.backend.opengl.GlPipelineRecompiler;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import net.minecraft.resources.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({GlPipelineRecompiler.class})
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   @WrapOperation(
      method = {"compileShader"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/apache/commons/lang3/StringUtils;trim(Ljava/lang/String;)Ljava/lang/String;"
      )}
   )
   private String lunar$reportShaderCompileFail$v26_3(
      String var1, Operation<String> var2, @Local(argsOnly = true,name = {"name"}) String var3, @Local(argsOnly = true) ShaderType var4
   ) {
      String var5 = (String)var2.call(new Object[]{var1});
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (RROHRHCCHOHRRRCIOHHIICIRHRICCC)Identifier.parse$v1_21_0(var3), var4 == ShaderType.VERTEX, var5
      );
      return var5;
   }
}
