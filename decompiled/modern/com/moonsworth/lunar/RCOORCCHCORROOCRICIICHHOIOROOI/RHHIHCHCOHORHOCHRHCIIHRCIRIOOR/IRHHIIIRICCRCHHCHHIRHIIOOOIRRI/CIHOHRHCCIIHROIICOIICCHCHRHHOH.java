package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import com.mojang.blaze3d.platform.NativeImage;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.renderpearl.api.textures.GpuSampler;
import com.mojang.renderpearl.api.textures.GpuTexture;
import com.mojang.renderpearl.api.textures.GpuTextureView;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.IHCOHCICCORIIRCIRIORIICICHOIRC;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.RORCHCRHRCIRHCHROIRCOCCICRHOIR;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.IOException;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.ReloadableTexture;
import net.minecraft.client.renderer.texture.TextureContents;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.resources.ResourceManager;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 28
)
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH<C extends com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.CIHOHRHCCIIHROIICOIICCHCHRHHOH>
   extends ReloadableTexture
   implements RCIRIOHCCOHCHIHOHIORCIIRCCIIOH {
   protected final C IRCRHRHIOCCRRCHORHIHIRRCHICRRC;
   private CCCRIROROCORHRRIIOCIOHRCROIOHH RCHCOCHOIRRHRIHHICCRHICCRORCRH;
   private boolean IICROHHRHRIOCCIHOROCICIOIICHIO;
   private final boolean IRHHHOOIOHCHIRORROCOHCROHOIHHR;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 28
   )
   private int HRRCOIIRRROOCRCIRIHROOCHCOHHII = -1;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   private AutoCloseable RCCROOHIHIOCIIROOICIIRRHHHCOIO;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 30
   )
   private AutoCloseable IOOHOHHCHHCHCHRRIRRRCCIRIOOCRH;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   private AutoCloseable RCOICICHCCCOOHORCOCOIOOICRRHIC;

   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(C var1) {
      super(Identifier.newInstance("minecraft", "none"));
      this.IRCRHRHIOCCRRCHORHIHIRRCHICRRC = (C)var1;
      this.IRHHHOOIOHCHIRORROCOHCROHOIHHR = var1 instanceof com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
   }

   public TextureContents loadContents(ResourceManager var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 28) {
         this.releaseId$v1_16_1();
      }

      this.RCHCOCHOIRRHRIHHICCRHICCRORCRH = (CCCRIROROCORHRRIIOCIOHRCROIOHH)var1;
      return TextureContents.createMissing();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   public void doLoad$v1_21_4(NativeImage var1, boolean var2, boolean var3) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         if (this.texture$v1_21_5 == null) {
            super.doLoad$v1_21_4(var1, var2, var3);
         } else {
            this.delete();
         }
      }

      try {
         this.IRCRHRHIOCCRRCHORHIHIRRCHICRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RCHCOCHOIRRHRIHHICCRHICCRORCRH, this);
      } catch (IOException var5) {
         throw new RuntimeException(var5);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   public void doLoad$v1_21_11(NativeImage var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         if ((OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? this.texture$v26_3 : this.texture$v1_21_5) == null) {
            super.doLoad$v1_21_11(var1);
         } else {
            this.delete();
         }
      }

      try {
         this.IRCRHRHIOCCRRCHORHIHIRRCHICRRC.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this.RCHCOCHOIRRHRIHHICCRHICCRORCRH, this);
      } catch (IOException var3) {
         throw new RuntimeException(var3);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   public void releaseId$v1_16_1() {
      if (!this.IRHHHOOIOHCHIRORROCOHCROHOIHHR) {
         this.HHIIICIICRHCRHRRHIIIOIOICHHCRO();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   private void HHIIICIICRHCRHRRHIIIOIOICHHCRO() {
      if (this.IICROHHRHRIOCCIHOROCICIOIICHIO) {
         if (!RenderSystem.isOnRenderThread()) {
            RenderSystem.recordRenderCall$v1_16_1(this::releaseId$v1_16_1);
            return;
         }

         if (this instanceof IHCOHCICCORIIRCIRIORIICICHOIRC var1) {
            var1.bridge$setMultiTextureBase(this.HRRCOIIRRROOCRCIRIHROOCHCOHHII);
         }

         this.id$v1_16_1 = this.HRRCOIIRRROOCRCIRIHROOCHCOHHII;
         this.HRRCOIIRRROOCRCIRIHROOCHCOHHII = -1;
         this.IICROHHRHRIOCCIHOROCICIOIICHIO = false;
      }

      super.releaseId$v1_16_1();
      this.delete();
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   public void close$v1_16_5() {
      if (!this.IRHHHOOIOHCHIRORROCOHCROHOIHHR) {
         this.RRHRRCOIIHOCCHROOORCICIOIORHHI();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 29
   )
   private void RRHRRCOIIHOCCHROOORCICIOIORHHI() {
      if (this.IICROHHRHRIOCCIHOROCICIOIICHIO) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
            this.sampler$v26_3 = (GpuSampler)this.RCOICICHCCCOOHORCOCOIOOICRRHIC;
            this.textureView$v26_3 = (GpuTextureView)this.IOOHOHHCHHCHCHRRIRRRCCIRIOOCRH;
            this.texture$v26_3 = (GpuTexture)this.RCCROOHIHIOCIIROOICIIRRHHHCOIO;
         } else {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
               this.sampler$v1_21_11 = (com.mojang.blaze3d.textures.GpuSampler)this.RCOICICHCCCOOHORCOCOIOOICRRHIC;
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
               this.textureView$v1_21_6 = (com.mojang.blaze3d.textures.GpuTextureView)this.IOOHOHHCHHCHCHRRIRRRCCIRIOOCRH;
            }

            this.texture$v1_21_5 = (com.mojang.blaze3d.textures.GpuTexture)this.RCCROOHIHIOCIIROOICIIRRHHHCOIO;
         }

         this.IICROHHRHRIOCCIHOROCICIOIICHIO = false;
      }

      super.close$v1_16_5();
      this.delete();
   }

   private void delete() {
      if (!RenderSystem.isOnRenderThread()) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
            Minecraft.getInstance().schedule$v1_21_2(this.IRCRHRHIOCCRRCHORHIHIRRCHICRRC::HCCCOIHHCRCCIOHRIIIOHRIORICIRO);
         } else {
            RenderSystem.recordRenderCall$v1_16_1(this.IRCRHRHIOCCRRCHORHIHIRRCHICRRC::HCCCOIHHCRCCIOHRIIIOHRIORICIRO);
         }
      } else {
         this.IRCRHRHIOCCRRCHORHIHIRRCHICRRC.HCCCOIHHCRCCIOHRIIIOHRIORICIRO();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 28
   )
   public void CROHHOORIIRROOOCICOICRIOCIICOR(int var1) {
      if (!this.IICROHHRHRIOCCIHOROCICIOIICHIO) {
         this.HRRCOIIRRROOCRCIRIHROOCHCOHHII = this.id$v1_16_1;
         this.IICROHHRHRIOCCIHOROCICIOIICHIO = true;
      }

      this.id$v1_16_1 = var1;
      if (this instanceof IHCOHCICCORIIRCIRIORIICICHOIRC var2) {
         var2.bridge$setMultiTextureBase(var1);
      }
   }

   public C ROIROOIIRHCOIROHCHCRIORCHIIICC() {
      return this.IRCRHRHIOCCRRCHORHIHIRRCHICRRC;
   }

   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         this.RCCROOHIHIOCIIROOICIIRRHHHCOIO = this.texture$v26_3;
         this.IOOHOHHCHHCHCHRRIRRRCCIRIOOCRH = this.textureView$v26_3;
         this.RCOICICHCCCOOHORCOCOIOOICRRHIC = this.sampler$v26_3;
         IROORICIORORHHCIRCHOCRHIOOCHHR var2 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
         this.sampler$v26_3 = (GpuSampler)var2.lunar$getSampler();
         this.textureView$v26_3 = (GpuTextureView)var2.lunar$getTextureView();
         this.texture$v26_3 = this.textureView$v26_3.texture();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 35) {
         this.RCCROOHIHIOCIIROOICIIRRHHHCOIO = this.texture$v1_21_5;
         this.IOOHOHHCHHCHCHRRIRRRCCIRIOOCRH = this.textureView$v1_21_6;
         this.RCOICICHCCCOOHORCOCOIOOICRRHIC = this.sampler$v1_21_11;
         IROORICIORORHHCIRCHOCRHIOOCHHR var3 = (IROORICIORORHHCIRCHOCRHIOOCHHR)var1;
         this.sampler$v1_21_11 = (com.mojang.blaze3d.textures.GpuSampler)var3.lunar$getSampler();
         this.textureView$v1_21_6 = (com.mojang.blaze3d.textures.GpuTextureView)var3.lunar$getTextureView();
         this.texture$v1_21_5 = this.textureView$v1_21_6.texture();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
         this.RCCROOHIHIOCIIROOICIIRRHHHCOIO = this.texture$v1_21_5;
         this.IOOHOHHCHHCHCHRRIRRRCCIRIOOCRH = this.textureView$v1_21_6;
         IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var4 = (IRHHIIIRICCRCHHCHHIRHIIOOOIRRI)var1;
         this.textureView$v1_21_6 = (com.mojang.blaze3d.textures.GpuTextureView)var4.lunar$getTextureView();
         this.texture$v1_21_5 = this.textureView$v1_21_6.texture();
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.RCCROOHIHIOCIIROOICIIRRHHHCOIO = this.texture$v1_21_5;
         com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC var5 = (com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.CCCRIROROCORHRRIIOCIOHRCROIOHH.IHCOHCICCORIIRCIRIORIICICHOIRC)var1;
         this.texture$v1_21_5 = (com.mojang.blaze3d.textures.GpuTexture)var5.lunar$getTexture();
      } else {
         RORCHCRHRCIRHCHROIRCOCCICRHOIR var6 = (RORCHCRHRCIRHCHROIRCOCCICRHOIR)var1;
         this.CROHHOORIIRROOOCICOICRIOCIICOR(var6.lunar$getHandle());
      }

      this.IICROHHRHRIOCCIHOROCICIOIICHIO = true;
   }

   public void load$v1_16_1(ResourceManager var1) {
   }

   public void ICIIHIIIICCORRCORRCOIRRHRRIIRI() {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 29) {
         this.RRHRRCOIIHOCCHROOORCICIOIORHHI();
      } else {
         this.HHIIICIICRHCRHRRHIIIOIOICHHCRO();
      }
   }
}
