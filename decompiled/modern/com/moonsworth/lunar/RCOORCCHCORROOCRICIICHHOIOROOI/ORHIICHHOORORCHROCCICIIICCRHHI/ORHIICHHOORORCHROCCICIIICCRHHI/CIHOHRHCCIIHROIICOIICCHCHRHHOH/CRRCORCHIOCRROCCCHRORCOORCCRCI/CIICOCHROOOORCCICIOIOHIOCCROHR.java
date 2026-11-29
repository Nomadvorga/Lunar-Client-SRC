package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.gson.JsonElement;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Predicate;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostChainConfig;
import net.minecraft.client.renderer.ShaderManager_v1_21_2;
import net.minecraft.client.renderer.ShaderManager_v1_21_2.Configs;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.Resource_v1_19_pre;
import net.minecraft.util.profiling.ProfilerFiller;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 39
)
@Mixin({ShaderManager_v1_21_2.class})
public abstract class CIICOCHROOOORCCICIOIOHIOCCROHR {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   @Inject(
      method = {"apply(Lnet/minecraft/client/renderer/ShaderManager_v1_21_2$Configs;Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$reloadGuiGlint$v1_21_6(Configs var1, ResourceManager var2, ProfilerFiller var3, CallbackInfo var4) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         var2
      );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @WrapOperation(
      method = {"prepare(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)Lnet/minecraft/client/renderer/ShaderManager_v1_21_2$Configs;"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/resources/ResourceManager;listResources$v1_19_pre(Ljava/lang/String;Ljava/util/function/Predicate;)Ljava/util/Map;"
      )}
   )
   private Map lunar$loadLunarShaders$v1_21_0(ResourceManager var1, String var2, Predicate var3, Operation<Map> var4) {
      HashMap var5 = new HashMap((Map)var4.call(new Object[]{var1, var2, var3}));
      this.lunar$loadLunarShaders(var5);
      return var5;
   }

   @Unique
   private void lunar$loadLunarShaders(Map<Identifier, Resource_v1_19_pre> var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30 && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39) {
         this.lunar$load(
            "shaders/"
               + com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IOOORHOIORICROICCHOHIRCROCHIOO()
               + ".vsh",
            var1
         );
         this.lunar$load("shaders/core/lunar_gui_item_glint_v1_21_6.fsh", var1);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         this.lunar$load("shaders/core/position_tex_normal_v26_2.vsh", var1);
         this.lunar$load("shaders/core/position_tex_normal_v26_2.fsh", var1);
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.lunar$load("shaders/core/lunar_position_tex_color_no_alpha.fsh", var1);
         this.lunar$load("shaders/core/lunar_position_tex_color_no_alpha.json", var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 24
   )
   @Unique
   private void lunar$load(String var1, Map<Identifier, Resource_v1_19_pre> var2) {
      Identifier var3 = Identifier.withDefaultNamespace$v1_21_0(var1);
      Resource_v1_19_pre var4 = (Resource_v1_19_pre)Minecraft.getInstance().getResourceManager().getResourceStack$v1_19_pre(var3).get(0);
      var2.put(var3, var4);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   @WrapOperation(
      method = {"loadPostChain"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/serialization/Codec;parse(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;"
      )}
   )
   private static DataResult<PostChainConfig> lunar$capturePostChainData$v1_21_6(
      Codec<PostChainConfig> var0, DynamicOps<JsonElement> var1, Object var2, Operation<DataResult<PostChainConfig>> var3
   ) {
      DataResult var4 = (DataResult)var3.call(new Object[]{var0, var1, var2});
      var4.result()
         .ifPresent(
            var1x -> com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1x, (JsonElement)var2
               )
         );
      return var4;
   }
}
