package recovered.nativegui.settings;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CORCRIRHROCICICHRHCIRCIHRHCIIO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.RHRIIIOICIOOICOHOIHHIIRORHORIR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.COIRICIRIIORIRCORHOHICHOHHHRHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRIHCRIRROOHHOHCCHOCIICHHIRRHR;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OHICCRROROHOORIOHHOIHIHHIRCOHC;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOOIOHCCCRHHIIRHHIORRIOIRORICO;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.util.HHCRICOHICCHRIORHROHRICHRCRRCH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.Map.Entry;
import lombok.Generated;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.GuiContainer;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.BooleanOption;
import recovered.nativegui.options.ColorOption;
import recovered.nativegui.options.ModifiableStringSetOption;
import recovered.nativegui.options.Option;
import recovered.nativegui.options.OptionGroup;
import recovered.nativegui.shell.ModBrowserShell;
import recovered.nativegui.widgets.AutoHotkeyRow;
import recovered.nativegui.widgets.ColorPickerRow;
import recovered.nativegui.widgets.ExpandableOptionRow;
import recovered.nativegui.widgets.LabelledInputRow;
import recovered.nativegui.widgets.ModifiableStringSetRow;
import recovered.nativegui.widgets.OptionGroupHeadingRow;
import recovered.nativegui.widgets.OptionGroupRow;
import recovered.nativegui.widgets.OptionRow;
import recovered.nativegui.widgets.Scrollbar;
import recovered.nativegui.widgets.SearchField;

