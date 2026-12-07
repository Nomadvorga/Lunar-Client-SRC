package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.util.ORICIOIIIIIORCHCICCRHRORRRCCHR;
import java.util.function.BooleanSupplier;
import java.util.function.Consumer;
import java.util.function.Supplier;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.widgets.SearchField;

public class HCHOIHIRCROIOHHRHIOIOIOORRRIRC extends CRRRHIIOROHIIOHRHHHRHOHIHCROHC {
   private BooleanSupplier IIOICRORCRHHICHRCIROCRCICHIOCC = () -> false;
   private Consumer<Boolean> HCRCIOHRHROORIOROIIRICHHRHOCHO = var0 -> {};
   private BooleanSupplier ICIOIIRIOHICIHHOIROIIHIHRHIOCC = () -> true;
   private Supplier<String> CHHCIORCHCIIRIHOCRIORCOIRIHICI = () -> "";
   private Consumer<String> OICHHHHCCRIIHOOOORIROHHHIROIOC = var0 -> {};
   private String IORCRHOHCRRCHHRCCIRCCHRHCOIRCH = "/Command";
   private ORICIOIIIIIORCHCICCRHRORRRCCHR CROOCIRICIICOIHOCOHOOOCCHORROI;
   private SearchField HCIORIIOIHOHRIIHROIOHHIORHRRRH;

