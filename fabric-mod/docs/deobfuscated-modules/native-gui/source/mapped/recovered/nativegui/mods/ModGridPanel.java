package recovered.nativegui.mods;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.HHCRICOHICCHRIORHROHRICHRCRRCH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import lombok.Generated;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.GuiContainer;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.settings.GeneralOptions;
import recovered.nativegui.shell.ModBrowserShell;
import recovered.nativegui.widgets.Scrollbar;
import recovered.nativegui.widgets.SearchField;

public class ModGridPanel extends GuiContainer {
   private List<ModCategoryButton> IOHCIOOHICHCCCHCHRCCHIIHHHIHCO;
   private List<CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<CRRRHIIOROHIIOHRHHHRHOHIHCROHC>> RCHOOOICCHORCCOOCRRCRHOHORROCR;
   private com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC OIOHHORHCIHCHRIROIRIIIRIRORRII = null;
   private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> CCOHORCCRIRCRIIRRRCIHOIOICHIOH;
   private float IIHRRIIIOCOIORHRCOOCOCRHHHIICO;
   private float CHHIRIORRIOOHORCCCIORHCHRRIOHC;
   private CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> CIIHCOOIIRROICIIIOOICROOHCCIOI;
   private long CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI;
   private Scrollbar RRCOCCCIORORORHCCHHOOHOIOIIHCC = new Scrollbar(this);
   private SearchField IHOCHCCOHCHIORHRIOOCRIIOICROOC;
   private ModViewButton HOIOROHRRIOCCCIIRRORRROOCRIHRO;
   private ModSortButton HOOOOIHOIOICRICOROCIOOOCHCRHOO;
   private boolean RCCICCRORRCIHRROICRICIOHIORHOC;

   public ModGridPanel(GuiComponent var1) {
      super(var1);
      this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH = null;
      this.CHHIRIORRIOOHORCCCIORHCHRRIOHC = 0.0F;
      this.IIHRRIIIOCOIORHRCOOCOCRHHHIICO = 0.0F;
      this.CIIHCOOIIRROICIIIOOICROOHCCIOI = null;
      this.CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI = 0L;
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC((var1x, var2x, var3) -> {
         if (this.RCCICCRORRCIHRROICRICIOHIORHOC) {
            for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var5x : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
               if (var2x > this.y + 20.0F && var5x.containsPointer(var1x, var2x - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
                  this.RCCICCRORRCIHRROICRICIOHIORHOC = false;
                  return var5x.dispatchReleaseInput(var1x, var2x - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3);
               }
            }
         }

         this.RCCICCRORRCIHRROICRICIOHIORHOC = false;
         return false;
      });
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3) -> {
            this.RCCICCRORRCIHRROICRICIOHIORHOC = true;
            if (this.HOIOROHRRIOCCCIIRRORRROOCRIHRO.containsPointer(var1x, var2x)) {
               CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                  .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                  .RCCCCOOIORCROIRIIHIIICCOORRICO()
                  .RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(
                     !CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                        .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                        .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                        .RCCCCOOIORCROIRIIHIIICCOORRICO()
                        .CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
                  );
               if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null) {
                  CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                     .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                     .HHRCIRORROORRCRIICRRHCROCOHOOH();
               }

               this.setBounds(var1x, var2x, this.width, this.height);
               return true;
            } else if (this.HOOOOIHOIOICRICOROCIOOOCHCRHOO.containsPointer(var1x, var2x)) {
               int var9 = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                  .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                  .CCHIHIOCIROHIICCCCHIIIHHHOHCIO()
                  .get()
                  .ordinal();
               int var11 = var3 == 0 ? 1 : -1;
               int var6 = (var9 + var11) % GeneralOptions.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.values().length;
               GeneralOptions.ICOIIRIRRICCHHCCHRIHCHIROCOOHO var7 = GeneralOptions.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.values()[var6];
               CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                  .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                  .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                  .CCHIHIOCIROHIICCCCHIIIHHHOHCIO()
                  .RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(var7);
               if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.HIRRCRCOOCOCCIIHOOIOCCIICIRROO() != null) {
                  CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                     .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                     .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                     .HHRCIRORROORRCRIICRRHCROCOHOOH();
               }

