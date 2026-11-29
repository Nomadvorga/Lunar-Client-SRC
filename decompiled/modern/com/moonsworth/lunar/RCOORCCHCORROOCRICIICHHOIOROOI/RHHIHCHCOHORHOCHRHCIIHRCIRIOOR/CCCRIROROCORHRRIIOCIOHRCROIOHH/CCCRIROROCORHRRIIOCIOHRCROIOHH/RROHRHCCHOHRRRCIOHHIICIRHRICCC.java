package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vulkan.VulkanDevice;
import com.mojang.renderpearl.backend.vulkan.VulkanGpuBuffer;
import com.mojang.renderpearl.frontend.FrontendCommandEncoder;
import com.mojang.renderpearl.frontend.FrontendGpuDevice;
import com.mojang.renderpearl.frontend.shaders.GlslCompiler;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import java.nio.LongBuffer;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.util.shaderc.Shaderc;
import org.lwjgl.vulkan.KHRPushDescriptor;
import org.lwjgl.vulkan.VK10;
import org.lwjgl.vulkan.VkBufferMemoryBarrier;
import org.lwjgl.vulkan.VkCommandBuffer;
import org.lwjgl.vulkan.VkComputePipelineCreateInfo;
import org.lwjgl.vulkan.VkDescriptorBufferInfo;
import org.lwjgl.vulkan.VkDescriptorSetLayoutBinding;
import org.lwjgl.vulkan.VkDescriptorSetLayoutCreateInfo;
import org.lwjgl.vulkan.VkDevice;
import org.lwjgl.vulkan.VkPipelineLayoutCreateInfo;
import org.lwjgl.vulkan.VkPipelineShaderStageCreateInfo;
import org.lwjgl.vulkan.VkShaderModuleCreateInfo;
import org.lwjgl.vulkan.VkWriteDescriptorSet;
import org.lwjgl.vulkan.VkDescriptorSetLayoutBinding.Buffer;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 39
)
public class RROHRHCCHOHRRRCIOHHIICIRHRICCC
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   public static RROHRHCCHOHRRRCIOHHIICIRHRICCC ORICOIIIICHHOOHHOIHICIHOOIORCI;
   private final AutoCloseable OOHRCIOHCROHHOORHRCOHRCHCHCCIR;
   private int identifier = 1;
   private final Map<Integer, RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR> IRRICRRCHHHRCIHCOIHIHIRCHRRCOC = new HashMap<>();

   public RROHRHCCHOHRRRCIOHHIICIRHRICCC() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.OOHRCIOHCROHHOORHRCOHRCHCHCCIR = ((FrontendGpuDevice)RenderSystem.getDevice$v26_3()).pipelineBuilder.compiler;
      } else {
         this.OOHRCIOHCROHHOORHRCOHRCHCHCCIR = ((VulkanDevice)RenderSystem.getDevice$v26_1().backend).glslCompiler;
      }
   }

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      String var1,
      Map<Integer, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var2
   ) {
      long var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         GlslCompiler var5 = (GlslCompiler)this.OOHRCIOHCROHHOORHRCOHRCHCHCCIR;
         long var6 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5)
            .bridge$acquireCompiler();

         try {
            var3 = Shaderc.shaderc_compile_into_spv(
               var6,
               var1,
               2,
               "",
               "main",
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5)
                  .bridge$createBaseShaderOptions()
            );
         } finally {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var5)
               .bridge$releaseCompiler(var6);
         }
      } else {
         com.mojang.blaze3d.vulkan.glsl.GlslCompiler var43 = (com.mojang.blaze3d.vulkan.glsl.GlslCompiler)this.OOHRCIOHCROHHOORHRCOHRCHCHCCIR;
         var3 = Shaderc.shaderc_compile_into_spv(var43.shaderCompiler, var1, 2, "", "main", var43.shaderOptions);
      }

      if (Shaderc.shaderc_result_get_compilation_status(var3) != 0) {
         String var45 = Shaderc.shaderc_result_get_error_message(var3);
         com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            "Failed to compile shader ", new Object[]{var45}
         );
         Shaderc.shaderc_result_release(var3);
         return -1;
      } else {
         ByteBuffer var44 = Shaderc.shaderc_result_get_bytes(var3);
         if (var44 == null) {
            Shaderc.shaderc_result_release(var3);
            return -1;
         } else {
            VkDevice var46;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               var46 = ((com.mojang.renderpearl.backend.vulkan.VulkanDevice)((FrontendGpuDevice)RenderSystem.getDevice$v26_3()).backend).vkDevice;
            } else {
               var46 = ((VulkanDevice)RenderSystem.getDevice$v26_1().backend).vkDevice;
            }

            try {
               MemoryStack var7 = MemoryStack.stackPush();

               byte var47;
               label335: {
                  int var51;
                  label336: {
                     byte var53;
                     label337: {
                        byte var54;
                        label338: {
                           int var29;
                           try {
                              VkShaderModuleCreateInfo var8 = VkShaderModuleCreateInfo.calloc(var7).sType$Default().pCode(var44);
                              LongBuffer var9 = var7.callocLong(1);
                              if (VK10.vkCreateShaderModule(var46, var8, null, var9) != 0) {
                                 com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                    "Failed to create shader module", new Object[0]
                                 );
                                 var47 = -1;
                                 break label335;
                              }

                              long var10 = var9.get(0);
                              LongBuffer var12 = var7.callocLong(1);
                              Buffer var13 = VkDescriptorSetLayoutBinding.calloc(var2.size(), var7);
                              int var14 = 0;

                              for (Entry var16 : var2.entrySet()) {
                                 var51 = (Integer)var16.getKey();
                                 com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var18 = (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var16.getValue();

                                 byte var19 = switch (var18) {
                                    case UNIFORM_BUFFER -> 6;
                                    case STORAGE_BUFFER -> 7;
                                    default -> throw new IncompatibleClassChangeError();
                                 };
                                 ((VkDescriptorSetLayoutBinding)var13.get(var14)).binding(var51).stageFlags(32).descriptorCount(1).descriptorType(var19);
                                 var14++;
                              }

                              VkDescriptorSetLayoutCreateInfo var48 = VkDescriptorSetLayoutCreateInfo.calloc(var7).sType$Default().flags(1).pBindings(var13);
                              LongBuffer var49 = var7.callocLong(1);
                              if (VK10.vkCreateDescriptorSetLayout(var46, var48, null, var49) != 0) {
                                 com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                    "Failed to create descriptor set layout", new Object[0]
                                 );
                                 VK10.vkDestroyShaderModule(var46, var10, null);
                                 var51 = -1;
                                 break label336;
                              }

                              long var50 = var49.get(0);
                              VkPipelineLayoutCreateInfo var52 = VkPipelineLayoutCreateInfo.calloc(var7).sType$Default().pSetLayouts(var7.longs(var50));
                              LongBuffer var20 = var7.callocLong(1);
                              if (VK10.vkCreatePipelineLayout(var46, var52, null, var20) != 0) {
                                 com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                    "Failed to create pipeline layout", new Object[0]
                                 );
                                 VK10.vkDestroyDescriptorSetLayout(var46, var50, null);
                                 VK10.vkDestroyShaderModule(var46, var10, null);
                                 var53 = -1;
                                 break label337;
                              }

                              long var21 = var20.get(0);
                              VkPipelineShaderStageCreateInfo var23 = VkPipelineShaderStageCreateInfo.calloc(var7)
                                 .sType$Default()
                                 .stage(32)
                                 .module(var10)
                                 .pName(var7.UTF8("main"));
                              org.lwjgl.vulkan.VkComputePipelineCreateInfo.Buffer var24 = VkComputePipelineCreateInfo.calloc(1, var7)
                                 .sType$Default()
                                 .stage(var23)
                                 .layout(var20.get(0));
                              if (VK10.vkCreateComputePipelines(var46, 0L, var24, null, var12) != 0) {
                                 com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
                                    "Failed to create shader pipelines", new Object[0]
                                 );
                                 VK10.vkDestroyPipelineLayout(var46, var21, null);
                                 VK10.vkDestroyDescriptorSetLayout(var46, var50, null);
                                 VK10.vkDestroyShaderModule(var46, var10, null);
                                 var54 = -1;
                                 break label338;
                              }

                              long var25 = var12.get(0);
                              int var27 = this.identifier++;
                              RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var28 = new RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                                 var10, var50, var21, var25, var2
                              );
                              this.IRRICRRCHHHRCIHCOIHIHIRCHRRCOC.put(var27, var28);
                              var29 = var27;
                           } catch (Throwable var41) {
                              if (var7 != null) {
                                 try {
                                    var7.close();
                                 } catch (Throwable var39) {
                                    var41.addSuppressed(var39);
                                 }
                              }

                              throw var41;
                           }

                           if (var7 != null) {
                              var7.close();
                           }

                           return var29;
                        }

                        if (var7 != null) {
                           var7.close();
                        }

                        return var54;
                     }

                     if (var7 != null) {
                        var7.close();
                     }

                     return var53;
                  }

                  if (var7 != null) {
                     var7.close();
                  }

                  return var51;
               }

               if (var7 != null) {
                  var7.close();
               }

               return var47;
            } finally {
               Shaderc.shaderc_result_release(var3);
            }
         }
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      int var1,
      int var2,
      int var3,
      int var4,
      Map<Integer, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var5
   ) {
      RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var6 = this.IRRICRRCHHHRCIHCOIHIHIRCHRRCOC.get(var1);
      VkCommandBuffer var7;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var7 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((FrontendCommandEncoder)RenderSystem.getDevice$v26_3()
                  .createCommandEncoder())
               .backend)
            .bridge$commandBuffer();
      } else {
         var7 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .backend)
            .bridge$commandBuffer();
      }

      MemoryStack var8 = MemoryStack.stackPush();

      try {
         org.lwjgl.vulkan.VkWriteDescriptorSet.Buffer var9 = VkWriteDescriptorSet.calloc(var5.size(), var8);
         int var10 = 0;

         for (Entry var12 : var5.entrySet()) {
            int var13 = (Integer)var12.getKey();
            com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var14 = var6.IICRIHOCHOIORCHCRIRRRCCOHOIIII
               .get(var13);
            long var15;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
               var15 = ((VulkanGpuBuffer)var12.getValue()).vkBuffer;
            } else {
               var15 = ((com.mojang.blaze3d.vulkan.VulkanGpuBuffer)var12.getValue()).vkBuffer;
            }
            byte var17 = switch (var14) {
               case UNIFORM_BUFFER -> 6;
               case STORAGE_BUFFER -> 7;
               default -> throw new IncompatibleClassChangeError();
            };
            ((VkWriteDescriptorSet)var9.get(var10))
               .sType$Default()
               .dstBinding(var13)
               .descriptorCount(1)
               .descriptorType(var17)
               .pBufferInfo(VkDescriptorBufferInfo.calloc(1, var8).buffer(var15).offset(0L).range(-1L));
            var10++;
         }

         KHRPushDescriptor.vkCmdPushDescriptorSetKHR(var7, 1, var6.IICHHIRHCCIOCCHROOICOHOICHICOI, 0, var9);
      } catch (Throwable var19) {
         if (var8 != null) {
            try {
               var8.close();
            } catch (Throwable var18) {
               var19.addSuppressed(var18);
            }
         }

         throw var19;
      }

      if (var8 != null) {
         var8.close();
      }

      VK10.vkCmdBindPipeline(var7, 1, var6.CCIIHIIHIRRHOORCIIROCCRCOIICCH);
      VK10.vkCmdDispatch(var7, var2, var3, var4);
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      VkCommandBuffer var2;
      long var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var2 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((FrontendCommandEncoder)RenderSystem.getDevice$v26_3()
                  .createCommandEncoder())
               .backend)
            .bridge$commandBuffer();
         var3 = ((VulkanGpuBuffer)var1).vkBuffer;
      } else {
         var2 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .backend)
            .bridge$commandBuffer();
         var3 = ((com.mojang.blaze3d.vulkan.VulkanGpuBuffer)var1).vkBuffer;
      }

      MemoryStack var5 = MemoryStack.stackPush();

      try {
         org.lwjgl.vulkan.VkBufferMemoryBarrier.Buffer var6 = VkBufferMemoryBarrier.calloc(1, var5)
            .sType$Default()
            .srcAccessMask(4096)
            .dstAccessMask(32)
            .buffer(var3)
            .srcQueueFamilyIndex(-1)
            .dstQueueFamilyIndex(-1)
            .size(-1L);
         VK10.vkCmdPipelineBarrier(var2, 4096, 2048, 0, null, var6, null);
      } catch (Throwable var9) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   public void ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      VkCommandBuffer var2;
      long var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var2 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((FrontendCommandEncoder)RenderSystem.getDevice$v26_3()
                  .createCommandEncoder())
               .backend)
            .bridge$commandBuffer();
         var3 = ((VulkanGpuBuffer)var1).vkBuffer;
      } else {
         var2 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .backend)
            .bridge$commandBuffer();
         var3 = ((com.mojang.blaze3d.vulkan.VulkanGpuBuffer)var1).vkBuffer;
      }

      MemoryStack var5 = MemoryStack.stackPush();

      try {
         org.lwjgl.vulkan.VkBufferMemoryBarrier.Buffer var6 = VkBufferMemoryBarrier.calloc(1, var5)
            .sType$Default()
            .buffer(var3)
            .srcQueueFamilyIndex(-1)
            .dstQueueFamilyIndex(-1)
            .size(-1L);
         VK10.vkCmdPipelineBarrier(var2, 4, 2048, 0, null, var6, null);
      } catch (Throwable var9) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   public void CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      VkCommandBuffer var2;
      long var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var2 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((FrontendCommandEncoder)RenderSystem.getDevice$v26_3()
                  .createCommandEncoder())
               .backend)
            .bridge$commandBuffer();
         var3 = ((VulkanGpuBuffer)var1).vkBuffer;
      } else {
         var2 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .backend)
            .bridge$commandBuffer();
         var3 = ((com.mojang.blaze3d.vulkan.VulkanGpuBuffer)var1).vkBuffer;
      }

      MemoryStack var5 = MemoryStack.stackPush();

      try {
         org.lwjgl.vulkan.VkBufferMemoryBarrier.Buffer var6 = VkBufferMemoryBarrier.calloc(1, var5)
            .sType$Default()
            .srcAccessMask(64)
            .dstAccessMask(4)
            .buffer(var3)
            .srcQueueFamilyIndex(-1)
            .dstQueueFamilyIndex(-1)
            .size(-1L);
         VK10.vkCmdPipelineBarrier(var2, 2048, 4, 0, null, var6, null);
      } catch (Throwable var9) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   public void CCCRIROROCORHRRIIOCIOHRCROIOHH(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      VkCommandBuffer var2;
      long var3;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var2 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR)((FrontendCommandEncoder)RenderSystem.getDevice$v26_3()
                  .createCommandEncoder())
               .backend)
            .bridge$commandBuffer();
         var3 = ((VulkanGpuBuffer)var1).vkBuffer;
      } else {
         var2 = ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR)RenderSystem.getDevice$v26_1()
               .createCommandEncoder()
               .backend)
            .bridge$commandBuffer();
         var3 = ((com.mojang.blaze3d.vulkan.VulkanGpuBuffer)var1).vkBuffer;
      }

      MemoryStack var5 = MemoryStack.stackPush();

      try {
         org.lwjgl.vulkan.VkBufferMemoryBarrier.Buffer var6 = VkBufferMemoryBarrier.calloc(1, var5)
            .sType$Default()
            .srcAccessMask(64)
            .dstAccessMask(32)
            .buffer(var3)
            .srcQueueFamilyIndex(-1)
            .dstQueueFamilyIndex(-1)
            .size(-1L);
         VK10.vkCmdPipelineBarrier(var2, 2048, 2048, 0, null, var6, null);
      } catch (Throwable var9) {
         if (var5 != null) {
            try {
               var5.close();
            } catch (Throwable var8) {
               var9.addSuppressed(var8);
            }
         }

         throw var9;
      }

      if (var5 != null) {
         var5.close();
      }
   }

   public void close() {
      for (RROHRHCCHOHRRRCIOHHIICIRHRICCC.RHCIRCIHHHIORORHORCHCOIHCRHRHR var2 : this.IRRICRRCHHHRCIHCOIHIHIRCHRRCOC.values()) {
         var2.free();
      }

      this.IRRICRRCHHHRCIHCOIHIHIRCHRRCOC.clear();
   }

   private static record RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
      private final long HIORCOHHICOIOCHRIRHHIRCIRIIRHR;
      private final long CCRHIHHRCRIOCIOICICOOCIRIIIHHC;
      private final long IICHHIRHCCIOCCHROOICOHOICHICOI;
      private final long CCIIHIIHIRRHOORCIIROCCRCOIICCH;
      private final Map<Integer, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> IICRIHOCHOIORCHCRIRRRCCOHOIIII;

      private RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         long var1,
         long var3,
         long var5,
         long var7,
         Map<Integer, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> var9
      ) {
         this.HIORCOHHICOIOCHRIRHHIRCIRIIRHR = var1;
         this.CCRHIHHRCRIOCIOICICOOCIRIIIHHC = var3;
         this.IICHHIRHCCIOCCHROOICOHOICHICOI = var5;
         this.CCIIHIIHIRRHOORCIIROCCRCOIICCH = var7;
         this.IICRIHOCHOIORCHCRIRRRCCOHOIIII = var9;
      }

      void free() {
         VkDevice var1;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            var1 = ((com.mojang.renderpearl.backend.vulkan.VulkanDevice)((FrontendGpuDevice)RenderSystem.getDevice$v26_3()).backend).vkDevice;
         } else {
            var1 = ((VulkanDevice)RenderSystem.getDevice$v26_1().backend).vkDevice;
         }

         VK10.vkDestroyPipeline(var1, this.CCIIHIIHIRRHOORCIIROCCRCOIICCH, null);
         VK10.vkDestroyPipelineLayout(var1, this.IICHHIRHCCIOCCHROOICOHOICHICOI, null);
         VK10.vkDestroyDescriptorSetLayout(var1, this.CCRHIHHRCRIOCIOICICOOCIRIIIHHC, null);
         VK10.vkDestroyShaderModule(var1, this.HIORCOHHICOIOCHRIRHHIRCIRIIRHR, null);
      }

      public long OCRIRROOHHOORRCHOOICRORCOIIRHH() {
         return this.HIORCOHHICOIOCHRIRHHIRCIRIIRHR;
      }

      public long RCCHOCIRIHCOORHIHRCRHCCOHRHROI() {
         return this.CCRHIHHRCRIOCIOICICOOCIRIIIHHC;
      }

      public long RHOCHROCCROIOHICRHHOOICHOHIHHH() {
         return this.IICHHIRHCCIOCCHROOICOHOICHICOI;
      }

      public long ICHOHHRIOHOOHOOIHROCHRICRRCOCC() {
         return this.CCIIHIIHIRRHOORCIIROCCRCOIICCH;
      }

      public Map<Integer, com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR> RHCIRIRIOIIHIRCRHCCIOIHIRHOROH() {
         return this.IICRIHOCHOIORCHCRIRRRCCOHOIIII;
      }
   }
}
