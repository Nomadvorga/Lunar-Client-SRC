package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.buffers.Std140Builder;
import com.mojang.blaze3d.buffers.Std140SizeCalculator;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.pipeline.RenderPipeline.UniformDescription;
import com.mojang.blaze3d.shaders.UniformType;
import com.mojang.blaze3d.systems.RenderPass_v1_21_5;
import com.mojang.blaze3d.systems.RenderPass_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.textures.GpuTexture;
import com.mojang.renderpearl.api.buffers.GpuBuffer;
import com.mojang.renderpearl.api.buffers.GpuBufferSlice;
import com.mojang.renderpearl.api.commands.RenderPass;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.minecraft.client.renderer.UniformValue;
import net.minecraft.client.renderer.UniformValue.FloatUniform;
import net.minecraft.client.renderer.UniformValue.IVec3Uniform;
import net.minecraft.client.renderer.UniformValue.IntUniform;
import net.minecraft.client.renderer.UniformValue.Matrix4x4Uniform;
import net.minecraft.client.renderer.UniformValue.Vec2Uniform;
import net.minecraft.client.renderer.UniformValue.Vec3Uniform;
import net.minecraft.client.renderer.UniformValue.Vec4Uniform;
import org.joml.Matrix4f;
import org.joml.Vector2f;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector4f;
import org.lwjgl.system.MemoryStack;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 29
)
public class HORHHICRICRIRORRRICCCOOHOHHIHI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR {
   private final Map<String, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH> RIRIHIIHHOORRHIROHRCHHHIIOCCOR = new HashMap<>();
   private final String CRCOOHHORRICCHRCRCOHHCRICRHICH;
   private final Map<String, HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> ORRIRICIHCCICCOCHRHOCIIOCROROO = new HashMap<>();
   private final Map<String, HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> RCICOCORHCCIHRRIICOHOIHCCIRCRR = new HashMap<>();
   private final Map<String, com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI> CIIOOORHRHHICCORCIHHHCOHRCOIIO = new HashMap<>();
   private AutoCloseable HROHICOOHCHCCCOCOICIRCIRCRIHIO;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 39
   )
   public HORHHICRICRIRORRRICCCOOHOHHIHI(String var1, RenderPipeline var2) {
      this.CRCOOHHORRICCHRCRCOHHCRICRHICH = var1;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         List var3 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
            .bridge$getLunarUniforms();
         if (var3 != null) {
            this.RHCOIROOROIIIORIOOIRRRRRHCIIHH(var3);
         }
      } else {
         for (UniformDescription var4 : var2.uniforms$v1_21_5) {
            Object var5;
            if (var4.type == UniformType.MATRIX4X4$v1_21_5) {
               var5 = new HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI();
            } else if (var4.type.isIntStorage$v1_21_5()) {
               var5 = new HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI();
            } else {
               var5 = new HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();
            }

            this.ORRIRICIHCCICCOCHRHOCIIOCROROO.put(var4.name, (HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5);
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public HORHHICRICRIRORRRICCCOOHOHHIHI(String var1, com.mojang.renderpearl.api.pipeline.RenderPipeline var2) {
      this.CRCOOHHORRICCHRCRCOHHCRICRHICH = var1;
      List var3 = ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var2)
         .bridge$getLunarUniforms();
      if (var3 != null) {
         this.RHCOIROOROIIIORIOOIRRRRRHCIIHH(var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   private void RHCOIROOROIIIORIOOIRRRRRHCIIHH(
      List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI> var1
   ) {
      if (!var1.isEmpty()) {
         ArrayList var2 = new ArrayList();

         for (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var4 : var1) {
            Object var5 = switch (var4.IHHOOICCOIRCHRIORCIOCHRIIOOOOR()) {
               case INT -> new IntUniform(0);
               case FLOAT -> new FloatUniform(0.0F);
               case VEC2 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? new Vec2Uniform(new Vector2f()) : new Vec2Uniform(new Vector2f());
               case VEC3 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? new Vec3Uniform(new Vector3f()) : new Vec3Uniform(new Vector3f());
               case VEC4 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? new Vec4Uniform(new Vector4f()) : new Vec4Uniform(new Vector4f());
               case IVEC3 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? new IVec3Uniform(new Vector3i()) : new IVec3Uniform(new Vector3i());
               case MATRIX4X4 -> new Matrix4x4Uniform(new Matrix4f());
               default -> throw new RuntimeException("Uniform type " + var4.IHHOOICCOIRCHRIORCIOCHRIIOOOOR() + " is not implemented in MC!");
            };
            var2.add(var5);
         }

         Std140SizeCalculator var13 = new Std140SizeCalculator();

         for (UniformValue var17 : var2) {
            var17.addSize(var13);
         }

         int var16 = var13.get();
         MemoryStack var18 = MemoryStack.stackPush();

         try {
            Std140Builder var6 = Std140Builder.onStack(var18, var16);

            for (UniformValue var8 : var2) {
               var8.writeTo(var6);
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               this.HROHICOOHCHCCCOCOICIRCIRCRIHIO = RenderSystem.getDevice$v26_3()
                  .createBuffer(() -> this.CRCOOHHORRICCHRCRCOHHCRICRHICH + " / LunarUniforms", 136, var6.get());
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               this.HROHICOOHCHCCCOCOICIRCIRCRIHIO = RenderSystem.getDevice$v26_1()
                  .createBuffer(() -> this.CRCOOHHORRICCHRCRCOHHCRICRHICH + " / LunarUniforms", 136, var6.get());
            } else {
               this.HROHICOOHCHCCCOCOICIRCIRCRIHIO = RenderSystem.getDevice$v1_21_5()
                  .createBuffer$v1_21_6(() -> this.CRCOOHHORRICCHRCRCOHHCRICRHICH + " / LunarUniforms", 136, var6.get());
            }
         } catch (Throwable var12) {
            if (var18 != null) {
               try {
                  var18.close();
               } catch (Throwable var11) {
                  var12.addSuppressed(var11);
               }
            }

            throw var12;
         }

         if (var18 != null) {
            var18.close();
         }

         var13 = Std140SizeCalculator.newInstance();

         for (int var19 = 0; var19 < var2.size(); var19++) {
            UniformValue var20 = (UniformValue)var2.get(var19);
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI var21 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI)var1.get(
               var19
            );
            String var22 = var21.name();
            var20.addSize(var13);

            int var9 = switch (var20.type()) {
               case INT -> 4;
               case IVEC3 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? 12 : 16;
               case FLOAT -> 4;
               case VEC2 -> 8;
               case VEC3 -> OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? 12 : 16;
               case VEC4 -> 16;
               case MATRIX4X4 -> 64;
               default -> throw new IncompatibleClassChangeError();
            };
            int var10 = var13.get() - var9;
            this.CIIOOORHRHHICCORCIHHHCOHRCOIIO
               .put(
                  var22,
                  new com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI(
                     var22, "LunarUniforms", var10, var9
                  )
               );
         }
      }
   }

   public void bridge$bindSampler(
      String var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var2
   ) {
      this.RIRIHIIHHOORRHIROHRCHHHIIOCCOR.put(var1, var2);
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI bridge$getShaderUniform(
      String var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 30) {
         HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = this.ORRIRICIHCCICCOCHRHOCIIOCROROO.get(var1);
         if (var6 == null) {
            throw new RuntimeException("Unable to find shader uniform '" + var1 + "' for shader " + var1);
         } else {
            this.RCICOCORHCCIHRRIICOHOIHCCIRCRR.put(var1, var6);
            return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
               var6::set
            );
         }
      } else if (this.HROHICOOHCHCCCOCOICIRCIRCRIHIO == null) {
         throw new RuntimeException(
            "Tried getting shader uniform '" + var1 + "' for " + this.CRCOOHHORRICCHRCRCOHHCRICRHICH + ", but the lunar buffer has not been created!"
         );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GpuBuffer var5 = (GpuBuffer)this.HROHICOOHCHCCCOCOICIRCIRCRIHIO;
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI var7 = this.CIIOOORHRHHICCORCIHHHCOHRCOIIO
            .get(var1);
         GpuBufferSlice var8 = var5.slice((long)var7.offset(), (long)var7.size());
         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
            var2x -> {
               MemoryStack var3x = MemoryStack.stackPush();

               try {
                  Std140Builder var4x = Std140Builder.onStack(var3x, var7.size());
                  float[] var5x = var2x;
                  int var6x = var2x.length;

                  for (int var7x = 0; var7x < var6x; var7x++) {
                     Float var8x = var5x[var7x];
                     var4x.putFloat(var8x);
                  }

                  RenderSystem.getDevice$v26_3().createCommandEncoder().writeToBuffer(var8, var4x.get());
               } catch (Throwable var10) {
                  if (var3x != null) {
                     try {
                        var3x.close();
                     } catch (Throwable var9) {
                        var10.addSuppressed(var9);
                     }
                  }

                  throw var10;
               }

               if (var3x != null) {
                  var3x.close();
               }
            }
         );
      } else {
         com.mojang.blaze3d.buffers.GpuBuffer var2 = (com.mojang.blaze3d.buffers.GpuBuffer)this.HROHICOOHCHCCCOCOICIRCIRCRIHIO;
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CRROROCORRCIRRHIIORHICIRIHICIH.CRROROCORRCIRRHIIORHICIRIHICIH.RCOORCCHCORROOCRICIICHHOIOROOI var3 = this.CIIOOORHRHHICCORCIHHHCOHRCOIIO
            .get(var1);
         com.mojang.blaze3d.buffers.GpuBufferSlice var4;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
            var4 = var2.slice$v1_21_11((long)var3.offset(), (long)var3.size());
         } else {
            var4 = var2.slice$v1_21_6(var3.offset(), var3.size());
         }

         return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RORCHCRHRCIRHCHROIRCOCCICRHOIR.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI(
            var2x -> {
               MemoryStack var3x = MemoryStack.stackPush();

               try {
                  Std140Builder var4x = Std140Builder.onStack(var3x, var3.size());

                  for (float var8x : var2x) {
                     var4x.putFloat(var8x);
                  }

                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
                     RenderSystem.getDevice$v26_1().createCommandEncoder().writeToBuffer(var4, var4x.get());
                  } else {
                     RenderSystem.getDevice$v1_21_5().createCommandEncoder().writeToBuffer$v1_21_6(var4, var4x.get());
                  }
               } catch (Throwable var10) {
                  if (var3x != null) {
                     try {
                        var3x.close();
                     } catch (Throwable var9) {
                        var10.addSuppressed(var9);
                     }
                  }

                  throw var10;
               }

               if (var3x != null) {
                  var3x.close();
               }
            }
         );
      }
   }

   public void bridge$close() {
      if (this.HROHICOOHCHCCCOCOICIRCIRCRIHIO != null) {
         boolean var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var1 = ((GpuBuffer)this.HROHICOOHCHCCCOCOICIRCIRCRIHIO).isClosed();
         } else {
            var1 = ((com.mojang.blaze3d.buffers.GpuBuffer)this.HROHICOOHCHCCCOCOICIRCIRCRIHIO).isClosed$v1_21_5();
         }

         if (!var1) {
            try {
               this.HROHICOOHCHCCCOCOICIRCIRCRIHIO.close();
            } catch (Exception var3) {
            }
         }

         this.HROHICOOHCHCCCOCOICIRCIRCRIHIO = null;
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRHHIICHIHHRROHRRHCORCOHRCHCIO var1
   ) {
      if (!this.RIRIHIIHHOORRHIROHRCHHHIIOCCOR.isEmpty()) {
         for (Entry var3 : this.RIRIHIIHHOORRHIROHRCHHHIIOCCOR.entrySet()) {
            String var4 = (String)var3.getKey();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH var5 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH)var3.getValue();
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               IROORICIORORHHCIRCHOCRHIOOCHHR var6 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var5;
               ((RenderPass)var1).setUniform(var4, (GpuTextureView)var6.lunar$getTextureView(), (GpuSampler)var6.lunar$getSampler());
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
               IROORICIORORHHCIRCHOCRHIOOCHHR var8 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var5;
               ((RenderPass_v26_1)var1)
                  .bindTexture(
                     var4,
                     (com.mojang.blaze3d.textures.GpuTextureView)var8.lunar$getTextureView(),
                     (com.mojang.blaze3d.textures.GpuSampler)var8.lunar$getSampler()
                  );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 35) {
               IROORICIORORHHCIRCHOCRHIOOCHHR var9 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var5;
               ((RenderPass_v1_21_5)var1)
                  .bindTexture$v1_21_11(
                     var4,
                     (com.mojang.blaze3d.textures.GpuTextureView)var9.lunar$getTextureView(),
                     (com.mojang.blaze3d.textures.GpuSampler)var9.lunar$getSampler()
                  );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               ((RenderPass_v1_21_5)var1)
                  .bindSampler$v1_21_6(var4, (com.mojang.blaze3d.textures.GpuTextureView)((IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var5).lunar$getTextureView());
            } else {
               ((RenderPass_v1_21_5)var1).bindSampler$v1_21_5(var4, (GpuTexture)((IHCOHCICCORIIRCIRIORIICICHOIRC)var5).lunar$getTexture());
            }
         }

         this.RIRIHIIHHOORRHIROHRCHHHIIOCCOR.clear();
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (this.HROHICOOHCHCCCOCOICIRCIRCRIHIO != null) {
            ((RenderPass)var1).setUniform("LunarUniforms", (GpuBuffer)this.HROHICOOHCHCCCOCOICIRCIRCRIHIO);
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         if (this.HROHICOOHCHCCCOCOICIRCIRCRIHIO != null) {
            ((RenderPass_v26_1)var1).setUniform("LunarUniforms", (com.mojang.blaze3d.buffers.GpuBuffer)this.HROHICOOHCHCCCOCOICIRCIRCRIHIO);
         }
      } else {
         RenderPass_v1_21_5 var7 = (RenderPass_v1_21_5)var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
            if (this.HROHICOOHCHCCCOCOICIRCIRCRIHIO != null) {
               var7.setUniform$v1_21_6("LunarUniforms", (com.mojang.blaze3d.buffers.GpuBuffer)this.HROHICOOHCHCCCOCOICIRCIRCRIHIO);
            }
         } else {
            this.RCICOCORHCCIHRRIICOHOIHCCIRCRR.forEach((var1x, var2) -> var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1x, var7));
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({29})
   private interface RHCIRCIHHHIORORHORCHCOIHCRHRHR {
      void set(float... var1);

      @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({29})
      void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, RenderPass_v1_21_5 var2);

      public static class ORHIICHHOORORCHROCCICIIICCRHHI implements HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
         private boolean IOCICCHROHIHIOHCCORICOCOOORROO = false;
         public Matrix4f OCHCCRCROIHHHRRHCOIRHCHCICCCCC = new Matrix4f();

         @Override
         public void set(float... var1) {
            if (var1.length == 16) {
               this.OCHCCRCROIHHHRRHCOIRHCHCICCCCC.set(var1);
               this.IOCICCHROHIHIOHCCORICOCOOORROO = true;
            }
         }

         @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({29})
         @Override
         public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, RenderPass_v1_21_5 var2) {
            if (this.IOCICCHROHIHIOHCCORICOCOOORROO) {
               var2.setUniform$v1_21_5(var1, this.OCHCCRCROIHHHRRHCOIRHCHCICCCCC);
            }
         }
      }

      public static class OROIHROHIRIOOOCCICOOOICHRCOCHI implements HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
         private boolean IOCICCHROHIHIOHCCORICOCOOORROO = false;
         public int[] values = new int[]{0};

         @Override
         public void set(float... var1) {
            if (this.values.length != var1.length) {
               this.values = new int[var1.length];
            }

            for (int var2 = 0; var2 < var1.length; var2++) {
               this.values[var2] = (int)var1[var2];
            }

            this.IOCICCHROHIHIOHCCORICOCOOORROO = true;
         }

         @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({29})
         @Override
         public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, RenderPass_v1_21_5 var2) {
            if (this.IOCICCHROHIHIOHCCORICOCOOORROO) {
               var2.setUniform$v1_21_5(var1, this.values);
            }
         }
      }

      public static class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
         private boolean IOCICCHROHIHIOHCCORICOCOOORROO = false;
         public float[] values = new float[]{0.0F};

         @Override
         public void set(float... var1) {
            this.values = var1;
            this.IOCICCHROHIHIOHCCORICOCOOORROO = true;
         }

         @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({29})
         @Override
         public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, RenderPass_v1_21_5 var2) {
            if (this.IOCICCHROHIHIOHCCORICOCOOORROO) {
               var2.setUniform$v1_21_5(var1, this.values);
            }
         }
      }
   }
}
