package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.annotation.Nullable;
import lombok.Generated;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.ModifiableListOption;

public class ModifiableListRow extends OptionRow<ModifiableListOption<String>> implements EditingState {
   private final float RCOHRCHIIOIIRRRCRHROIRIHHIICCI = 140.0F;
   protected static final float RIHIRCRCHRCIIOCOIOOHCICOHIHCOC = 5.0F;
   protected static final float IOHHCCCHIOIHORORRHIORRCHHHHHOH = 17.0F;
   private final float CRCCIROHHCICHHICOHCHHIHORIRCCC;
   protected final List<GuiComponent> RRCHHOHCOHCROHOIRICRIOHOCCOOIC;
   private final SearchField RHCICHORRCOROCCHHHRHIIOIIHOCHR;
   private final Scrollbar RICORHHCHOCRCIHRIOCHHORRRCOCOR;
   private final boolean OIRHIOCCOOIHCIHRRIRCCCOOCHCIHH;

   public ModifiableListRow(ModifiableListOption<String> var1, GuiComponent var2) {
      this(var1, var2, 12.0F, true);
   }

   public ModifiableListRow(ModifiableListOption<String> var1, GuiComponent var2, float var3) {
      this(var1, var2, var3, true);
   }

   public ModifiableListRow(ModifiableListOption<String> var1, GuiComponent var2, float var3, boolean var4) {
      super(var1, var2);
      this.CRCCIROHHCICHHICOHCHHIHORIRCCC = var3;
      this.OIRHIOCCOOIHCIHRRIRCCCOOCHCIHH = var4;
      this.RICORHHCHOCRCIHRIOCHHORRRCOCOR = new Scrollbar(this);
      this.RHCICHORRCOROCCHHHRHIIOIIHOCHR = new SearchField(
         this, this.getIcon(), HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR(), var1.getName(), 544831865, 1081702777
      );
      this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC = new CopyOnWriteArrayList<>();
      this.option.COCRHOOHOCCIIRORRHHCRCHOHHCHCI(var1x -> this.COCOCIHORHOIRCOIRRHICIIIOCOIIO(null));
      this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(() -> {
         String var2x = this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.getText();
         if (!var2x.trim().isEmpty()) {
            String var3x = this.OIRHIOCCOOIHCIHRRIRCCCOOCHCIHH ? var2x.toLowerCase() : var2x;
            if (var1.contains(var3x) || var1.add(var3x)) {
               this.COCOCIHORHOIRCOIRRHICIIIOCOIIO(null);
               this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.setText("");
               this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
            }
         }
      });
      this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.HHHOCCICOHOCOIHOROIHCRIOCRORCR = () -> this.COCOCIHORHOIRCOIRRHICIIIOCOIIO(
         this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.getText()
      );
   }

