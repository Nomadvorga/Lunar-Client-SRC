package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import java.util.List;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.widgets.OptionRow;

public class OOCOIOIHCHOOHHROIHHRIRHIOCCOHO extends OptionRow<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC> {
   private final float HOOOIOHCOORHCOOHHCCCRRRHRCROCR = 140.0F;
   private final float RHOCOCIHOOICCIHOHIIRHHHHRHIHIH = 17.0F;
   private final float IIIHHCIHHCHHORICIHCOOHOICIRHRR = 5.0F;
   private float RHOROHRIRIIHIHCIHOCORRHIHCCRRC;
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC[] RCOOIHROIRCRRRIIHHRCCOORCRCRHH = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC[40
      + (com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.getMinecraftVersion().RHIIHRCRCOIOROOIHHROHOORHIOOIH() ? 0 : 1)];

   public OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var1, GuiComponent var2) {
      super(var1, var2);
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC = (var3 - 28.0F) / 9.0F;
      float var4 = this.getHeight();
      if (var4 > 140.0F) {
         this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC = 11.625F;
         var3 = 10.0F + 9.0F * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC + 18.0F;
         var4 = 140.0F;
      }

      this.setBounds(var1, var2, var3, var4);
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      int var5 = 0;
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5++, var1, var2 + 17.0F, "helmet");
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5++, var1, var2 + 17.0F + 2.0F + this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC, "chestplate");
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5++, var1, var2 + 17.0F + 4.0F + 2.0F * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC, "leggings");
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5++, var1, var2 + 17.0F + 6.0F + 3.0F * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC, "boots");
      float var6 = 28.0F + 4.0F * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC;

      for (int var7 = 0; var7 < 3; var7++) {
         for (int var8 = 0; var8 < 9; var8++) {
            this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               var5++,
               var1 + var8 * 2 + var8 * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC,
               var2 + var6 + var7 * 2 + var7 * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC,
               "inv:" + (var7 + 1) + ":" + (var8 + 1)
            );
         }
      }

      var6 += 9.0F + 3.0F * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC;

      for (int var14 = 0; var14 < 9; var14++) {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5++, var1 + var14 * 2 + var14 * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC, var2 + var6, "hotbar:" + (var14 + 1));
      }

      if (this.RCOOIHROIRCRRRIIHHRCCOORCRCRHH.length == 41) {
         this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            var5, var1 + 6.0F + 3.0F * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC, var2 + 17.0F + 6.0F + 3.0F * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC, "offhand"
         );
      }
   }

   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(int var1, float var2, float var3, String var4) {
      CRRRHIIOROHIIOHRHHHRHOHIHCROHC var5 = new CRRRHIIOROHIIOHRHHHRHOHIHCROHC(this, ((List)this.option.get()).contains(var4));
      var5.setBounds(var2 + 5.0F, var3 + 5.0F, this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC, this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC);
      var5.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH(() -> {
         if (var5.HOOHCCCOIHCHCHOHIHIIRCHROHCRRR()) {
            this.option.HIHHHCIRHCOIOHOHIHROOICROROCCO(var4);
         } else {
            this.option.remove(var4);
         }
      });
      this.RCOOIHROIRCRRRIIHHRCCOORCRCRHH[var1] = var5;
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden() ? 0.0F : 27.0F + 8.0F * this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC + 20.0F;
   }

   @Override
   public boolean usesHalfWidth() {
      return true;
   }

   @Override
   public void update() {
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIHIHHOHCROCOOICIOIHRHIOIHRCHH()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.option.getName(), this.x, this.y + 3.0F, -4079426);
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x, this.y + 17.0F, this.width, this.height - 17.0F, 0.25F, -820044001, -820175587);

      for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC var8 : this.RCOOIHROIRCRRRIIHHRCCOORCRCRHH) {
         var8.renderComponent(var1, var2, var3, this.containsPointer(var2, var3));
      }

      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
         var1,
         this.x + 2.0F + this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC + 5.0F,
         this.y + 17.0F + 5.0F,
         this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC * 2.0F + 2.0F,
         this.RHOROHRIRIIHIHCIHOCORRHIHCCRRC * 4.0F + 6.0F,
         -820504552
      );
   }

   @Override
   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC var7 : this.RCOOIHROIRCRRRIIHHRCCOORCRCRHH) {
         if (var7.containsPointer(var1, var2) && var7.dispatchPrimaryInput(var1, var2, var3)) {
            return true;
         }
      }

      return super.dispatchPrimaryInput(var1, var2, var3);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
   }

   @Override
   public void close() {
   }
}
