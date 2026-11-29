package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.google.common.collect.ImmutableMap.Builder;
import com.llamalad7.mixinextras.injector.ModifyReceiver;
import com.mojang.blaze3d.shaders.CompiledShader;
import com.mojang.blaze3d.shaders.CompiledShader.Type;
import it.unimi.dsi.fastutil.floats.FloatArrayList;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import net.minecraft.client.renderer.CompiledShaderProgram;
import net.minecraft.client.renderer.CoreShaders;
import net.minecraft.client.renderer.ShaderDefines;
import net.minecraft.client.renderer.ShaderManager_v1_21_2;
import net.minecraft.client.renderer.ShaderProgram;
import net.minecraft.client.renderer.ShaderProgramConfig;
import net.minecraft.client.renderer.ShaderManager_v1_21_2.CompilationCache;
import net.minecraft.client.renderer.ShaderProgramConfig.Sampler;
import net.minecraft.client.renderer.ShaderProgramConfig.Uniform;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceProvider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 26,
   max = 39
)
@Mixin({ShaderManager_v1_21_2.class})
public abstract class HICIOHHOROCHOCRHOHCCHHOCCIHOHO
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   @Shadow
   public CompilationCache compilationCache;

   @Shadow
   public abstract CompiledShader preloadShader$v1_21_2(ResourceProvider var1, Identifier var2, Type var3, ShaderDefines var4);

   @Shadow
   public static CompiledShaderProgram linkProgram$v1_21_2(ShaderProgram var0, ShaderProgramConfig var1, CompiledShader var2, CompiledShader var3) {
      return null;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @ModifyReceiver(
      method = {"prepare(Lnet/minecraft/server/packs/resources/ResourceManager;Lnet/minecraft/util/profiling/ProfilerFiller;)Lnet/minecraft/client/renderer/ShaderManager_v1_21_2$Configs;"},
      at = {@At(
         value = "INVOKE",
         target = "Lcom/google/common/collect/ImmutableMap$Builder;build()Lcom/google/common/collect/ImmutableMap;",
         ordinal = 0
      )}
   )
   private Builder<Identifier, ShaderProgramConfig> lunar$addLunarShaderPrograms(Builder<Identifier, ShaderProgramConfig> var1) {
      HashSet var2 = new HashSet(var1.build().keySet());
      ArrayList var3 = new ArrayList();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
         .OROIHROHIRIOOOCCICOOOICHRCOCHI(var1x -> var3.addAll(Arrays.asList(var1x)));

      for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5 : var3) {
         if (var2.add((Identifier)var5.bridge$location())) {
            var1.put((Identifier)var5.bridge$location(), this.lunar$createShaderProgram(var5));
         }
      }

      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @Inject(
      method = {"preloadForStartup$v1_21_2"},
      at = {@At("RETURN")}
   )
   private void lunar$onPreloadShaders(ResourceProvider var1, ShaderProgram[] var2, CallbackInfo var3) {
      ArrayList var4 = new ArrayList();
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HOHCICRCRCCOIHRHIRCRROIORCCHII()
         .RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x -> var4.addAll(Arrays.asList(var1x)));

      for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 : var4) {
         ShaderProgram var7 = null;

         for (ShaderProgram var9 : CoreShaders.PROGRAMS) {
            if (var9.configId().equals(var6.bridge$location())) {
               var7 = var9;
            }
         }

         if (var7 == null) {
            throw new RuntimeException("Could not find shader program: " + var6.bridge$location());
         }

         ShaderProgramConfig var14 = this.lunar$createShaderProgram(var6);
         ShaderDefines var15 = var14.defines().withOverrides((ShaderDefines)var6.bridge$shaderDefines());

         CompiledShader var10;
         CompiledShader var11;
         try {
            var10 = this.preloadShader$v1_21_2(var1, var14.vertex(), Type.VERTEX, var15);
            var11 = this.preloadShader$v1_21_2(var1, var14.fragment(), Type.FRAGMENT, var15);
         } catch (IOException var13) {
            throw new RuntimeException(var13);
         }

         CompiledShaderProgram var12 = linkProgram$v1_21_2(var7, var14, var10, var11);
         this.compilationCache.programs$v1_21_2.put(var7, Optional.ofNullable(var12));
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 26,
      max = 28
   )
   @Unique
   private ShaderProgramConfig lunar$createShaderProgram(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1
   ) {
      List var2 = var1.bridge$samplers();
      ArrayList var3 = new ArrayList(var2 == null ? 0 : var2.size());
      if (var2 != null) {
         for (String var5 : var2) {
            var3.add(new Sampler(var5));
         }
      }

      List var9 = var1.bridge$uniforms();
      ArrayList var10 = new ArrayList(var9 == null ? 0 : var9.size());
      if (var9 != null) {
         for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var7 : var9) {
            int var8 = var7.IHHOOICCOIRCHRIORCIOCHRIIOOOOR().getCount();
            var10.add(new Uniform(var7.name(), var7.IHHOOICCOIRCHRIORCIOCHRIIOOOOR().asMojangType(), var8, new FloatArrayList(var8)));
         }
      }

      return new ShaderProgramConfig(
         (Identifier)var1.bridge$vertexShader(), (Identifier)var1.bridge$fragmentShader(), var3, var10, (ShaderDefines)var1.bridge$shaderDefines()
      );
   }
}