   public HCHOIHIRCROIOHHRHIOIOIOORRRIRC(GuiComponent var1, String var2) {
      super(
         var1,
         var2,
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC,
         false
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2x, var3) -> {
         if (this.isActive()) {
            boolean var4 = this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.containsPointer(var1x, var2x);
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1x, var2x, var3, var4);
            return var4;
         } else {
            return this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.dispatchSecondaryInput(var1x, var2x, var3);
         }
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3) -> {
         if (this.containsPointer(var1x, var2x) && var3 == 1) {
            this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
            this.HCRCIOHRHROORIOROIIRICHHRHOCHO.accept(false);
            this.OICHHHHCCRIIHOOOORIROHHHIROIOC.accept(this.IORCRHOHCRRCHHRCCIRCCHRHCOIRCH);
            this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(this.CHHCIORCHCIIRIHOCRIORCOIRIHICI.get(), true);
            this.setActive(this.IIOICRORCRHHICHRCIROCRCICHIOCC.getAsBoolean());
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(this.IIOICRORCRHHICHRCIROCRCICHIOCC.getAsBoolean());
            return true;
         }

         if (this.containsPointer(var1x, var2x) && this.ICIOIIRIOHICIHHOIROIIHIHRHIOCC.getAsBoolean()) {
            this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1x, var2x, var3, true);
            if (this.CROOCIRICIICOIHOCOHOOOCCHORROI != null) {
               this.CROOCIRICIICOIHOCOHOOOCCHORROI.accept(var1x, var2x, var3);
            }

            return true;
         } else {
            return false;
         }
      });
      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH = new SearchField(
         this,
         null,
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.HORROOCCIICCIRCIHICOROHOHIHICC,
         "",
         544831865,
         1081702777
      );
   }

   private void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(float var1, float var2, int var3, boolean var4) {
      if (var4) {
         this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.dispatchPrimaryInput(var1, var2, var3);
      } else {
         this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
      }

      this.HCRCIOHRHROORIOROIIRICHHRHOCHO.accept(this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.OIIHHRRIHCRRICCOOIOORIIROOCIRI());
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(this.IIOICRORCRHHICHRCIROCRCICHIOCC.getAsBoolean());
      this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(this.CHHCIORCHCIIRIHOCRIORCOIRIHICI.get(), true);
      this.setActive(this.IIOICRORCRHHICHRCIROCRCICHIOCC.getAsBoolean());
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.setBounds(var1, var2, var3, var4);
   }

   @Override
   public void setX(float var1) {
      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.setX(var1);
      super.setX(var1);
   }

   @Override
   public void setY(float var1) {
      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.setY(var1);
      super.setY(var1);
   }

   @Override
   public void CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(float var1) {
      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(var1);
      super.CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(var1);
   }

   @Override
   public void IICICHCOORCHOCOHHHRIICIRCOOROC(float var1) {
      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.IICICHCOORCHOCOHHHRIICIRCOOROC(var1);
      super.IICICHCOORCHOCOHHHRIICIRCOOROC(var1);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public void update() {
      if (this.isActive() && !this.IIOICRORCRHHICHRCIROCRCICHIOCC.getAsBoolean()) {
         OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(false);
         this.setActive(false);
      }

      String var1 = this.CHHCIORCHCIIRIHOCRIORCOIRIHICI.get();
      if (!this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.getText().equals(var1)) {
         this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.setText(var1);
         this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.ICCOICHROCRHRICRIIHRRHRIOOOIRO(0);
      }

      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.update();
      super.update();
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (this.IIOICRORCRHHICHRCIROCRCICHIOCC.getAsBoolean()) {
         if (var2 != com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE
            && var2 != com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RETURN) {
            this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.onTypedKey(var1, var2);
            this.OICHHHHCCRIIHOOOORIROHHHIROIOC.accept(this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.getText());
         } else {
            OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(false);
            this.HCRCIOHRHROORIOROIIRICHHRHOCHO.accept(false);
            this.setActive(false);
            this.HCIORIIOIHOHRIIHROIOHHIORHRRRH.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
         }
      }
   }

   @Override
   public void setActive(boolean var1) {
      this.RCHHCHIHOCHROCRROIHCHCCIHHHCCI().COCIOHCCRRICOHHIOOIRCRHRIIRIRC(var1);
      super.setActive(var1);
   }

   @Generated
   public BooleanSupplier IRHOHHRCORRRHRRIHHRCHIORIOCCHI() {
      return this.IIOICRORCRHHICHRCIROCRCICHIOCC;
   }

   @Generated
   public Consumer<Boolean> HRRCRRHCRORCIOCCIICOOIOOIOOROR() {
      return this.HCRCIOHRHROORIOROIIRICHHRHOCHO;
   }

   @Generated
   public BooleanSupplier IIIIOROCOORICHIHOICIIIIHORRICR() {
      return this.ICIOIIRIOHICIHHOIROIIHIHRHIOCC;
   }

   @Generated
   public Supplier<String> HHICHHICCCIHRHHROCHCHORCICCIHI() {
      return this.CHHCIORCHCIIRIHOCRIORCOIRIHICI;
   }

   @Generated
   public Consumer<String> ROOOCRICCCOCIIHCOCIIOORRRIIOHO() {
      return this.OICHHHHCCRIIHOOOORIROHHHIROIOC;
   }

   @Generated
   public String IOHICRIIICROHHRORHOOIIIHCCRICC() {
      return this.IORCRHOHCRRCHHRCCIRCCHRHCOIRCH;
   }

   @Generated
   public ORICIOIIIIIORCHCICCRHRORRRCCHR RHCHIRHRIROHHOROOOHCRIIOIOIHRO() {
      return this.CROOCIRICIICOIHOCOHOOOCCHORROI;
   }

   @Generated
   public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(BooleanSupplier var1) {
      this.IIOICRORCRHHICHRCIROCRCICHIOCC = var1;
   }

   @Generated
   public void ORRHOCCIOCCOHRHRRCRHRCROROCIOI(Consumer<Boolean> var1) {
      this.HCRCIOHRHROORIOROIIRICHHRHOCHO = var1;
   }

   @Generated
   public void HRIIORRRCCIIHRRIOHOHHIHROCIOHI(BooleanSupplier var1) {
      this.ICIOIIRIOHICIHHOIROIIHIHRHIOCC = var1;
   }

   @Generated
   public void IIOCHICCOCIOOHOOIRIROHRHHIOIHH(Supplier<String> var1) {
      this.CHHCIORCHCIIRIHOCRIORCOIRIHICI = var1;
   }

   @Generated
   public void CORCRIRHROCICICHRHCIRCIHRHCIIO(Consumer<String> var1) {
      this.OICHHHHCCRIIHOOOORIROHHHIROIOC = var1;
   }

   @Generated
   public void ICIOHRROCIRCRRCRCOIRHHHOIIOOOH(String var1) {
      this.IORCRHOHCRRCHHRCCIRCCHRHCOIRCH = var1;
   }

   @Generated
   public void ICOIIRIRRICCHHCCHRIHCHIROCOOHO(ORICIOIIIIIORCHCICCRHRORRRCCHR var1) {
      this.CROOCIRICIICOIHOCOHOOOCCHORROI = var1;
   }

   @Generated
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(SearchField var1) {
      this.HCIORIIOIHOHRIIHROIOHHIORHRRRH = var1;
   }

   @Generated
   public SearchField RCHHCHIHOCHROCRROIHCHCCIHHHCCI() {
      return this.HCIORIIOIHOHRIIHROIOHHIORHRRRH;
   }
}
