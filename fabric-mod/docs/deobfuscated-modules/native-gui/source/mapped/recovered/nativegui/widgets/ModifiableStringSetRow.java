package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ORRHOCCIOCCOHRHRRCRHRCROROCIOI.HHHIHHHCCHIORIOORIHOICHOORCOOR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.COCIOCRRHIIRIROIHICIROOIIHCHIR;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.function.Function;
import lombok.Generated;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.options.ModifiableStringSetOption;

public class ModifiableStringSetRow extends OptionRow<ModifiableStringSetOption> implements EditingState {
   private static final float CICHICCICOROCIHIRIHIROOHHIRHII = 140.0F;
   private static final float IRCOHCCIHCICCRIOHICICICRCIOHHC = 5.0F;
   private static final float IIICCHORRCORHRCHORIHRCOHHHIICH = 17.0F;
   private final float IOIIHRHCCIORCCRIORORIHOROHIRRH;
   private final List<COCIOCRRHIIRIROIHICIROOIIHCHIR> HCIRICRHIOHCHHHROIICIRCCRIICRR = new ArrayList<>();
   private List<String> HIIHCICCICICRRICRHCCICCHHOROHH;
   private final SearchField IHORICRHCHOOCORIRIHROCIIIIOOCI;
   private final Scrollbar ORIOIOCIRCIICRIRHCHOOIHIOIRRHO;
   private final Function<String, String> HCOCCHHHCOOORRCORCRCHHCHIIHHCO;
   private boolean CIRCCCCHORCHIIOIIRIIOCIOHCRICH;

   public ModifiableStringSetRow(ModifiableStringSetOption var1, GuiComponent var2) {
      this(var1, var2, 12.0F);
   }

   private ModifiableStringSetRow(ModifiableStringSetOption var1, GuiComponent var2, float var3) {
      super(var1, var2);
      this.HCOCCHHHCOOORRCORCRCHHCHIIHHCO = var1.CORRROOOOOIRRHOHOCIHRHHRRIIHIO();
      this.IOIIHRHCCIORCCRIORORIHOROHIRRH = var3;
      this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO = new Scrollbar(this);
      this.IHORICRHCHOOCORIRIHROCIIIIOOCI = new SearchField(
         this, this.getIcon(), HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCIICRCIIOOHOCOROCCIIOHIRHIIR(), var1.getName(), 544831865, 1081702777
      );
      this.option.CICIOCIOOCROCIORCRHOHHRRIOOHHI(var1x -> this.RCRIICRIIRCORRCCHCCOIRRIHRROIR(null));
      this.RCRIICRIIRCORRCCHCCOIRRIHRROIR(null);
      this.IHORICRHCHOOCORIRIHROCIIIIOOCI.HRCICCIHHCRCROOIHHCIIHRHOIHOOI(() -> {
         String var2x = this.IHORICRHCHOOCORIRIHROCIIIIOOCI.getText().toLowerCase();
         if (!var2x.isBlank()) {
            List var3x = this.option.OROCCROIICCOCOOCOCOOHOIHIRHIRH();
            if (!var3x.contains(var2x)) {
               if (this.HCIRICRHIOHCHHHROIICIRCCRIICRR.size() != 1) {
                  return;
               }

               var2x = this.HCIRICRHIOHCHHHROIICIRCCRIICRR.get(0).getText();
            }

            if (var1.HIHHHCIRHCOIOHOHIHROOICROROCCO(var2x)) {
               this.HCCRCHIRCHHRCHOCHHHCOIHOIHCORC();
               this.RCRIICRIIRCORRCCHCCOIRRIHRROIR(null);
               this.IHORICRHCHOOCORIRIHROCIIIIOOCI.setText("");
               this.IHORICRHCHOOCORIRIHROCIIIIOOCI.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
            }
         }
      });
      this.IHORICRHCHOOCORIRIHROCIIIIOOCI.HHHOCCICOHOCOIHOROIHCRIOCRORCR = () -> this.RCRIICRIIRCORRCCHCCOIRRIHRROIR(
         this.IHORICRHCHOOCORIRIHROCIIIIOOCI.getText()
      );
   }

   public HHHIHHHCCHIORIOORIHOICHOORCOOR getIcon() {
      return HHHIHHHCCHIORIOORIHOICHOORCOOR.create("lunar", "icons/assets/add-12x12.png");
   }

