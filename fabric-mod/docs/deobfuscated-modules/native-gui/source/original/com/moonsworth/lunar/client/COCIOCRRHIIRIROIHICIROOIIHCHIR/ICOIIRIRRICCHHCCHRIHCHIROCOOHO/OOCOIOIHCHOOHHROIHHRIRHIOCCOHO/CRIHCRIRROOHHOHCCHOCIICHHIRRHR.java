package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.google.common.collect.Iterables;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.awt.Color;
import java.awt.image.BufferedImage;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import lombok.Generated;

public class CRIHCRIRROOHHOHCCHOCIICHHIRRHR
   extends HRHHIHCRCCIORIOOIIHROOIIRHIOHH<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO>
   implements com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
   private static final com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR OIOIICRRROHOCRIOIOHRHIOOOIOORO = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "ui/components/hue_selector.png"
   );
   private static final com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR HOCCHIHRIROIHIRRORCCCCICIIHRHR = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "ui/components/alpha_selector.png"
   );
   private static final String IICRROIHRHCRCIORORHOHCHORRROOI = "#§f";
   private static final int[] OICRHCRCROIHROHCCOHIIOCOCCCIRH = new int[]{
      -5636096, -43691, -22016, -171, -16733696, -11141291, -11141121, -16733526, -16777046, -11184641, -43521, -5635926, -1, -5592406
   };
   private boolean HRHRCHCROOICCOIHCRRIIIROIROIIC;
   private List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> HHIOIRCHHICRRRROCRROHHIOOIIOCO;
   private List<OOOIOHCCCRHHIIRHHIORRIOIRORICO> HOHCIORICOCORHHHOOIHORCIRRCORH;
   private final ArrayDeque<OOOIOHCCCRHHIIRHHIORRIOIRORICO> OOCHCIHRIHRRHHOICORROHORIOOICR;
   private String HCHCHHIRCRRCIOCHRCCHHIHOICCOHH = "";
   private HCHOIHIRCROIOHHRHIOIOIOORRRIRC CCIICHHIIHCHRHIRIORIOOHOOIOIRH;
   private int RROOICHIOCOIRCHCROOCRRHCOHHRIO;
   private HHOROIOROHOCRHCRCCCHORRCIORIRI RHROIIIOCICOROOIORCOIHROIRRHII;
   private COCRHOOHOCCIIRORRHHCRCHOHHCHCI<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO> CHHRHRRICIHOIHROHICOCHCIRCHOHI;
   private IROOICRHIOHHCHCHOCCRCROCRRCOHR<Integer> ORIRCHCOOCCROORCOCHHICCIOHOHCR;
   private boolean CIOOOOHHIOICICOCROICCICCHICHHC = false;
   private float CIIHOOCCOIIRCHCROORCOOCHIRHHCR = -1.0F;
   private final BufferedImage HIHIIHHRIOORRROIIRHCOICIROIORR = new BufferedImage(114, 60, 1);
   private final com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR IRCHCHOIICCIHCIIHOIICRROHHHOIH = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "dynamic_hue_image_" + this.option.getId()
   );
   private boolean CRORRHORORCIORRIHIIOHIIRRROICH;
   private boolean HOICIHHCCRIHICICHOCIOOCRROCCII;
   private boolean OIROCRCCIICIIRRRHCCIICOCHIHHHC;
   private boolean IOOCRHHCRCORHRORHIIHCIHRCOORRH;

   public CRIHCRIRROOHHOHCCHOCIICHHIRRHR(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      super(var1, var2);
      this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH = new HCHOIHIRCROIOHHRHIOIOIOORRRIRC(this, "");
      this.RHROIIIOCICOROOIORCOIHROIRRHII = new HHOROIOROHOCRHCRCCCHORRCIORIRI(var1.ICOOOHHIRCHHHHCOCOOCCCICOHHHII(), this);
      this.CHHRHRRICIHOIHROHICOCHCIRCHOHI = new COCRHOOHOCCIIRORRHHCRCHOHHCHCI<>(var1.CRRCRORIRIOOIIOORIOIRHHOICOHCO(), this);
      this.ORIRCHCOOCCROORCOCHHICCIOHOHCR = new IROOICRHIOHHCHCHOCCRCROCRRCOHR<>(var1.OIOIORIOOIOHROOORCHHOCOCCHIIIR(), this);
      this.HHIOIRCHHICRRRROCRROHHIOOIIOCO = new ArrayList<>(12);
      this.HOHCIORICOCORHHHOOIHORCIRRCORH = new ArrayList<>(12);
      this.OOCHCIHRIHRRHHOICORROHORIOOICR = new ArrayDeque<>(6);
      this.HHIOIRCHHICRRRROCRROHHIOOIIOCO.clear();

      for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO var4 : com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .CHHCHOORORHRCICCRORHRCRRHCHOIC()
         .IROOOHHROICCHORCICOCRCORHIRROH()) {
         this.HHIOIRCHHICRRRROCRROHHIOOIIOCO.add(new OOOIOHCCCRHHIIRHHIORRIOIRORICO(this, var4));
      }

      for (int var5 = 0; var5 < 12; var5++) {
         this.HOHCIORICOCORHHHOOIHORCIRRCORH
            .add(
               new OOOIOHCCCRHHIIRHHIORRIOIRORICO(
                  this,
                  new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO(
                     "def" + var5, OICRHCRCROIHROHCCOHIIOCOCCCIRH[var5]
                  )
               )
            );
      }

      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2x, var3) -> {
         boolean var4x = var2x >= this.y && var2x < this.y + 14.0F && var1x >= this.x + this.width - 68.0F && var1x < this.x + this.width - 20.0F;
         if (this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.isActive() && !var4x) {
            this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(() -> false);
            this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.HRRCRRHCRORCIOCCIICOOIOOIOOROR().accept(false);
         }

         return false;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this::ORHHHIOORROROCCHCIRHHCIHHHIHRC);
   }

   protected boolean ORHHHIOORROROCCHCIRHHCIHHHIHRC(float var1, float var2, int var3) {
      boolean var4 = this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2) && var2 < this.y + 14.0F && var1 >= this.x + this.width - 10.0F;
      boolean var5 = !var4 && this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2) && var2 < this.y + 14.0F && var1 >= this.x + this.width - 20.0F;
      boolean var6 = !var4 && !var5 && var2 < this.y + 14.0F && var1 >= this.x + this.width - 68.0F;
      if (!this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.isActive() && var6) {
         this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.HHICHHICCCIHRHHROCHCHORCICCIHI().get(), true);
         this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.HRRCRRHCRORCIOCCIICOOIOOIOOROR().accept(true);
         this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(() -> true);
         this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.setActive(true);
         return true;
      }

      if (var2 < this.y + 14.0F && !var4 && !var5 && !var6) {
         this.HRHRCHCROOICCOIHCRRIIIROIROIIC = !this.HRHRCHCROOICCOIHCRRIIIROIROIIC;
         this.CRORRHORORCIORRIHIIOHIIRRROICH = true;
         if (this.HIROIIHIICIHICRIOHHCROCROHCCRO != null) {
            this.HIROIIHIICIHICRIOHHCROCROHCCRO
               .CRHICOOOCRHRIIHHOHHCRHICHIHROC(
                  this.HIROIIHIICIHICRIOHHCROCROHCCRO.getX(),
                  this.HIROIIHIICIHICRIOHHCROCROHCCRO.getY(),
                  this.HIROIIHIICIHICRIOHHCROCROHCCRO.getWidth(),
                  this.HIROIIHIICIHICRIOHHCROCROHCCRO.getHeight()
               );
         }

         return true;
      } else {
         for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var8 : this.HOHCIORICOCORHHHOOIHORCIRRCORH) {
            if (var8.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)) {
               return var8.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
            }
         }

         for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var13 : this.OOCHCIHRIHRRHHOICORROHORIOOICR) {
            if (var13.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)) {
               return var13.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
            }
         }

         for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var14 : this.HHIOIRCHHICRRRROCRROHHIOOIIOCO) {
            if (var14.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)) {
               return var14.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
            }
         }

         if (var4) {
            this.ROIOIOOIHROROHHCHRHROHROIROIRO();
         } else {
            if (var5) {
               boolean var12 = false;

               for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var9 : this.HHIOIRCHHICRRRROCRROHHIOOIIOCO) {
                  if (var9.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this.option)) {
                     var12 = true;
                     break;
                  }
               }

               if (var12) {
                  com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .CHHCHOORORHRCICCRORHRCRRHCHOIC()
                     .IROOOHHROICCHORCICOCRCORHIRROH()
                     .removeIf(var1x -> var1x.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this.option));
                  com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .CHHCHOORORHRCICCRORHRCRRHCHOIC()
                     .HHRCIRORROORRCRIICRRHCROCOHOOH();
                  com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .CHHCHOORORHRCICCRORHRCRRHCHOIC()
                     .RIIORRHROHCCHOCHRCOCRRRCIRRROI();
                  this.COIRICIRIIORIRCORHOHICHOHHHRHO(this.x, this.y, this.width);
                  return true;
               }

               if (com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .CHHCHOORORHRCICCRORHRCRRHCHOIC()
                     .IROOOHHROICCHORCICOCRCORHIRROH()
                     .size()
                  >= 12) {
                  com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .CHHCHOORORHRCICCRORHRCRRHCHOIC()
                     .IROOOHHROICCHORCICOCRCORHIRROH()
                     .remove(
                        Iterables.getFirst(
                           com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                              .CHHCHOORORHRCICCRORHRCRRHCHOIC()
                              .IROOOHHROICCHORCICOCRCORHIRROH(),
                           null
                        )
                     );
               }

               com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .CHHCHOORORHRCICCRORHRCRRHCHOIC()
                  .OOOIOHCCCRHHIIRHHIORRIOIRORICO(this.option);
               this.COIRICIRIIORIRCORHOHICHOHHHRHO(this.x, this.y, this.width);
               return true;
            }

            if (this.option.RRHIRRHCHOROIHHOROHCRCHOOCOOOI()) {
               if (this.RHROIIIOCICOROOIORCOIHROIRRHII.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)) {
                  return this.RHROIIIOCICOROOIORCOIHROIRRHII.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
               }

               if (this.CHHRHRRICIHOIHROHICOCHCIRCHOHI.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)) {
                  return this.CHHRHRRICIHOIHROHICOCHCIRCHOHI.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
               }

               if (this.ORIRCHCOOCCROORCOCHHICCIOHOHCR.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)) {
                  return this.ORIRCHCOOCCROORCOCHHICCIOHOHCR.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3);
               }
            }
         }

         return false;
      }
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OOOIOHCCCRHHIIRHHIORRIOIRORICO var1) {
      if (!var1.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this.option)) {
         if (this.OOCHCIHRIHRRHHOICORROHORIOOICR.size() >= 6) {
            this.OOCHCIHRIHRRHHOICORROHORIOOICR.poll();
         }

         this.option.ORHHHIOORROROCCHCIRHHCIHHHIHRC(var1.HHCRICOHICCHRIORHROHRICHRCRRCH(0.0F));
         this.option
            .ICOOOHHIRCHHHHCOCOOCCCICOHHHII()
            .RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.ICOOOHHIRCHHHHCOCOOCCCICOHHHII().CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
         this.option
            .OIOIORIOOIOHROOORCHHOCOCCHIIIR()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.OIOIORIOOIOHROOORCHHOCOCCHIIIR().get());
         this.option
            .CRRCRORIRIOOIIOORIOIRHHOICOHCO()
            .RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.CRRCRORIRIOOIIOORIOIRHHOICOHCO().get());
         this.OOCHCIHRIHRRHHOICORROHORIOOICR.add(var1.OCRRIROHOOCICCOOCIRHHCCOCCICRI());
         this.COIRICIRIIORIRCORHOHICHOHHHRHO(this.x, this.y, this.width);
      }
   }

   private void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO var1,
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO var2
   ) {
      var1.ORHHHIOORROROCCHCIRHHCIHHHIHRC(var2.RIROOIHICOOHIRHOCOORICRIIICRHH());
      var1.ICOOOHHIRCHHHHCOCOOCCCICOHHHII().RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var2.ICOOOHHIRCHHHHCOCOOCCCICOHHHII().CRROCOHOCHOCHHCOCRCRHCOROOIIIR());
      var1.OIOIORIOOIOHROOORCHHOCOCCHIIIR().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2.OIOIORIOOIOHROOORCHHOCOCCHIIIR().get());
      var1.CRRCRORIRIOOIIOORIOIRHHOICOHCO().RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var2.CRRCRORIRIOOIIOORIOIRHHOICOHCO().get());
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2, float var3) {
      super.COIRICIRIIORIRCORHOHICHOHHHRHO(var1, var2, var3);
      this.HHIOIRCHHICRRRROCRROHHIOOIIOCO.clear();

      for (com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO var5 : com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
         .CHHCHOORORHRCICCRORHRCRRHCHOIC()
         .IROOOHHROICCHORCICOCRCORHIRROH()) {
         this.HHIOIRCHHICRRRROCRROHHIOOIIOCO.add(new OOOIOHCCCRHHIIRHHIORRIOIRORICO(this, var5));
      }

      this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1 + var3 - 68.0F, var2 + 2.5F, 45.0F, 10.0F);
      this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.OORCIRIHOOHOOIIOIICCOCICOORIIC(false);
      this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(() -> this.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH.toUpperCase(Locale.ROOT));
      this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH
         .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(
            var4 -> {
               if (!var4) {
                  com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO var5x = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO(
                     "recent", this.option.RIROOIHICOOHIRHOCOORICRIIICRHH()
                  );
                  this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5x, this.option);
                  OOOIOHCCCRHHIIRHHIORRIOIRORICO var6x = new OOOIOHCCCRHHIIRHHIORRIOIRORICO(this, var5x);
                  if (!this.OOCHCIHRIHRRHHOICORROHORIOOICR.isEmpty()
                     && this.OOCHCIHRIHRRHHOICORROHORIOOICR.peekLast()
                        .CIICRRHHHIRCCCIHIOCROCRHCRRIIR
                        .HHOOHHCICIICOHRRCORRHIOOCORHII(0.0F)
                        .equals(var6x.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.HHOOHHCICIICOHRRCORRHIOOCORHII(0.0F))) {
                     return;
                  }

                  if (this.OOCHCIHRIHRRHHOICORROHORIOOICR.size() >= 6) {
                     this.OOCHCIHRIHRRHHOICORROHORIOOICR.poll();
                  }

                  this.OOCHCIHRIHRRHHOICORROHORIOOICR.add(var6x);
                  this.COIRICIRIIORIRCORHOHICHOHHHRHO(var1, var2, var3);
               }
            }
         );
      this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x -> {
         var1x = var1x.toUpperCase(Locale.ROOT).replaceAll("[^0-9A-F]", "");
         if (var1x.length() > 8) {
            var1x = var1x.substring(0, 8);
         }

         if (!var1x.equalsIgnoreCase(this.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH)) {
            this.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH = var1x;

            try {
               StringBuilder var2x = new StringBuilder();

               for (int var3x = 0; var3x < 8; var3x++) {
                  if (var3x < var1x.length()) {
                     var2x.append(var1x.charAt(var3x));
                  } else {
                     var2x.append(0);
                  }
               }

               int var6x = (int)Long.parseLong(var2x.toString(), 16);
               if (!this.option.CIORIRHIOORHOIRRIORCCHIHHCHRRH()) {
                  var6x = var6x & 16777215 | 0xFF000000;
               }

               this.option.ORHHHIOORROROCCHCIRHHCIHHHIHRC(var6x);
               this.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH = Integer.toHexString(var6x);
            } catch (NumberFormatException var4) {
               var4.printStackTrace();
            }
         }
      });
      if (this.option.RRHIRRHCHOROIHHOROHCRCHOOCOOOI()) {
         this.RHROIIIOCICOROOIORCOIHROIRRHII.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1 + 7.0F, var2 + 17.0F, 110.0F, 12.0F);
         this.CHHRHRRICIHOIHROHICOCHCIRCHOHI.COIRICIRIIORIRCORHOHICHOHHHRHO(var1 + 7.0F, var2 + 43.0F, 110.0F);
         this.ORIRCHCOOCCROORCOCHHICCIOHOHCR.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1 + 61.0F, var2 + 30.0F, 43.0F, 12.0F);
      }

      int var8 = 0;

      for (int var10 = 0; var10 < 6; var10++) {
         for (int var6 = 0; var6 < 2; var6++) {
            OOOIOHCCCRHHIIRHHIORRIOIRORICO var7 = this.HOHCIORICOCORHHHOOIHORCIRRCORH.get(var8);
            var7.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1 + 271.5F + 10.0F * var6, var2 + 15.0F + 10.0F * var10, 8.0F, 8.0F);
            var8++;
         }
      }

      int var11 = 0;

      for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var15 : this.OOCHCIHRIHRRHHOICORROHORIOOICR) {
         var15.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1 + 301.0F, var2 + 15.0F + 10.0F * var11, 8.0F, 8.0F);
         var11++;
      }

      var8 = 0;

      for (int var12 = 0; var12 < 6; var12++) {
         for (int var14 = 0; var14 < 2; var14++) {
            if (this.HHIOIRCHHICRRRROCRROHHIOOIIOCO.size() > var8) {
               OOOIOHCCCRHHIIRHHIORRIOIRORICO var16 = this.HHIOIRCHHICRRRROCRROHHIOOIIOCO.get(var8);
               var16.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1 + 318.5F + 10.0F * var14, var2 + 15.0F + 10.0F * var12, 8.0F, 8.0F);
               var8++;
            }
         }
      }
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : (this.HRHRCHCROOICCOIHCRRIIIROIROIIC ? 80.0F : 14.0F);
   }

   @Override
   public boolean COIRIRRHOOOIHCRHCHOCOHOHRIIHCC() {
      return false;
   }

   @Override
   public void update() {
      this.RROOICHIOCOIRCHCROOCRRHCOHHRIO++;
      if (this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.isActive() && !this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.IRHOHHRCORRRHRRIHHRCHIORIOCCHI().getAsBoolean()) {
         com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
            .CRHICOOOCRHRIIHHOHHCRHICHIHROC(false);
         this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.setActive(false);
      }

      StringBuilder var1 = new StringBuilder("#§f" + this.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH.toUpperCase(Locale.ROOT));
      if (var1.length() < 11) {
         var1.append("§7");

         while (var1.length() < 13) {
            var1.append(0);
         }
      }

      this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var1.toString(), true);
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      if (!this.CIOOOOHHIOICICOCROICCICCHICHHC || this.option.RHRHHHHIORRHHHHCIHHIRCOROCHOOH() != this.CIIHOOCCOIIRCHCROORCOOCHIRHHCR) {
         for (int var5 = 0; var5 < this.HIHIIHHRIOORRROIIRHCOICIROIORR.getWidth(); var5++) {
            for (int var6 = 0; var6 < this.HIHIIHHRIOORRROIIRHCOICIROIORR.getHeight(); var6++) {
               float var7 = (float)var5 / this.HIHIIHHRIOORRROIIRHCOICIROIORR.getWidth();
               float var8 = 1.0F - (float)var6 / this.HIHIIHHRIOORRROIIRHCOICIROIORR.getHeight();
               int var9 = Color.HSBtoRGB(this.option.RHRHHHHIORRHHHHCIHHIRCOROCHOOH(), var7, var8);
               if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.MC_VERSION >= 7) {
                  var9 = com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.RCOHCIHCCCHCRORRCRIIIRHRRHORIR(var9);
               }

               this.HIHIIHHRIOORRROIIRHCOICIROIORR.setRGB(var5, var6, var9);
            }
         }

         com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR var30 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.HIHIIHHRIOORRROIIRHCOICIROIORR);
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
            .bridge$getTextureManager()
            .bridge$loadTexture(this.IRCHCHOIICCIHCIIHOIICRROHHHOIH, var30);
         this.CIIHOOCCOIIRCHCROORCOOCHIRHHCR = this.option.RHRHHHHIORRHHHHCIHHIRCOROCHOOH();
         this.CIOOOOHHIOICICOCROICCICCHICHHC = true;
      }

      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OHIHIIRCOOOIRCCIORHIOCICROHICO
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      if (this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.isActive()) {
         this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
         if (this.RROOICHIOCOIRCHCROOCRRHCOHHRIO % 12 < 6) {
            float var31 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC
               .getHeight();
            float var33 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.getText());
            float var35 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.getText().split("§7")[0]);
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
                  var1,
                  "_",
                  this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.getX() + this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.getWidth() / 2.0F + 1.0F - var33 / 2.0F + var35,
                  this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.getY() + this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.getHeight() / 2.0F - var31,
                  -1
               );
         }
      } else {
         this.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH = String.format("%08x", this.option.RIROOIHICOOHIRHOCOORICRIIICRHH());
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OHIHIIRCOOOIRCCIORHIOCICROHICO
            .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, "#" + this.HCHCHHIRCRRCIOCHRCCHHIHOICCOHH, this.x + this.width - 68.0F, this.y + 2.5F, -2134785858);
      }

      float var32 = this.x + this.width - 84.0F;
      float var34 = this.y + 2.0F;
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, var32, var34, 10.0F, 10.0F, 8.0F, this.option.HHOOHHCICIICOHRRCORRHIOOCORHII(var32 + var34), true, true, true, true
      );
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1, this.x + this.width - 83.0F, this.y + 3.0F, 8.0F, 8.0F, 3.0F, -1342177281, true, true, true, true
      );
      boolean var36 = false;

      for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var39 : this.HHIOIRCHHICRRRROCRROHHIOOIIOCO) {
         if (var39.CIICRRHHHIRCCCIHIOCROCRHCRRIIR.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(this.option)) {
            var36 = true;
            break;
         }
      }

      boolean var38 = this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3);
      boolean var40 = var38 && var4 && var3 < this.y + 14.0F && var2 >= this.x + this.width - 10.0F;
      boolean var10 = !var40 && var38 && var4 && var3 < this.y + 14.0F && var2 >= this.x + this.width - 20.0F;
      if (!this.option.isDefault()) {
         int var11 = com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(1.0F, 1.0F, 1.0F, var40 ? 0.9F : 0.65F);
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1,
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OIOOROOOHOIHICCIRHROCOIHCCIRRR,
            this.x + this.width - 8.0F,
            this.y + 4.0F,
            6.0F,
            6.0F,
            var11
         );
      }

      int var41 = com.moonsworth.lunar.client.util.ROHRORIOICHORHHHCRCIIRRHCCCOIR.CCIHRCIHIIRIRCCRORROORHRRRICCC(
         var36 ? 0.8F : 0.0F, var36 ? 0.8F : 0.0F, 0.0F, var10 ? 0.8F : 0.5F
      );
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.HROOIHOORROOCCOICIRRHOCHOICIRH,
         this.x + this.width - 18.0F,
         this.y + 4.0F,
         6.0F,
         6.0F,
         var41
      );
      if (this.HRHRCHCROOICCOIHCRRIIIROIROIIC) {
         com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ROHRCOCIOHCROOHCICRRCRHIHHOIOI().HIRHCOHOCRHCHHRRCRICIROORRRIRH();
         if (this.option.RRHIRRHCHOROIHHOROHCRCHOOCOOOI()) {
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(
               var1, this.x, this.y + 14.0F, 112.0F, this.height - 20.0F, 4.0F, 536870912
            );
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OHIHIIRCOOOIRCCIORHIOCICROHICO
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
                  var1,
                  this.option
                     .OIOIORIOOIOHROOORCHHOCOCCHIIIR()
                     .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.option.OIOIORIOOIOHROOORCHHOCOCCHIIIR().getId(), new Object[0]),
                  this.x + 7.0F,
                  this.y + 31.0F,
                  -4079426
               );
            this.RHROIIIOCICOROOIORCOIHROIRRHII.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
            this.CHHRHRRICIHOIHROHICOCHCIRCHOHI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
            this.ORIRCHCOOCCROORCOCHHICCIOHOHCR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
            String var12 = this.option.OIOIORIOOIOHROOORCHHOCOCCHIIIR().getValueAsString();
            float var13 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OHIHIIRCOOOIRCCIORHIOCICROHICO
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var12);
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OHIHIIRCOOOIRCCIORHIOCICROHICO
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
                  var1, this.option.OIOIORIOOIOHROOORCHHOCOCCHIIIR().getValueAsString(), this.x + 59.0F - var13, this.y + 31.0F, -4079426
               );
         }

         float var42 = this.x + 118.0F;
         float var43 = this.y + 14.0F;
         float var14 = 114.0F;
         float var15 = this.height - 20.0F;
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(
            var1, var42, this.y + 14.0F, var14, var15, 4.0F, -1
         );
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            var1, this.IRCHCHOIICCIHCIIHOIICRROHHHOIH, var42 + 1.0F, var43 + 1.0F, 0.0F, 0.0F, (int)var14 - 2, (int)var15 - 2, var14, var15, -1
         );
         int var16 = (int)(var2 - var42);
         int var17 = (int)(var3 - var43);
         float var18 = var16 / (var14 - 2.0F);
         float var19 = 1.0F - var17 / (var15 - 2.0F);
         boolean var20 = var18 >= 0.0 && var18 <= 1.0 && var19 >= 0.0 && var19 <= 1.0;
         boolean var21 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CIROCHRHRCOOIIRIOROIOICOOHHORH()
            .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(0);
         if (!this.CRORRHORORCIORRIHIIOHIIRRROICH && var21 && var20) {
            this.HOICIHHCCRIHICICHOCIOOCRROCCII = true;
         }

         if (this.HOICIHHCCRIHICICHOCIOOCRROCCII) {
            var18 = Math.max(Math.min(var18, 1.0F), 0.0F);
            var19 = Math.max(Math.min(var19, 1.0F), 0.0F);
            this.option.OOIRHICIRHHHCOIRRRHIRCHCIOCOII(var18);
            this.option.OORHCRIROIRCRHHOHIORRHIIHHOIRH(var19);
         }

         if (this.CRORRHORORCIORRIHIIOHIIRRROICH
            && !var21
            && (
               this.option.CIORIRHIOORHOIRRIORCCHIHHCHRRH() && this.IOOCRHHCRCORHRORHIIHCIHRCOORRH
                  || this.OIROCRCCIICIIRRRHCCIICOCHIHHHC
                  || this.HOICIHHCCRIHICICHOCIOOCRROCCII
            )) {
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
            if (this.OOCHCIHRIHRRHHOICORROHORIOOICR.size() >= 6) {
               this.OOCHCIHRIHRRHHOICORROHORIOOICR.poll();
            }

            com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO var22 = new com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OOOIOHCCCRHHIIRHHIORRIOIRORICO(
               "recent", this.option.RIROOIHICOOHIRHOCOORICRIIICRHH()
            );
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var22, this.option);
            this.OOCHCIHRIHRRHHOICORROHORIOOICR.add(new OOOIOHCCCRHHIIRHHIORRIOIRORICO(this, var22));
            this.COIRICIRIIORIRCORHOHICHOHHHRHO(this.x, this.y, this.width);
         }

         float var46 = this.option.CIIHHRRCRHRCCORHIIOROOICRCHIHC();
         float var23 = 1.0F - this.option.HRIRICCOOHOCHHOIRHICHRCICIOHRR();
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1, var42 + 1.0F + (var14 - 2.0F) * var46, var43 + 1.0F + (var15 - 2.0F) * var23, 2.0, -16777216
         );
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1, var42 + 1.0F + (var14 - 2.0F) * var46, var43 + 1.0F + (var15 - 2.0F) * var23, 1.0, -1
         );
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(
            var1, this.x + 238.0F, this.y + 14.0F, 9.0F, this.height - 20.0F, 4.0F, -1
         );
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, OIOIICRRROHOCRIOIOHRHIOOOIOORO, this.x + 239.0F, this.y + 15.0F, 7.0F, this.height - 20.0F - 2.0F, -1
         );
         boolean var24 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var2, var3, this.x + 239.0F, this.y + 15.0F, this.x + 246.0F, this.y + 15.0F + var15 - 2.0F);
         if (!this.CRORRHORORCIORRIHIIOHIIRRROICH && var21 && var24) {
            this.OIROCRCCIICIIRRRHCCIICOCHIHHHC = true;
         }

         if (this.OIROCRCCIICIIRRRHCCIICOCHIHHHC) {
            float var25 = (var3 - (this.y + 15.0F)) / (var15 - 2.0F);
            var25 = Math.max(Math.min(var25, 1.0F), 0.0F);
            this.option.IRRRHCCICRHCRIOOCIRHRIHHORHORI(var25);
         }

         float var48 = this.option.RHRHHHHIORRHHHHCIHHIRCOROCHOOH();
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, this.x + 244.5F, var43 + 1.0F - 1.75F + (var15 - 2.0F) * var48, 3.5F, -1
         );
         boolean var26 = this.option.CIORIRHIOORHOIRRIORCCHIHHCHRRH();
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(
            var1, this.x + 252.0F, this.y + 14.0F, 9.0F, this.height - 20.0F, 4.0F, var26 ? -1 : 1433892727
         );
         boolean var27 = this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var2, var3, this.x + 253.0F, this.y + 15.0F, this.x + 260.0F, this.y + 15.0F + var15 - 2.0F);
         if (var26) {
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
               var1, HOCCHIHRIROIHIRRORCCCCICIIHRHR, this.x + 253.0F, this.y + 15.0F, 7.0F, this.height - 20.0F - 2.0F, -1
            );
            if (!this.CRORRHORORCIORRIHIIOHIIRRROICH && var21 && var27) {
               this.IOOCRHHCRCORHRORHIIHCIHRCOORRH = true;
            }

            if (this.IOOCRHHCRCORHRORHIIHCIHRCOORRH) {
               float var28 = 1.0F - (var3 - (this.y + 15.0F)) / (var15 - 2.0F);
               var28 = Math.max(Math.min(var28, 1.0F), 0.0F);
               this.option.OCRRHOIHRICOCOOCCCCRCRRORRRIRR(var28);
            }

            float var50 = 1.0F - this.option.HIRORRCIHHIOCCORIRCHHHOIRCOOCI();
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
               var1, this.x + 258.5F, var43 + 1.0F - 1.75F + (var15 - 2.0F) * var50, 3.5F, -52429
            );
         }

         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1, this.x + 266.0F, this.y + 14.0F, 0.5F, this.height - 20.0F, 547529378
         );
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1, this.x + 314.0F, this.y + 14.0F, 0.5F, this.height - 20.0F, 547529378
         );
         com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
            var1, this.x + 295.0F, this.y + 14.0F, 0.5F, this.height - 20.0F, 547529378
         );

         for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var29 : this.HOHCIORICOCORHHHOOIHORCIRRCORH) {
            var29.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
         }

         for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var56 : this.OOCHCIHRIHRRHHOICORROHORIOOICR) {
            var56.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
         }

         for (OOOIOHCCCRHHIIRHHIORRIOIRORICO var57 : this.HHIOIRCHHICRRRROCRROHHIOOIIOCO) {
            var57.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
         }

         for (int var54 = 0; var54 < 6; var54++) {
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(
               var1, this.x + 301.0F, this.y + 15.0F + 10.0F * var54, 8.0F, 8.0F, 4.0F, 889192448
            );
         }

         for (int var55 = 0; var55 < 6; var55++) {
            for (int var58 = 0; var58 < 2; var58++) {
               com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(
                  var1, this.x + 318.5F + 10.0F * var58, this.y + 15.0F + 10.0F * var55, 8.0F, 8.0F, 4.0F, 889192448
               );
            }
         }

         if (!var21) {
            this.HOICIHHCCRIHICICHOCIOOCRROCCII = false;
            this.OIROCRCCIICIIRRRHCCIICOCHIHHHC = false;
            this.IOOCRHHCRCORHRORHIIHCIHRCOORRH = false;
         }

         this.CRORRHORORCIORRIHIIOHIIRRROICH = var21;
         if (var27 && !var26) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2, var3, this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("infoAlphaSupport", new Object[0]));
         }
      }
   }

   private boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(float var1, float var2, float var3, float var4, float var5, float var6) {
      return var1 >= var3 && var1 <= var5 && var2 >= var4 && var2 <= var6;
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      if (this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.isActive()) {
         this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2);
      }
   }

   @Override
   public boolean isEditing() {
      return this.CCIICHHIIHCHRHIRIORIOOHOOIOIRH.isActive();
   }

   @Override
   public void close() {
      OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getTextureManager().bridge$deleteTexture(this.IRCHCHOIICCIHCIIHOIICRROHHHOIH);
      this.CIIHOOCCOIIRCHCROORCOOCHIRHHCR = -1.0F;
   }

   @Generated
   public boolean isExtended() {
      return this.HRHRCHCROOICCOIHCRRIIIROIROIIC;
   }
}
