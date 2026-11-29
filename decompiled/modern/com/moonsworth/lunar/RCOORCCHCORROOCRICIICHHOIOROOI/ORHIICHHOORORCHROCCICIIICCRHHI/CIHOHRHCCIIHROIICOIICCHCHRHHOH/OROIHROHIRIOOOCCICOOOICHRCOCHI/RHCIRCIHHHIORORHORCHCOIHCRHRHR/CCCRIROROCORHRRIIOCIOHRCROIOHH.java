package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.mojang.blaze3d.buffers.GpuBuffer;
import com.mojang.blaze3d.buffers.GpuBufferSlice;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.device.DeviceFeatures;
import com.mojang.renderpearl.backend.opengl.GlBuffer;
import com.mojang.renderpearl.backend.opengl.GlDevice;
import com.mojang.renderpearl.frontend.FrontendGpuDevice;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.nio.ByteBuffer;
import org.lwjgl.opengl.GL;
import org.lwjgl.opengl.GL15C;
import org.lwjgl.opengl.GL43C;
import org.lwjgl.opengl.GLCapabilities;
import org.lwjgl.system.MemoryUtil;
import org.lwjgl.system.Pointer;

public final class CCCRIROROCORHRRIIOCIOHRCROIOHH {
   private static final int RCHCOCCROOIRIIIHRIHIROHRCIRCHO = 20;
   private static CCCRIROROCORHRRIIOCIOHRCROIOHH ICCIORHIOICROHICHHCOIIOHORHRRI;
   private Boolean OCOICCIIHIRRCCRIROOIOIIORRICRR;
   private com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.ORHIICHHOORORCHROCCICIIICCRHHI RCOHOOIOOOHRCCROCOOCIOICCOIRHO;
   private com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR CIIOCHIHRHOIICRHCICRHRCIIRROIO;

   public boolean isEnabled() {
      return (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .ROCCICOIOROCHIRHCCHOIRIIHOHOOI()
            .CCCIIOORRCHHIHRHCOHICHIHOIHRRH()
            .RHRCOOHORRRCCCCIHHOIIIRIROOOCO()
            .get()
         && com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.INDIRECT_MULTI_DRAW
            .isEnabled()
         && this.isSupported();
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCOORCCHCORROOCRICIICHHOIOROOI var1, int var2, long var3, int var5, long var6, int var8, long var9) {
      this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var5, var3, var6, var8, var9);
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var11 = this.OOIICRCHORHRHHOOOOIICCHCCOHOOC()
         .HOHCHRORRICORRIIROCCROHCCCHCOI();
      if (var11 != this.CIIOCHIHRHOIICRHCICRHRCIIRROIO) {
         GL15C.glBindBuffer(36671, RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(var11));
         this.CIIOCHIHRHOIICRHCICRHRCIIRROIO = var11;
      }

      GL43C.glMultiDrawElementsIndirect(var2, var5, var1.offset, var1.count, 0);
   }

