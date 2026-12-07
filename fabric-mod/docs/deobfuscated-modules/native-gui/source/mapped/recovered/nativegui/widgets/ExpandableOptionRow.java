package recovered.nativegui.widgets;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.COCIOCRRHIIRIROIHICIROOIIHCHIR.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.COOCOOOHIOOOOCHRIRIRORHOHIOCHR;
import com.moonsworth.lunar.client.IOIHHCOIHRCIOHIHCOHIIHCRHHRCOH.OCOIRIOIHHHOOIRICRIOCRORIIOROI;
import com.moonsworth.lunar.client.util.HHCRICOHICCHRIORHROHRICHRCRRCH;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import recovered.nativegui.base.EditingState;
import recovered.nativegui.base.GuiComponent;
import recovered.nativegui.base.NativeScreenAndDraw;
import recovered.nativegui.options.Option;
import recovered.nativegui.settings.ModuleSettingsPanel;

public abstract class ExpandableOptionRow<O extends Option<?>> extends OptionRow<O> implements EditingState, COOCOOOHIOOOOCHRIRIRORHOHIOCHR {
   protected final List<OptionRow<?>> IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC;
   protected final List<OptionRow<?>> RRIRCHOIIRORRRIHHOOIIHIOROOHHH;
   protected float height;
   protected String OHCRORROIORCHOCIOCRORRRIRORHCO = "";

   public ExpandableOptionRow(O var1, GuiComponent var2) {
      this((O)var1, var1.getChildren(), var2);
   }

   public ExpandableOptionRow(O var1, Collection<Option<?>> var2, GuiComponent var3) {
      super((O)var1, var3);
      this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC = new ArrayList<>();

      for (Option var5 : var2) {
         this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC.add(var5.createRow(this));
      }

      this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH = Collections.synchronizedList(new ArrayList<>());
      this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
      this.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(
         (var1x, var2x, var3x) -> {
            for (GuiComponent var5x : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
               if (var5x.containsPointer(var1x, var2x)
                  && this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5x, var1x, var2x)
                  && var5x.dispatchReleaseInput(var1x, var2x, var3x)) {
                  if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, var2x, var3x, true)) {
                     NativeScreenAndDraw.COIIRORIOORICRRHCHOIHICHOIHOOR();
                     this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
                  }

                  return true;
               }
            }

