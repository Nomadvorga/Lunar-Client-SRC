package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import java.util.function.Function;
import lombok.Generated;
import org.apache.commons.lang3.StringUtils;

public abstract class CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   extends com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC
   implements com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
   private final com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO HRHHCRIHHHCHHICHIHICOORORIRIIO;
   private String text = "";
   private final String CRRRICHHICOOCIRHIHICHCIICHRHCC;
   private int color;
   private int RIHHIRHOIICIHOCHCRIOHOCRRHHICI;
   private int HRCOHCRICIHIROHOCRICHCRRCHICIO;
   private int IIORORCHRIICHOROHRHOIIHIOHHHRR = 256;
   private int RHIRHICCROROHOIOIIORORCCRRCHIH;
   private int CCCCRHCHCHIOICHIOOOOIRORHCCHHC;
   private int IIRCHCCORRIRHORCIHHORIORORROIR;
   private int HOOOHHHHIRORRIRHCHRHROROORICHO;
   private boolean HIRCIROIOIRRICROCORHHCIICRHOOI;
   private boolean IRCOCOHHHHHOICRRHOHCICRCHHCOHO = true;
   private boolean visible = true;
   private boolean ICCIOHIRCCHRHRHOCOROHOIIIICHOI = true;
   private boolean OHIIRHHOOOHIOIOOHHHIRICCHCORRO = true;
   private boolean isEnabled = true;
   private boolean OIROROCOIORCOIHOORCRRIICIHIOII = false;
   private Function<String, String> HRROCHIROICCRHOIHOOCICCOIRROII = var0 -> var0;
   private boolean HHRCRCROORHOORHICHCCRCHCIIOCII;
   private Runnable OCORIOCRRICHHHOCORCRRCHRIOIORC;
   private Runnable RHHIRORHCCOIORICHCOHRIIIHOCHOO;
   public Runnable HHHOCCICOHOCOIHOROIHCRIOCRORCR;
   private com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR CCIIRHOCCHOOCIIHIIORHIORCIRCRO = null;

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR var2,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var3,
      String var4,
      int var5,
      int var6
   ) {
      this(var1, var3, var4, var5, var6);
      this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO = var2;
   }

   public CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1,
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2,
      String var3,
      int var4,
      int var5
   ) {
      super(var1);
      this.HRHHCRIHHHCHHICHIHICOORORIRIIO = var2;
      this.CRRRICHHICOOCIRHIHICHCIICHRHCC = var3;
      this.color = var4;
      this.HRCOHCRICIHIROHOCRICHCRRCHICIO = 0;
      this.RIHHIRHOIICIHOCHCRIOHOCRRHHICI = var5;
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> {
            boolean var4x = this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var1x, var2x);
            if (this.IRCOCOHHHHHOICRRHOHCICRCHHCOHO && var3x == 1 && var4x) {
               this.setText("");
            }

            if (this.OHIIRHHOOOHIOIOOHHHIRICCHCORRO) {
               this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(var4x);
            }

            if (this.HHRCRCROORHOORHICHCCRCHCIIOCII && var3x == 0) {
               float var5x = var1x - this.x;
               if (this.ICCIOHIRCCHRHRHOCOROHOIIIICHOI) {
                  var5x -= 4.0F;
               }

               if (this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null) {
                  var5x -= 12.0F;
               }

               String var6 = this.HRHHCRIHHHCHHICHIHICOORORIRIIO
                  .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.text.substring(this.IIRCHCCORRIRHORCIHHORIORORROIR), this.IRCRCHIHRRCIIRIRHCRRIOCRIIRIRO());
               this.OOICCIORCRIRCCCHICHOOCHIOOORIC(
                  this.HRHHCRIHHHCHHICHIHICOORORIRIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6, var5x).length() + this.IIRCHCCORRIRHORCIHHORIORORROIR
               );
            }

            return true;
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2x, var3x) -> {
         if (this.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
            this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
         }

         return false;
      });
   }

   public void CCIRCCRHCIIRHRCHRRIOICCIHRIROC() {
      this.HOOOHHHHIRORRIRHCHRHROROORICHO++;
   }

   public void setText(String var1) {
      if (var1.length() > this.IIORORCHRIICHOROHRHOIIHIOHHHRR) {
         this.text = var1.substring(0, this.IIORORCHRIICHOROHRHOIIHIOHHHRR);
      } else {
         this.text = var1;
      }

      this.HOIHIIHOIHCHRHHCHHHCOOOROHHRIH();
   }

   public String getText() {
      return this.text;
   }

   public String CRORICRRRHHHRROORCOOCOIOIIIIIO() {
      int var1 = Math.min(this.RHIRHICCROROHOIOIIORORCCRRCHIH, this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
      int var2 = Math.max(this.RHIRHICCROROHOIOIIORORCCRRCHIH, this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
      return this.text.substring(var1, var2);
   }

   public void OROHIRHOOHCCHCCOIIOCRORIORRHRC(String var1) {
      String var2 = "";
      String var3 = com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR.CCCIRHHCRIIRRORHCICOIOOIICCCCI(var1);
      var3 = this.HRROCHIROICCRHOIHOOCICCOIRROII.apply(var3);
      int var4 = Math.min(this.RHIRHICCROROHOIOIIORORCCRRCHIH, this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
      int var5 = Math.max(this.RHIRHICCROROHOIOIIORORCCRRCHIH, this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
      int var6 = this.IIORORCHRIICHOROHRHOIIHIOHHHRR - this.text.length() - (var4 - this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC);
      if (this.text.length() > 0) {
         var2 = var2 + this.text.substring(0, var4);
      }

      int var7;
      if (var6 < var3.length()) {
         var2 = var2 + var3.substring(0, var6);
         var7 = var6;
      } else {
         var2 = var2 + var3;
         var7 = var3.length();
      }

      if (this.text.length() > 0 && var5 <= this.text.length()) {
         var2 = var2 + this.text.substring(var5);
      }

      this.text = var2;
      this.COIHOHIIRHHRROORIIRORHIOHHRCRO(var4 - this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC + var7);
   }

   public void HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(int var1) {
      if (!this.text.isEmpty()) {
         if (this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC != this.RHIRHICCROROHOIOIIORORCCRRCHIH) {
            this.OROHIRHOOHCCHCCOIIOCRORIORRHRC("");
         } else {
            this.IIROHCHIHCHRRIHCCHHHRIHIHICRII(this.IICRCIROHRRHRCCHOOOCCRHCRRRCRH(var1) - this.RHIRHICCROROHOIOIIORORCCRRCHIH);
         }
      }
   }

   public void IIROHCHIHCHRRIHCCHHHRIHIHICRII(int var1) {
      if (!this.text.isEmpty()) {
         if (this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC != this.RHIRHICCROROHOIOIIORORCCRRCHIH) {
            this.OROHIRHOOHCCHCCOIIOCRORIORRHRC("");
         } else {
            boolean var2 = var1 < 0;
            int var3 = var2 ? this.RHIRHICCROROHOIOIIORORCCRRCHIH + var1 : this.RHIRHICCROROHOIOIIORORCCRRCHIH;
            int var4 = var2 ? this.RHIRHICCROROHOIOIIORORCCRRCHIH : this.RHIRHICCROROHOIOIIORORCCRRCHIH + var1;
            String var5 = "";
            if (var3 >= 0) {
               var5 = this.text.substring(0, var3);
            }

            if (var4 < this.text.length()) {
               var5 = var5 + this.text.substring(var4);
            }

            this.text = var5;
            if (var2) {
               this.COIHOHIIRHHRROORIIRORHIOHHRCRO(var1);
            }
         }
      }
   }

   public int IICRCIROHRRHRCCHOOOCCRHCRRRCRH(int var1) {
      return this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(var1, this.RIOCHIIIHIOIHIRCHIOHIIRHRIHCIH());
   }

   public int IIOCHICCOCIOOHOOIRIROHRHHIOIHH(int var1, int var2) {
      return this.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var1, var2, true);
   }

   public int CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int var1, int var2, boolean var3) {
      boolean var4 = var1 < 0;
      int var5 = Math.abs(var1);

      for (int var6 = 0; var6 < var5; var6++) {
         if (!var4) {
            int var7 = this.text.length();
            var2 = this.text.indexOf(32, var2);
            if (var2 == -1) {
               var2 = var7;
            } else {
               while (var3 && var2 < var7 && this.text.charAt(var2) == ' ') {
                  var2++;
               }
            }
         } else {
            while (var3 && var2 > 0 && this.text.charAt(var2 - 1) == ' ') {
               var2--;
            }

            while (var2 > 0 && this.text.charAt(var2 - 1) != ' ') {
               var2--;
            }
         }
      }

      return var2;
   }

   public void COIHOHIIRHHRROORIIRORHIOHHRCRO(int var1) {
      this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC + var1);
   }

   public void OOICCIORCRIRCCCHICHOOCHIOOORIC(int var1) {
      this.RHIRHICCROROHOIOIIORORCCRRCHIH = var1;
      int var2 = this.text.length();
      if (this.RHIRHICCROROHOIOIIORORCCRRCHIH < 0) {
         this.RHIRHICCROROHOIOIIORORCCRRCHIH = 0;
      }

      if (this.RHIRHICCROROHOIOIIORORCCRRCHIH > var2) {
         this.RHIRHICCROROHOIOIIORORCCRRCHIH = var2;
      }

      this.OOHOHORRHICIRHROHCORROIIOIRICO(this.RHIRHICCROROHOIOIIORORCCRRCHIH);
      if (this.HHHOCCICOHOCOIHOROIHCRIOCRORCR != null) {
         this.HHHOCCICOHOCOIHOROIHCRIOCRORCR.run();
      }
   }

   public void HRCCHOORIIHHCRROROCRCRRIIHHHRR() {
      this.OOICCIORCRIRCCCHICHOOCHIOOORIC(0);
   }

   public void HOIHIIHOIHCHRHHCHHHCOOOROHHRIH() {
      this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.text.length());
   }

   public boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      if (!this.HHRCRCROORHOORHICHCCRCHCIIOCII) {
         return false;
      }

      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR var3 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OICHCOHRIHROHHICHRHIIOOHCIIOIH();
      switch (var1) {
         case '\u0001':
            this.HOIHIIHOIHCHRHHCHHHCOOOROHHRIH();
            this.OOHOHORRHICIRHROHCORROIIOIRICO(0);
            return true;
         case '\u0003':
            var3.HCHOROIRRCCORHROCICIRIIROCHCHR(this.CRORICRRRHHHRROORCOOCOIOIIIIIO());
            return true;
         case '\u0016':
            if (this.isEnabled) {
               this.OROHIRHOOHCCHCCOIIOCRORIORRHRC(var3.OCOORRHHHHCRHCIRCCHCCCORCRRRHO());
            }

            return true;
         case '\u0018':
            var3.HCHOROIRRCCORHROCICIRIIROCHCHR(this.CRORICRRRHHHRROORCOOCOIOIIIIIO());
            if (this.isEnabled) {
               this.OROHIRHOOHCCHCCOIIOCRORIORRHRC("");
            }

            return true;
         default:
            switch (var2) {
               case KEY_BACK:
                  if (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()) {
                     if (this.isEnabled) {
                        this.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(-1);
                     }
                  } else if (this.isEnabled) {
                     this.IIROHCHIHCHRRIHCCHHHRIHIHICRII(-1);
                  }

                  return true;
               case KEY_HOME:
                  if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                     .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT
                     )) {
                     this.OOHOHORRHICIRHROHCORROIIOIRICO(0);
                  } else {
                     this.HRCCHOORIIHHCRROROCRCRRIIHHHRR();
                  }

                  return true;
               case KEY_LEFT:
                  if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                     .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT
                     )) {
                     if (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()
                        )
                      {
                        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(-1, this.RORIHCOCCIIIHHCRHOHOIRIIHRHOHO()));
                     } else {
                        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.RORIHCOCCIIIHHCRHOHOIRIIHRHOHO() - 1);
                     }
                  } else if (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()
                     )
                   {
                     this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.IICRCIROHRRHRCCHOOOCCRHCRRRCRH(-1));
                  } else {
                     this.COIHOHIIRHHRROORIIRORHIOHHRCRO(-1);
                  }

                  return true;
               case KEY_RIGHT:
                  if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                     .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT
                     )) {
                     if (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()
                        )
                      {
                        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(1, this.RORIHCOCCIIIHHCRHOHOIRIIHRHOHO()));
                     } else {
                        this.OOHOHORRHICIRHROHCORROIIOIRICO(this.RORIHCOCCIIIHHCRHOHOIRIIHRHOHO() + 1);
                     }
                  } else if (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()
                     )
                   {
                     this.OOICCIORCRIRCCCHICHOOCHIOOORIC(this.IICRCIROHRRHRCCHOOOCCRHCRRRCRH(1));
                  } else {
                     this.COIHOHIIRHHRROORIIRORHIOHHRCRO(1);
                  }

                  return true;
               case KEY_END:
                  if (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                     .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                        com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LSHIFT
                     )) {
                     this.OOHOHORRHICIRHROHCORROIIOIRICO(this.text.length());
                  } else {
                     this.HOIHIIHOIHCHRHHCHHHCOOOROHHRIH();
                  }

                  return true;
               case KEY_DELETE:
                  if (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()) {
                     if (this.isEnabled) {
                        this.HRRIOCCRRHOHIRHCIHIRHHHRIORRCR(1);
                     }
                  } else if (this.isEnabled) {
                     this.IIROHCHIHCHRRIHCCHHHRIHIHICRII(1);
                  }

                  return true;
               case KEY_RETURN:
                  if (this.RHHIRORHCCOIORICHCOHRIIIHOCHOO != null) {
                     this.RHHIRORHCCOIORICHCOHRIIIHOCHOO.run();
                  }

                  return true;
               default:
                  boolean var4 = com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                        .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                           com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LMENU
                        )
                     || com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO()
                        .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                           com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RMENU
                        );
                  if (com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isCtrlKeyDown()
                     && !var4
                     && !com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.isShiftKeyDown()
                     )
                   {
                     switch (var2) {
                        case KEY_A:
                           this.HOIHIIHOIHCHRHHCHHHCOOOROHHRIH();
                           this.OOHOHORRHICIRHROHCORROIIOIRICO(0);
                           return true;
                        case KEY_C:
                           var3.HCHOROIRRCCORHROCICIRIIROCHCHR(this.CRORICRRRHHHRROORCOOCOIOIIIIIO());
                           return true;
                        case KEY_X:
                           var3.HCHOROIRRCCORHROCICIRIIROCHCHR(this.CRORICRRRHHHRROORCOOCOIOIIIIIO());
                           if (this.isEnabled) {
                              this.OROHIRHOOHCCHCCOIIOCRORIORRHRC("");
                           }

                           return true;
                        case KEY_V:
                           if (this.isEnabled) {
                              this.OROHIRHOOHCCHCCOIIOCRORIORRHRC(var3.OCOORRHHHHCRHCIRCCHCCCORCRRRHO());
                           }

                           return true;
                     }
                  }

                  String var5 = String.valueOf(var1);
                  String var6 = this.HRROCHIROICCRHOIHOOCICCOIRROII.apply(var5);
                  if (!var6.equals(var5) && !com.moonsworth.lunar.client.util.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1)) {
                     return false;
                  } else {
                     if (this.isEnabled) {
                        this.OROHIRHOOHCCHCCOIIOCRORIORRHRC(Character.toString(var1));
                     }

                     return true;
                  }
            }
      }
   }

   public abstract void CORCRIRHROCICICHRHCIRCIHRHCIIO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1
   );

   public void ORROHCOIIRHIHRRRICICIHOOCIOIRO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1
   ) {
      if (this.isVisible()) {
         if (this.HRRRIRCCRHIHHHCORHCCHIIRRRHROR()) {
            this.CORCRIRHROCICICHRHCIRCIHRHCIIO(var1);
         }

         int var2 = this.RHIRHICCROROHOIOIIORORCCRRCHIH - this.IIRCHCCORRIRHORCIHHORIORORROIR;
         int var3 = this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC - this.IIRCHCCORRIRHORCIHHORIORORROIR;
         String var4 = this.HRHHCRIHHHCHHICHIHICOORORIRIIO
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.text.substring(this.IIRCHCCORRIRHORCIHHORIORORROIR), this.IRCRCHIHRRCIIRIRHCRRIOCRIIRIRO());
         boolean var5 = var2 >= 0 && var2 <= var4.length();
         boolean var6 = this.HHRCRCROORHOORHICHCCRCHCIIOCII && this.HOOOHHHHIRORRIRHCHRHROROORICHO / 6 % 2 == 0 && var5;
         float var7 = this.ICCIOHIRCCHRHRHOCOROHOIIIICHOI ? this.x + 4.0F + (this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null ? 12 : 0) : this.x;
         float var8 = this.ICCIOHIRCCHRHRHOCOROHOIIIICHOI ? this.y + (this.height - 8.0F) / 2.0F : this.y;
         float var9 = var7;
         if (var3 > var4.length()) {
            var3 = var4.length();
         }

         if (this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null) {
            com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               var1, this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO, 2.75F, this.x + 7.0F, this.y + 4.5F, 872415231
            );
         }

         if (var4.length() > 0) {
            String var10 = var5 ? var4.substring(0, var2) : var4;
            var9 = this.HRHHCRIHHHCHHICHIHICOORORIRIIO
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
                  var1, this.OIROROCOIORCOIHOORCRRIICIHIOII ? StringUtils.repeat('*', var10.length()) : var10, var7, var8, -1862270977
               );
         } else if (!this.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
            this.HRHHCRIHHHCHHICHIHICOORORIRIIO
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
                  var1, this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.CRRRICHHICOOCIRHIHICHCIICHRHCC, new Object[0]), var7, var8, 822083583
               );
         }

         boolean var13 = this.RHIRHICCROROHOIOIIORORCCRRCHIH < this.text.length() || this.text.length() >= this.getMaxStringLength();
         float var11 = var9;
         if (!var5) {
            var11 = var2 > 0 ? var7 + this.width - 8.0F : var7;
         } else if (var13) {
            var11 = var9 - 1.0F;
            var9--;
         }

         if (var4.length() > 0 && var5 && var2 < var4.length()) {
            String var12 = var4.substring(var2);
            this.HRHHCRIHHHCHHICHIHICOORORIRIIO
               .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
                  var1, this.OIROROCOIORCOIHOORCRRIICIHIOII ? StringUtils.repeat('*', var12.length()) : var12, var9 + 2.0F, var8, -1862270977
               );
         }

         if (var6) {
            if (var13) {
               com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                  var1, var11 + 1.5F, var8 + 1.0F, var11 + 2.0F, var8 + 3.0F + this.HRHHCRIHHHCHHICHIHICOORORIRIIO.getHeight(), -3092272
               );
            } else {
               this.HRHHCRIHHHCHHICHIHICOORORIRIIO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, "_", var11, var8, -1862270977);
            }
         }

         if (var3 != var2) {
            float var14 = var7 + this.HRHHCRIHHHCHHICHIHICOORORIRIIO.HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var4.substring(0, var3));
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
               var1, var11, var8 - 1.0F + 2.0F, var14 - 1.0F, var8 + 1.0F + this.HRHHCRIHHHCHHICHIHICOORORIRIIO.getHeight() + 2.0F
            );
         }
      }
   }

   private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      float var4,
      float var5
   ) {
      if (var2 < var4) {
         float var6 = var2;
         var2 = var4;
         var4 = var6;
      }

      if (var3 < var5) {
         float var7 = var3;
         var3 = var5;
         var5 = var7;
      }

      if (var4 > this.x + this.width) {
         var4 = this.x + this.width;
      }

      if (var2 > this.x + this.width) {
         var2 = this.x + this.width;
      }

      var1.CICOHICROHIIIHCOIIROCCICOHOIHI();
      com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOOIOHCCCRHHIIRHHIORRIOIRORICO(
         var1, var2, var3, var4 - var2, var5 - var3, -16776961
      );
      var1.ORHRRCORORRHIRIHHHICIOORIHOOIR();
   }

   public void COCIOHCCRRICOHHIOOIRCRHRIIRIRC(boolean var1) {
      if (var1 && !this.HHRCRCROORHOORHICHCCRCHCIIOCII) {
         this.HOOOHHHHIRORRIRHCHRHROROORICHO = 0;
      }

      if (var1 && this.OCORIOCRRICHHHOCORCRRCHRIOIORC != null) {
         this.OCORIOCRRICHHHOCORCRRCHRIOIORC.run();
      }

      this.HHRCRCROORHOORHICHCCRCHCIIOCII = var1;
   }

   public boolean OIIHHRRIHCRRICCOOIOORIIROOCIRI() {
      return this.HHRCRCROORHOORHICHCCRCHCIIOCII;
   }

   public float IRCRCHIHRRCIIRIRHCRRIOCRIIRIRO() {
      return this.HRRRIRCCRHIHHHCORHCCHIIRRRHROR()
         ? this.width - 8.0F - (this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null ? 12 : 0)
         : this.width - 6.0F - (this.CCIIRHOCCHOOCIIHIIORHIORCIRCRO != null ? 18 : 0);
   }

   public void OOHOHORRHICIRHROHCORROIIOIRICO(int var1) {
      int var2 = this.text.length();
      if (var1 > var2) {
         var1 = var2;
      }

      if (var1 < 0) {
         var1 = 0;
      }

      this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC = var1;
      if (this.HRHHCRIHHHCHHICHIHICOORORIRIIO != null) {
         if (this.IIRCHCCORRIRHORCIHHORIORORROIR > var2) {
            this.IIRCHCCORRIRHORCIHHORIORORROIR = var2;
         }

         float var3 = this.IRCRCHIHRRCIIRIRHCRRIOCRIIRIRO();
         String var4 = this.HRHHCRIHHHCHHICHIHICOORORIRIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.text.substring(this.IIRCHCCORRIRHORCIHHORIORORROIR), var3);
         int var5 = var4.length() + this.IIRCHCCORRIRHORCIHHORIORORROIR;
         if (var1 == this.IIRCHCCORRIRHORCIHHORIORORROIR) {
            this.IIRCHCCORRIRHORCIHHORIORORROIR = this.IIRCHCCORRIRHORCIHHORIORORROIR
               - this.HRHHCRIHHHCHHICHIHICOORORIRIIO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.text, var3, true).length();
         }

         if (var1 > var5) {
            this.IIRCHCCORRIRHORCIHHORIORORROIR += var1 - var5;
         } else if (var1 <= this.IIRCHCCORRIRHORCIHHORIORORROIR) {
            this.IIRCHCCORRIRHORCIHHORIORORROIR = this.IIRCHCCORRIRHORCIHHORIORORROIR - (this.IIRCHCCORRIRHORCIHHORIORORROIR - var1);
         }

         if (this.IIRCHCCORRIRHORCIHHORIORORROIR < 0) {
            this.IIRCHCCORRIRHORCIHHORIORORROIR = 0;
         }

         if (this.IIRCHCCORRIRHORCIHHORIORORROIR > var2) {
            this.IIRCHCCORRIRHORCIHHORIORORROIR = var2;
         }
      }
   }

   @Override
   public void update() {
      this.CCIRCCRHCIIRHRCHRRIOICCIHRIROC();
   }

   @Override
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      this.ORROHCOIIRHIHRRRICICIHOOCIOIRO(var1);
      if (this.COCIOCRRHIIRIROIHICIROOIIHCHIR(var2, var3)) {
         com.moonsworth.lunar.client.util.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            com.moonsworth.lunar.client.util.IHRRIHORRHOCOIOROOCIHROHHCOIRH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.IBEAM
         );
      }
   }

   @Override
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
      char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2
   ) {
      if (var2 == com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE) {
         this.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
      }

      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2);
   }

   @Override
   public void close() {
   }

   @Override
   public boolean isEditing() {
      return this.HHRCRCROORHOORHICHCCRCHCIIOCII;
   }

   @Generated
   public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(int var1) {
      this.color = var1;
   }

   @Generated
   public void CIROCHRHRCOOIIRIOROIOICOOHHORH(int var1) {
      this.RIHHIRHOIICIHOCHCRIOHOCRRHHICI = var1;
   }

   @Generated
   public void OICOICRCRHCRORHRCCOCRRHROCOORR(int var1) {
      this.HRCOHCRICIHIROHOCRICHCRRCHICIO = var1;
   }

   @Generated
   public int getColor() {
      return this.color;
   }

   @Generated
   public int OCCOOIIOHCOIHHOOCRRRHICICCIOHH() {
      return this.RIHHIRHOIICIHOCHCRIOHOCRRHHICI;
   }

   @Generated
   public int OHRROCORRIOOOICCOHCOOCIHIIRHRO() {
      return this.HRCOHCRICIHIROHOCRICHCRRCHICIO;
   }

   @Generated
   public void RCRCOHOIRHIIRIIIOOOHIIHOCIICRI(int var1) {
      this.IIORORCHRIICHOROHRHOIIHIOHHHRR = var1;
   }

   @Generated
   public int getMaxStringLength() {
      return this.IIORORCHRIICHOROHRHOIIHIOHHHRR;
   }

   @Generated
   public int RIOCHIIIHIOIHIRCHIOHIIRHRIHCIH() {
      return this.RHIRHICCROROHOIOIIORORCCRRCHIH;
   }

   @Generated
   public int RORIHCOCCIIIHHCRHOHOIRIIHRHOHO() {
      return this.CCCCRHCHCHIOICHIOOOOIRORHCCHHC;
   }

   @Generated
   public void ICCOICHROCRHRICRIIHRRHRIOOOIRO(int var1) {
      this.IIRCHCCORRIRHORCIHHORIORORROIR = var1;
   }

   @Generated
   public boolean RRCHHHOHHHHORCCOCRRHRICCCCCOOO() {
      return this.HIRCIROIOIRRICROCORHHCIICRHOOI;
   }

   @Generated
   public void RHCICIHCRHOOHCHOIHIIHRCOOHIIIO(boolean var1) {
      this.HIRCIROIOIRRICROCORHHCIICRHOOI = var1;
   }

   @Generated
   public boolean CRHOHHRRHHCCCOIROIOOHORORRRHOC() {
      return this.IRCOCOHHHHHOICRRHOHCICRCHHCOHO;
   }

   @Generated
   public void IHCRIIRRIRRHRCIOCRHICOICCIOCCH(boolean var1) {
      this.IRCOCOHHHHHOICRRHOHCICRCHHCOHO = var1;
   }

   @Generated
   public boolean isVisible() {
      return this.visible;
   }

   @Generated
   public void setVisible(boolean var1) {
      this.visible = var1;
   }

   @Generated
   public boolean HRRRIRCCRHIHHHCORHCCHIIRRRHROR() {
      return this.ICCIOHIRCCHRHRHOCOROHOIIIICHOI;
   }

   @Generated
   public boolean RHHOCIHRROHOORIIOOOOIROIICICCC() {
      return this.OHIIRHHOOOHIOIOOHHHIRICCHCORRO;
   }

   @Generated
   public void setEnabled(boolean var1) {
      this.isEnabled = var1;
   }

   @Generated
   public void OIICHCHIHRRRIHHRCRHCRIIROIRRHI(boolean var1) {
      this.OIROROCOIORCOIHOORCRRIICIHIOII = var1;
   }

   @Generated
   public void OOOIOHCCCRHHIIRHHIORRIOIRORICO(Function<String, String> var1) {
      this.HRROCHIROICCRHOIHOOCICCOIRROII = var1;
   }

   @Generated
   public void HHIICHROIRHHCIRCIIOCOOHICCRIOC(Runnable var1) {
      this.OCORIOCRRICHHHOCORCRRCHRIOIORC = var1;
   }

   @Generated
   public void HRCICCIHHCRCROOIHHCIIHRHOIHOOI(Runnable var1) {
      this.RHHIRORHCCOIORICHCOHRIIIHOCHOO = var1;
   }
}
