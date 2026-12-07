package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import java.util.ArrayList;
import java.util.List;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.GuiContainer;
import recovered.nativegui.base.NativeScreenAndDraw;

public abstract class ORRHOCCIOCCOHRHRRCRHRCROROCIOI extends GuiContainer<GuiComponent> {
   private String title;
   private boolean OHIHOCRIRCOHCORHCIRIHIRRICCHIO = true;
   private boolean IIIIIHRIRRIICICOOIOCIIRCOIIIHI = true;
   private int RHIOCCHHIHOIHHIRCCICIIOHROORRO = Integer.MIN_VALUE;

   public ORRHOCCIOCCOHRHRRCRHRCROROCIOI(GuiComponent var1, String var2) {
      super(var1);
      this.title = var2;
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      this.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var1, var2, var3, var4);
   }

   public abstract void COOCOOOHIOOOOCHRIRIRORHOHIOCHR(float var1, float var2, float var3, float var4);

   @Override
   protected List<GuiComponent> ORRRHRHIOORIRIOHCIIOCOHHOICRIH() {
      return new ArrayList<>();
   }

   @Override
   public void update() {
      super.update();
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      if (this.IIIIIHRIRRIICICOOIOCIIRCOIIIHI) {
         NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x, this.y + 24.0F, this.width, 0.5F, 553648127);
         NativeScreenAndDraw.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var1, this.x, this.y + 1.0F, this.width, 23.0F, 5.0F, 620756992);
      }

      if (this.OHIHOCRIRCOHCORHCIRIHIRRICCHIO) {
         NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x, this.y + this.height - 30.0F, this.width, 0.5F, 553648127);
         NativeScreenAndDraw.OOOIOHCCCRHHIIRHHIORRIOIRORICO(var1, this.x, this.y + this.height - 29.5F, this.width, 28.5F, 5.0F, 1157627904);
      }

      NativeScreenAndDraw.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, this.x - 1.0F, this.y, this.width + 2.0F, this.height, 4.0F, 1073741824);
      NativeScreenAndDraw.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, this.x, this.y + 1.0F, this.width, this.height - 2.0F, 3.0F, 553648127);
      NativeScreenAndDraw.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, this.x, this.y + 1.0F, this.width, this.height - 2.0F, 5.0F, this.RHIOCCHHIHOIHHIRCCICIIOHROORRO);
      if (this.IIIIIHRIRRIICICOOIOCIIRCOIIIHI) {
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOIOCRHRIHRCOROCCIIOIHCIRROCOH()
            .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.title, new Object[0]), this.x + 8.0F, this.y + 6.0F, -1);
      }

      super.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      super.onTypedKey(var1, var2);
   }

   @Override
   public void close() {
      super.close();
   }

   public String getTitle() {
      return this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.title, new Object[0]);
   }

   @Generated
   public void setTitle(String var1) {
      this.title = var1;
   }

   @Generated
   public void CROCIHRCHRHIIHHOIIIRRHOHIOORIC(boolean var1) {
      this.OHIHOCRIRCOHCORHCIRIHIRRICCHIO = var1;
   }

   @Generated
   public void HIRRHOCCIRCOOIHRHHOIICRROIRIOR(boolean var1) {
      this.IIIIIHRIRRIICICOOIOCIIRCOIIIHI = var1;
   }

   @Generated
   public void ICICICCCCIIOIROIRHRCROICORCHII(int var1) {
      this.RHIOCCHHIHOIHHIRCCICIIOHROORRO = var1;
   }
}