   private List<String> RRCCORORCROHROHHCRCCROCICIOORR() {
      if (this.HIIHCICCICICRRICRHCCICCHHOROHH == null) {
         Set var1 = this.option.get();
         this.HIIHCICCICICRRICRHCCICCHHOROHH = this.option.OROCCROIICCOCOOCOCOOHOIHIRHIRH().stream().sorted((var2, var3) -> {
            boolean var4 = var1.contains(var2);
            boolean var5 = var1.contains(var3);
            if (var4 == var5) {
               return this.HCOCCHHHCOOORRCORCRCHHCHIIHHCO.apply(var2).compareTo(this.HCOCCHHHCOOORRCORCRCHHCHIIHHCO.apply(var3));
            } else {
               return var4 ? -1 : 1;
            }
         }).toList();
      }

      return this.HIIHCICCICICRRICRHCCICCHHOROHH;
   }

   private void HCCRCHIRCHHRCHOCHHHCOIHOIHCORC() {
      this.HIIHCICCICICRRICRHCCICCHHOROHH = null;
   }

   private void RCRIICRIIRCORRCCHCCOIRRIHRROIR(String var1) {
      String var2 = var1 != null ? var1.toLowerCase() : null;
      Set var3 = this.option.get();
      this.HCIRICRHIOHCHHHROIICIRCCRIICRR.clear();

      for (String var6 : this.RRCCORORCROHROHHCRCCROCICIOORR()) {
         if (var2 == null || var6.toLowerCase().contains(var2) || this.HCOCCHHHCOOORRCORCRCHHCHIIHHCO.apply(var6).toLowerCase().contains(var2)) {
            boolean[] var7 = new boolean[]{var3.contains(var6)};
            COCIOCRRHIIRIROIHICIROOIIHCHIR var8 = new COCIOCRRHIIRIROIHICIROOIIHCHIR(this, this.HCOCCHHHCOOORRCORCRCHHCHIIHHCO.apply(var6), var7[0]);
            var8.HRHHIHCRCCIORIOOIIHROOIIRHIOHH(() -> {
               if (var7[0]) {
                  this.option.remove(var6);
               } else {
                  this.option.HIHHHCIRHCOIOHOHIHROOICROROCCO(var6);
               }

               this.HCCRCHIRCHHRCHOCHHHCOIHOIHCORC();
               var8.CHHIORCOCROOHIRHRORRICCOHHHHCO(!var8.HOOHCCCOIHCHCHOHIHIIRCHROHCRRR());
               var7[0] = var8.HOOHCCCOIHCHCHOHIHIIRCHROHCRRR();
            });
            this.HCIRICRHIOHCHHHROIICIRCCRIICRR.add(var8);
         }
      }

      this.setBounds(this.x, this.y, this.width, this.height);
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      this.setBounds(var1, var2, var3 - 5.0F, this.getHeight());
   }

   @Override
   public void setBounds(float var1, float var2, float var3, float var4) {
      super.setBounds(var1, var2, var3, var4);
      this.IHORICRHCHOOCORIRIHROCIIIIOOCI.setBounds(var1, var2 + 2.0F, var3, 13.0F);
      this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.setBounds(var1 + var3 - 4.0F, var2 + 17.0F, 4.0F, var4 - 17.0F - 4.0F);
      int var5 = 0;

      for (GuiComponent var7 : this.HCIRICRHIOHCHHHROIICIRCCRIICRR) {
         var7.setBounds(var1, var2 + var5 * this.IOIIHRHCCIORCCRIORORIHOROHIRRH + 17.0F, var3, this.IOIIHRHCCIORCCRIORORIHOROHIRRH);
         var5++;
      }
   }

   @Override
   public float getHeight() {
      return this.getOption().isHidden()
         ? 0.0F
         : Math.min(140.0F, 17.0F + this.IOIIHRHCCIORCCRIORORIHOROHIRRH * this.HCIRICRHIOHCHHHROIICIRCCRIICRR.size() + 2.0F);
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
      this.CIRCCCCHORCHIIOIIRIIOCIOHCRICH = this.containsPointer(var2, var3);
      this.IHORICRHCHOOCORIRIHROCIIIIOOCI.renderComponent(var1, var2, var3, var4);
      var1.push();
      COOCOOOHIOOOOCHRIRIRORHOHIOCHR var5 = COOCOOOHIOOOOCHRIRIRORHOHIOCHR.IOHHOHCICHOIRHRCCCRIOOHHHHIHRI();
      var5.HIHIOORROORIICRIHCRIIHRRHIRHOR(var1);
      var5.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, this.x, this.y + 17.0F, this.width, this.height - 17.0F);
      this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.ORICIOIIIIIORCHCICCRHRORRRCCHR(this.IOIIHRHCCIORCCRIORORIHOROHIRRH * this.HCIRICRHIOHCHHHROIICIRCCRIICRR.size());
      this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.HRIIORRRCCIIHRRIOHOHHIHROCIOHI(var1, var2, var3, var4);
      var1.pop();

