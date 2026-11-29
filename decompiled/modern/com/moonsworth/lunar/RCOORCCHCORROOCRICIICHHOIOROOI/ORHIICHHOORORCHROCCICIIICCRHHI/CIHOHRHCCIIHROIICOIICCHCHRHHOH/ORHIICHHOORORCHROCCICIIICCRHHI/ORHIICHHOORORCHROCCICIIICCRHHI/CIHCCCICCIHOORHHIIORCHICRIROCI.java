package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.platform.NativeImage.Format;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import lombok.Generated;
import net.minecraft.resources.Identifier;

public class CIHCCCICCIHOORHHIIORCHICRIROCI
   implements com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.IHCOHCICCORIIRCIRIORIICICHOIRC.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private final String CHIRCCROOOIRIHRRIHOIROOHIHOHRI;
   private final String RCCRHROOCRROICCHIIHCCROOHHIHIR;
   private final int OHHHIHCIIHCIIOOHHRIRCICOOCICRC;
   private final int RICRHRIHIOHIOCOCOIOCCCCCHRCCCC;
   private final NativeImage CHCIIHHROCICIOIHOORRRHRICCROOO;

   public String name() {
      return this.CHIRCCROOOIRIHRRIHOIROOHIHOHRI;
   }

   public String IROCCRICCRHCOCIOHCCIOIROHIORCH() {
      return this.RCCRHROOCRROICCHIIHCCROOHHIHIR;
   }

   public int width() {
      return this.OHHHIHCIIHCIIOOHHRIRCICOOCICRC;
   }

   public int height() {
      return this.RICRHRIHIOHIOCOCOIOCCCCCHRCCCC;
   }

   public int IHORIHCCRHIIROCRHRICIOCIROOOCC(int var1, int var2) {
      return RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.CHCIIHHROCICIOIHOORRRHRICCROOO, var1, var2);
   }

   public void OORCIIICCRCICIIOORRCHCROCRHCII(int var1, int var2, int var3) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.CHCIIHHROCICIOIHOORRRHRICCROOO, var1, var2, var3);
   }

   public static int RCRRRIOIIICCCHRHHIRRIRRIOROORI(int var0) {
      return var0 & -16711936 | (var0 & 0xFF0000) >> 16 | (var0 & 0xFF) << 16;
   }

   public static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(NativeImage var0, int var1, int var2) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25
         ? RCRRRIOIIICCCHRHHIRRIRRIOROORI(var0.getPixelRGBA$v1_16_1(var1, var2))
         : var0.getPixel$v1_21_2(var1, var2);
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(NativeImage var0, int var1, int var2, int var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 25) {
         var0.setPixelRGBA$v1_16_1(var1, var2, RCRRRIOIIICCCHRHHIRRIRRIOROORI(var3));
      } else {
         var0.setPixel$v1_21_2(var1, var2, var3);
      }
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(NativeImage var0, Identifier var1) {
      RHCIRCIHHHIORORHORCHCOIHCRHRHR(var0, var1.toString(), var1.toString());
   }

   public static void RHCIRCIHHHIORORHORCHCOIHCRHRHR(NativeImage var0, String var1, String var2) {
      com.moonsworth.lunar.client.RHCIRCIHHHIORORHORCHCOIHCRHRHR var3 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH();
      if (var0 != null
         && var1 != null
         && var3 != null
         && var3.OIOCROCICCICIHRCCOOOIRICRHHCRO() != null
         && var3.OIOCROCICCICIHRCCOOOIRICRHHCRO().IIORCRRHHHIHHCRHOICHCRCCHIOHHR() != null) {
         if (var0.format != Format.RGBA) {
            com.moonsworth.lunar.client.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI(
               "[TextureHooks] Skipping image %s with format %s", new Object[]{var1, var0.format}
            );
         } else {
            var3.OIOCROCICCICIHRCCOOOIRICRHHCRO()
               .IIORCRRHHHIHHCRHOICHCRCCHIOHHR()
               .IOROHHCRHIIORHOIRHROCOIROOCHHR()
               .CCCRIROROCORHRRIIOCIOHRCROIOHH(var1, () -> new CIHCCCICCIHOORHHIIORCHICRIROCI(var1, var2, var0.width, var0.height, var0));
         }
      }
   }

   @Generated
   private CIHCCCICCIHOORHHIIORCHICRIROCI(String var1, String var2, int var3, int var4, NativeImage var5) {
      this.CHIRCCROOOIRIHRRIHOIROOHIHOHRI = var1;
      this.RCCRHROOCRROICCHIIHCCROOHHIHIR = var2;
      this.OHHHIHCIIHCIIOOHHRIRCICOOCICRC = var3;
      this.RICRHRIHIOHIOCOCOIOCCCCCHRCCCC = var4;
      this.CHCIIHHROCICIOIHOORRRHRICCROOO = var5;
   }
}
