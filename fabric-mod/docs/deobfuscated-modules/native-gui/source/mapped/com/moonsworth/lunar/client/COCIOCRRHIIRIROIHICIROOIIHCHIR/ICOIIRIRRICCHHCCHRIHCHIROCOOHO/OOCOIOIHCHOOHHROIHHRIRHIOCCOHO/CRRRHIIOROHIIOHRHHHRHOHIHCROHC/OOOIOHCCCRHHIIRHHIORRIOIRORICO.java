package com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CCHRCIIOCOOCHICHORRHRRORCHOIOH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import java.io.File;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nullable;
import lombok.Generated;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.widgets.OptionRow;
import recovered.nativegui.widgets.Scrollbar;

public class OOOIOHCCCRHHIIRHHIORRIOIRORICO extends OptionRow<HRIIORRRCCIIHRRIOHOHHIHROCIOHI> implements EditingState {
   private final float IORROCOROIOHCCCICRCRCOHCCOIRCI = 140.0F;
   protected static final float RCHIICOIRICHHCORRCHHORHOROCOOO = 5.0F;
   protected static final float OCIHHRHHROIOCICCOCIRCCCRORRRCH = 17.0F;
   private final float RRIOOHHOHCOCHIIORHOHCOHCRHIRCR;
   protected final List<GuiComponent> RHHIICICIOOIIRCOICRHIHROCHCRRR;
   private final CCHRCIIOCOOCHICHORRHRRORCHOIOH HCHOOCHCCHHHCRROCICIRHRORCCIRR;
   private final Scrollbar ICHCRCCOOIRIOHOOORCROOCCCRHIHR;
   private final boolean HOOCHCIRCOHOHIHRCHOOOROIIROIOR;

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1, GuiComponent var2) {
      this(var1, var2, 12.0F, true);
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1, GuiComponent var2, float var3) {
      this(var1, var2, var3, true);
   }

   public OOOIOHCCCRHHIIRHHIORRIOIRORICO(HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1, GuiComponent var2, float var3, boolean var4) {
      super(var1, var2);
      this.RRIOOHHOHCOCHIIORHOHCOHCRHIRCR = var3;
      this.HOOCHCIRCOHOHIHRCHOOOROIIROIOR = var4;
      this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR = new Scrollbar(this);
      this.HCHOOCHCCHHHCRROCICIRHRORCCIRR = new CCHRCIIOCOOCHICHORRHRRORCHOIOH(this, "btnAddPack");
      this.RHHIICICIOOIIRCOICRHIHROCHCRRR = new CopyOnWriteArrayList<>();
      this.option.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(var1x -> this.COCOCIHORHOIRCOIRRHICIIIOCOIIO(null));
      this.HCHOOCHCCHHHCRROCICIRHRORCCIRR
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            (var2x, var3x, var4x) -> {
               File var5 = CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(null, var1.ORIOIOHRHRRIRICRCIHHOCIICHRRIH(), "", new String[0]);
               if (var5 != null) {
                  String var6 = com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.ROOHICICCOOOCHOHCCRCCIRHCHOHCI.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OOOIOHCCCRHHIIRHHIORRIOIRORICO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                        var5.toPath(), var1.ORIOIOHRHRRIRICRCIHHOCIICHRRIH().toPath()
                     )
                     .toString();
                  if (var1.contains(var6) || var1.HIHHHCIRHCOIOHOHIHROOICROROCCO(var6)) {
                     this.COCOCIHORHOIRCOIRRHICIIIOCOIIO(null);
                  }
               }

               return true;
            }
         );
   }

   public HHHIHHHCCHIORIOORIHOICHOORCOOR getIcon() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/assets/add-12x12.png");
   }

   public void COCOCIHORHOIRCOIRRHICIIIOCOIIO(@Nullable String var1) {
      this.RHHIICICIOOIIRCOICRHIHROCHCRRR.clear();
      if (this.HOOCHCIRCOHOHIHRCHOOOROIIROIOR && var1 != null) {
         var1 = var1.toLowerCase();
      }

      for (Object var4 : (List)this.option.get()) {
         if (var1 == null || (this.HOOCHCIRCOHOHIHRCHOOOROIIROIOR ? var4.toString().toLowerCase().contains(var1) : var4.toString().contains(var1))) {
            COCIOCRRHIIRIROIHICIROOIIHCHIR var5 = new COCIOCRRHIIRIROIHICIROOIIHCHIR(this, var4.toString());
            this.RHHIICICIOOIIRCOICRHIHROCHCRRR.add(var5);
            var5.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(() -> {
               this.option.remove(var5.getText());
               this.RHHIICICIOOIIRCOICRHIHROCHCRRR.remove(var5);
            });
         }
      }
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      this.setBounds(var1, var2, var3 - 5.0F, this.getHeight());
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR.setBounds(var1 + var3 - 4.0F, var2, 4.0F, var4 - 17.0F);
      int var5 = 0;

      for (GuiComponent var7 : this.RHHIICICIOOIIRCOICRHIHROCHCRRR) {
         var7.setBounds(var1, var2 + var5 * this.RRIOOHHOHCOCHIIORHOHCOHCRHIRCR, var3, this.RRIOOHHOHCOCHIIORHOHCOHCRHIRCR);
         var5++;
      }

      this.HCHOOCHCCHHHCRROCICIRHRORCCIRR.setBounds(var1, var2 + var5 * this.RRIOOHHOHCOCHIIORHOHCOHCRHIRCR, var3, 13.0F);
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden()
         ? 0.0F
         : Math.min(140.0F, 17.0F + this.RRIOOHHOHCOCHIIORHOHCOHCRHIRCR * this.RHHIICICIOOIIRCOICRHIHROCHCRRR.size() + 2.0F);
   }

   @Override
   public boolean usesHalfWidth() {
      return true;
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
      throw new UnsupportedOperationException("Component draw outdated");
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR.onMouseWheel(var1);
   }

   @Override
   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      if (this.HCHOOCHCCHHHCRROCICIRHRORCCIRR.containsPointer(var1, var2)) {
         return this.HCHOOCHCCHHHCRROCICIRHRORCCIRR.dispatchPrimaryInput(var1, var2, var3);
      }

      if (var2 >= this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR.getY()
         && var2 < this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR.getY() + this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR.getHeight()) {
         for (GuiComponent var5 : this.RHHIICICIOOIIRCOICRHIHROCHCRRR) {
            if (var5.containsPointer(var1, var2 - this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR.HIIICRCHICHHHOOHRHHORRIHRIIOHH())
               && var5.dispatchPrimaryInput(var1, var2 - this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3)) {
               return true;
            }
         }
      }

      return super.dispatchPrimaryInput(var1, var2, var3);
   }

   @Override
   public boolean dispatchSecondaryInput(float var1, float var2, int var3) {
      return super.dispatchSecondaryInput(var1, var2, var3);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      for (GuiComponent var4 : this.RHHIICICIOOIIRCOICRHIHROCHCRRR) {
         var4.onTypedKey(var1, var2);
      }
   }

   @Override
   public void close() {
   }

   @Override
   public boolean isEditing() {
      for (GuiComponent var2 : this.RHHIICICIOOIIRCOICRHIHROCHCRRR) {
         if (var2 instanceof EditingState var3 && var3.isEditing()) {
            return true;
         }
      }

      return false;
   }

   @Generated
   public Scrollbar OCIRROCRHOHCOORIOCOCOIHRIRRRRI() {
      return this.ICHCRCCOOIRIOHOOORCROOCCCRHIHR;
   }
}
