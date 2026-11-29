package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;
import com.mojang.blaze3d.opengl.GlDevice;
import com.mojang.blaze3d.opengl.GlStateManager;
import com.mojang.blaze3d.opengl.GlDevice.ShaderCompilationKey;
import com.mojang.blaze3d.shaders.ShaderType;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.function.BiFunction;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL45;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29,
   max = 39
)
@Mixin({GlDevice.class})
public abstract class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @Unique
   private static final BiFunction<Identifier, ShaderType, String> LUNAR_SHADER_INJECT$v1_21_5 = (var0, var1) -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            == null
         ? null
         : OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OHIHOIOCRIHOCIRIIIIHRIORIHOIRO()
            .HRRHIRHIICRICHHIORIORIORRRIHRC((RROHRHCCHOHRRRCIOHHIICIRHRICCC)var0);

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 35
   )
   @Inject(
      method = {"close"},
      at = {@At("HEAD")}
   )
   @com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
      present = {"sodium"}
   )
   private void lunar$closeImmediateBuffers$v1_21_6(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.close();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @Inject(
      method = {"presentFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSwapBuffers(J)V"
      )}
   )
   private static void lunar$bindFrameBufferZeroBeforeSwapBuffer$26_1(CallbackInfo var0) {
      if (com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.SKIP_UNBIND_FRAME_BUFFER
         .isEnabled()) {
         GlStateManager._glBindFramebuffer(36160, 0);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 36,
      max = 38
   )
   @WrapWithCondition(
      method = {"presentFrame$v26_1"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/lwjgl/glfw/GLFW;glfwSwapBuffers(J)V"
      )}
   )
   private boolean lunar$skipSwapWhileMinimized$v26_1(long var1) {
      return !com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HIHCCOCHOIOOHRIORIHHHCIIHRHIRH(
         var1
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"compileShader$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/apache/commons/lang3/StringUtils;trim(Ljava/lang/String;)Ljava/lang/String;"
      )}
   )
   private String lunar$reportShaderCompileFail$v1_21_11(String var1, Operation<String> var2, @Local(argsOnly = true) ShaderCompilationKey var3) {
      String var4 = (String)var2.call(new Object[]{var1});
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var3.id, var3.type == ShaderType.VERTEX, var4
      );
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @WrapOperation(
      method = {"compileShader$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lorg/apache/commons/lang3/StringUtils;trim(Ljava/lang/String;)Ljava/lang/String;"
      )}
   )
   private String lunar$reportShaderCompileFail$v1_21_5(String var1, Operation<String> var2, @Local(argsOnly = true) ShaderCompilationKey var3) {
      String var4 = (String)var2.call(new Object[]{var1});
      com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var3.id, var3.type == ShaderType.VERTEX, var4
      );
      return var4;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   @ModifyVariable(
      method = {"compileShader$v1_21_5"},
      at = {@At("HEAD")},
      ordinal = 0,
      argsOnly = true
   )
   private BiFunction<Identifier, ShaderType, String> lunar$injectCustomShader(
      BiFunction<Identifier, ShaderType, String> var1, @Local(argsOnly = true) ShaderCompilationKey var2
   ) {
      return com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CIHROOHRCHRHHHHROHIIOIRHCRROCR(
            (RROHRHCCHOHRRRCIOHHIICIRHRICCC)var2.id
         )
         ? LUNAR_SHADER_INJECT$v1_21_5
         : var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @WrapOperation(
      method = {"compileShader$v1_21_11"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/opengl/GlStateManager;glShaderSource(ILjava/lang/String;)V"
      )}
   )
   private void lunar$trackMHudShaders$v1_21_11(int var1, String var2, Operation<Void> var3, @Local(argsOnly = true) ShaderCompilationKey var4) {
      if (var4.type == ShaderType.VERTEX
         && var4.id.equals(RenderPipelines.TEXT$v1_21_5.vertexShader$v1_21_5)
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OHIHOIOCRIHOCIRIIIIHRIORIHOIRO().RCRHIOCICOHCCORRHCRIHOCHCCCRHO(var2);
      }

      var3.call(new Object[]{var1, var2});
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 29
   )
   @WrapOperation(
      method = {"compileShader$v1_21_5"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/blaze3d/opengl/GlStateManager;glShaderSource(ILjava/lang/String;)V"
      )}
   )
   private void lunar$trackMHudShaders(int var1, String var2, Operation<Void> var3, @Local(argsOnly = true) ShaderCompilationKey var4) {
      if (var4.type == ShaderType.VERTEX
         && var4.id.equals(RenderPipelines.TEXT$v1_21_5.vertexShader$v1_21_5)
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null) {
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OHIHOIOCRIHOCIRIIIIHRIORIHOIRO().RCRHIOCICOHCCORRHCRIHOCHCCCRHO(var2);
      }

      var3.call(new Object[]{var1, var2});
   }

   @Override
   public void lunar$ensureBatchedBuffersFilled() {
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.ICRORHIHHCRHOHRCCIIORRCRCOOICC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL11::glGenTextures, true);
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.OICOICHOHHOOIOOHHICCOROOICICRC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL45::glCreateBuffers, true);
      com.moonsworth.lunar.client.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI.HCRHCOICIRCHCORROHRICHOCOIOORC
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(GL45::glCreateFramebuffers, true);
   }
}
