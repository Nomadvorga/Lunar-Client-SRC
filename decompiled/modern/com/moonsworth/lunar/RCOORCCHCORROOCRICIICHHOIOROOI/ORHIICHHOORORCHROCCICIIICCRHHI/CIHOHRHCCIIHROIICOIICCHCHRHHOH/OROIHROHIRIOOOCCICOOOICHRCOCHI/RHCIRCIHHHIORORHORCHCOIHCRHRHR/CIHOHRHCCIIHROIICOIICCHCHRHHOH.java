package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.buffers.GpuBuffer.MappedView;
import com.mojang.blaze3d.systems.RenderSystem;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import lombok.Generated;
import net.minecraft.client.Minecraft;
import org.lwjgl.system.MemoryUtil;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 30,
   max = 38
)
public final class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   private static final RHCIRCIHHHIORORHORCHCOIHCRHRHR RRRCRICCIIIICICCIRCCCIHORRCHOH = new RHCIRCIHHHIORORHORCHCOIHCRHRHR("Immediate vertex buffer", 32);
   private static final RHCIRCIHHHIORORHORCHCOIHCRHRHR OCHRIIHHIOIHHHOROHRCOHCCOROHOI = new RHCIRCIHHHIORORHORCHCOIHCRHRHR("Immediate index buffer", 64);

   public static GpuBuffer ORIRROORIIOOHHOHRIHCCRRHIORIOI(ByteBuffer var0) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(RRRCRICCIIIICICCIRCCCIHORRCHOH, var0);
   }

   public static GpuBuffer CIICOCHROOOORCCICIOIOHIOCCROHR(ByteBuffer var0) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHRIIHHIOIHHHOROHRCOHCCOROHOI, var0);
   }

   public static void RRCCROIRHCOICCOCCHOIHHOOHHCRCO(long var0) {
      RRRCRICCIIIICICCIRCCCIHORRCHOH.RRCCROIRHCOICCOCCHOIHHOOHHCRCO(var0);
      OCHRIIHHIOIHHHOROHRCOHCCOROHOI.RRCCROIRHCOICCOCCHOIHHOOHHCRCO(var0);
   }

   public static void CIICOCHROOOORCCICIOIOHIOCCROHR(long var0, long var2) {
      RRRCRICCIIIICICCIRCCCIHORRCHOH.CIICOCHROOOORCCICIOIOHIOCCROHR(var0, var2);
      OCHRIIHHIOIHHHOROHRCOHCCOROHOI.CIICOCHROOOORCCICIOIOHIOCCROHR(var0, var2);
   }

   public static void close() {
      RRRCRICCIIIICICCIRCCCIHORRCHOH.close();
      OCHRIIHHIOIHHHOROHRCOHCCOROHOI.close();
   }

   private static GpuBuffer RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHCIRCIHHHIORORHORCHCOIHCRHRHR var0, ByteBuffer var1) {
      long var2 = ((ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()).lunar$getCurrentFrameIndex();
      GpuBuffer var4 = var0.IHCOHCICCORIIRCIRIORIICICHOIRC(var1.remaining(), var2);
      if (var1.hasRemaining()) {
         MappedView var5 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var4, var1.remaining());

         try {
            MemoryUtil.memCopy(var1, var5.data());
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

      return var4;
   }

   private static MappedView RHCIRCIHHHIORORHORCHCOIHCRHRHR(GpuBuffer var0, int var1) {
      GpuBufferSlice var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35 ? var0.slice$v1_21_11(0L, (long)var1) : var0.slice$v1_21_6(0, var1);
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
         ? RenderSystem.getDevice$v26_1().createCommandEncoder().mapBuffer$v26_1(var2, false, true)
         : RenderSystem.getDevice$v1_21_5().createCommandEncoder().mapBuffer$v1_21_6(var2, false, true);
   }

   @Generated
   private CIHOHRHCCIIHROIICOIICCHCHRHHOH() {
      throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
   }
}
