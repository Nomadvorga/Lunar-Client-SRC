package recovered.nativegui.settings;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.HHCRICOHICCHRIORHROHRICHRCRRCH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import lombok.Generated;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.GuiContainer;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.ColorOption;
import recovered.nativegui.options.Option;
import recovered.nativegui.options.OptionGroup;
import recovered.nativegui.widgets.ColorPickerRow;
import recovered.nativegui.widgets.ExpandableOptionRow;
import recovered.nativegui.widgets.LabelledInputRow;
import recovered.nativegui.widgets.OptionGroupHeadingRow;
import recovered.nativegui.widgets.OptionRow;
import recovered.nativegui.widgets.Scrollbar;
import recovered.nativegui.widgets.SearchField;

public class GeneralSettingsPanel extends GuiContainer<GuiComponent> {
   private List<GeneralSettingsCategoryButton> categoryButtons;
   private Map<GeneralSettingsCategory, List<OptionRow<?>>> rowsByCategory;
   private GeneralSettingsCategory activeCategory = GeneralSettingsCategory.GENERAL;
   private SearchField searchField;
   private Scrollbar scrollbar;
   private Set<ColorOption> expandedColorOptions = new HashSet<>();
   private boolean first = true;

   public GeneralSettingsPanel(GuiComponent var1) {
      super(var1);
      this.scrollbar = new Scrollbar(this);
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2, var3) -> {
         for (GeneralSettingsCategoryButton var5x : this.categoryButtons) {
            if (var5x.containsPointer(var1x, var2)) {
               return var5x.dispatchPrimaryInput(var1x, var2, var3);
            }
         }

         for (GuiComponent var8x : this.CCCICCRHORIRCCORRRCIHCIOIICOII) {
            if (var8x.dispatchSecondaryInput(var1x, var2, var3)) {
               return true;
            }
         }

         if (this.searchField.containsPointer(var1x, var2)) {
            if (var3 == 1) {
               this.searchField.setText("");
               return true;
            } else {
               return this.searchField.dispatchPrimaryInput(var1x, var2, var3);
            }
         } else {
            if (var2 > this.searchField.getY() + this.searchField.getHeight() + 3.0F) {
               for (OptionRow var9x : this.rowsByCategory.get(this.activeCategory)) {
                  if (var9x.dispatchSecondaryInput(var1x, var2 - this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3)) {
                     return true;
                  }

                  if (var9x.containsPointer(var1x, var2 - this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
                     return var9x.dispatchPrimaryInput(var1x, var2 - this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3);
                  }
               }
            }

            return this.scrollbar.containsPointer(var1x, var2) && this.scrollbar.dispatchPrimaryInput(var1x, var2, var3);
         }
      });
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2, var3) -> this.searchField.dispatchSecondaryInput(var1x, var2, var3));
      this.categoryButtons = new ArrayList<>();

      for (GeneralSettingsCategory var5 : GeneralSettingsCategory.values()) {
         GeneralSettingsCategoryButton var6;
         this.categoryButtons.add(var6 = new GeneralSettingsCategoryButton(var5, this));
         if (var5 == GeneralSettingsCategory.GENERAL) {
            var6.setActive(true);
         }

         var6.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var2, var3, var4) -> {
            for (GeneralSettingsCategoryButton var6x : this.categoryButtons) {
               var6x.setActive(false);
            }

            var6.setActive(true);
            this.activeCategory = var6.CCOOOOOIIIHOHORRHIOHOCROHCHICC();
            this.setBounds(this.x, this.y, this.width, this.height);
            return true;
         });
      }

      this.rowsByCategory = new HashMap<>();

      for (Entry var8 : this.OOOHIOOIHROOICRRRHORIOCHCCHHIC.RCORCIHOIIRIHOIROIOCCCCHHOCHHC().getEntries().entrySet()) {
         this.rowsByCategory.putIfAbsent((GeneralSettingsCategory)var8.getKey(), new ArrayList<>());
         SettingsSection var9 = (SettingsSection)var8.getValue();

         for (Option var11 : var9.getRootOptions()) {
            if (!var11.isHidden()) {
               this.rowsByCategory.get(var8.getKey()).add(var11.createRow(this));
            }
         }
      }
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      float var5 = 100.0F;
      float var6 = 14.0F;
      this.searchField.setBounds(var1 + var3 - var5 - 4.0F, var2 + 1.0F, var5, var6);
      float var7 = 0.0F;

      for (GeneralSettingsCategoryButton var9 : this.categoryButtons) {
         var9.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1 + var7, var2 + 1.0F);
         var7 += var9.getWidth() + 4.0F;
      }

      this.scrollbar.setBounds(var1 + var3 - 6.0F, var2 + 20.0F, 4.0F, var4 - 20.0F);
      HashSet var23 = new HashSet();
      var3 -= 30.0F;
      float var24 = var2 + 27.0F;
      float var10 = 0.0F;
      int var11 = 0;
      ArrayList var12 = new ArrayList();
      if (!this.searchField.getText().isEmpty()) {
         String var13 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(this.searchField.getText());

         for (OptionRow var15 : this.rowsByCategory.get(this.activeCategory)) {
            if (!(var15 instanceof OptionGroupHeadingRow)) {
               if (var15 instanceof ExpandableOptionRow var31) {
                  if (var31.OOHRCOCCHRRRRCIOHORHRIHIHRIHII(this.searchField.getText())) {
                     var12.add(var15);
                  }
               } else {
                  Option var16 = var15.getOption();
                  if (var16.getName().toLowerCase().contains(this.searchField.getText().toLowerCase())) {
                     var12.add(var15);
                  } else {
                     String[] var17 = var16.getName().split(" ");

                     for (String var21 : var17) {
                        var21 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(var21);
                        if (var21.startsWith(var13)) {
                           var12.add(var15);
                        }
                     }
                  }
               }
            }
         }
      } else {
         for (OptionRow var27 : this.rowsByCategory.get(this.activeCategory)) {
            if (var27 instanceof ExpandableOptionRow var29) {
               var29.OOHRCOCCHRRRRCIOHORHRIHIHRIHII("");
            }
         }
      }

      List var26 = this.rowsByCategory.get(this.activeCategory);

      for (int var28 = 0; var28 < var26.size(); var28++) {
         OptionRow var30 = (OptionRow)var26.get(var28);
         if (!this.searchField.getText().isEmpty() && !var12.contains(var30)) {
            var30.layoutRow(var1 - var3, var2, var3);
         } else {
            if (var30 instanceof ColorPickerRow && ((ColorPickerRow)var30).isExtended()) {
               var23.add(((ColorPickerRow)var30).getOption());
            }

            boolean var32 = var30.usesHalfWidth();
            boolean var33 = var30.getOption() instanceof OptionGroup;
            float var34 = var32 ? var3 / 2.0F : var3;
            if (var11 == 2) {
               var11 = 0;
               var24 += var10;
               var10 = 0.0F;
            }

            if (!var32) {
               var11 = 0;
               var24 += var10;
               var10 = 0.0F;
            }

            var30.layoutRow(var1 + (var33 ? 0.0F : 15.0F) + var11 * (var3 / 2.0F), var24, var34);
            if (var30.getHeight() > var10) {
               var10 = var30.getHeight();
            }

            if (!var32) {
               var24 += var10;
               var10 = 0.0F;
            } else {
               if (var28 == var26.size() - 1) {
                  var24 += var10;
               }

               var11++;
            }
         }
      }

      if (!this.expandedColorOptions.equals(var23) && !this.first && this.expandedColorOptions.size() <= var23.size()) {
         this.scrollbar.RHRCHOOIIHCRHHHOIOHIHRIIIOOCHI(this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH() - 65.0F);
      }

      this.expandedColorOptions = var23;
      this.first = false;
      this.scrollbar.ORICIOIIIIIORCHCICCRHRORRRCCHR(var24 - (var2 + 27.0F) + 6.0F);
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(true);
   }

   @Override
   protected List<GuiComponent> ORRRHRHIOORIRIOHCIIOCOHHOICRIH() {
      return Arrays.asList(
         this.searchField = new SearchField(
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
      for (GuiComponent var6 : this.categoryButtons) {
         var6.renderComponent(var1, var2, var3, var4);
      }

      var1.push();
      float var11 = this.IRHIHCICOOCRICRRHCIOOIRCOOIOIH();
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(
         var1,
         (int)(this.x - 2.0F),
         (int)(this.y + 20.0F),
         (int)(this.x + this.width + 2.0F),
         (int)(this.y + this.height + 5.0F),
         (int)(NativeScreenAndDraw.IROICCOROICCRCOCCOHHHRORCHRIRR().ICIRRRIRIIHOHIHRIIOHCCHOIRRRRO() * NativeScreenAndDraw.getScale()),
         (int)var11
      );
      this.scrollbar.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var2, var3, var4);

      for (GuiComponent var7 : this.rowsByCategory.get(this.activeCategory)) {
         boolean var8 = var7.getY() + var7.getHeight() + this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH() < this.scrollbar.getY();
         boolean var9 = var7.getY() + this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH() > this.scrollbar.getY() + this.scrollbar.getHeight();
         if (var7.getX() >= this.x && !var8 && !var9 && var7.RRIOHHIRCCHRIRCOCICOICHOOCHCIC()) {
            var7.renderComponent(var1, var2, var3 - this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var4 && !this.scrollbar.CRRCHCROHRCCRORHCCRROHHOCIRIIR());
         }
      }

      this.scrollbar.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, var2, var3, var4);
      NativeScreenAndDraw.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1);
      var1.pop();

      for (OptionRow var14 : this.rowsByCategory.get(this.activeCategory)) {
         boolean var15 = var14.getY() + var14.getHeight() + this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH() < this.scrollbar.getY();
         boolean var16 = var14.getY() + this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH() > this.scrollbar.getY() + this.scrollbar.getHeight();
         if (!var15 && !var16) {
            if (var14.containsTooltipPointer(var2, var3 - this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
               var14.renderDescriptionTooltip(var1, var2, var3);
            }

            if (var14 instanceof LabelledInputRow var10
               && var10.IHICIRRHOCHHCHHHCIOIRIHRCRIIOI().containsPointer(var2, var3 - this.scrollbar.HIIICRCHICHHHOOHRHHORRIHRIIOHH())) {
               var10.COOCOOOHIOOOOCHRIRIRORHOHIOCHR(var1, var2, var3);
            }
         }
      }

      super.renderComponent(var1, var2, var3, var4);
   }

   @Override
   public void update() {
      super.update();

      for (GuiComponent var2 : this.rowsByCategory.get(this.activeCategory)) {
         var2.update();
      }
   }

   @Override
   public void onTypedKey(char var1, com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      for (GuiComponent var4 : this.rowsByCategory.get(this.activeCategory)) {
         var4.onTypedKey(var1, var2);
      }

      if (this.searchField.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
         if (var2 == com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_ESCAPE) {
            this.searchField.setText("");
            this.searchField.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
            return;
         }

         this.searchField.onTypedKey(var1, var2);
      }

      this.setBounds(this.x, this.y, this.width, this.height);
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.scrollbar.onMouseWheel(var1);
   }

   @Override
   public void close() {
      super.close();
      OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOHOHORRHICIRHROHCORROIIOIRICO().CRHICOOOCRHRIIHHOHHCRHICHIHROC(false);
   }

   @Override
   public boolean isEditing() {
      return super.isEditing()
         || this.rowsByCategory.get(this.activeCategory).stream().anyMatch(var0 -> var0 instanceof EditingState && ((EditingState)var0).isEditing());
   }

   @Generated
   public SearchField OHIHRHCRCOICRCHIRHROCCOCHCIRCR() {
      return this.searchField;
   }

   @Generated
   public Scrollbar OCIRROCRHOHCOORIOCOCOIHRIRRRRI() {
      return this.scrollbar;
   }
}
