package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.mojang.renderpearl.backend.vulkan.VulkanPhysicalDevice;
import it.unimi.dsi.fastutil.ints.Int2IntArrayMap;
import it.unimi.dsi.fastutil.ints.Int2IntMap;
import it.unimi.dsi.fastutil.ints.Int2IntMaps;
import it.unimi.dsi.fastutil.ints.IntIntImmutablePair;
import it.unimi.dsi.fastutil.ints.IntIntPair;
import java.nio.IntBuffer;
import javax.annotation.Nullable;
import org.lwjgl.system.MemoryStack;
import org.lwjgl.vulkan.VK12;
import org.lwjgl.vulkan.VkPhysicalDevice;
import org.lwjgl.vulkan.VkQueueFamilyProperties;
import org.lwjgl.vulkan.VkQueueFamilyProperties.Buffer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 40
)
@Mixin({VulkanPhysicalDevice.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI
   implements com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI {
   @Shadow
   @Final
   public IntIntPair graphicsQueueFamilyAndIndex;
   @Shadow
   @Final
   @Mutable
   public Int2IntMap queueFamilyCreateInfoMap;
   @Unique
   @Nullable
   private IntIntPair lunar$presentQueueFamilyAndIndex;

   @Inject(
      method = {"<init>(Lorg/lwjgl/vulkan/VkPhysicalDevice;)V"},
      at = {@At("TAIL")}
   )
   private void lunar$reservePresentQueue(VkPhysicalDevice var1, CallbackInfo var2) {
      if (this.graphicsQueueFamilyAndIndex == null) {
         this.lunar$presentQueueFamilyAndIndex = null;
      } else {
         int var3 = this.graphicsQueueFamilyAndIndex.leftInt();
         int var4 = this.queueFamilyCreateInfoMap.get(var3);
         if (lunar$queueCount(var1, var3) > var4) {
            this.lunar$presentQueueFamilyAndIndex = new IntIntImmutablePair(var3, var4);
            Int2IntArrayMap var5 = new Int2IntArrayMap(this.queueFamilyCreateInfoMap);
            var5.put(var3, var4 + 1);
            this.queueFamilyCreateInfoMap = Int2IntMaps.unmodifiable(var5);
         } else {
            this.lunar$presentQueueFamilyAndIndex = null;
         }
      }
   }

   @Unique
   private static int lunar$queueCount(VkPhysicalDevice var0, int var1) {
      MemoryStack var2 = MemoryStack.stackPush();

      int var6;
      label45: {
         byte var5;
         try {
            IntBuffer var3 = var2.callocInt(1);
            VK12.vkGetPhysicalDeviceQueueFamilyProperties(var0, var3, null);
            int var4 = var3.get(0);
            if (var1 >= 0 && var1 < var4) {
               Buffer var9 = VkQueueFamilyProperties.calloc(var4, var2);
               VK12.vkGetPhysicalDeviceQueueFamilyProperties(var0, var3, var9);
               var6 = ((VkQueueFamilyProperties)var9.get(var1)).queueCount();
               break label45;
            }

            var5 = 0;
         } catch (Throwable var8) {
            if (var2 != null) {
               try {
                  var2.close();
               } catch (Throwable var7) {
                  var8.addSuppressed(var7);
               }
            }

            throw var8;
         }

         if (var2 != null) {
            var2.close();
         }

         return var5;
      }

      if (var2 != null) {
         var2.close();
      }

      return var6;
   }

   @Nullable
   @Override
   public IntIntPair lunar$presentQueueFamilyAndIndex() {
      return this.lunar$presentQueueFamilyAndIndex;
   }
}
