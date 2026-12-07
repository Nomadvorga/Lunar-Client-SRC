package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.util.List;

public class OCOCOCCRHCHOHCCHOROCHRHOIIIIRR
   extends HRHHIHCRCCIORIOOIIHROOIIRHIOHH<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.RRHICHRIRRRCORIIIOICHIOIROCCRO> {
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR OOOCHRRCHHCRRIHCCOHCRIIROCHOIO = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
         "lunar", "icons/settings/arrow-left-18x18.png"
      ),
      4.5F
   );
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR RICOROICCCOORCOICRCICIHHHRHOCI = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
         "lunar", "icons/settings/arrow-right-18x18.png"
      ),
      4.5F
   );

   public OCOCOCCRHCHOHCCHOROCHRHOIIIIRR(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.RRHICHRIRRRCORIIIOICHIOIROCCRO var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      super(var1, var2);
      this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         List var4;
         try {
            var4 = var1.IHRRICHHHICOOCIOHICRROOHIROHIR().call();
         } catch (Exception var6) {
            throw new RuntimeException(var6);
         }

         if (var4.isEmpty()) {
            return true;
         }

         int var5 = Math.max(0, var4.indexOf(var1.get()));
         if (var5 - 1 < 0) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((String)var4.get(var4.size() - 1));
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((String)var4.get(var5 - 1));
         }

         return true;
      });
      this.RICOROICCCOORCOICRCICIHHHRHOCI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         List var4;
         try {
            var4 = var1.IHRRICHHHICOOCIOHICRROOHIROHIR().call();
         } catch (Exception var6) {
            throw new RuntimeException(var6);
         }

         if (var4.isEmpty()) {
            return true;
         }

         int var5 = Math.max(0, var4.indexOf(var1.get()));
         if (var5 + 1 >= var4.size()) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((String)var4.get(0));
         } else {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR((String)var4.get(var5 + 1));
         }

         return true;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3) -> {
            if (this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)) {
               return this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x, var2x, var3);
            } else {
               return this.RICOROICCCOORCOICRCICIHHHRHOCI.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)
                  ? this.RICOROICCCOORCOICRCICIHHHRHOCI.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x, var2x, var3)
                  : false;
            }
         }
      );
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2, float var3) {
      super.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1, var2, var3, this.getHeight());
      this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 155.0F, var2);
      this.RICOROICCCOORCOICRCICIHHHRHOCI.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var3 - 30.0F, var2);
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
      this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
      this.RICOROICCCOORCOICRCICIHHHRHOCI.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
      String var5 = this.option.CRCOROOOROOHHHCOCCORICIRHIOOOI() != null
         ? this.option.CRCOROOOROOHHHCOCCORICIRHIOOOI().apply(this.option.get())
         : this.option.get();
      if (com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
            .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var5)
         > 110.0F) {
         var5 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
               .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                  var5,
                  110.0F
                     - com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
                        .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR("...")
               )
            + "...";
      }

      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
         .HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var5, this.x + this.width - 84.0F, this.y + 2.5F, -1346256706);
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
   }

   @Override
   public void close() {
   }

   @Override
   public boolean CORCRIRHROCICICHRHCIRCIHRHCIIO(float var1, float var2) {
      return this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2) && var1 < this.OOOCHRRCHHCRRIHCCOHCRIIROCHOIO.getX() - 5.0F;
   }
}
