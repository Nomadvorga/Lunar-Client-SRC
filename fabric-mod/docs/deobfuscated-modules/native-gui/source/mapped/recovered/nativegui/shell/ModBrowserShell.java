package recovered.nativegui.shell;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CICIOCIOOCROCIORCRHOHHRRIOOHHI;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CRRRHIIOROHIIOHRHHHRHOHIHCROHC;
import com.moonsworth.lunar.client.ORHHHIOORROROCCHCIRHHCIHHHIHRC.CRHICOOOCRHRIIHHOHHCRHICHIHROC;
import com.moonsworth.lunar.client.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ThreadLocalRandom;
import lombok.Generated;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.MenuBackgroundScreen;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.editor.HudMovementScreen;
import recovered.nativegui.mods.ModGridPanel;
import recovered.nativegui.mods.StaffModsPanel;
import recovered.nativegui.settings.GeneralSettingsPanel;
import recovered.nativegui.settings.ModuleSettingsPanel;
import recovered.nativegui.waypoints.DriverRoutes;
import recovered.nativegui.waypoints.DriverScreenManager;

public class ModBrowserShell extends GuiComponent implements EditingState {
   private List<HeaderTab> HRIHRCOCOIOCCCIHCOHCRIORCOHRII = new ArrayList<>();
   private EditHudLayoutButton ORHOCOHOHCICCRRIOIRCHCOOHHRORI;
   private HeaderTab OROOCRROOHIRIORIICRCRIRRORHORC;
   private ModGridPanel CRCIOHRRIHOCCRRRHOIOCHIHIRHIOR;
   private StaffModsPanel CCHOHCOIHHICRIHHIHHHHRCCHOCHHI;
   private GeneralSettingsPanel HHHHICRCOHOIRRIHCOOHOHHCHICOHH;
   private GuiComponent CRHRHOCRRHCICIRHCOCOHHIRHCCOCO;
   private CICIOCIOOCROCIORCRHOHHRRIOOHHI IOOCHRCCRORRIIRRICHCCICCHOIOCH;
   private Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, ProfileRow> ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO = new LinkedHashMap<>();
   private HHHIHHHCCHIORIOORIHOICHOORCOOR HICOOCORCICRIICCCRRRIIRHHOIRRH = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/pencil-64.png");
   private HHHIHHHCCHIORIOORIHOICHOORCOOR RCCHICICRCOIHRIOCICORHROCRICIO = HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/exit-17x17.png");
   private final ModBrowserScreen HOHIOHOHRRIIIHHOHIOICOIRCRIIOR;

