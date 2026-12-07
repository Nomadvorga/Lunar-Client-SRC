package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

public class IRIRRICCOHORHCCCIIOHOOCOIIROHI<T>
   extends HRHHIHCRCCIORIOOIIHROOIIRHIOHH<com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.IHRRIHORRHOCOIOROOCIHROHHCOIRH<T>> {
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR HCCCCOORRIOHOCOORCRRCIHRORHCRR = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
         "lunar", "icons/settings/arrow-left-18x18.png"
      ),
      4.5F
   );
   private final COCICIOHOOIIHHHIRCHORHIIHOHRIR OICCOOCHHROHIHIOHORIIRHIOOCRIH = new COCICIOHOOIIHHHIRCHORHIIHOHRIR(
      this,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
         "lunar", "icons/settings/arrow-right-18x18.png"
      ),
      4.5F
   );

   public IRIRRICCOHORHCCCIIOHOOCOIIROHI(
      com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.IHRRIHORRHOCOIOROOCIHROHHCOIRH<T> var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2
   ) {
      super(var1, var2);
      this.HCCCCOORRIOHOCOORCRRCIHRORHCRR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         int var4 = var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().indexOf(var1.get());
         if (var4 - 1 >= 0) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().get(var4 - 1));
            return true;
         } else {
            return false;
         }
      });
      this.OICCOOCHHROHIHIOHORIIRHIOOCRIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         int var4 = var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().indexOf(var1.get());
         if (var4 + 1 < var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().size()) {
            var1.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var1.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().get(var4 + 1));
            return true;
         } else {
            return false;
         }
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3) -> {
            if (this.HCCCCOORRIOHOCOORCRRCIHRORHCRR.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)) {
               return this.HCCCCOORRIOHOCOORCRRCIHRORHCRR.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x, var2x, var3);
            } else {
               return this.OICCOOCHHROHIHIOHORIIRHIOOCRIH.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x)
                  ? this.OICCOOCHHROHIHIOHORIIRHIOOCRIH.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x, var2x, var3)
                  : false;
            }
         }
      );
   }

   @Override
   public void COIRICIRIIORIRCORHOHICHOHHHRHO(float var1, float var2, float var3) {
      super.CRHICOOOCRHRIIHHOHHCRHICHIHROC(var1, var2, var3, this.getHeight());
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
      String var5 = "No Device Selected";
      if (this.option.get() != null) {
         var5 = this.option.get().toString();
      }

      if (var5.length() > 30) {
         var5 = var5.substring(0, 30) + "...";
      }

      float var6 = com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            var1,
            var5,
            this.x
               + this.width
               - com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
                  .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var5)
               - 10.0F,
            this.y + 2.5F,
            -1346256706
         );
      this.HCCCCOORRIOHOCOORCRRCIHRORHCRR
         .CICIOCIOOCROCIORCRHOHHRRIOOHHI(
            var6
               - com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
                  .HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var5)
               - 12.0F,
            this.y
         );
      this.OICCOOCHHROHIHIOHORIIRHIOOCRIH.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var6, this.y);
      com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.IOIHIHIRIIRRRICHOOIHRRHRHIOOCH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 1.5F, -4079426);
      this.HCCCCOORRIOHOCOORCRRCIHRORHCRR
         .IOCCCCHCCRCROCHROIRCHCHHHRIOHC(this.option.get() == null || this.option.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().indexOf(this.option.get()) == 0);
      this.HCCCCOORRIOHOCOORCRRCIHRORHCRR.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
      this.OICCOOCHHROHIHIOHORIIRHIOOCRIH
         .IOCCCCHCCRCROCHROIRCHCHHHRIOHC(
            this.option.get() == null
               || this.option.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().indexOf(this.option.get()) == this.option.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().size() - 1
         );
      this.OICCOOCHHROHIHIOHORIIRHIOOCRIH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4);
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
   }

   @Override
   public void close() {
   }
}
