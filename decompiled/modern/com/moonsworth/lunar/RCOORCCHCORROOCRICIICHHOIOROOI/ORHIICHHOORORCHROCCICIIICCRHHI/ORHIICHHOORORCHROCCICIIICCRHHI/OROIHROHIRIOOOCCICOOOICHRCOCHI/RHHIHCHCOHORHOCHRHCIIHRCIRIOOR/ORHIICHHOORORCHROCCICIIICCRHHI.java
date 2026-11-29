package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.mojang.blaze3d.GraphicsWorkarounds;
import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.opengl.GlDevice;
import com.mojang.blaze3d.systems.GpuDevice_v1_21_5;
import com.mojang.blaze3d.systems.GpuDevice_v26_1;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CRHHIICHIHHRROHRRHCORCOHRCHCIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import java.nio.ByteBuffer;
import net.minecraft.client.Minecraft;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GLCapabilities;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 38
)
@RCOORCCHCORROOCRICIICHHOIOROOI(
   present = {"sodium"}
)
@Mixin({VertexFormat.class})
public class ORHIICHHOORORCHROCCICIIICCRHHI {
   @Unique
   private static Boolean lunar$fastBufferUploadsSupported;

   @Inject(
      method = {"uploadImmediateVertexBuffer$v1_21_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$uploadImmediateVertexBuffer$v1_21_6(ByteBuffer var1, CallbackInfoReturnable<GpuBuffer> var2) {
      if (lunar$getFastBufferUploads$v1_21_6()) {
         var2.setReturnValue(CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var1));
      }
   }

   @Inject(
      method = {"uploadImmediateIndexBuffer$v1_21_5"},
      at = {@At("HEAD")},
      cancellable = true
   )
   private void lunar$uploadImmediateIndexBuffer$v1_21_6(ByteBuffer var1, CallbackInfoReturnable<GpuBuffer> var2) {
      if (lunar$getFastBufferUploads$v1_21_6()) {
         var2.setReturnValue(CIHOHRHCCIIHROIICOIICCHCHRHHOH.CIICOCHROOOORCCICIOIOHIOCCROHR(var1));
      }
   }

   @Unique
   private static boolean lunar$getFastBufferUploads$v1_21_6() {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH();
      if (var0 == null) {
         return false;
      } else {
         CRHHIICHIHHRROHRRHCORCOHRCHCIO var1 = var0.ROCCICOIOROCHIRHCCHOIRIIHOHOOI();
         if (var1 != null && (Boolean)var1.CCCIIOORRCHHIHRHCOHICHIHOIHRRH().RICRORRHHCOOOCCHCHIOOIHCRIHRIC().get()) {
            if (lunar$fastBufferUploadsSupported == null) {
               lunar$fastBufferUploadsSupported = lunar$checkFastBufferUploadsSupport$v1_21_6();
            }

            return lunar$fastBufferUploadsSupported;
         } else {
            return false;
         }
      }
   }

   @Unique
   private static boolean lunar$checkFastBufferUploadsSupport$v1_21_6() {
      if (!(
         Minecraft.getInstance() instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI
      )) {
         return false;
      } else {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            GpuDevice_v26_1 var0 = RenderSystem.getDevice$v26_1();
            if (!(var0.backend instanceof GlDevice) || GraphicsWorkarounds.get$v26_1(var0).alwaysCreateFreshImmediateBuffer()) {
               return false;
            }
         } else {
            GpuDevice_v1_21_5 var1 = RenderSystem.getDevice$v1_21_5();
            if (!(var1 instanceof GlDevice)) {
               return false;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 31
               && OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 32
               && VertexFormat.USE_STAGING_BUFFER_WORKAROUND$v1_21_7) {
               return false;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 32 && GraphicsWorkarounds.get$v1_21_8(var1).alwaysCreateFreshImmediateBuffer()) {
               return false;
            }
         }

         GLCapabilities var2 = GL.getCapabilities();
         return var2.OpenGL44 || var2.GL_ARB_buffer_storage;
      }
   }
}
