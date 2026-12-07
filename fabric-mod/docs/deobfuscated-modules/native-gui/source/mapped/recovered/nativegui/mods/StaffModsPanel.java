package recovered.nativegui.mods;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHROIIOOOOICOOOROICIRHHOOORHHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.HHCRICOHICCHRIORHROHRICHRCRRCH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.GuiContainer;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.shell.ModBrowserShell;
import recovered.nativegui.widgets.Scrollbar;
import recovered.nativegui.widgets.SearchField;

public class StaffModsPanel extends GuiContainer {
   private List<LargeModCard> RCHOOOICCHORCCOOCRRCRHOHORROCR;
   private Scrollbar RRCOCCCIORORORHCCHHOOHOIOIIHCC = new Scrollbar(this);
   private SearchField IHOCHCCOHCHIORHRIOOCRIIOICROOC;

   public StaffModsPanel(GuiComponent var1) {
      super(var1);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2, var3x) -> {
            for (LargeModCard var5 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
               if (var2 > this.y + 20.0F && var5.containsPointer(var1x, var2 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
                  return var5.dispatchPrimaryInput(var1x, var2 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3x);
               }
            }

            return this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.containsPointer(var1x, var2)
                  && this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.dispatchPrimaryInput(var1x, var2, var3x)
               || this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.containsPointer(var1x, var2)
                  && this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.dispatchPrimaryInput(var1x, var2, var3x);
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2, var3x) -> this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.dispatchSecondaryInput(var1x, var2, var3x));
      this.RCHOOOICCHORCCOOCRRCRHOHORROCR = new ArrayList<>();

      for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC var3 : this.OOOHIOOIHROOICRRRHORIOCHCCHHIC.CICCOROOHCHIIHRRROCIICIHHHOIOI().IROOOHHROICCHORCICOCRCORHIRROH()) {
         if (((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var3.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.CCRIOCHICIORHRIRIRICCRORICCIOR))
            .CCRCRRCHHRHCICRHCOOCCICORRICOH()) {
            this.RCHOOOICCHORCCOOCRRCRHOHORROCR.add(new LargeModCard(this, (ModBrowserShell)var1, var3));
         }
      }
   }

   @Override
   public void ICHHCOROIIOIIHORHIRHCHRCCIIOOC() {
      this.setBounds(this.x, this.y, this.width, this.height);
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      int var5 = 0;
      int var6 = 0;
      float var7 = 112.0F;
      float var8 = 115.0F;
      HashMap var9 = new HashMap();
      if (!this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.getText().isEmpty()) {
         for (LargeModCard var11 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC var12 = var11.getValue();
            OOOIOHCCCRHHIIRHHIORRIOIRORICO var13 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)var12.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
               CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC
            );
            String var14 = var13 != null ? var13.getName() : var12.getId();
            if (!var9.containsKey(var14)) {
               String var15 = ICOIIRIRRICCHHCCHRIHCHIROCOOHO.getTextWithoutFormattingCodes(var14);
               String var16 = this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.getText();
               var16 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(var16);
               String[] var17 = var15.split(" ");

               for (String var21 : var17) {
                  var21 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(var21);
                  if (var21.startsWith(var16)) {
                     var9.put(var14, var11);
                  }
               }
            }
         }
      }

      for (LargeModCard var24 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
         CRRRHIIOROHIIOHRHHHRHOHIHCROHC var26 = var24.getValue();
         OOOIOHCCCRHHIIRHHIORRIOIRORICO var27 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)var26.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
            CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC
         );
         if (!this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.getText().isEmpty() && !var9.containsKey(var27 != null ? var27.getName() : var26.getId())) {
            var24.setBounds(var1 - var8 - 10.0F, var2, var8, var7);
         } else {
            if (var5 == 3) {
               var5 = 0;
               var6++;
            }

            var24.setBounds(var1 + (var8 + 8.0F) * var5, var2 + 22.0F + (var7 + 8.0F) * var6, var8, var7);
            var5++;
         }
      }

      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.setBounds(var1 + var3 - 6.0F, var2 + 20.0F, 4.0F, var4 - 20.0F);
      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.ORICIOIIIIIORCHCICCRHRORRRCCHR(var6 == 0 ? var7 + 4.0F : 4.0F + var7 + (var7 + 8.0F) * var6);
      float var23 = 100.0F;
      float var25 = 16.0F;
      this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.setBounds(var1 + var3 - var23 - 15.0F, var2 + 1.0F, var23, var25);
   }

   @Override
   protected List<GuiComponent> ORRRHRHIOORIRIOHCIIOCOHHOICRIH() {
      return Arrays.asList(
         this.IHOCHCCOHCHIORHRIOOCRIIOICROOC = new SearchField(
            this,
            HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/assets/magnifying-glass-12x12.png"),
            HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRCRHICCRHICIIOHOICRIORICIIR,
            "searchPlaceholder",
            553648127,
            905969663
         )
      );
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      var1.push();
      float var5 = this.IRHIHCICOOCRICRRHCIOOIRCOOIOIH();
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1,
         (int)(this.x - 2.0F),
         (int)(this.y + 20.0F),
         (int)(this.x + this.width + 2.0F),
         (int)(this.y + this.height + 5.0F),
         (int)(NativeScreenAndDraw.IROICCOROICCRCOCCOHHHRORCHRIRR().ICIRRRIRIIHOHIHRIIOHCCHOIRRRRO() * NativeScreenAndDraw.getScale()),
         (int)var5
      );
      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var2, var3, var4);

      for (LargeModCard var7 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
         boolean var8 = var7.getY() + var7.getHeight() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            < this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY();
         boolean var9 = var7.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            > this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getHeight();
         if (var7.getX() >= this.x && !var8 && !var9) {
            var7.renderComponent(
               var1,
               var2,
               var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(),
               var4 && !this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.CRRCHCROHRCCRORHCCRROHHOCIRIIR()
            );
         }
      }

      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, var2, var3, var4);
      NativeScreenAndDraw.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1);
      var1.pop();
      super.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE && this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
         this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
         this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.setText("");
      } else {
         super.onTypedKey(var1, var2);
         if (!this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
            this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(true);
            this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.onTypedKey(var1, var2);
         }
      }
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.onMouseWheel(var1);
   }

   @Override
   public void close() {
      super.close();
   }

   @Generated
   public Scrollbar OCIRROCRHOHCOORIOCOCOIHRIRRRRI() {
      return this.RRCOCCCIORORORHCCHHOOHOIOIIHCC;
   }

   @Generated
   public SearchField OHIHRHCRCOICRCHIRHROCCOCHCIRCR() {
      return this.IHOCHCCOHCHIORHRIOOCRIIOICROOC;
   }
}
