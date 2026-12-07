package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;

public class COCIOCRRHIIRIROIHICIROOIIHCHIR extends GuiComponent {
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR ROHCORHROCOOOIIRCCIOIIHIRIIIIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "icons/assets/accept-16x16.png"
   );
   private static final HHHIHHHCCHIORIOORIHOICHOORCOOR CCOOHIOOHRHCHHRIRCOORIOOOIIOOC = HHHIHHHCCHIORIOORIHOICHOORCOOR.create(
      "lunar", "icons/assets/deny-16x16.png"
   );
   private String text;
   private boolean state;
   private final OOCOIOIHCHOOHHROIHHRIRHIOCCOHO RCCOCICHOIOOCCIORRRCRRIHIORHOI;
   private Runnable CRRCCRHHRHHRCOCOOIIRHRHIOCICCH;

   public COCIOCRRHIIRIROIHICIROOIIHCHIR(GuiComponent var1, String var2) {
      this(var1, var2, false);
   }

   public COCIOCRRHIIRIROIHICIROOIIHCHIR(GuiComponent var1, String var2, boolean var3) {
      this(
         var1,
         var2,
         var3,
         com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR()
      );
   }

   public COCIOCRRHIIRIROIHICIROOIIHCHIR(GuiComponent var1, String var2, boolean var3, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var4) {
      super(var1);
      this.text = var2;
      this.state = var3;
      this.RCCOCICHOIOOCCIORRRCRRIHIORHOI = var4;
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(
      com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1,
      float var2,
      float var3,
      boolean var4
   ) {
      boolean var5 = var4 && this.containsPointer(var2, var3);
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x, this.y, this.width, this.height, 0.5F, -820044001, -820175587);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1,
         this.state ? ROHCORHROCOOOIIRCCIOIIHIRIIIIO : CCOOHIOOHRHCHHRIRCOORIOOOIIOOC,
         this.x + 4.0F,
         this.y + 4.0F,
         this.height - 8.0F,
         this.height - 8.0F,
         this.state ? -863961216 : -855670656
      );
      this.RCCOCICHOIOOCCIORRRCRRIHIORHOI
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(
            var1,
            this.text,
            this.x + this.height,
            this.y + this.height / 2.0F - (this.RCCOCICHOIOOCCIORRRCRRIHIORHOI.getHeight() + 4.0F) / 2.0F,
            var5 ? -1 : -1342177281
         );
   }

   @Override
   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      if (this.CRRCCRHHRHHRCOCOOIIRHRHIOCICCH != null && var1 > this.x && var1 < this.x + this.width) {
         this.CRRCCRHHRHHRCOCOOIIRHRHIOCICCH.run();
         return true;
      } else {
         return super.dispatchPrimaryInput(var1, var2, var3);
      }
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }

   @Generated
   public void setText(String var1) {
      this.text = var1;
   }

   @Generated
   public String getText() {
      return this.text;
   }

   @Generated
   public boolean HOOHCCCOIHCHCHOHIHIIRCHROHCRRR() {
      return this.state;
   }

   @Generated
   public void CHHIORCOCROOHIRHRORRICCOHHHHCO(boolean var1) {
      this.state = var1;
   }

   @Generated
   public void HRHHIHCRCCIORIOOIIHROOIIRHIOHH(Runnable var1) {
      this.CRRCCRHHRHHRCOCOOIIRHRHIOCICCH = var1;
   }
}
