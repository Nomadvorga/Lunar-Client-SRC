package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.util.ArrayList;
import java.util.List;

public class HRCICCIHHCRCROOIHHCIIHRHOIHOOI<T extends Number & Comparable<T>>
   extends HRHHIHCRCCIORIOOIIHROOIIRHIOHH<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OICHIRCRICRRCCOCCIRIIOCOOHOHCR<T>>
   implements com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
   private final List<HCHOIHIRCROIOHHRHIOIOIOORRRIRC> RRRRRHCHCCOHIIRCIROCICOOCIROOI = new ArrayList<>();

   public HRCICCIHHCRCROOIHHCIIHRHOIHOOI(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OICHIRCRICRRCCOCCIRIIOCOOHOHCR<T> var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      super(var1, var2);

      for (int var3 = 0; var3 < ((List)var1.get()).size(); var3++) {
         HCHOIHIRCROIOHHRHIOIOIOORRRIRC var4 = new HCHOIHIRCROIOHHRHIOIOIOORRRIRC(this, this.option.OHRRICRIICRHOHORRHRRRCCOHHROIH(var3));
         var4.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(var4::getText);
         var4.CORCRIRHROCICICHRHCIRCIHRHCIIO(
            var2x -> {
               int var3x = var2x.indexOf(46);
               if (var3x >= 0) {
                  int var4x = var2x.indexOf(46, var3x + 1);
                  if (var4x >= 0) {
                     return;
                  }
               }

               var2x = (var2x.startsWith("-") ? "-" : "") + var2x.replaceAll("[^0-9.]", "");
               var2x = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC
                  .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var2x, 50.0);
               var4.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var2x, true);
               this.ICCRHHOROIIOOIIRHCOOIRICIRRHHI();
            }
         );
         var4.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var2x -> {
            if (!var2x) {
               try {
                  ArrayList var3x = new ArrayList();

                  for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var5 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
                     var3x.add(Double.parseDouble(var5.getText()));
                  }

                  var1.IROHHIRHRCOOHRHIOOCRHCHHIIRRII(var3x);
               } catch (NumberFormatException var6) {
               }
            }
         });
         this.RRRRRHCHCCOHIIRCIROCICOOCIROOI.add(var4);
      }

      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3x, var4x) -> {
         int var5 = 0;

         for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var7 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
            if (var7.isActive()) {
               if (var7.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2x, var3x)) {
                  var7.CORCRIRHROCICICHRHCIRCIHRHCIIO(var2x, var3x, var4x);
                  return true;
               }

               var7.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(() -> false);
               var7.HRRCRRHCRORCIOCCIICOOIOOIOOROR().accept(false);
               return true;
            }

            if (var7.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2x, var3x) && !var7.isActive()) {
               var7.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var1.OHRRICRIICRHOHORRHRRRCCOHHROIH(var5), true);
               var7.HRRCRRHCRORCIOCCIICOOIOOIOOROR().accept(true);
               var7.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(() -> true);
               var7.setActive(true);
               return true;
            }

            var5++;
         }

         return false;
      });
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2x, var3x) -> {
         for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var5 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
            if (var5.isActive() && !var5.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)) {
               var5.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(() -> false);
               var5.HRRCRRHCRORCIOCCIICOOIOOIOOROR().accept(false);
               return true;
            }
         }

         return false;
      });
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2, float var3) {
      super.COIRICIRIIORIRCORHOHICHOHHHRHO(var1, var2, var3);
      int var4 = Math.min((int)this.height, 12);

      for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var6 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
         var6.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1 + var3 / 3.0F, var2 + (this.height - var4) / 2.0F, 16.0F, var4);
         var1 += 20.0F;
      }

      this.ICCRHHOROIIOOIIRHCOOIRICIRRHHI();
   }

   private void ICCRHHOROIIOOIIRHCOOIRICIRRHHI() {
      int var1 = 0;

      for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var3 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
         float var4 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC
               .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var3.getText())
            + 12.0F;
         if (var4 < 16.0F) {
            var4 = 16.0F;
         }

         if (var4 > 60.0F) {
            var4 = 60.0F;
         }

         var3.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(var4);
         var3.setX(var1 + this.x + this.width / 3.0F);
         var3.RCHHCHIHOCHROCRROIHCHCCIHHHCCI().ICCOICHROCRHRICRIIHRRHRIOOOIRO(0);
         var1 += (int)(var3.getWidth() + 4.0F);
      }
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 14.0F;
   }

   @Override
   public boolean COIRIRRHOOOIHCRHCHOCOHOHRIIHCC() {
      return false;
   }

   @Override
   public void update() {
      for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var2 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
         var2.update();
         if (var2.isActive() && !var2.IRHOHHRCORRRHRRIHHRCHIORIOCCHI().getAsBoolean()) {
            com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
               .CRHICOOOCRHRIIHHOHHCRHICHIHROC(false);
            var2.setActive(false);
         }
      }
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      int var5 = 0;
      float var6 = this.x;

      for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var8 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
         if (var8.isActive()) {
            var8.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
         } else {
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var9 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HHHHRRICCHOCHHOCOHOCICCOORRRRC();
            String var10 = this.option.OHRRICRIICRHOHORRHRRRCCOHHROIH(var5);
            float var11 = var9.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var10);
            var9.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var10, var6 + this.width / 3.0F, this.y + this.height / 2.0F - var9.getHeight() / 2 - 2.0F, -1879048193);
            var6 += var11 + 10.0F;
         }

         var5++;
      }
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var4 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
         var4.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2);
      }
   }

   @Override
   public boolean isEditing() {
      for (HCHOIHIRCROIOHHRHIOIOIOORRRIRC var2 : this.RRRRRHCHCCOHIIRCIROCICOOCIROOI) {
         if (var2.isActive()) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void close() {
   }
}
