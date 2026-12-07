package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HHIICHROIRHHCIRCIIOCOOHICCRIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import lombok.Generated;

public abstract class HRIIORRRCCIIHRRIOHOHHIHROCIOHI<T extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC>
   extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   implements CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
   protected List<T> CCCICCRHORIRCCORRRCIHCIOIICOII = Collections.synchronizedList(this.ORRRHRHIOORIRIOHCIIOCOHHOICRIH());
   private boolean RRROCHHCORIIHHIOOOHHCOHHRIORHC;
   protected HHIICHROIRHHCIRCIIOCOOHICCRIOC RORRHCHHHRHRORRRCOORIRRCOCIHIC;

   public HRIIORRRCCIIHRRIOHOHHIHROCIOHI(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1) {
      super(var1);
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         (var1x, var2, var3) -> {
            if (this.HHHIHHHCCHIORIOORIHOICHOORCOOR(var1x, var2, var3)) {
               return true;
            }

            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               if (var5.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2)
                  && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var1x, var2)
                  && var5.ORROHCOIIRHIHRRRICICIHOOCIOIRO(var1x, var2, var3)) {
                  ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
                  return true;
               }
            }

            return false;
         }
      );
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2, var3) -> {
            if (this.RCRCIRCCHIIHOCCRRICHICCCRHRHIH(var1x, var2, var3)) {
               return true;
            }

            for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               if (var5.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2)
                  && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5, var1x, var2)
                  && var5.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1x, var2, var3)) {
                  ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
                  return true;
               }
            }

            return false;
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2, var3) -> {
         if (this.CCHRCIIOCOOCHICHORRHRRORCHOIOH(var1x, var2, var3)) {
            return true;
         }

         for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
            if (!var5.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2) && var5.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1x, var2, var3)) {
               return true;
            }
         }

         return false;
      });
   }

   protected boolean HHHIHHHCCHIORIOORIHOICHOORCOOR(float var1, float var2, int var3) {
      if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null
         && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)
         && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var1, var2)
         && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.ORROHCOIIRHIHRRRICICIHOOCIOIRO(var1, var2, var3)) {
         ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
         if (this.RRROCHHCORIIHHIOOOHHCOHHRIORHC) {
            this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = null;
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean RCRCIRCCHIIHOCCRRICHICCCRHRHIH(float var1, float var2, int var3) {
      if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null
         && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)
         && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var1, var2)
         && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3)) {
         ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
         if (this.RRROCHHCORIIHHIOOOHHCOHHRIORHC) {
            this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = null;
         }

         return true;
      } else {
         return false;
      }
   }

   protected boolean CCHRCIIOCOOCHICHORRHRRORCHOIOH(float var1, float var2, int var3) {
      if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null) {
         if (!this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)
            && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)
            && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var1, var2)
            && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1, var2, var3)) {
            ICOIIRIRRICCHHCCHRIHCHIROCOOHO.COIIRORIOORICRRHCHOIHICHOIHOOR();
            if (this.RRROCHHCORIIHHIOOOHHCOHHRIORHC) {
               this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = null;
            }

            return true;
         }

         if (!this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1, var2)) {
            this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = null;
            this.RRROCHHCORIIHHIOOOHHCOHHRIORHC = true;
         }
      }

      return false;
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(HHIICHROIRHHCIRCIIOCOOHICCRIOC var1) {
      this.RORRHCHHHRHRORRRCOORIRRCOCIHIC = var1;
   }

   protected abstract List<T> ORRRHRHIOORIRIOHCIIOCOHHOICRIH();

   @Override
   public void update() {
      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         if (var2.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var2.update();
         }
      }
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var6 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         if (var6.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var6.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4 && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6, var2, var3));
         }
      }

      if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null) {
         this.RORRHCHHHRHRORRRCOORIRRCOCIHIC
            .CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2, var3, var4 && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var2, var3));
      }
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var4 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         if (var4.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var4.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, var2);
         }
      }
   }

   @Override
   public boolean OHCHCIIRRHCIOICIRRHHCRICOHCIOO(int var1) {
      if (super.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1)) {
         return true;
      }

      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         if (var3.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO() && var3.OHCHCIIRRHCIOICIRRHHCRICOHCIOO(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void close() {
      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var2 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         if (var2.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var2.close();
         }
      }
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, float var2, float var3, CIOOHHCHIIHOOIIRRIIHHRCOICOIOC... var4) {
      List var5 = Arrays.asList(var4);
      if (var1 == this.RORRHCHHHRHRORRRCOORIRRCOCIHIC) {
         return true;
      }

      boolean var6 = true;

      for (int var7 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.size() - 1; var7 >= 0; var7--) {
         CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var8 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.get(var7);
         if (var8 == var1) {
            break;
         }

         if (!var5.contains(var8)) {
            if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null && this.RORRHCHHHRHRORRRCOORIRRCOCIHIC.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)) {
               var6 = false;
               break;
            }

            if (var8.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)) {
               var6 = false;
               break;
            }
         }
      }

      return var6;
   }

   @Override
   public boolean isEditing() {
      return this.CCCICCRHORIRCCORRRCIHCIOIICOII
         .stream()
         .filter(var0 -> var0 instanceof CRRRHIIOROHIIOHRHHHRHOHIHCROHC)
         .anyMatch(var0 -> ((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var0).isEditing());
   }

   public float IRHIHCICOOCRICRRHCIOOIRCOOIOIH() {
      float var1 = 0.0F;
      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentScreen() instanceof CORCRIRHROCICICHRHCIRCIHRHCIIO var2) {
         if (var2.HOCOICHCHHHCIOHCIIIOOCCRHOHCCO() instanceof ICOIIRIRRICCHHCCHRIHCHIROCOOHO var6) {
            var1 = var6.RIOICRRCIHCOORIOHIRHCIHOHOIHOI();
         } else if (var2.HOCOICHCHHHCIOHCIIIOOCCRHOHCCO() instanceof com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var4
            )
          {
            var1 = var4.RIOICRRCIHCOORIOHIRHCIHOHOIHOI();
         } else {
            var1 = var2.HOCOICHCHHHCIOHCIIIOOCCRHOHCCO().getHeight();
         }
      }

      return var1;
   }

   public <C> List<C> IHRRIHORRHOCOIOROOCIHROHHCOIRH(Class<C> var1) {
      return this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.CCCICCRHORIRCCORRRCIHCIOIICOII, var1);
   }

   private <C> List<C> CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(List<? extends CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> var1, Class<C> var2) {
      ArrayList var3 = new ArrayList();

      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var5 : var1) {
         if (var5.getClass().equals(var2)) {
            var3.add(var5);
         }

         if (var5 instanceof com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var6
            )
          {
            var3.addAll(this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6.ICHCCIHRRRICCCRIHCHIIRICHCIOOI(), var2));
         }
      }

      return var3;
   }

   @Generated
   public List<T> OHCOCCHIHOHHICHOOIICIOHRCHOHIH() {
      return this.CCCICCRHORIRCCORRRCIHCIOIICOII;
   }

   @Generated
   public void CCIOOIIHCICRRIRHCOHCOIOCORRIRC(List<T> var1) {
      this.CCCICCRHORIRCCORRRCIHCIOIICOII = var1;
   }

   @Generated
   public void IRRHOCROIIICHCOICOCCCHIOROOHIO(boolean var1) {
      this.RRROCHHCORIIHHIOOOHHCOHHRIORHC = var1;
   }

   @Generated
   public HHIICHROIRHHCIRCIIOCOOHICCRIOC CRCOCIIORHIRRRHICRIOOICHHHORHI() {
      return this.RORRHCHHHRHRORRRCOORIRRCOCIHIC;
   }
}
