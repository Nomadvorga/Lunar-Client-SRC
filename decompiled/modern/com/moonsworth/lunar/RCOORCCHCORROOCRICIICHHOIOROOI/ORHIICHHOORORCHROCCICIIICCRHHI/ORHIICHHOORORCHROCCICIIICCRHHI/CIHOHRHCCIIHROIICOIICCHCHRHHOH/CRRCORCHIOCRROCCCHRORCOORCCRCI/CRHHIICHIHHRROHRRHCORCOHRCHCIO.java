package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CRRCORCHIOCRROCCCHRORCOORCCRCI;

import com.google.gson.JsonElement;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.serialization.Codec;
import com.mojang.serialization.DataResult;
import com.mojang.serialization.DynamicOps;
import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.PostChainConfig;
import net.minecraft.client.renderer.ShaderManager_v26_3;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.server.packs.resources.Resource_v1_19_pre;
import net.minecraft.server.packs.resources.ResourceManager.Selector;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({ShaderManager_v26_3.class})
public abstract class CRHHIICHIHHRROHRRHCORCOHRCHCIO {
   @WrapOperation(
      method = {"loadConfigs"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/server/packs/resources/ResourceManager;listResources$v26_3(Ljava/lang/String;Lnet/minecraft/server/packs/resources/ResourceManager$Selector;)Ljava/util/Map;"
      )}
   )
   private static Map lunar$loadLunarShaders$v26_3(ResourceManager var0, String var1, Selector var2, Operation<Map> var3) {
      HashMap var4 = new HashMap((Map)var3.call(new Object[]{var0, var1, var2}));
      lunar$loadLunarShaders(var4);
      return var4;
   }

   @Unique
   private static void lunar$loadLunarShaders(Map<Identifier, Resource_v1_19_pre> var0) {
      lunar$load("shaders/core/position_tex_normal_v26_3.vsh", var0);
      lunar$load("shaders/core/position_tex_normal_v26_3.fsh", var0);
      lunar$load("shaders/core/lunar_position_tex_color_no_alpha_v26_3.fsh", var0);
   }

   @Unique
   private static void lunar$load(String var0, Map<Identifier, Resource_v1_19_pre> var1) {
      Identifier var2 = Identifier.withDefaultNamespace$v1_21_0(var0);
      Resource_v1_19_pre var3 = (Resource_v1_19_pre)Minecraft.getInstance().getResourceManager().getResourceStack$v1_19_pre(var2).get(0);
      var1.put(var2, var3);
   }

   @WrapOperation(
      method = {"loadPostChain"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/mojang/serialization/Codec;parse(Lcom/mojang/serialization/DynamicOps;Ljava/lang/Object;)Lcom/mojang/serialization/DataResult;"
      )}
   )
   private static DataResult<PostChainConfig> lunar$capturePostChainData$v26_3(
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