   public void ORHOROOHRHIRIOIIRIHRIRHOCRHOHR() {
      if (this.CIIOCHIHRHOIICRHCICRHRCIIRROIO != null) {
         GL15C.glBindBuffer(36671, 0);
         this.CIIOCHIHRHOIICRHCICRHRCIIRROIO = null;
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCOORCCHCORROOCRICIICHHOIOROOI var1, int var2, long var3, long var5, int var7, long var8) {
      int var10 = IROICCOIROCIRHRROCCRHHOIOROIIO(var2);
      if (var1.offset < 0L || var1.ORORCROOHHCHOCOOCRHIROHHHCIIII != var10) {
         this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
         int var11 = Math.multiplyExact(var7, 20);
         ByteBuffer var12 = com.moonsworth.lunar.client.util.RORCHCRHRCIRHCHROIRCOCCICRHOIR.CRRCORCHIOCRROCCCHRORCOORCCRCI.OIICICCCCCORIIRORROIRROICIIIOR(var11)
            .limit(var11);
         long var13 = MemoryUtil.memAddress(var12);

         for (int var15 = 0; var15 < var7; var15++) {
            long var16 = var13 + (long)var15 * 20L;
            long var18 = MemoryUtil.memGetAddress(var5 + (long)var15 * (long)Pointer.POINTER_SIZE);
            MemoryUtil.memPutInt(var16, MemoryUtil.memGetInt(var3 + (long)var15 * 4L));
            MemoryUtil.memPutInt(var16 + 4L, 1);
            MemoryUtil.memPutInt(var16 + 8L, (int)(var18 / (long)var10));
            MemoryUtil.memPutInt(var16 + 12L, MemoryUtil.memGetInt(var8 + (long)var15 * 4L));
            MemoryUtil.memPutInt(var16 + 16L, 0);
         }

         var1.offset = this.OOIICRCHORHRHHOOOOIICCHCCOHOOC().ORHIICHHOORORCHROCCICIIICCRHHI(var12);
         var1.count = var7;
         var1.ORORCROOHHCHOCOOCRHIROHHHCIIII = var10;
      }
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      if (var1.offset >= 0L) {
         this.OOIICRCHORHRHHOOOOIICCHCCOHOOC().free(var1.offset);
         var1.offset = -1L;
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI({39})
   public GpuBufferSlice OROIHROHIRIOOOCCICOOOICHRCOCHI(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      GpuBuffer var2 = (GpuBuffer)this.OOIICRCHORHRHHOOOOIICCHCCOHOOC().HOHCHRORRICORRIIROCCROHCCCHCOI();
      return var2.slice$v1_21_11(var1.offset, (long)var1.count * 20L);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 40
   )
   public com.mojang.renderpearl.api.buffers.GpuBufferSlice ORHIICHHOORORCHROCCICIIICCRHHI(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      com.mojang.renderpearl.api.buffers.GpuBuffer var2 = (com.mojang.renderpearl.api.buffers.GpuBuffer)this.OOIICRCHORHRHHOOOOIICCHCCOHOOC()
         .HOHCHRORRICORRIIROCCROHCCCHCOI();
      return var2.slice(var1.offset, (long)var1.count * 20L);
   }

   private boolean isSupported() {
      Boolean var1 = this.OCOICCIIHIRRCCRIROOIOIIORRICRR;
      if (var1 == null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            var1 = ROICCIORIIICOIOIHRRHIIIOHOHIRH();
         } else {
            GLCapabilities var2 = GL.getCapabilities();
            var1 = (var2.OpenGL43 || var2.GL_ARB_multi_draw_indirect) && (var2.OpenGL45 || var2.GL_ARB_direct_state_access);
         }

         this.OCOICCIIHIRRCCRIROOIOIIORRICRR = var1;
      }

      return var1;
   }

   private com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.ORHIICHHOORORCHROCCICIIICCRHHI OOIICRCHORHRHHOOOOIICCHCCOHOOC() {
      com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.ORHIICHHOORORCHROCCICIIICCRHHI var1 = this.RCOHOOIOOOHRCCROCOOCIOICCOIRHO;
      if (var1 == null) {
         var1 = new com.moonsworth.lunar.client.CRORHCOICCROICICCIOHROHOCIROOR.ORHIICHHOORORCHROCCICIIICCRHHI(
            new com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR[]{
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.OHOICORIHCIHIRCCHHCIRHIIICOOIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.INDIRECT
            }
         );
         this.RCOHOOIOOOHRCCROCOOCIOICCOIRHO = var1;
      }

      return var1;
   }

   private static int RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var0
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         return ((GlBuffer)var0).handle;
      } else {
         return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29
            ? ((com.mojang.blaze3d.opengl.GlBuffer)var0).handle
            : ((com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI)var0)
               .lunar$getHandle();
      }
   }

   public static CCCRIROROCORHRRIIOCIOHRCROIOHH HIHCRRHRIOCIRHCIOHCIOCIICOOCCH() {
      if (ICCIORHIOICROHICHHCOIIOHORHRRI == null) {
         ICCIORHIOICROHICHHCOIIOHORHRRI = new CCCRIROROCORHRRIIOCIOHRCROIOHH();
      }

      return ICCIORHIOICROHICHHCOIIOHORHRRI;
   }

   private static boolean ROICCIORIIICOIOIHRRHIIIOHOHIRH() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         if (RenderSystem.getDevice$v26_3() instanceof FrontendGpuDevice var3 && var3.backend instanceof GlDevice var5) {
            DeviceFeatures var7 = var5.deviceInfo.features();
            return var7.drawIndirect() && var7.multiDrawIndirect();
         }

         return false;
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 39) {
         if (!(RenderSystem.getDevice$v26_1().backend instanceof com.mojang.blaze3d.opengl.GlDevice var0)) {
            return false;
         } else {
            com.mojang.blaze3d.systems.DeviceFeatures var4 = var0.getDeviceInfo$v26_2().features();
            return var4.drawIndirect() && var4.multiDrawIndirect();
         }
      } else {
         return false;
      }
   }

   private static int IROICCOIROCIRHRROCCRHHOIOROIIO(int var0) {
      return switch (var0) {
         case 5121 -> 1;
         default -> throw new IllegalArgumentException("Unsupported index type: " + var0);
         case 5123 -> 2;
         case 5125 -> 4;
      };
   }
}