               this.rebuildModCards();
               return true;
            } else {
               for (ModCategoryButton var5x : this.IOHCIOOHICHCCCHCHRCCHIIHHHIHCO) {
                  if (var5x.containsPointer(var1x, var2x)) {
                     this.setBounds(var1x, var2x, this.width, this.height);
                     return var5x.dispatchPrimaryInput(var1x, var2x, var3);
                  }
               }

               for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var10 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
                  if (var2x > this.y + 20.0F
                     && var10.containsPointer(var1x, var2x - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())
                     && var10.dispatchPrimaryInput(var1x, var2x - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3)) {
                     this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH = null;
                     this.CHHIRIORRIOOHORCCCIORHCHRRIOHC = 0.0F;
                     this.IIHRRIIIOCOIORHRCOOCOCRHHHIICO = 0.0F;
                     this.CIIHCOOIIRROICIIIOOICROOHCCIOI = null;
                     this.CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI = 0L;
                     return true;
                  }
               }

               return this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.containsPointer(var1x, var2x)
                     && this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.dispatchPrimaryInput(var1x, var2x, var3)
                  || this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.containsPointer(var1x, var2x)
                     && this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.dispatchPrimaryInput(var1x, var2x, var3);
            }
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2x, var3) -> this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.dispatchSecondaryInput(var1x, var2x, var3));
      this.IOHCIOOHICHCCCHCHRCCHIIHHHIHCO = new ArrayList<>();
      ModCategoryButton var2;
      this.IOHCIOOHICHCCCHCHRCCHIIHHHIHCO.add(var2 = new ModCategoryButton("all", this));
      var2.setActive(true);
      var2.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4x) -> {
         for (ModCategoryButton var6 : this.IOHCIOOHICHCCCHCHRCCHIIHHHIHCO) {
            var6.setActive(false);
         }

         var2.setActive(true);
         this.OIOHHORHCIHCHRIROIRIIIRIRORRII = null;
         this.setBounds(this.x, this.y, this.width, this.height);
         return true;
      });

      for (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var4 : com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.IORRHIHCRCCIOHHCRCRRCCIIIOICHC()) {
         ModCategoryButton var5;
         this.IOHCIOOHICHCCCHCHRCCHIIHHHIHCO.add(var5 = new ModCategoryButton(var4, this));
         var5.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2x, var3, var4x) -> {
            for (ModCategoryButton var6 : this.IOHCIOOHICHCCCHCHRCCHIIHHHIHCO) {
               var6.setActive(false);
            }

            var5.setActive(true);
            this.OIOHHORHCIHCHRIROIRIIIRIRORRII = var5.OHOHHIRICCCRHIRHHHIIIOIOHIIOOC();
            this.setBounds(this.x, this.y, this.width, this.height);
            return true;
         });
      }

      this.HOIOROHRRIOCCCIIRRORRROOCRIHRO = new ModViewButton(this);
      this.HOOOOIHOIOICRICOROCIOOOCHCRHOO = new ModSortButton(this);
      this.RCHOOOICCHORCCOOCRRCRHOHORROCR = new LinkedList<>();
      this.rebuildModCards();
   }

   @Override
   public void ICHHCOROIIOIIHORHIRHCHRCCIIOOC() {
      this.setBounds(this.x, this.y, this.width, this.height);
   }

   public void rebuildModCards() {
      this.RCHOOOICCHORCCOOCRRCRHOHORROCR.clear();
      this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH = null;
      this.CIIHCOOIIRROICIIIOOICROOHCCIOI = null;

      for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2 : this.OOOHIOOIHROOICRRRHORIOCHCCHHIC.HCHOCOCCCICHICOCHCCCORIOOHCIRI().IROOOHHROICCHORCICOCRCORHIRROH()) {
         if (var2.RCORHCHCCORHIOICHIHCOOHHHOOHHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO)
            && (
               var2 != OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().ICHORIOHHRRRHHHICOIRHCIOHHIIHH()
                  || com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.REWIND
                     .isEnabled()
            )) {
            this.RCHOOOICCHORCCOOCRRCRHOHORROCR
               .add(
                  CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
                        .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                        .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                        .RCCCCOOIORCROIRIIHIIICCOORRICO()
                        .CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
                     ? new CompactModCard(this, (ModBrowserShell)this.HIROIIHIICIHICRIOHHCROCROHCCRO, this, var2)
                     : new LargeModCard(this, (ModBrowserShell)this.HIROIIHIICIHICRIOHHCROCROHCCRO, var2)
               );
         }
      }

      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
            .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
            .CCHIHIOCIROHIICCCCHIIIHHHOHCIO()
            .get()
         == GeneralOptions.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ALPHABETICAL) {
         this.RCHOOOICCHORCCOOCRRCRHOHORROCR
            .sort(
               Comparator.comparing(
                  var0 -> {
                     CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1 = var0.getValue();
                     OOOIOHCCCRHHIIRHHIORRIOIRORICO var2x = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)var1.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                        CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC
                     );
                     return var2x != null ? var2x.getName() : var1.getId();
                  }
               )
            );
      }
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
            .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
            .CCHIHIOCIROHIICCCCHIIIHHHOHCIO()
            .get()
         == GeneralOptions.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.LAST_MODIFIED) {
         this.RCHOOOICCHORCCOOCRRCRHOHORROCR
            .sort(
               Comparator.comparing(
                  var0 -> {
                     CRIHCRIRROOHHOHCCHOCIICHHIRRHR var1x = (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)var0.getValue()
                        .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HHHICHCORHRRIOCOHCCHICCRRCIRCO);
                     return var1x != null ? -var1x.getLastModified() : 0L;
                  }
               )
            );
      }

      boolean var5 = false;
      ArrayList var6 = new ArrayList();

      for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var8 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
         CRRRHIIOROHIIOHRHHHRHOHIHCROHC var9 = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var8.getValue();
         OOOIOHCCCRHHIIRHHIORRIOIRORICO var10 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)var9.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
            CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC
         );
         if (var10 != null
            && !var10.HIIHCIRCRCCIIIOOCICIICRCRCRCCR()
               .contains(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIHRRIHRIHRHIICROOOIHROCRHRCRC)) {
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var11 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)var9.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(
               CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO
            );
            if (var6.contains(var11.ICCRCIICRIRHRCHHIROIOOCOCOCIRC())) {
               var11.HHOROIOROHOCRHCRCCCHORRCIORIRI(0.0F);
               var11.HIHIOORROORIICRIHCRIIHRRHIRHOR(0.0F);
               var11.RHOIROOICIIRHHIHICCHOCCHIOHROO(0);
               var11.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(true);
               var5 = true;
            } else {
               var6.add(var11.ICCRCIICRIRHRCHHIROIOOCOCOCIRC());
            }
         }
      }

      float var23 = var6.stream().max(Integer::compare).orElse(0).intValue();
      float var24 = var6.stream().min(Integer::compare).orElse(0).intValue();
      if (var23 != var6.size() - 1) {
         boolean var25 = false;

         for (int var30 = 0; var30 < var6.size() - 1; var30++) {
            if (!var6.contains(var30)) {
               for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var12 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
                  com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var13 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var12.getValue())
                     .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
                  if (var13.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() >= var30) {
                     var13.RHOIROOICIIRHHIHICCHOCCHIOHROO(var13.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() - 1);
                     var5 = true;
                  }
               }

               var25 = true;
               break;
            }
         }

         if (!var25) {
            for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var36 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
               com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var40 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var36.getValue())
                  .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
               if (var40.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() == var23) {
                  var40.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(true);
                  var40.HHOROIOROHOCRHCRCCCHORRCIORIRI(0.0F);
                  var40.HIHIOORROORIICRIHCRIIHRRHIRHOR(0.0F);
                  var40.RHOIROOICIIRHHIHICCHOCCHIOHROO(0);
                  var5 = true;
               }
            }
         }
      }

      if (var24 != 0.0F) {
         for (int var26 = 0; var26 < var6.size() - 1; var26++) {
            if (!var6.contains(var26)) {
               for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var37 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
                  com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var41 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var37.getValue())
                     .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
                  if (var41.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() < var26) {
                     var41.RHOIROOICIIRHHIHICCHOCCHIOHROO(var41.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() + 1);
                     var5 = true;
                  }
               }
               break;
            }
         }
      }

      super.setBounds(var1, var2, var3, var4);
      float var27 = 0.0F;

      for (ModCategoryButton var38 : this.IOHCIOOHICHCCCHCHRCCHIIHHHIHCO) {
         var38.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var27, var2 + 1.0F);
         var27 += var38.getWidth() + 4.0F;
      }

      int var34 = 0;
      int var39 = 0;
      LinkedHashMap var42 = new LinkedHashMap();
      if (!this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.getText().isEmpty()) {
         String var43 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.getText());

         for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var15 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC var16 = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var15.getValue();
            OOOIOHCCCRHHIIRHHIORRIOIRORICO var17 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)var16.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
               CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC
            );
            String var18 = var17 != null ? var17.getName() : var16.getId();
            if (!var42.containsKey(var18)) {
               HCOOHOOCIIIHOICIOCHCOCCOIIIIIH var19 = (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)var16.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                  CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROHRCOCHIRIOCIIORCIIOHICOIHOCH
               );
               if (var19 != null && var19.HROOHCOIOIOCOHHHCIOHHOOCRHROOR(var43)) {
                  var42.put(var18, var15);
               }
            }
         }

         for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var49 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
            CRRRHIIOROHIIOHRHHHRHOHIHCROHC var51 = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var49.getValue();
            OOOIOHCCCRHHIIRHHIORRIOIRORICO var53 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)var51.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
               CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC
            );
            String var55 = var53 != null ? var53.getName() : var51.getId();
            if (!var42.containsKey(var55)) {
               HCOOHOOCIIIHOICIOCHCOCCOIIIIIH var57 = (HCOOHOOCIIIHOICIOCHCOCCOIIIIIH)var51.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                  CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROHRCOCHIRIOCIIORCIIOHICOIHOCH
               );
               if (var57 != null && var57.HRIIHIRIRHRHCRRHOIIRRRRCIRHRHH(var43)) {
                  var42.put(var55, var49);
               }
            }
         }

         ArrayList var47 = new ArrayList(var42.values());
         this.RCHOOOICCHORCCOOCRRCRHOHORROCR.sort(Comparator.comparingInt(var47::indexOf));
      }

      for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var48 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
         CRRRHIIOROHIIOHRHHHRHOHIHCROHC var50 = (CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var48.getValue();
         OOOIOHCCCRHHIIRHHIORRIOIRORICO var52 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)var50.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
            CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC
         );
         if (this.OIOHHORHCIHCHRIROIRIIIRIRORRII != null
               && (var52 == null || !var52.HIIHCIRCRCCIIIOOCICIICRCRCRCCR().contains(this.OIOHHORHCIHCHRIROIRIIIRIRORRII))
            || !this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.getText().isEmpty() && !var42.containsKey(var52 != null ? var52.getName() : var50.getId())) {
            var48.setBounds(
               var1 - this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC() - 10.0F, var2, this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC(), this.IICCOOOHHRIHRHHHIOHIHIRICIICRI()
            );
         } else {
            if (var34 == 3) {
               var34 = 0;
               var39++;
            }

            int var54 = var34 + var39 * 3;
            com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var56 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)var50.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(
               CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO
            );
            if (var56.IRIRROOIHIHIRRCIRHHHIICHCOORHC()
               && var56.OCOHRIHHOIHIRIROIOHHHROCRRCIRO() == 0.0F
               && var56.CCCCOHRIRCHCHHOOOCICCIRCHIICOC() == 0.0F
               && var56.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() == 0) {
               var56.RHOIROOICIIRHHIHICCHOCCHIOHROO(var54);
               var56.HHOROIOROHOCRHCRCCCHORRCIORIRI(var1 + (this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC() + 8.0F) * var34);
               var56.HIHIOORROORIICRIHCRIIHRRHIRHOR(var2 + 22.0F + (this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() + 8.0F) * var39);
               var56.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(false);
               var5 = true;

               for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var20 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
                  OOOIOHCCCRHHIIRHHIORRIOIRORICO var21 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var20.getValue())
                     .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC);
                  if (var21 != null
                     && !var21.HIIHCIRCRCCIIIOOCICIICRCRCRCCR()
                        .contains(com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.HIHRRIHRIHRHIICROOOIHROCRHRCRC)
                     && !var20.equals(var48)) {
                     com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var22 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var20.getValue())
                        .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
                     if ((
                           !var22.IRIRROOIHIHIRRCIRHHHIICHCOORHC()
                              || var22.OCOHRIHHOIHIRIROIOHHHROCRRCIRO() != 0.0F
                              || var22.CCCCOHRIRCHCHHOOOCICCIRCHIICOC() != 0.0F
                              || var22.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() != 0
                        )
                        && var54 <= var22.ICCRCIICRIRHRCHHIROIOOCOCOCIRC()) {
                        var22.RHOIROOICIIRHHIHICCHOCCHIOHROO(var22.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() + 1);
                        var22.HHOROIOROHOCRHCRCCCHORRCIORIRI(
                           var1 + (this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC() + 8.0F) * (var22.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3)
                        );
                        var22.HIHIOORROORIICRIHCRIIHRRHIRHOR(
                           var2
                              + 22.0F
                              + (this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() + 8.0F)
                                 * (var22.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() - var22.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3)
                                 / 3.0F
                        );
                        var22.IIOCHICCOCIOOHOOIRIROHRHHIOIHH(false);
                     }
                  }
               }
            }

            if (this.CIIHCOOIIRROICIIIOOICROOHCCIOI == null && this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH == null) {
               var56.HHOROIOROHOCRHCRCCCHORRCIORIRI(var1 + (this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC() + 8.0F) * (var56.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3));
               var56.HIHIOORROORIICRIHCRIIHRRHIRHOR(
                  var2
                     + 22.0F
                     + (this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() + 8.0F)
                        * (var56.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() - var56.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3)
                        / 3.0F
               );
            }

            if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                     .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
                     .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
                     .CCHIHIOCIROHIICCCCHIIIHHHOHCIO()
                     .get()
                  == GeneralOptions.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CUSTOM
               && this.OIOHHORHCIHCHRIROIRIIIRIRORRII == null
               && this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.getText().isEmpty()) {
               var48.setBounds(
                  var56.OCOHRIHHOIHIRIROIOHHHROCRRCIRO(),
                  var56.CCCCOHRIRCHCHHOOOCICCIRCHIICOC(),
                  this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC(),
                  this.IICCOOOHHRIHRHHHIOHIHIRICIICRI()
               );
            } else {
               var48.setBounds(
                  var1 + (var48.getWidth() + 8.0F) * var34,
                  var2 + 22.0F + (var48.getHeight() + 8.0F) * var39,
                  this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC(),
                  this.IICCOOOHHRIHRHHHIOHIHIRICIICRI()
               );
            }

            var34++;
         }
      }

      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.setBounds(var1 + var3 - 6.0F, var2 + 20.0F, 4.0F, var4 - 20.0F);
      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC
         .ORICIOIIIIIORCHCICCRHRORRRCCHR(
            var39 == 0
               ? this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC() + 4.0F
               : 4.0F + this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() + (this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() + 8.0F) * var39
         );
      this.HOIOROHRRIOCCCIIRRORRROOCRIHRO.setBounds(var1 + var27, var2 + 1.0F, 14.0F, 14.0F);
      var27 += 16.0F;
      this.HOOOOIHOIOICRICOROCIOOOCHCRHOO.setBounds(var1 + var27, var2 + 1.0F, 14.0F, 14.0F);
      var27 += 16.0F;
      float var45 = 14.0F;
      this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.setBounds(var1 + var27, var2 + 1.0F, var3 - var27 - 2.0F, var45);
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(true);
      if (var5) {
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HHRCIRORROORRCRIICRRHCROCOHOOH();
      }
   }

   @Override
   protected List<GuiComponent> ORRRHRHIOORIRIOHCIIOCOHHOICRIH() {
      return Arrays.asList(
         this.IHOCHCCOHCHIORHRIOOCRIIOICROOC = new SearchField(
            this,
            HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/assets/magnifying-glass-12x12.png"),
            com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRCRHICCRHICIIOHOICRIORICIIR,
            "searchPlaceholder",
            553648127,
            905969663
         )
      );
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      for (ModCategoryButton var6 : this.IOHCIOOHICHCCCHCHRCCHIIHHHIHCO) {
         var6.renderComponent(var1, var2, var3, var4);
      }

      this.HOIOROHRRIOCCCIIRRORRROOCRIHRO.renderComponent(var1, var2, var3, var4);
      this.HOOOOIHOIOICRICOROCIOOOCHCRHOO.renderComponent(var1, var2, var3, var4);
      if (!this.RCCICCRORRCIHRROICRICIOHIORHOC) {
         if (this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH != null) {
            for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var18 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
               com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var7 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var18.getValue())
                  .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
               var7.HHOROIOROHOCRHCRCCCHORRCIORIRI(this.x + (this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC() + 8.0F) * (var7.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3));
               var7.HIHIOORROORIICRIHCRIIHRRHIRHOR(
                  this.y
                     + 22.0F
                     + (this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() + 8.0F)
                        * (var7.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() - var7.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3)
                        / 3.0F
               );
            }

            OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HHRCIRORROORRCRIICRRHCROCOHOOH();
            this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH = null;
         }

         if (this.CIIHCOOIIRROICIIIOOICROOHCCIOI != null) {
            this.CIIHCOOIIRROICIIIOOICROOHCCIOI = null;
            this.CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI = 0L;
         }
      } else if (this.CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI != 0L
         && this.CIIHCOOIIRROICIIIOOICROOHCCIOI != null
         && System.currentTimeMillis() - this.CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI >= 350L) {
         this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH = this.CIIHCOOIIRROICIIIOOICROOHCCIOI;
         this.CIIHCOOIIRROICIIIOOICROOHCCIOI = null;
         this.CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI = 0L;
      }

      if (this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH != null) {
         com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var16 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH
            .getValue()
            .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
         var16.HHOROIOROHOCRHCRCCCHORRCIORIRI(
            Math.max(this.x, Math.min(this.IIHRRIIIOCOIORHRCOOCOCRHHHIICO + var2, this.x + this.width - this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC()))
         );
         if (var16.CCCCOHRIRCHCHHOOOCICCIRCHIICOC()
            >= this.y + this.height - this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()) {
            this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.RROCCHHCCCHHOOHOIIHHHRRICIROHO(this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.OROHOCCCHOIRCIHIIRCOHICIROHRHO() - 10.0);
         } else if (var16.CCCCOHRIRCHCHHOOOCICCIRCHIICOC() <= this.y + 20.0F - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()) {
            this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.RROCCHHCCCHHOOHOIIHHHRRICIROHO(this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.OROHOCCCHOIRCIHIIRCOHICIROHRHO() + 10.0);
         }

         var16.HIHIOORROORIICRIHCRIIHRRHIRHOR(
            Math.max(
               this.y - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(),
               Math.min(
                  this.y + this.height - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(),
                  this.CHHIRIORRIOOHORCCCIORHCHRRIOHC + var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
               )
            )
         );

         for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var22 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
            if (!var22.equals(this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH)
               && var22.containsPointer(var2, var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
               boolean var8 = false;
               com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var9 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var22.getValue())
                  .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
               boolean var10 = var9.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() - var16.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() < 0;
               float var11 = var16.ICCRCIICRIRHRCHHIROIOOCOCOCIRC();
               if (var11 != var9.ICCRCIICRIRHRCHHIROIOOCOCOCIRC()) {
                  var16.RHOIROOICIIRHHIHICCHOCCHIOHROO(var9.ICCRCIICRIRHRCHHIROIOOCOCOCIRC());
                  var8 = true;
               }

               for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var13 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
                  if (!var13.equals(this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH)) {
                     com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var14 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)((CRRRHIIOROHIIOHRHHHRHOHIHCROHC)var13.getValue())
                        .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
                     if (var10
                        && var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() >= var9.ICCRCIICRIRHRCHHIROIOOCOCOCIRC()
                        && var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() < var11) {
                        var14.RHOIROOICIIRHHIHICCHOCCHIOHROO(var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() + 1);
                        var8 = true;
                     }

                     if (!var10
                        && var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() <= var9.ICCRCIICRIRHRCHHIROIOOCOCOCIRC()
                        && var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() > var11) {
                        var14.RHOIROOICIIRHHIHICCHOCCHIOHROO(var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() - 1);
                        var8 = true;
                     }

                     var14.HHOROIOROHOCRHCRCCCHORRCIORIRI(
                        this.x + (this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC() + 8.0F) * (var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3)
                     );
                     var14.HIHIOORROORIICRIHCRIIHRRHIRHOR(
                        this.y
                           + 22.0F
                           + (this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() + 8.0F)
                              * (var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() - var14.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3)
                              / 3.0F
                     );
                  }
               }

               if (var8) {
                  OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HHRCIRORROORRCRIICRRHCROCOHOOH();
               }
               break;
            }
         }
      }

      float var17 = this.IRHIHCICOOCRICRRHCIOOIRCOOIOIH();
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1,
         (int)(this.x - 2.0F),
         (int)(this.y + 20.0F),
         (int)(this.x + this.width + 2.0F),
         (int)(this.y + this.height + 5.0F),
         (int)(NativeScreenAndDraw.IROICCOROICCRCOCCOHHHRORCHRIRR().ICIRRRIRIIHOHIHRIIOHCCHOIRRRRO() * NativeScreenAndDraw.getScale()),
         (int)var17
      );
      if (this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH != null) {
         com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var20 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH
            .getValue()
            .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
         float var23 = this.x + (this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC() + 8.0F) * (var20.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3);
         float var25 = this.y
            + 22.0F
            + (this.IICCOOOHHRIHRHHHIOHIHIRICIICRI() + 8.0F) * (var20.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() - var20.ICCRCIICRIRHRCHHIROIOOCOCOCIRC() % 3) / 3.0F
            + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH();
         NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, var23, var25, this.ROOCCOCOOOIRIOHHHICRHHCIHOROHC(), this.IICCOOOHHRIHRHHHIOHIHIRICIICRI(), 3.0F, 721420287
         );
      }

      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var2, var3, var4);

      for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var24 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
         boolean var26 = var24.getY() + var24.getHeight() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            < this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY();
         boolean var27 = var24.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            > this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getHeight();
         if (var24.getX() >= this.x && !var26 && !var27) {
            if (this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH != null && this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH.equals(var24)) {
               var24.setBounds(var24.getX(), var24.getY(), var24.getWidth() + 3.0F, var24.getHeight() + 3.0F);
            }

            var24.renderComponent(
               var1,
               var2,
               var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(),
               this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH == null && var4 && !this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.CRRCHCROHRCCRORHCCRROHHOCIRIIR()
            );
         }
      }

      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, var2, var3, var4);
      NativeScreenAndDraw.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1);
      super.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      if (this.OIOHHORHCIHCHRIROIRIIIRIRORRII == null
         && !OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
            .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
            .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
            .OROIICHIHCCOHHRHCHCCRCORHCIOHO()
            .CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
         && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
               .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
               .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
               .CCHIHIOCIROHIICCCCHIIIHHHOHCIO()
               .get()
            == GeneralOptions.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CUSTOM
         && this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.getText().isEmpty()
         && var2 > this.y + 20.0F
         && var2 < this.y + this.height) {
         for (CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var5 : this.RCHOOOICCHORCCOOCRRCRHOHORROCR) {
            boolean var6 = var5.getY() + var5.getHeight() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
               < this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY();
            boolean var7 = var5.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
               > this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getHeight();
            if (var5.getX() >= this.x
               && !var6
               && !var7
               && var5.containsPointer(var1, var2 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())
               && this.CIIHCOOIIRROICIIIOOICROOHCCIOI == null
               && this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH == null) {
               this.CIIHCOOIIRROICIIIOOICROOHCCIOI = var5;
               this.CHHRCHHRCOIIOCRRHIHIOHIHIOIIHI = System.currentTimeMillis();
               com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC var8 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRHICOOOCRHRIIHHOHHCRHICHIHROC)this.CIIHCOOIIRROICIIIOOICROOHCCIOI
                  .getValue()
                  .ORRHOCCIOCCOHRHRRCRHRCROROCIOI(CRHICOOOCRHRIIHHOHHCRHICHIHROC.IOHHIOCRCRHOIORRRIRRROCOHRRIRO);
               this.IIHRRIIIOCOIORHRCOOCOCRHHHIICO = var8.OCOHRIHHOIHIRIROIOHHHROCRRCIRO() - var1;
               this.CHHIRIORRIOOHORCCCIORHCHRRIOHC = var8.CCCCOHRIRCHCHHOOOCICCIRCHIICOC()
                  - var2
                  + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH();
               break;
            }
         }
      }

      return super.dispatchPrimaryInput(var1, var2, var3);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (var2 == com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE
         && this.IHOCHCCOHCHIORHRIOOCRIIOICROOC.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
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
   public boolean containsPointer(float var1, float var2) {
      return this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH != null ? true : super.containsPointer(var1, var2);
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.onMouseWheel(var1);
   }

   @Override
   public void close() {
      super.close();
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(false);
   }

   private float ROOCCOCOOOIRIOHHHICRHHCIHOROHC() {
      return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
            .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
            .RCCCCOOIORCROIRIIHIIICCOORRICO()
            .CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
         ? 115.0F
         : 115.0F;
   }

   private float IICCOOOHHRIHRHHHIOHIHIRICIICRI() {
      return CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .RCORCIHOIIRIHOIROIOCCCCHHOCHHC()
            .IHHRIHHRIROIICHHCHHRHRHCRRICIR()
            .RCCCCOOIORCROIRIIHIIICCOORRICO()
            .CRROCOHOCHOCHHCOCRCRHCOROOIIIR()
         ? 22.0F
         : 112.0F;
   }

   @Generated
   public CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC<CRRRHIIOROHIIOHRHHHRHOHIHCROHC> HCCCRHORHCRRCOCCOHCHOORRRHHOOR() {
      return this.CCOHORCCRIRCRIIRRRCIHOIOICHIOH;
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