            return false;
         }
      );
      this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC((var1x, var2x, var3x) -> {
         if (this.IHIHROICRRHCROCIIIOOHIIHICORIH(var1x, var2x, var3x)) {
            return true;
         }

         for (OptionRow var5x : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
            if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5x) && var5x.containsPointer(var1x, var2x) && var5x.dispatchPrimaryInput(var1x, var2x, var3x)) {
               if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, var2x, var3x, false)) {
                  NativeScreenAndDraw.COIIRORIOORICRRHCHOIHICHOIHOOR();
                  this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
               }

               return true;
            }
         }

         return false;
      });
      this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO((var1x, var2x, var3x) -> {
         for (OptionRow var5x : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
            if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5x) && var5x.dispatchSecondaryInput(var1x, var2x, var3x) && var5x.containsPointer(var1x, var2x)) {
               if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1x, var2x, var3x, true)) {
                  this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
               }

               return true;
            }
         }

         return false;
      });
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(float var1, float var2, int var3, boolean var4) {
      return true;
   }

   protected void CCHICHOORHHRCCHHOHOCCCCIIHOCOH() {
      float var1 = 0.0F;
      boolean var2 = false;
      float var3 = 0.0F;

      for (OptionRow var5 : this.COIOOORCOCICRCHCROICCHORORCOCR()) {
         boolean var6 = var5.usesHalfWidth();
         float var7 = var5.getHeight();
         if (var7 != 0.0F) {
            if (var6) {
               if (!var2) {
                  var2 = true;
                  var1 = var7;
               } else {
                  var2 = false;
                  var3 += Math.max(var1, var7);
                  var1 = 0.0F;
               }
            } else {
               if (var2) {
                  var2 = false;
                  var3 += var1;
                  var1 = 0.0F;
               }

               var3 += var7;
            }
         }
      }

      if (var2) {
         var3 += var1;
      }

      this.height = var3 + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO();
   }

   protected float HRCOROCROCHHHCIOCCIHHORCROROOR() {
      return this.width;
   }

   protected float HOCIRCCHIOCIROHHHHCCOHCOIIICRO() {
      return this.height;
   }

   protected boolean ORRHOCCIOCCOHRHRRCRHRCROROCIOI(float var1, float var2) {
      this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
      return true;
   }

   protected boolean IHIHROICRRHCROCIIIOOHIIHICORIH(float var1, float var2, int var3) {
      return var1 > this.x && var1 < this.x + this.HRCOROCROCHHHCIOCCIHHORCROROOR() && var2 > this.y && var2 < this.y + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO()
         ? this.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1, var2)
         : false;
   }

   protected float HHOICRIICHCIRORCHHORCCHCHCCHOH() {
      return 0.0F;
   }

   protected float IHOCHOCRIRORIRIORRCIOOHHOHCHRC() {
      return 0.0F;
   }

   protected float HHCHRIOOHOHHROIIROHIRRRCRRCOHO() {
      return 0.0F;
   }

   @Override
   public void layoutRow(float var1, float var2, float var3) {
      super.layoutRow(var1, var2, var3);
      float var4 = 0.0F;
      int var5 = 0;
      float var6 = var2 + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO();

      for (OptionRow var8 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (!this.OHCRORROIORCHOCIOCRORRRIRORHCO.isBlank() && !this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.contains(var8)) {
            var8.layoutRow(var1 - var3, var2, var3);
         } else if (!var8.getOption().isHidden()) {
            boolean var9 = var8.usesHalfWidth();
            float var10 = var9 ? var3 / 2.0F : var3;
            if (var5 == 2) {
               var5 = 0;
               var6 += var4;
               var4 = 0.0F;
            }

            if (!var9) {
               var5 = 0;
               var6 += var4;
               var4 = 0.0F;
            }

            var8.layoutRow(
               var1 + var5 * (var3 / 2.0F) + this.HHOICRIICHCIRORCHHORCCHCHCCHOH(),
               var6 + this.IHOCHOCRIRORIRIORRCIOOHHOHCHRC(),
               var10 + this.HHCHRIOOHOHHROIIROHIRRRCRRCOHO()
            );
            if (var8.getHeight() > var4) {
               var4 = var8.getHeight();
            }

            if (!var9) {
               var6 += var4;
               var4 = 0.0F;
            } else {
               var5++;
            }
         }
      }

      this.CCHICHOORHHRCCHHOHOCCCCIIHOCOH();
   }

   @Override
   public void update() {
      for (GuiComponent var2 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var2.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var2.update();
         }
      }
   }

   protected void HCOOHOOCIIIHOICIOCHCOCCOIIIIIH(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3) {
      for (OptionRow var5 : this.COIOOORCOCICRCHCROICCHORORCOCR()) {
         if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5)) {
            var5.renderComponent(var1, var2, var3, var5.containsPointer(var2, var3));
            if (var5.containsTooltipPointer(var2, var3)) {
               var5.renderDescriptionTooltip(var1, var2, var3);
            }
         }
      }
   }

   @Override
   public void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
   }

   @Override
   public void renderDescriptionTooltip(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3) {
      if (var2 < this.x + this.HRCOROCROCHHHCIOCCIHHORCROROOR() && var3 < this.y + this.HOCIRCCHIOCIROHHHHCCOHCOIIICRO()) {
         super.renderDescriptionTooltip(var1, var2, var3);
      } else {
         for (OptionRow var5 : this.COIOOORCOCICRCHCROICCHORORCOCR()) {
            if (!this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var5) && var5.containsTooltipPointer(var2, var3)) {
               var5.renderDescriptionTooltip(var1, var2, var3);
            }
         }
      }
   }

   @Override
   public void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2) {
      for (GuiComponent var4 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var4.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var4.onTypedKey(var1, var2);
         }
      }
   }

   @Override
   public boolean onMouseWheel(int var1) {
      if (super.onMouseWheel(var1)) {
         return true;
      }

      for (GuiComponent var3 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var3.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO() && var3.onMouseWheel(var1)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void close() {
      for (GuiComponent var2 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var2.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO()) {
            var2.close();
         }
      }
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(GuiComponent var1, float var2, float var3, GuiComponent... var4) {
      List var5 = Arrays.asList(var4);
      boolean var6 = true;

      for (int var7 = this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC.size() - 1; var7 >= 0; var7--) {
         GuiComponent var8 = this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC.get(var7);
         if (var8 == var1) {
            break;
         }

         if (!var5.contains(var8) && var8.containsPointer(var2, var3)) {
            var6 = false;
            break;
         }
      }

      return var6;
   }

   public boolean OOHRCOCCHRRRRCIOHORHRIHIHRIHII(String var1) {
      boolean var2 = false;
      this.OHCRORROIORCHOCIOCRORRRIRORHCO = var1;
      var1 = var1.toLowerCase();
      if (var1.isBlank()) {
         for (OptionRow var9 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
            if (var9 instanceof ExpandableOptionRow var10) {
               var10.OOHRCOCCHRRRRCIOHORHRIHIHRIHII(var1);
            }
         }

         return false;
      } else {
         this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.clear();
         if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(this.getOption(), var1)) {
            this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.addAll(this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC);
            return true;
         }

         for (OptionRow var4 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
            if (var4 instanceof ExpandableOptionRow var5) {
               if (var5.OOHRCOCCHRRRRCIOHORHRIHIHRIHII(var1)) {
                  this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.add(var4);
                  var2 = true;
               }
            } else if (!(var4 instanceof OptionGroupHeadingRow)) {
               Option var6 = var4.getOption();
               if (this.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var6, var1)) {
                  this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH.add(var4);
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   private boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(Option<?> var1, String var2) {
      String var3 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(var2);
      String var4 = var1 instanceof OCOIRIOIHHHOOIRICRIOCRORIIOROI
         ? ((OCOIRIOIHHHOOIRICRIOCRORIIOROI)var1).RIRCIHCCROORCHCOCHOCOIROCRICHR().get()
         : var1.getId();
      String var5 = var4 + "Description";
      String var6 = var1.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var5, new Object[0]);
      if (!var1.getName().toLowerCase().contains(var2) && !var1.getId().toLowerCase().contains(var2)) {
         if (!var5.equals(var6) && var6.toLowerCase().contains(var2)) {
            return true;
         }

         String[] var7 = var1.getName().split(" ");

         for (String var11 : var7) {
            var11 = HHCRICOHICCHRIORHROHRICHRCRRCH.RICIHIHORRICCHIOOIORROHIHRRHHI(var11);
            if (var11.startsWith(var3)) {
               return true;
            }
         }

         return false;
      } else {
         return true;
      }
   }

   @Override
   public List<OptionRow<?>> ICHCCIHRRRICCCRIHCHIIRICHCIOOI() {
      return this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC;
   }

   public List<OptionRow<?>> COIOOORCOCICRCHCROICCHORORCOCR() {
      return this.OHCRORROIORCHOCIOCRORRRIRORHCO.isBlank() ? this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC : this.RRIRCHOIIRORRRIHHOOIIHIOROOHHH;
   }

   @Override
   public boolean HRHOOHOHROORIOHOIIIOORHCCHCRCR() {
      boolean var1 = false;

      for (OptionRow var3 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var3 instanceof ExpandableOptionRow var4) {
            boolean var5 = var4.HRHOOHOHROORIOHOIIIOORHCCHCRCR();
            if (var5) {
               var1 = true;
            }
         }

         if (ModuleSettingsPanel.CRRRHIIOROHIIOHRHHHRHOHIHCROHC(var3)) {
            var1 = true;
         }
      }

      return var1;
   }

   protected boolean CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(OptionRow<?> var1) {
      return !var1.OHHOOCRCHIHIHICCCOOHOOHHRRHHOO() || var1.getOption().isHidden();
   }

   @Override
   public boolean isEditing() {
      for (OptionRow var2 : this.IRRRHIRRRHRRCRIOHRCRIIOOOCOCOC) {
         if (var2 instanceof EditingState var3 && var3.isEditing()) {
            return true;
         }
      }

      return false;
   }
}