      for (GuiComponent var7 : this.HCIRICRHIOHCHHHROIICIRCCRIICRR) {
         float var8 = var7.getY();
         var7.setY(var8 + this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.HIIICRCHICHHHOOHRHHORRIHRIIOHH());
         boolean var9 = var7.getY() + var7.getHeight() < this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.getY();
         boolean var10 = var7.getY() > this.y + this.height;
         if (!var9 && !var10) {
            var7.renderComponent(var1, var2, var3 - this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), true);
         }

         var7.setY(var8);
      }

      var1.push();
      this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, var2, var3, var4 && var2 > this.x + this.width - 4.0F);
      var5.IRIRRICCOHORHCCCIIOHOOCOIIROHI(var1);
      var5.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(var1, this.x, this.y + 17.0F, this.width, this.height - 17.0F, 1.0F);
      var1.pop();
   }

   @Override
   public boolean onMouseWheel(int var1) {
      return super.onMouseWheel(var1) || this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.onMouseWheel(var1);
   }

   @Override
   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      if (this.IHORICRHCHOOCORIRIHROCIIIIOOCI.containsPointer(var1, var2)) {
         return this.IHORICRHCHOOCORIRIHROCIIIIOOCI.dispatchPrimaryInput(var1, var2, var3);
      }

      this.IHORICRHCHOOCORIRIHROCIIIIOOCI.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
      if (var2 >= this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.getY()
         && var2 < this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.getY() + this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.getHeight()) {
         if (var1 >= this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.getX()
            && var1 <= this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.getX() + this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.getWidth()) {
            this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.dispatchPrimaryInput(var1, var2, var3);
         } else {
            for (GuiComponent var5 : this.HCIRICRHIOHCHHHROIICIRCCRIICRR) {
               if (var5.containsPointer(var1, var2 - this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.HIIICRCHICHHHOOHRHHORRIHRIIOHH())
                  && var5.dispatchPrimaryInput(var1, var2 - this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO.HIIICRCHICHHHOOHRHHORRIHRIIOHH(), var3)) {
                  this.IHORICRHCHOOCORIRIHROCIIIIOOCI.setText("");
                  return true;
               }
            }
         }
      }

      return super.dispatchPrimaryInput(var1, var2, var3);
   }

   @Override
   public boolean dispatchSecondaryInput(float var1, float var2, int var3) {
      if (!this.IHORICRHCHOOCORIRIHROCIIIIOOCI.containsPointer(var1, var2)) {
         this.IHORICRHCHOOCORIRIHROCIIIIOOCI.COCIOHCCRRICOHHIOOIRCRHRIIRIRC(false);
      }

      return super.dispatchSecondaryInput(var1, var2, var3);
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      if (this.IHORICRHCHOOCORIRIHROCIIIIOOCI.OIIHHRRIHCRRICCOOIOORIIROOCIRI()) {
         this.IHORICRHCHOOCORIRIHROCIIIIOOCI.onTypedKey(var1, var2);
      } else {
         for (GuiComponent var4 : this.HCIRICRHIOHCHHHROIICIRCCRIICRR) {
            var4.onTypedKey(var1, var2);
         }
      }
   }

   @Override
   public void close() {
   }

   @Override
   public boolean isEditing() {
      if (this.IHORICRHCHOOCORIRIHROCIIIIOOCI.isEditing()) {
         return true;
      }

      for (GuiComponent var2 : this.HCIRICRHIOHCHHHROIICIRCCRIICRR) {
         if (var2 instanceof EditingState var3 && var3.isEditing()) {
            return true;
         }
      }

      return false;
   }

   @Generated
   public Scrollbar OCIRROCRHOHCOORIOCOCOIHRIRRRRI() {
      return this.ORIOIOCIRCIICRIRHCHOOIHIOIRRHO;
   }

   @Generated
   public boolean HRORROCCCHOHHHHHROROIOHCCIIROR() {
      return this.CIRCCCCHORCHIIOIIRIIOCIOHCRICH;
   }
}
