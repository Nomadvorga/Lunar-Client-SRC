package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRROROCORRCIRRHIIORHICIRIHICIH;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CICRCCRIICCIIOHIIOHOCRRIHCOCHI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Map.Entry;
import net.minecraft.client.renderer.PostPass;
import net.minecraft.client.renderer.UniformValue;
import net.minecraft.client.renderer.PostChainConfig.Uniform;
import net.minecraft.client.renderer.PostPass.Input;
import net.minecraft.resources.Identifier;
import org.lwjgl.system.MemoryStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29
)
@Mixin({PostPass.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   @Final
   @Shadow
   public List<Uniform> uniforms$v1_21_2;
   @Final
   @Shadow
   public Map<String, GpuBuffer> customUniforms$v1_21_6;
   @Shadow
   @Final
   public Map<String, com.mojang.renderpearl.api.buffers.GpuBuffer> customUniforms$v26_3;
   @Unique
   public Map<String, List<UniformValue>> lunar$blockUniformValuesMap;
   @Unique
   public Map<String, RCOORCCHCORROOCRICIICHHOIOROOI> lunar$uniformData = new HashMap<>();

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30,
      max = 39
   )
   @Inject(
      method = {"<init>(Lcom/mojang/blaze3d/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;Ljava/util/Map;Ljava/util/List;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$constructor(RenderPipeline var1, Identifier var2, Map<String, List<UniformValue>> var3, List<Input> var4, CallbackInfo var5) {
      this.lunar$blockUniformValuesMap = var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   @Inject(
      method = {"<init>(Lcom/mojang/renderpearl/api/pipeline/RenderPipeline;Lnet/minecraft/resources/Identifier;Ljava/util/Map;Ljava/util/List;)V"},
      at = {@At("RETURN")}
   )
   private void lunar$constructor(
      com.mojang.renderpearl.api.pipeline.RenderPipeline var1, Identifier var2, Map<String, List<UniformValue>> var3, List<Input> var4, CallbackInfo var5
   ) {
      this.lunar$blockUniformValuesMap = var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   public void bridge$processPassData(JsonObject var1) {
      this.lunar$uniformData = new HashMap<>();
      JsonElement var2 = var1.get("uniforms");
      if (var2 != null && !var2.isJsonNull()) {
         JsonObject var3 = var2.getAsJsonObject();

         for (Entry var5 : var3.entrySet()) {
            String var6 = (String)var5.getKey();
            List var7 = this.lunar$blockUniformValuesMap.get(var6);
            Iterator var8 = ((JsonElement)var5.getValue()).getAsJsonArray().iterator();
            Std140SizeCalculator var9 = Std140SizeCalculator.newInstance();

            for (UniformValue var11 : var7) {
               JsonElement var12 = ((JsonElement)var8.next()).getAsJsonObject().get("name");
               var11.addSize(var9);

               int var13 = switch (var11.type()) {
                  case INT -> 4;
                  case IVEC3 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? 12 : 16;
                  case FLOAT -> 4;
                  case VEC2 -> 8;
                  case VEC3 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? 12 : 16;
                  case VEC4 -> 16;
                  case MATRIX4X4 -> 64;
                  default -> throw new IncompatibleClassChangeError();
               };
               int var14 = var9.get() - var13;
               if (var12 != null && var12.isJsonPrimitive()) {
                  String var15 = var12.getAsString();
                  this.lunar$uniformData.put(var15, new RCOORCCHCORROOCRICIICHHOIOROOI(var15, var6, var14, var13));
                  if (!com.moonsworth.lunar.client.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CHRCHROHHHIIRHRROCCHIRCRROHRRC) {
                     com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                        "Found uniform %s block %s", new Object[]{var15, var6}
                     );
                  }
               }
            }
         }
      }
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getShaderUniform(
      String var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         RCOORCCHCORROOCRICIICHHOIOROOI var16 = this.lunar$uniformData.get(var1);
         if (var16 == null) {
            return null;
         } else {
            com.mojang.renderpearl.api.buffers.GpuBuffer var18 = this.customUniforms$v26_3.get(var16.ROCCIRHOOHICIHCRICOIIIRCIIRHCI());
            if ((var18.usage() & 8) == 0) {
               List var20 = this.lunar$blockUniformValuesMap.get(var16.ROCCIRHOOHICIHCRICOIIIRCIIRHCI());
               Std140SizeCalculator var22 = new Std140SizeCalculator();

               for (UniformValue var27 : var20) {
                  var27.addSize(var22);
               }

               int var25 = var22.get();
               MemoryStack var28 = MemoryStack.stackPush();

               try {
                  Std140Builder var29 = Std140Builder.onStack(var28, var25);

                  for (UniformValue var31 : var20) {
                     var31.writeTo(var29);
                  }

                  var18 = RenderSystem.getDevice$v26_3().createBuffer(() -> "lunar$access$" + var16.ROCCIRHOOHICIHCRICOIIIRCIIRHCI(), 136, var29.get());
                  this.customUniforms$v26_3.put(var16.ROCCIRHOOHICIHCRICOIIIRCIIRHCI(), var18);
               } catch (Throwable var13) {
                  if (var28 != null) {
                     try {
                        var28.close();
                     } catch (Throwable var12) {
                        var13.addSuppressed(var12);
                     }
                  }

                  throw var13;
               }

               if (var28 != null) {
                  var28.close();
               }
            }

            GpuBufferSlice var21 = var18.slice((long)var16.offset(), (long)var16.size());
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
               var2 -> {
                  MemoryStack var3x = MemoryStack.stackPush();

                  try {
                     Std140Builder var4x = Std140Builder.onStack(var3x, var16.size());
                     switch (var2.length) {
                        case 1:
                           var4x.putFloat(var2[0]);
                           break;
                        case 2:
                           var4x.putVec2(var2[0], var2[1]);
                           break;
                        case 3:
                           var4x.putVec3(var2[0], var2[1], var2[2]);
                           break;
                        case 4:
                           var4x.putVec4(var2[0], var2[1], var2[2], var2[3]);
                           break;
                        default:
                           float[] var5x = var2;
                           int var6 = var2.length;

                           for (int var7x = 0; var7x < var6; var7x++) {
                              Float var8x = var5x[var7x];
                              var4x.putFloat(var8x);
                           }
                     }

                     RenderSystem.getDevice$v26_3().createCommandEncoder().writeToBuffer(var21, var4x.get());
                  } catch (Throwable var10x) {
                     if (var3x != null) {
                        try {
                           var3x.close();
                        } catch (Throwable var9) {
                           var10x.addSuppressed(var9);
                        }
                     }

                     throw var10x;
                  }

                  if (var3x != null) {
                     var3x.close();
                  }
               }
            );
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         RCOORCCHCORROOCRICIICHHOIOROOI var15 = this.lunar$uniformData.get(var1);
         if (var15 == null) {
            return null;
         } else {
            GpuBuffer var17 = this.customUniforms$v1_21_6.get(var15.ROCCIRHOOHICIHCRICOIIIRCIIRHCI());
            if ((var17.usage$v1_21_6 & 8) == 0) {
               List var4 = this.lunar$blockUniformValuesMap.get(var15.ROCCIRHOOHICIHCRICOIIIRCIIRHCI());
               Std140SizeCalculator var5 = new Std140SizeCalculator();

               for (UniformValue var7 : var4) {
                  var7.addSize(var5);
               }

               int var23 = var5.get();
               MemoryStack var26 = MemoryStack.stackPush();

               try {
                  Std140Builder var8 = Std140Builder.onStack(var26, var23);

                  for (UniformValue var10 : var4) {
                     var10.writeTo(var8);
                  }

                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                     var17 = RenderSystem.getDevice$v26_1().createBuffer(() -> "lunar$access$" + var15.ROCCIRHOOHICIHCRICOIIIRCIIRHCI(), 136, var8.get());
                  } else {
                     var17 = RenderSystem.getDevice$v1_21_5()
                        .createBuffer$v1_21_6(() -> "lunar$access$" + var15.ROCCIRHOOHICIHCRICOIIIRCIIRHCI(), 136, var8.get());
                  }

                  this.customUniforms$v1_21_6.put(var15.ROCCIRHOOHICIHCRICOIIIRCIIRHCI(), var17);
               } catch (Throwable var14) {
                  if (var26 != null) {
                     try {
                        var26.close();
                     } catch (Throwable var11) {
                        var14.addSuppressed(var11);
                     }
                  }

                  throw var14;
               }

               if (var26 != null) {
                  var26.close();
               }
            }

            com.mojang.blaze3d.buffers.GpuBufferSlice var19;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
               var19 = var17.slice$v1_21_11((long)var15.offset(), (long)var15.size());
            } else {
               var19 = var17.slice$v1_21_6(var15.offset(), var15.size());
            }

            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
               var2 -> {
                  MemoryStack var3x = MemoryStack.stackPush();

                  try {
                     Std140Builder var4x = Std140Builder.onStack(var3x, var15.size());
                     switch (var2.length) {
                        case 1:
                           var4x.putFloat(var2[0]);
                           break;
                        case 2:
                           var4x.putVec2(var2[0], var2[1]);
                           break;
                        case 3:
                           var4x.putVec3(var2[0], var2[1], var2[2]);
                           break;
                        case 4:
                           var4x.putVec4(var2[0], var2[1], var2[2], var2[3]);
                           break;
                        default:
                           float[] var5x = var2;
                           int var6 = var2.length;

                           for (int var7x = 0; var7x < var6; var7x++) {
                              Float var8x = var5x[var7x];
                              var4x.putFloat(var8x);
                           }
                     }

                     if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                        RenderSystem.getDevice$v26_1().createCommandEncoder().writeToBuffer(var19, var4x.get());
                     } else {
                        RenderSystem.getDevice$v1_21_5().createCommandEncoder().writeToBuffer$v1_21_6(var19, var4x.get());
                     }
                  } catch (Throwable var10x) {
                     if (var3x != null) {
                        try {
                           var3x.close();
                        } catch (Throwable var9) {
                           var10x.addSuppressed(var9);
                        }
                     }

                     throw var10x;
                  }

                  if (var3x != null) {
                     var3x.close();
                  }
               }
            );
         }
      } else {
         for (Uniform var3 : this.uniforms$v1_21_2) {
            if (var3.name.equals(var1)) {
               return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
                  var1x -> {
                     ArrayList var2 = new ArrayList(var1x.length);

                     for (float var6 : var1x) {
                        var2.add(var6);
                     }

                     ((CICRCCRIICCIIOHIIOHOCRRIHCOCHI)var3).bridge$setValues$v1_21_5(Optional.of(var2));
                  }
               );
            }
         }

         return null;
      }
   }
}
