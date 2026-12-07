package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.lunarclient.dfu.serialization.Codec;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRHHIHCRCCIORIOOIIHROOIIRHIOHH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.RRRHHRIRCHOHIRORRCRCHIROOHCHRO;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import lombok.Generated;

public class HRIIORRRCCIIHRRIOHOHHIHROCIOHI extends CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<String> {
   private final File CCCOOCCHCCCROCRHOIIHOCOCHIOOOO = new File(
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "resourcepacks"
   );
   private final File OHIRIOIRCIOCCORROIOCIHICIOCCRC = new File(OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getMcDataDir(), "assets");

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(@RRRHHRIRCHOHIRORRCRCHIROOHCHRO String var1) {
      super(var1, Codec.STRING, new ArrayList<>());
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         com.moonsworth.lunar.client.COCRHOOHOCCIIRORRHHCRCHOHHCHCI.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.PACKS
      );
   }

   public List<File> RIICRCOHCHROCIHOORRCCOOCHHRIIO() {
      return ((List)this.get()).stream().map(var1 -> {
         File var2 = new File(this.OHIRIOIRCIOCCORROIOCIHICIOCCRC, var1);
         return var2.exists() ? var2 : new File(this.CCCOOCCHCCCROCRHOIIHOCOCHIOOOO, var1);
      }).toList();
   }

   @Override
   public HRHHIHCRCCIORIOOIIHROOIIRHIOHH<?> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1
   ) {
      return new OOOIOHCCCRHHIIRHHIORRIOIRORICO(this, var1);
   }

   @Override
   public void RROROORHOCIHOHRICIOICCHICCRORH(String var1) {
      if (this.contains(var1)) {
         this.remove(var1);
      } else {
         this.HIHHHCIRHCOIOHOHIHROOICROROCCO(var1);
      }
   }

   public boolean HIHHHCIRHCOIOHOHIHROOICROROCCO(String var1) {
      try {
         ArrayList var2 = new ArrayList((Collection)this.get());
         var2.add(0, var1);
         if (this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI != null) {
            this.OCCRRHIICCRHIRRRIRIOHRRCCRCHOI.accept(var1);
         }

         this.HRRIRIIHRHHHCHCRIHCRROCOOCOICI(var2);
         return true;
      } catch (Exception var3) {
         var3.printStackTrace();
         return false;
      }
   }

   protected String HCHOHCHICIOOHIROIIIOCROCRROOCI(String var1) {
      String var2 = new File(var1).getName();
      String var3 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getBuiltInPackName(var2);
      if (var3 != null) {
         var2 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .OIHIOICCCIHOCIHIHHIIOIHICIICCI()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC("rewind", var3, new Object[0]);
      }

      return var2;
   }

   @Generated
   public File ORIOIOHRHRRIRICRCIHHOCIICHRRIH() {
      return this.CCCOOCCHCCCROCRHOIIHOCOCHIOOOO;
   }

   @Generated
   public File HHROIRCOHROROHHOIOCRROCIHCICII() {
      return this.OHIRIOIRCIOCCORROIOCIHICIOCCRC;
   }
}