public class ModuleSettingsPanel extends GuiContainer<OptionRow<?>> implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
   private final CRRRHIIOROHIIOHRHHHRHOHIHCROHC CHIIICRIOHCORORRRHCHRRCRCHHHOC;
   private final String RRCHOCORORCHRCHHOOCOOIOHOHOROO;
   private final HHHIHHHCCHIORIOORIHOICHOORCOOR OOOCIOOHOCHRCHHCOCROHICHRROORR;
   private RHRIIIOICIOOICOHOIHHIIRORHORIR CRIOCOCRHRRIHCCRRORIRIHCIORHHO;
   private RHRIIIOICIOOICOHOIHHIIRORHORIR IIOCHCOIHIORICCIROIHCHOIHCRCIO;
   private Scrollbar RRCOCCCIORORORHCCHHOOHOIOIIHCC;
   private GuiComponent IIHHHIRICROOOOOIRHCOHHIIROIORH;
   private boolean CHHHROIHHCIIROOIRCIIHICOOCRHIO;
   private SearchField CIRRHHCIRCICRCHROHOOORHOIRCCCO;
   private boolean first = true;
   private Set<Option<?>> ORHRIRCCHIHRCCRIRHHIHCRROCHRCR = new HashSet<>();
   private Set<ColorOption> RRICRIORICIHRIOOCRCOHHCHHCOCOO = new HashSet<>();

   public ModuleSettingsPanel(ModBrowserShell var1, CRRRHIIOROHIIOHRHHHRHOHIHCROHC var2) {
      super(var1);
      this.CHIIICRIOHCORORRRHCHRRCRCHHHOC = var2;
      OOOIOHCCCRHHIIRHHIORRIOIRORICO var3 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)var2.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
         CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC
      );
      this.RRCHOCORORCHRCHHOOCOOIOHOHOROO = (var3 != null ? var3.getName().toUpperCase() : var2.getId().replace("_", " ")).replace("", " ").trim();
      this.OOOCIOOHOCHRCHHCOCROHICHRROORR = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/settings/arrow-left-32x32.png");
      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC = new Scrollbar(this);
      this.CHHHROIHHCIIROOIRCIIHICOOCRHIO = var2.RCORHCHCCORHIOICHIHCOOHHHOOHHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO)
         || var2.CORCRIRHROCICICHRHCIRCIHRHCIIO(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC)
            .map(
               var0 -> var0.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
                     var0x -> var0x.RCORHCHCCORHIOICHIHCOOHHHOOHHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO)
                  )
                  != null
            )
            .orElse(false);
      this.CIRRHHCIRCICRCHROHOOORHOIRCCCO = new SearchField(
         this,
         HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/assets/magnifying-glass-12x12.png"),
         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CRRRCRHICCRHICIIOHOICRIORICIIR,
         "searchPlaceholder",
         553648127,
         905969663
      );
      this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.HHHOCCICOHOCOIHOROIHCRIOCRORCR = () -> {
         for (OptionRow var2x : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
            if (var2x instanceof ExpandableOptionRow var3x) {
               var3x.OOHRCOCCHRRRRCIOHORHRIHIHRIHII(this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.getText());
            }
         }
      };
      this.CRIOCOCRHRRIHCCRRORIRIHCIORHHO = new RHRIIIOICIOOICOHOIHHIIRORHORIR(
         this, "resetToDefaults", HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/reset-settings-24x24.png")
      );
      if (this.CHHHROIHHCIIROOIRCIIHICOOCRHIO) {
         this.IIOCHCOIHIORICCIROIHCHOIHCRCIO = new RHRIIIOICIOOICOHOIHHIIRORHORIR(
            this, "resetPosition", HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/reset-position-24x24.png")
         );
         this.IIOCHCOIHIORICCIROIHCHOIHCRCIO
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               (var1x, var2x, var3x) -> {
                  HRIIORRRCCIIHRRIOHOHHIHROCIOHI var4x = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)var2.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                     CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO
                  );
                  if (var4x != null) {
                     var4x.HIHCOOOHOHOCOHRHRRCRICROIIOIHR();
                  }

                  com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var5 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI)var2.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                     CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC
                  );
                  if (var5 != null) {
                     var5.RRHICHRIRRRCORIIIOICHIOIROCCRO(
                        var0x -> {
                           HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1xx = (HRIIORRRCCIIHRRIOHOHHIHROCIOHI)var0x.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                              CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIRHRHHCOOIOCRHOOCIHOOOROCHOIO
                           );
                           if (var1xx != null) {
                              var1xx.HIHCOOOHOHOCOHRHRRCRICROIIOIHR();
                           }
                        }
                     );
                  }

                  CORCRIRHROCICICHRHCIRCIHRHCIIO var6 = (CORCRIRHROCICICHRHCIRCIHRHCIIO)OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                     .bridge$getCurrentScreen();
                  var6.HOCOICHCHHHCIOHCIIIOOCCRHOHCCO().initGui();
                  return true;
               }
            );
      }

      this.CRIOCOCRHRRIHCCRRORIRIHCIORHHO
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            (var1x, var2x, var3x) -> {
               com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR var4x = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR)var2.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                  CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH
               );
               if (var4x != null) {
                  for (Option var6 : new ArrayList(var4x.RRRIIIRIORHCIHRRORIRCOCHOCHRHC())) {
                     var6.reset();
                  }
               }

               com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var7 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI)var2.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                  CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC
               );
               if (var7 != null) {
                  var7.RRHICHRIRRRCORIIIOICHIOIROCCRO(
                     var0x -> {
                        var0x.CORCRIRHROCICICHRHCIRCIHRHCIIO(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RCCICIHRCHHHCHRCOHHCRROCOHROOR)
                           .<BooleanOption>flatMap(OHICCRROROHOORIOHHOIHIHHIRCOHC::CIRHCRCOOHRICHHIIRRRICIRRRICHH)
                           .ifPresent(Option::reset);
                        com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR var1xx = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR)var0x.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
                           CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH
                        );
                        if (var1xx != null) {
                           for (Option var3xx : var1xx.RRRIIIRIORHCIHRRORIRCOCHOCHRHC()) {
                              var3xx.reset();
                           }
                        }

                        var0x.OHHRCIHOCRCIOOOOIOCCCRHHHOIIRH();
                     }
                  );
                  NativeScreenAndDraw.IHRRIIOOHOIHIHIHCHOHIIRHRRCRIR();
               }

               var2.OHHRCIHOCRCIOOOOIOCCCRHHHOIIRH();
               CORCRIRHROCICICHRHCIRCIHRHCIIO var8 = (CORCRIRHROCICICHRHCIRCIHRHCIIO)OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                  .bridge$getCurrentScreen();
               var8.HOCOICHCHHHCIOHCIIIOOCCRHOHCCO().initGui();
               return true;
            }
         );
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var2x, var3x, var4x) -> {
            for (GuiComponent var6 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               if (var6.dispatchSecondaryInput(var2x, var3x, var4x)) {
                  return true;
               }
            }

            if (this.CRIOCOCRHRRIHCCRRORIRIHCIORHHO.containsPointer(var2x, var3x)) {
               return this.CRIOCOCRHRRIHCCRRORIRIHCIORHHO.dispatchPrimaryInput(var2x, var3x, var4x);
            }

            if (this.CHHHROIHHCIIROOIRCIIHICOOCRHIO && this.IIOCHCOIHIORICCIROIHCHOIHCRCIO.containsPointer(var2x, var3x)) {
               return this.IIOCHCOIHIORICCIROIHCHOIHCRCIO.dispatchPrimaryInput(var2x, var3x, var4x);
            }

            if (var4x == 1 && this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.containsPointer(var2x, var3x)) {
               this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.setText("");
               return false;
            }

            if (this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.containsPointer(var2x, var3x)) {
               return this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.dispatchPrimaryInput(var2x, var3x, var4x);
            }

            if (this.containsPointer(var2x, var3x) && var3x >= this.y + 3.0F && var3x < this.y + 21.0F && var2x >= 4.0F && var2x <= var2x + 25.0F) {
               var1.ORHOHHIHRCIICIOROHHORCHIRCHHCH().OHIHRHCRCOICRCHIRHROCCOCHCIRCR().setText("");
               var1.setActivePanel(var1.ORHOHHIHRCIICIOROHHORCHIRCHHCH());
               var1.setActiveTab(0);
               return true;
            }

            if (var3x >= this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY() - 1.0F) {
               for (OptionRow var8 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
                  if (!var8.getOption().isHidden() && var8.containsPointer(var2x, var3x - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())
                     )
                   {
                     return var8.dispatchPrimaryInput(var2x, var3x - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var4x);
                  }
               }
            }

            return this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.containsPointer(var2x, var3x)
               ? this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.dispatchPrimaryInput(var2x, var3x, var4x)
               : false;
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2x, var3x) -> this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.dispatchSecondaryInput(var1x, var2x, var3x));
      this.buildModuleOptionRows();
      CRIHCRIRROOHHOHCCHOCIICHHIRRHR var4 = (CRIHCRIRROOHHOHCCHOCIICHHIRRHR)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
         .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HHHICHCORHRRIOCOHCCHICCRRCIRCO);
      if (var4 != null) {
         var4.RCOOHCHOIROIOIOHIOHIHIOOIRHOOR(true);
      }
   }

   public void buildModuleOptionRows() {
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var1 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
         .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC);
      COIRICIRIIORIRCORHOHICHOHHHRHO var2 = (COIRICIRIIORIRCORHOHICHOHHHRHO)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
         .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIOIRRCCOIRHRCIORRRHCCIOHOROHC);
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR var3 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
         .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH);
      HashSet var4 = new HashSet();
      if (var3 != null) {
         for (Option var6 : var3.ORICCRCHRIRHCOCHIRCHHHCOHRRORC()) {
            OptionRow var7 = var6.createRow(this);
            this.CCCICCRHORIRCCORRRCIHCIOIICOII.add(var7);
            if (var7 instanceof OptionGroupRow var8) {
               var4.add(var8);
            }
         }
      }

      if (var1 != null) {
         ArrayList var13 = new ArrayList();

         for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC var16 : var1.getChildren()) {
            if (!var16.RCORHCHCCORHIOICHIHCOOHHHOOHHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RRROIOIHRHCRIHCIIORIOHIRRHRRCI)
               && this.CCHRCIIOCOOCHICHORRHRRORCHOIOH(var16)) {
               var13.add(
                  new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
                     var16, this
                  )
               );
            }
         }

         if (var2 == null || var2.IIIHRIICHIRCHHRCRIOIOHHRCICOCO()) {
            this.CCCICCRHORIRCCORRRCIHCIOIICOII.addAll(0, var13);
         } else if (!var2.IIIHRIICHIRCHHRCRIOIOHHRCICOCO()) {
            this.CCCICCRHORIRCCORRRCIHCIOIICOII.addAll(var13);
         }

         for (Entry var17 : var1.ORHOOHOOHHHRRCCCCIOROCROCIHHOO().entrySet()) {
            CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var18 = (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var17.getKey();
            ArrayList var9 = new ArrayList();

            for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC var11 : (List)var17.getValue()) {
               if (this.CCHRCIIOCOOCHICHORRHRRORCHOIOH(var11)) {
                  var9.add(
                     new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
                        var11, this
                     )
                  );
               }
            }

            boolean var19 = false;

            for (OptionGroupRow var12 : var4) {
               if (var12.getOption().getId().equals(var18.getName())) {
                  var12.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().addAll(0, var9);
                  var19 = true;
                  break;
               }
            }

            if (!var19) {
               OptionGroupRow var21 = new OptionGroupRow(new OptionGroup(var18.getName()), this);
               var21.ICHCCIHRRRICCCRIHCHIIRICHCIOOI().addAll(var9);
               int var22 = this.OORCICHROIOOHICCRCRIORIIORIOOO(var18.getName());
               if (var22 != -1) {
                  this.CCCICCRHORIRCCORRRCIHCIOIICOII.remove(var22);
                  this.CCCICCRHORIRCCORRRCIHCIOIICOII.add(var22, var21);
               } else {
                  this.CCCICCRHORIRCCORRRCIHCIOIICOII.add(var21);
               }
            }
         }
      }
   }

   private int OORCICHROIOOHICCRCRIORIIORIOOO(String var1) {
      for (OptionRow var3 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         if (var3 instanceof OptionGroupHeadingRow var4 && var4.getOption().getId().equals(var1)) {
            return this.CCCICCRHORIRCCORRRCIHCIOIICOII.indexOf(var3);
         }
      }

      return -1;
   }

   private boolean CCHRCIIOCOOCHICHORRHRRORCHOIOH(CRRRHIIOROHIIOHRHHHRHOHIHCROHC var1) {
      ICOIIRIRRICCHHCCHRIHCHIROCOOHO var2 = (ICOIIRIRRICCHHCCHRIHCHIROCOOHO)var1.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(
         CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIHRORICIOCHOOROHRICOCIRRICOR
      );
      return var2 != null
         && var2.RCHCCIIOHCOOHOCICRHCRHHOIIRICI()
         && var1.CORCRIRHROCICICHRHCIRCIHRHCIIO(CRHICOOOCRHRIIHHOHHCRHICHIHROC.RCCICIHRCHHHCHRCOHHCRROCOHROOR)
            .flatMap(OHICCRROROHOORIOHHOIHIHHIRCOHC::CIRHCRCOOHRICHHIIRRRICIRRRICHH)
            .isPresent();
   }

   @Override
   public void update() {
      super.update();
      this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.update();
   }

   @Override
   protected List<OptionRow<?>> ORRRHRHIOORIRIOHCIIOCOHHOICRIH() {
      return new ArrayList<>();
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      float var5 = var2 + 27.0F;
      float var6 = var1 + var3;
      this.CRIOCOCRHRRIHCCRRORIRIHCIORHHO.setBounds(var6 - 4.0F - 18.0F, var2 + 6.0F, 14.0F, 14.0F);
      if (this.CHHHROIHHCIIROOIRCIIHICOOCRHIO) {
         this.IIOCHCOIHIORICCIROIHCHOIHCRCIO.setBounds(var6 - 4.0F - 36.0F, var2 + 6.0F, 14.0F, 14.0F);
         var6 -= 18.0F;
      }

      float var7 = 100.0F;
      float var8 = 14.0F;
      this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.setBounds(var6 - var7 - 8.0F - 18.0F, var2 + 6.0F, var7, var8);
      float var9 = 0.0F;
      OOOIOHCCCRHHIIRHHIORRIOIRORICO var10 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
         .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC);
      if (var10 != null) {
         String var11 = var10.getDescription();
         if (var11 != null && !var11.equalsIgnoreCase("") && !var11.equals("description")) {
            List var12 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var11, var3 - 12.0F);
            var9 += var12.size() * 8.0F + 8.0F;
            boolean var13 = var10.OHCHOORCROIRCHCIHIRORHOROIRRCH() != null && !var10.OHCHOORCROIRCHCIHIRORHOROIRRCH().isEmpty();
            if (var13) {
               String var14 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("originalAuthors", new Object[0]) + String.join(", ", var10.OHCHOORCROIRCHCIHIRORHOROIRRCH());
               List var15 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var14, var3 - 12.0F);
               var9 += var15.size() * 8.0F + 4.0F;
            }
         }
      }

      var5 += var9;
      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.setBounds(var1 + var3 - 6.0F, var5, 4.0F, var4 - 40.0F - var9);
      HashSet var24 = new HashSet();
      HashSet var25 = new HashSet();
      var3 -= 30.0F;
      float var26 = 0.0F;
      int var27 = 0;
      float var28 = var5;
      ArrayList var16 = new ArrayList();
      if (!this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.getText().isEmpty()) {
         String var17 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.getText());

         for (OptionRow var19 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
            if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var17, var19)) {
               var16.add(var19);
            }
         }

         HashSet var32 = new HashSet();
         var16.removeIf(
            var1x -> {
               if (var1x instanceof OptionGroupRow var2x) {
                  var2x.COIOOORCOCICRCHCROICCHORORCOCR()
                     .removeIf(
                        var1xx -> var1xx instanceof com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var2xx
                           && !var32.add(var2xx.IICCHRIRRHIRRCHCOORHHICCIRIORR())
                     );
                  return var2x.COIOOORCOCICRCHCROICCHORORCOCR().isEmpty();
               } else {
                  return false;
               }
            }
         );
      }

      for (int var29 = 0; var29 < this.CCCICCRHORIRCCORRRCIHCIOIICOII.size(); var29++) {
         OptionRow var33 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.get(var29);
         if (!this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.getText().isEmpty() && !var16.contains(var33)) {
            var33.layoutRow(var1 - var3, var2, var3);
         } else if (var33.getOption().isHidden()) {
            var24.add(var33.getOption());
         } else {
            if (var33 instanceof ColorPickerRow && ((ColorPickerRow)var33).isExtended()) {
               var25.add(((ColorPickerRow)var33).getOption());
            }

            boolean var36 = var33.usesHalfWidth();
            boolean var20 = var33.getOption() instanceof OptionGroup;
            float var21 = var36 ? var3 / 2.0F : var3;
            if (var27 == 2) {
               var27 = 0;
               var28 += var26;
               var26 = 0.0F;
            }

            if (!var36) {
               var27 = 0;
               var28 += var26;
               var26 = 0.0F;
            }

            var33.layoutRow(var1 + (var20 ? 0.0F : 15.0F) + var27 * (var3 / 2.0F), var28, var21);
            if (var33.getHeight() > var26) {
               var26 = var33.getHeight();
            }

            if (!var36) {
               var28 += var26;
               var26 = 0.0F;
            } else {
               if (var29 == this.CCCICCRHORIRCCORRRCIHCIOIICOII.size() - 1) {
                  var28 += var26;
               }

               var27++;
            }
         }
      }

      if (!var24.equals(this.ORHRIRCCHIHRCCRIRHHIHCRROCHRCR) && !this.first) {
         this.CCCICCRHORIRCCORRRCIHCIOIICOII.removeIf(this::OOCOIOIHCHOOHHROIHHRIRHIOCCOHO);
         this.ORHRIRCCHIHRCCRIRHHIHCRROCHRCR.removeAll(var24);

         for (Option var34 : this.ORHRIRCCHIHRCCRIRHHIHCRROCHRCR) {
            this.CCCICCRHORIRCCORRRCIHCIOIICOII.add(var34.createRow(this));
         }

         com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR var31 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
            .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH);
         if (var31 != null) {
            ArrayList var35 = new ArrayList(var31.ORICCRCHRIRHCOCHIRCHHHCOHRRORC());
            this.CCCICCRHORIRCCORRRCIHCIOIICOII.sort(Comparator.comparingInt(var1x -> var35.indexOf(var1x.getOption())));
         }
      }

      if (!this.RRICRIORICIHRIOOCRCOHHCHHCOCOO.equals(var25) && !this.first && this.RRICRIORICIHRIOOCRCOHHCHHCOCOO.size() <= var25.size()) {
         this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH() - 65.0F);
      }

      this.RRICRIORICIHRIOOCRCOHHCHHCOCOO = var25;
      if (!this.first) {
         this.ORHRIRCCHIHRCCRIRHHIHCRROCHRCR = var24;
      }

      this.first = false;
      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.ORICIOIIIIIORCHCICCRHRORRRCCHR(var28 - var5 + 4.0F);
      if (this.IIHHHIRICROOOOOIRHCOHHIIROIORH != null) {
         this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(-(this.IIHHHIRICROOOOOIRHCOHHIIROIORH.getY() - var5));
         this.IIHHHIRICROOOOOIRHCOHHIIROIORH = null;
      }
   }

   private boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(String var1, OptionRow<?> var2) {
      if (var2 instanceof OptionGroupHeadingRow) {
         return false;
      } else if (var2 instanceof ExpandableOptionRow var3 && var3.OOHRCOCCHRRRRCIOHORHRIHIHRIHII(var1)) {
         return true;
      } else {
         Option var9 = var2.getOption();
         if (var9.getName().toLowerCase().contains(var1)) {
            return true;
         }

         String[] var4 = var9.getName().split(" ");

         for (String var8 : var4) {
            var8 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(var8);
            if (var8.startsWith(var1)) {
               return true;
            }
         }

         return false;
      }
   }

   private boolean OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OptionRow<?> var1) {
      Option var2 = var1.getOption();
      if (var2.isHidden()) {
         return true;
      }

      if (var2 instanceof OptionGroup) {
         for (Option var4 : var2.getChildren()) {
            if (!var4.isHidden()) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y, this.width, 25.0F, 8.0F, 889192448, true, true, false, false);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         var1, this.x, this.y + 25.0F, this.width, this.height - 25.0F, 12.0F, 536870912, false, false, true, true
      );
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x, this.y + 24.0F, this.width, 1.0F, 553648127);
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CHCIHRRIIHHHHHOIHRHIHHIIOCICOO()
         .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.RRCHOCORORCHRCHHOOCOOIOHOHOROO, this.x + 30.0F, this.y + 7.0F, -1);
      float var5 = 0.0F;
      OOOIOHCCCRHHIIRHHIORRIOIRORICO var6 = (OOOIOHCCCRHHIIRHHIORRIOIRORICO)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
         .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ROCOCICIOIIIRHRHOHRRHROORROOHC);
      if (var6 != null) {
         String var7 = var6.getDescription();
         if (var7 != null && !var7.isEmpty() && !var7.equals("description")) {
            List var8 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var7, this.width - 12.0F);
            int var9 = 0;

            for (String var11 : var8) {
               HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI()
                  .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var11, this.x + 6.0F, this.y + 28.0F + var9 * 8.0F + 0.5F, -1);
               var9++;
            }

            var5 += var9 * 8.0F + 8.0F;
            boolean var21 = var6.OHCHOORCROIRCHCIHIRORHOROIRRCH() != null && !var6.OHCHOORCROIRCHCIHIRORHOROIRRCH().isEmpty();
            int var24 = 0;
            if (var21) {
               String var12 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("originalAuthors", new Object[0]) + String.join(", ", var6.OHCHOORCROIRCHCIHIRORHOROIRRCH());

               for (String var15 : HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var12, this.width - 12.0F)) {
                  HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI()
                     .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var15, this.x + 6.0F, this.y + 24.0F + var5 + var24 * 8.0F + 0.5F, -1);
                  var24++;
               }

               var5 += var24 * 8.0F + 4.0F;
            }

            NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x, this.y + 24.0F + (var21 ? 2.0F : 0.0F), this.width, var5, 352321536);
            NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(
               var1, this.x, this.y + 25.0F + (var21 ? 3.0F : 0.0F) + var9 * 8.0F + var24 * 8.0F + 8.0F, this.width, 1.0F, 553648127
            );
         }
      }

      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.OOOCIOOHOCHRCHHCOCROHICHRROORR, 8.0F, this.x + 7.0F, this.y + 4.0F, -1);
      if (this.containsPointer(var2, var3) && var3 > this.y + 3.0F && var3 < this.y + 21.0F && var2 >= this.x + 4.0F && var2 <= this.x + 25.0F) {
         NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.OOOCIOOHOCHRCHHCOCROHICHRROORR, 8.0F, this.x + 7.0F, this.y + 4.0F, -1);
      }

      this.CRIOCOCRHRRIHCCRRORIRIHCIORHHO.renderComponent(var1, var2, var3, var4);
      if (this.CHHHROIHHCIIROOIRCIIHICOOCRHIO) {
         this.IIOCHCOIHIORICCIROIHCHOIHCRCIO.renderComponent(var1, var2, var3, var4);
      }

      this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.renderComponent(var1, var2, var3, var4);
      var1.push();
      float var16 = this.IRHIHCICOOCRICRRHCIOOIRCOOIOIH();
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1,
         (int)this.x,
         (int)(this.y + 26.0F + var5),
         (int)(this.x + this.width),
         (int)(this.y + this.height),
         (int)(NativeScreenAndDraw.IROICCOROICCRCOCCOHHHRORCHRIRR().ICIRRRIRIIHOHIHRIIOHCCHOIRRRRO() * NativeScreenAndDraw.getScale()),
         (int)var16
      );
      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var2, var3, var4);

      for (GuiComponent var19 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         boolean var22 = var19.getY() + var19.getHeight() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            < this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY();
         boolean var25 = var19.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            > this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getHeight();
         if (!var22 && !var25) {
            var19.renderComponent(
               var1,
               var2,
               var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(),
               var4 && var3 >= this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY() - 1.0F && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var19, var2, var3)
            );
         }
      }

      if (this.RORRHCHHHRHRORRRCOORIRRCOCIHIC != null) {
         this.RORRHCHHHRHRORRRCOORIRRCOCIHIC
            .renderComponent(
               var1,
               var2,
               var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH(),
               var4 && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.RORRHCHHHRHRORRRCOORIRRCOCIHIC, var2, var3)
            );
      }

      this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, var2, var3, var4);
      NativeScreenAndDraw.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1);
      var1.pop();

      for (OptionRow var20 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
         boolean var23 = var20.getY() + var20.getHeight() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            < this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY();
         boolean var26 = var20.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            > this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getY() + this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.getHeight();
         if (!var23 && !var26) {
            if (var20.containsTooltipPointer(var2, var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
               var20.renderDescriptionTooltip(var1, var2, var3);
            }

            if (var20 instanceof LabelledInputRow var27
               && var27.IHICIRRHOCHHCHHHCIOIRIHRCRIIOI().containsPointer(var2, var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
               var27.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var1, var2, var3);
            }

            if (var20 instanceof AutoHotkeyRow var28
               && var28.IHICIRRHOCHHCHHHCIOIRIHRCRIIOI().containsPointer(var2, var3 - this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
               var28.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var1, var2, var3);
            }
         }
      }
   }

   public static boolean CRRRHIIOROHIIOHRHHHRHOHIHCROHC(OptionRow<?> var0) {
      return var0 instanceof EditingState && ((EditingState)var0).isEditing()
         || var0 instanceof AutoHotkeyRow var2 && var2.getOption().HHICCIHIROOOHHCRRRHOCIRCHRCIHH()
         || var0 instanceof RCOOHCHOIROIOIOHIOHIHIOOIRHOOR var1 && var1.getOption().HHICCIHIROOOHHCRRRHOCIRCHRCIHH();
   }

   private boolean CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OptionRow<?> var1) {
      return var1 instanceof COOCOOOHIOOOOCHRIRIRORHOHIOCHR && ((COOCOOOHIOOOOCHRIRIRORHOHIOCHR)var1).HRHOOHOHROORIOHOIIIOORHCCHCRCR();
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE) {
         if (this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
            this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
         } else {
            for (OptionRow var7 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               var7.onTypedKey(var1, var2);
            }
         }
      } else if (!this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, var2)) {
         if (var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_BACK || var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_LEFT) {
            boolean var3 = false;

            for (OptionRow var5 : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
               if (this.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var5) || CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var5)) {
                  var3 = true;
                  break;
               }
            }

            if (!var3) {
               ((ModBrowserShell)this.HIROIIHIICIHICRIOHHCROCROHCCRO).ORHOHHIHRCIICIOROHHORCHIRCHHCH().OHIHRHCRCOICRCHIRHROCCOCHCIRCR().setText("");
               ((ModBrowserShell)this.HIROIIHIICIHICRIOHHCROCROHCCRO)
                  .setActivePanel(((ModBrowserShell)this.HIROIIHIICIHICRIOHHCROCROHCCRO).ORHOHHIHRCIICIOROHHORCHIRCHHCH());
               ((ModBrowserShell)this.HIROIIHIICIHICRIOHHCROCROHCCRO).setActiveTab(0);
               return;
            }
         }

         super.onTypedKey(var1, var2);
      }
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.RRCOCCCIORORORHCCHHOOHOIOIIHCC.onMouseWheel(var1);
   }

   @Override
   public boolean isEditing() {
      return super.isEditing() || this.CIRRHHCIRCICRCHROHOOORHOIRCCCO.isEditing();
   }

   public void rebuildModuleOptionRows() {
      int var1 = -1;
      int var2 = 0;

      for (Iterator var3 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.iterator(); var3.hasNext(); var2++) {
         OptionRow var4 = (OptionRow)var3.next();
         if (var4 instanceof com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI
            )
          {
            if (var1 == -1) {
               var1 = var2;
            }

            var3.remove();
         }
      }

      if (var1 == -1) {
         COIRICIRIIORIRCORHOHICHOHHHRHO var6 = (COIRICIRIIORIRCORHOHICHOHHHRHO)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
            .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.OIOIRRCCOIRHRCIORRRHCCIOHOROHC);
         if (var6 != null && !var6.IIIHRIICHIRCHHRCRIOIOHHRCICOCO()) {
            var1 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.size();
         } else {
            var1 = 0;
         }
      }

      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI var7 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.HRIIORRRCCIIHRRIOHOHHIHROCIOHI)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
         .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.HCOORCHIRORROCCRIHRHCHOIOOHICC);
      if (var7 != null) {
         for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC var5 : var7.getChildren()) {
            if (this.CCHRCIIOCOOCHICHORRHRRORCHOIOH(var5)) {
               this.CCCICCRHORIRCCORRRCIHCIOIICOII
                  .add(
                     var1,
                     new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(
                        var5, this
                     )
                  );
               var1++;
            }
         }
      }
   }

   public void IIIRCROHRCIHRRHCOCROHOOOOCHHCC() {
      int var1 = -1;
      int var2 = 0;

      for (Iterator var3 = this.CCCICCRHORIRCCORRRCIHCIOIICOII.iterator(); var3.hasNext(); var2++) {
         OptionRow var4 = (OptionRow)var3.next();
         if (!(
               var4 instanceof com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI
            )
            && !(var4 instanceof ModifiableStringSetRow)) {
            if (var1 == -1) {
               var1 = var2;
            }

            var3.remove();
         }
      }

      if (var1 == -1) {
         var1 = 0;
      }

      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR var6 = (com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.RHRIIIOICIOOICOHOIHHIIRORHORIR)this.CHIIICRIOHCORORRRHCHRRCRCHHHOC
         .HRHHIHCRCCIORIOOIIHROOIIRHIOHH(CRHICOOOCRHRIIHHOHHCRHICHIHROC.ICIRCRIHROIOOORRIRRHOCRRICIICH);
      if (var6 != null) {
         for (Option var5 : var6.ORICCRCHRIRHCOCHIRCHHHCOHRRORC()) {
            if (!(var5 instanceof ModifiableStringSetOption)) {
               this.CCCICCRHORIRCCORRRCIHCIOIICOII.add(var1, var5.createRow(this));
               var1++;
            }
         }
      }
   }

   @Override
   public void HCCCHIRHIHCHIHRHRIRCOCCHHRRRCR() {
      if (this.CHIIICRIOHCORORRRHCHRRCRCHHHOC instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1) {
         var1.HCCCHIRHIHCHIHRHRIRCOCCHHRRRCR();
      }
   }

   @Override
   public void onClose() {
      if (this.CHIIICRIOHCORORRRHCHRRCRCHHHOC instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1) {
         var1.onClose();
      }
   }

   @Generated
   public CRRRHIIOROHIIOHRHHHRHOHIHCROHC ROHORRCRIRHCOHCRICHICRRIRHIROH() {
      return this.CHIIICRIOHCORORRRHCHRRCRCHHHOC;
   }

   @Generated
   public Scrollbar OCIRROCRHOHCOORIOCOCOIHRIRRRRI() {
      return this.RRCOCCCIORORORHCCHHOOHOIOIIHCC;
   }

   @Generated
   public void CRIHCRIRROOHHOHCCHOCIICHHIRRHR(GuiComponent var1) {
      this.IIHHHIRICROOOOOIRHCOHHIIROIORH = var1;
   }

   @Generated
   public SearchField CHCHOIOORHIHRHRIIIIRRIHORCIOCC() {
      return this.CIRRHHCIRCICRCHROHOOORHOIRCCCO;
   }
}