   public HHHIHHHCCHIORIOORIHOICHOORCOOR getIcon() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/assets/add-12x12.png");
   }

   public void COCOCIHORHOIRCOIRRHICIIIOCOIIO(@Nullable String var1) {
      this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC.clear();
      if (this.OIRHIOCCOOIHCIHRRIRCCCOOCHCIHH && var1 != null) {
         var1 = var1.toLowerCase();
      }

      for (Object var4 : this.option.get()) {
         if (var1 == null || (this.OIRHIOCCOOIHCIHRRIRCCCOOCHCIHH ? var4.toString().toLowerCase().contains(var1) : var4.toString().contains(var1))) {
            COCIOCRRHIIRIROIHICIROOIIHCHIR var5 = new COCIOCRRHIIRIROIHICIROOIIHCHIR(this, var4.toString());
            this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC.add(var5);
            var5.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(() -> {
               this.option.remove(var5.getText());
               this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC.remove(var5);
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
      this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.setBounds(var1, var2 + 2.0F, var3, 13.0F);
      this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.setBounds(var1 + var3 - 4.0F, var2 + 17.0F, 4.0F, var4 - 17.0F);
      int var5 = 0;

      for (GuiComponent var7 : this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC) {
         var7.setBounds(var1, var2 + var5 * this.CRCCIROHHCICHHICOHCHHIHORIRCCC + 17.0F, var3, this.CRCCIROHHCICHHICOHCHHIHORIRCCC);
         var5++;
      }
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden()
         ? 0.0F
         : Math.min(140.0F, 17.0F + this.CRCCIROHHCICHHICOHCHHIHORIRCCC * this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC.size() + 2.0F);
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
      this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.renderComponent(var1, var2, var3, var4);
      var1.push();
      COOCOOOHIOOOOCHRIRIRORHOHIOCHR var5 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.IOHHOHCICHOIRHRCCCRIOOHHHHIHRI();
      var5.HIHIOORROORIICRIHCRIIHRRHIRHOR(var1);
      var5.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.x, this.y + 17.0F, this.width, this.height - 17.0F);
      this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.ORICIOIIIIIORCHCICCRHRORRRCCHR(this.CRCCIROHHCICHHICOHCHHIHORIRCCC * this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC.size());
      this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var2, var3, var4);

      for (GuiComponent var7 : this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC) {
         boolean var8 = var7.getY() + var7.getHeight() + this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.HIIICRCHICHHHOOHRHHORRIHRIIOHH()
            < this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.getY();
         boolean var9 = var7.getY() + this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.HIIICRCHICHHHOOHRHHORRIHRIIOHH() > this.y + this.height;
         if (!var8 && !var9) {
            var7.renderComponent(var1, var2, var3 - this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), true);
         }
      }

      this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, var2, var3, var4 && var2 > this.x + this.width - 4.0F);
      var5.IRIRRICCOHORHCCCIIOHOOCOIIROHI(var1);
      var5.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y + 17.0F, this.width, this.height - 17.0F, 1.0F);
      var1.pop();
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.onMouseWheel(var1);
   }

   @Override
   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      if (this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.containsPointer(var1, var2)) {
         return this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.dispatchPrimaryInput(var1, var2, var3);
      }

      this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.onTypedKey(' ', OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_RETURN);
      this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
      if (var2 >= this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.getY()
         && var2 < this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.getY() + this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.getHeight()) {
         for (GuiComponent var5 : this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC) {
            if (var5.containsPointer(var1, var2 - this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.HIIICRCHICHHHOOHRHHORRIHRIIOHH())
               && var5.dispatchPrimaryInput(var1, var2 - this.RICORHHCHOCRCIHRIOCHHORRRCOCOR.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3)) {
               return true;
            }
         }
      }

      return super.dispatchPrimaryInput(var1, var2, var3);
   }

   @Override
   public boolean dispatchSecondaryInput(float var1, float var2, int var3) {
      if (!this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.containsPointer(var1, var2)) {
         this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
      }

      return super.dispatchSecondaryInput(var1, var2, var3);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
         if (var2 == OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.KEY_BACK) {
            if (this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.getText().length() > 0) {
               this.RHCICHORRCOROCCHHHRHIIOIIHOCHR
                  .setText(this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.getText().substring(0, this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.getText().length() - 1));
            }

            return;
         }

         this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.onTypedKey(var1, var2);
      } else {
         for (GuiComponent var4 : this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC) {
            var4.onTypedKey(var1, var2);
         }
      }
   }

   @Override
   public void close() {
   }

   @Override
   public boolean isEditing() {
      if (this.RHCICHORRCOROCCHHHRHIIOIIHOCHR.isEditing()) {
         return true;
      }

      for (GuiComponent var2 : this.RRCHHOHCOHCROHOIRICRIOHOCCOOIC) {
         if (var2 instanceof EditingState var3 && var3.isEditing()) {
            return true;
         }
      }

      return false;
   }

   @Generated
   public Scrollbar OCIRROCRHOHCOORIOCOCOIHRIRRRRI() {
      return this.RICORHHCHOCRCIHRIOCHHORRRCOCOR;
   }
}