   public ModBrowserShell(ModBrowserScreen var1, GuiComponent var2) {
      super(var2);
      this.HOHIOHOHRRIIIHHOHIOICOIRCRIIOR = var1;
      this.CRCIOHRRIHOCCRRRHOIOCHIHIRHIOR = new ModGridPanel(this);
      this.HHHHICRCOHOIRRIHCOOHOHHCHICOHH = new GeneralSettingsPanel(this);
      this.CCHOHCOIHHICRIHHIHHHHRCCHOCHHI = new StaffModsPanel(this);
      this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO = this.CRCIOHRRIHOCCRRRHOIOCHIHIRHIOR;
      HeaderTab var3;
      this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.add(var3 = new HeaderTab(this, "mods"));
      var3.setActive(true);
      HeaderTab var4;
      this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.add(var4 = new HeaderTab(this, "settings"));
      HeaderTab var5;
      this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.add(var5 = new HeaderTab(this, "waypoints"));
      HeaderTab var6 = null;

      for (CRRRHIIOROHIIOHRHHHRHOHIHCROHC var8 : OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
         .CICCOROOHCHIIHRRROCIICIHHHOIOI()
         .IROOOHHROICCHORCICOCRCORHIRROH()) {
         if (((com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC.CHROIIOOOOICOOOROICIRHHOOORHHR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var8.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(
               CRHICOOOCRHRIIHHOHHCRHICHIHROC.CCRIOCHICIORHRIRIRICCRORICCIOR
            ))
            .CCRCRRCHHRHCICRHCOOCCICORRICOH()) {
            this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.add(var6 = new HeaderTab(this, "staff"));
            break;
         }
      }

      this.IOOCHRCCRORRIIRRICHCCICCHOIOCH = new CICIOCIOOCROCIORCRHOHHRRIOOHHI(
         null, HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/mainmenu/exit-17x17.png")
      );
      this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI = new EditHudLayoutButton(this, "editHudLayout", HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHHRRCRIHOHCHIRHHHRRRHOCRCIHC());
      this.OROOCRROOHIRIORIICRCRIRRORHORC = new HeaderTab(this, "saveNewProfile", HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OCHHRRCRIHOHCHIRHHHRRRHOCRCIHC());
      this.rebuildProfiles();
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         (var1x, var2x, var3x) -> {
            for (GuiComponent var5x : this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII) {
               if (var5x.containsPointer(var1x, var2x)) {
                  return var5x.dispatchPrimaryInput(var1x, var2x, var3x);
               }
            }

            for (ProfileRow var7 : this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO.values()) {
               if (var7.containsPointer(var1x, var2x)) {
                  var7.dispatchPrimaryInput(var1x, var2x, var3x);
               }
            }

            if (this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI.containsPointer(var1x, var2x)) {
               return this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI.dispatchPrimaryInput(var1x, var2x, var3x);
            } else {
               return this.OROOCRROOHIRIORIICRCRIRRORHORC.containsPointer(var1x, var2x)
                  ? this.OROOCRROOHIRIORIICRCRIRRORHORC.dispatchPrimaryInput(var1x, var2x, var3x)
                  : this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.dispatchPrimaryInput(var1x, var2x, var3x);
            }
         }
      );
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
         (var1x, var2x, var3x) -> {
            for (GuiComponent var5x : this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII) {
               if (var5x.containsPointer(var1x, var2x)) {
                  return var5x.dispatchSecondaryInput(var1x, var2x, var3x);
               }
            }

            for (ProfileRow var7 : this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO.values()) {
               if (var7.containsPointer(var1x, var2x)) {
                  var7.dispatchSecondaryInput(var1x, var2x, var3x);
               }
            }

            if (!this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI.containsPointer(var1x, var2x)) {
               return this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI.dispatchSecondaryInput(var1x, var2x, var3x);
            } else {
               return !this.OROOCRROOHIRIORIICRCRIRRORHORC.containsPointer(var1x, var2x)
                  ? this.OROOCRROOHIRIORIICRCRIRRORHORC.dispatchSecondaryInput(var1x, var2x, var3x)
                  : this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO != null && this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.dispatchSecondaryInput(var1x, var2x, var3x);
            }
         }
      );
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         (var2x, var3x, var4x) -> {
            if (this.IOOCHRCCRORRIIRRICHCCICCHOIOCH.containsPointer(var2x, var3x)) {
               OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$displayScreen(var1.OHRIOCOIRRORCIRCOHCIIIHHRIRCRH());
               return true;
            }

            for (GuiComponent var6x : this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII) {
               if (var6x.containsPointer(var2x, var3x)) {
                  return var6x.dispatchReleaseInput(var2x, var3x, var4x);
               }
            }

            for (ProfileRow var8x : this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO.values()) {
               if (var8x.containsPointer(var2x, var3x)) {
                  var8x.dispatchReleaseInput(var2x, var3x, var4x);
               }
            }

            if (this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI.containsPointer(var2x, var3x)) {
               return this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI.dispatchReleaseInput(var2x, var3x, var4x);
            } else if (this.OROOCRROOHIRIORIICRCRIRRORHORC.containsPointer(var2x, var3x)) {
               return this.OROOCRROOHIRIORIICRCRIRRORHORC.dispatchReleaseInput(var2x, var3x, var4x);
            } else {
               return this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.containsPointer(var2x, var3x)
                  ? this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.dispatchReleaseInput(var2x, var3x, var4x)
                  : false;
            }
         }
      );
      var3.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         this.setActivePanel(this.CRCIOHRRIHOCCRRRHOIOCHIHIRHIOR);
         this.setActiveTab(0);
         return true;
      });
      var4.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         this.setActivePanel(this.HHHHICRCOHOIRRIHCOOHOHHCHICOHH);
         this.setActiveTab(1);
         return true;
      });
      var5.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         DriverScreenManager.COOHHOHROOCRICIRHRICICHOROCCRO().OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(DriverRoutes.NAVIGATOR);
         this.setActiveTab(2);
         return true;
      });
      if (var6 != null) {
         var6.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
            this.setActivePanel(this.CCHOHCOIHHICRIHHIHHHHRCCHOCHHI);
            this.setActiveTab(3);
            return true;
         });
      }

      this.OROOCRROOHIRIORIICRCRIRRORHORC
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            (var2x, var3x, var4x) -> {
               if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HHOOIRRROIHOCRHHHOICCHCRRRORIR().ROCIHHOOHHHRCIHHHOHCRHCOCOHOIR().size()
                  >= 8) {
                  return false;
               }

               OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                  .HHOOIRRROIHOCRHHHOICCHCRRRORIR()
                  .CIRCRCCOOICHROIROIIHCCICCRIIHH(this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO("profile", new Object[]{ThreadLocalRandom.current().nextInt()}));
               this.rebuildProfiles();
               var1.init();
               return true;
            }
         );
      this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI
         .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
            (var0, var1x, var2x) -> {
               try {
                  if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getWorld() == null) {
                     OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                        .bridge$displayScreen(
                           OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
                              .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new MenuBackgroundScreen(new HudMovementScreen()))
                        );
                  } else {
                     OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                        .bridge$displayScreen(
                           OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC().CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(new HudMovementScreen())
                        );
                  }
               } catch (Exception var4x) {
                  var4x.printStackTrace();
               }

               return true;
            }
         );
   }

   public void rebuildProfiles() {
      this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO.clear();
      List var1 = OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HHOOIRRROIHOCRHHHOICCHCRRRORIR().ROCIHHOOHHHRCIHHHOHCRHCOCOHOIR();
      Collections.reverse(var1);

      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var3 : var1) {
         this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO.put(var3, new ProfileRow(this, ""));
      }

      float var6 = 43.0F;

      for (Entry var4 : this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO.entrySet()) {
         float var5 = var6;
         ((ProfileRow)var4.getValue())
            .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               (var3x, var4x, var5x) -> {
                  if (this.containsPointer(var3x, var4x)
                     && var4x > this.y + var5
                     && var4x < this.y + var5 + 14.0F
                     && var3x >= this.x + 95.0F
                     && var3x <= this.x + 104.0F) {
                     if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getWorld() == null) {
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                           .bridge$displayScreen(
                              OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
                                 .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                                    new MenuBackgroundScreen(
                                       new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                                          OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentScreen(),
                                          (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var4.getKey()
                                       )
                                    )
                                 )
                           );
                     } else {
                        OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII()
                           .bridge$displayScreen(
                              OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.HIROCRRRRIOROOOCOHRIHICHCIRRIC()
                                 .CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                                    new com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.COCIOCRRHIIRIROIHICIROOIIHCHIR.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
                                       OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII().bridge$getCurrentScreen(),
                                       (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var4.getKey()
                                    )
                                 )
                           );
                     }

                     return true;
                  } else {
                     if (OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                        .HHOOIRRROIHOCRHHHOICCHCRRRORIR()
                        .CRHRIRRCCCOOOHICIIHCIOIORIICOH()
                        .equals(var4.getKey())) {
                        return false;
                     }

                     OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC()
                        .HHOOIRRROIHOCRHHHOICCHCRRRORIR()
                        .OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((CIOOHHCHIIHOOIIRRIIHHRCOICOIOC)var4.getKey());
                     if (this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO instanceof ModuleSettingsPanel var6x) {
                        var6x.rebuildModuleOptionRows();
                     }

                     this.HOHIOHOHRRIIIHHOHIOICOIRCRIIOR.init();
                     return true;
                  }
               }
            );
         var6 += 16.0F;
      }
   }

   public void setActivePanel(GuiComponent var1) {
      if (this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO instanceof ModGridPanel && !(var1 instanceof ModGridPanel)) {
         OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HCHOCOCCCICHICOCHCCCORIOOHCIRI().HHRCIRORROORRCRIICRRHCROCOHOOH();
      }

      if (this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var2) {
         var2.onClose();
      }

      this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO = var1;
      if (this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var4) {
         var4.HCCCHIRHIHCHIHRHRIRCOCCHHRRRCR();
      }
   }

   public void setActiveTab(int var1) {
      for (int var2 = 0; var2 < this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.size(); var2++) {
         this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.get(var2).setActive(var2 == var1);
      }
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      float var5 = 0.0F;
      float var6 = 0.0F;
      this.IOOCHRCCRORRIIRRICHCCICCHOIOCH.setBounds(var1 + this.getWidth() - 24.0F, var2 + 8.0F, 16.0F, 16.0F);

      for (HeaderTab var8 : this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII) {
         var6 += var8.getWidth() + (this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.indexOf(var8) == this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.size() - 1 ? 0.0F : 8.0F);
      }

      for (HeaderTab var12 : this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII) {
         var12.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + this.getWidth() / 2.0F - var6 / 2.0F + var5, var2 + 8.0F);
         var5 += var12.getWidth() + (this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.indexOf(var12) == this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII.size() - 1 ? 0.0F : 8.0F);
      }

      float var11 = 43.0F;

      for (Entry var9 : this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO.entrySet()) {
         if (com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC()
            .HHOOIRRROIHOCRHHHOICCHCRRRORIR()
            .ROCIHHOOHHHRCIHHHOHCRHCOCOHOIR()
            .contains(var9.getKey())) {
            ((ProfileRow)var9.getValue()).setBounds(var1, var2 + (var11 - 1.0F), 105.0F, 16.0F);
            var11 += 16.0F;
         }
      }

      this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI.setBounds(var1 + 8.0F, var2 + var4 - 15.5F, 88.0F, 11.0F);
      this.OROOCRROOHIRIORIICRCRIRRORHORC.setBounds(var1 + 5.0F, var2 + var4 - 46.0F, 94.0F, 12.0F);
      this.OROOCRROOHIRIORIICRCRIRRORHORC.RORRORIHIIOIOOIRHIHIIIHROCOHHR(1.0F);
   }

   @Override
   public void update() {
      this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.update();
   }

   @Override
   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      return this.HCICHCRICCRICOOCOCOOIOOROCRORC != null && this.HCICHCRICCRICOOCOCOOIOOROCRORC.accept(var1, var2, var3);
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      NativeScreenAndDraw.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, this.x - 1.0F, this.y, this.width + 2.0F, this.height, 4.0F, 1612586526);
      NativeScreenAndDraw.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var1, this.x, this.y + 1.0F, this.width, this.height - 2.0F, 3.25F, 1075715614);
      NativeScreenAndDraw.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, this.x, this.y + 1.0F, this.width, this.height - 2.0F, 5.0F, -1306912744);
      NativeScreenAndDraw.CRIHCRIRROOHHOHCCHOCIICHHIRRHR(var1, this.x, this.y + 1.0F, this.width, 32.0F, 5.0F, 905969664);
      NativeScreenAndDraw.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(var1, this.x, this.y + 32.5F, this.width, 0.5F, 553648127);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y + this.height - 20.0F, 105.0F, 19.0F, 7.0F, 536870912, false, true, true, false);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y + 42.0F, 105.0F, this.height - 70.0F, 8.0F, 536870912, false, true, false, true);
      NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y + this.height - 52.0F, 105.0F, 24.0F, 8.0F, 1073741824, false, false, false, true);
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x + 9.0F, this.y + 8.0F, true, false);
      this.IOOCHRCCRORRIIRRICHCCICCHOIOCH.renderComponent(var1, var2, var3, var4 && this.IOOCHRCCRORRIIRRICHCCICCHOIOCH.containsPointer(var2, var3));
      float var5 = 43.0F;
      int var6 = 0;

      for (CIOOHHCHIIHOOIIRRIIHHRCOICOIOC var8 : this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO.keySet()) {
         boolean var9 = var6 == 0;
         if (var8.isActive()) {
            NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y + var5 - 1.0F, 105.0F, 16.0F, 8.0F, 553648127, false, var9, false, false);
         }

         NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.x, this.y + var5, 104.0F, 14.0F, 5.0F, 553648127, false, var9, false, false);
         NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this.HICOOCORCICRIICCCRRRIIRHHOIRRH, 3.5F, this.x + 95.0F, this.y + (var5 + 3.5F), 872415231);
         if (this.containsPointer(var2, var3) && var3 > this.y + var5 && var3 < this.y + var5 + 14.0F && var2 >= this.x + 95.0F && var2 <= this.x + 104.0F) {
            NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
               var1, this.HICOOCORCICRIICCCRRRIIRHHOIRRH, 3.5F, this.x + 95.0F, this.y + (var5 + 3.5F), 872415231
            );
         }

         float var10 = 8.0F;
         if (var8.getIcon() != null) {
            NativeScreenAndDraw.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, var8.getIcon(), this.x + 2.0F, this.y + (var5 + 3.5F), 8.0F, 8.0F, -1493172225);
            var10 += 6.0F;
         }

         StringBuilder var11 = new StringBuilder();
         char[] var12 = var8.getDisplayName().toCharArray();
         int var13 = var12.length;

         for (int var14 = 0; var14 < var13; var14++) {
            Character var15 = var12[var14];
            var11.append(var15).append(" ");
         }

         HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR()
            .ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var11.toString(), this.x + var10, this.y + (var5 + 3.5F), -1342177281);
         var5 += 16.0F;
         var6++;
      }

      this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.setBounds(this.x + 110.0F, this.y + 42.5F, this.width - 115.0F, this.height - 48.0F);

      for (GuiComponent var17 : this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII) {
         var17.renderComponent(var1, var2, var3, var4);
      }

      this.ORHOCOHOHCICCRRIOIRCHCOOHHRORI.renderComponent(var1, var2, var3, var4);
      this.OROOCRROOHIRIORIICRCRIRRORHORC
         .renderComponent(
            var1,
            var2,
            var3,
            var4
               && OCCCRIOCCCOCOHHROCOICRIIHCICIC.ORIOIOOCRRCIOIORORCHICHCRCIOIC().HHOOIRRROIHOCRHHHOICCHCRRRORIR().ROCIHHOOHHHRCIHHHOHCRHCOCOHOIR().size() < 7
         );
      this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.onTypedKey(var1, var2);
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.onMouseWheel(var1);
   }

   @Override
   public void close() {
      if (this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO instanceof CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC var1) {
         var1.onClose();
      }

      this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO.close();
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(false);
   }

   @Override
   public boolean isEditing() {
      return this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO instanceof EditingState && ((EditingState)this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO).isEditing();
   }

   @Generated
   public List<HeaderTab> CRIROIOIHOICOHHRRCOIIRHRHORIOC() {
      return this.HRIHRCOCOIOCCCIHCOHCRIORCOHRII;
   }

   @Generated
   public ModGridPanel ORHOHHIHRCIICIOROHHORCHIRCHHCH() {
      return this.CRCIOHRRIHOCCRRRHOIOCHIHIRHIOR;
   }

   @Generated
   public StaffModsPanel HIOCIROOCIRICIOICHHROCRIHROHII() {
      return this.CCHOHCOIHHICRIHHIHHHHRCCHOCHHI;
   }

   @Generated
   public GeneralSettingsPanel HIHIIRCCRCOIRCOCOOHICCHIOOCICC() {
      return this.HHHHICRCOHOIRRIHCOOHOHHCHICOHH;
   }

   @Generated
   public GuiComponent HHCHICIRCRIHCORHRIICIRROHIOCCO() {
      return this.CRHRHOCRRHCICIRHCOCOHHIRHCCOCO;
   }

   @Generated
   public Map<CIOOHHCHIIHOOIIRRIIHHRCOICOIOC, ProfileRow> HIOOHHROROHCIHRHOHRHCIRRRIIHII() {
      return this.ICRIHHHOIOHIHHOHHOOHHRHCCIHCCO;
   }
}
