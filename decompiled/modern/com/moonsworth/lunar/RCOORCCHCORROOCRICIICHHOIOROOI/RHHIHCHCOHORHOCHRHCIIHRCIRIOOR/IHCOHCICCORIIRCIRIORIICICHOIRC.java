package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import java.nio.ByteBuffer;
import java.util.List;
import org.lwjgl.openal.ALC10;
import org.lwjgl.openal.ALC11;
import org.lwjgl.openal.ALUtil;
import org.lwjgl.openal.SOFTLoopback;

public class IHCOHCICCORIIRCIRIORIICICHOIRC
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.CRRCORCHIOCRROCCCHRORCOORCCRCI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(String var1, int var2, int var3, int var4) {
      return ALC11.alcCaptureOpenDevice(var1, var2, var3, var4);
   }

   public void CRROROCORRCIRRHIIORHICIRIHICIH(Object var1) {
      ALC11.alcCaptureStart((Long)var1);
   }

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, int var2) {
      if (var1 == null) {
         var1 = 0L;
      }

      return ALC10.alcGetInteger((Long)var1, var2);
   }

   public String OROIHROHIRIOOOCCICOOOICHRCOCHI(Object var1, int var2) {
      if (var1 == null) {
         var1 = 0L;
      }

      return ALC10.alcGetString((Long)var1, var2);
   }

   public List<String> ORHIICHHOORORCHROCCICIIICCRHHI(Object var1, int var2) {
      if (var1 == null) {
         var1 = 0L;
      }

      return ALUtil.getStringList((Long)var1, var2);
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, ByteBuffer var2, int var3) {
      ALC11.alcCaptureSamples((Long)var1, var2, var3);
   }

   public void RORCHCRHRCIRHCHROIRCOCCICRHOIR(Object var1) {
      ALC11.alcCaptureStop((Long)var1);
   }

   public void IHCOHCICCORIIRCIRIORIICICHOIRC(Object var1) {
      ALC11.alcCaptureCloseDevice((Long)var1);
   }

   public Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, int[] var2) {
      return ALC10.alcCreateContext((Long)var1, var2);
   }

   public void IRHHIIIRICCRCHHCHHIRHIIOOOIRRI(Object var1) {
      ALC10.alcDestroyContext((Long)var1);
   }

   public Object RIIOHRHHORHIIHHRRIHRHCCRCIIIRR(String var1) {
      return SOFTLoopback.alcLoopbackOpenDeviceSOFT(var1);
   }

   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, int var2, int var3, int var4) {
      return SOFTLoopback.alcIsRenderFormatSupportedSOFT((Long)var1, var2, var3, var4);
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(Object var1, ByteBuffer var2, int var3) {
      SOFTLoopback.alcRenderSamplesSOFT((Long)var1, var2, var3);
   }

   public boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(Object var1, String var2) {
      if (var1 == null) {
         var1 = 0L;
      }

      return ALC10.alcIsExtensionPresent((Long)var1, var2);
   }
}
