package recovered.nativegui.base;

import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO;
import com.moonsworth.lunar.CRRRHIIOROHIIOHRHHHRHOHIHCROHC.ICOIIRIRRICCHHCCHRIHCHIROCOOHO.CRIHCRIRROOHHOHCCHOCIICHHIRRHR.OCOCOCCRHCHOHCCHOROCHRHOIIIIRR;
import com.moonsworth.lunar.client.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC;
import com.moonsworth.lunar.client.COIRICIRIIORIRCORHOHICHOHHHRHO.CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC;
import com.moonsworth.lunar.client.OCOIRIOIHHHOOIRICRIOCRORIIOROI.OOOIOHCCCRHHIIRHHIORRIOIRORICO.HCOOHOOCIIIHOICIOCHCOCCOIIIIIH;
import com.moonsworth.lunar.client.util.OCCCRIOCCCOCOHHROCOICRIIHCICIC;
import com.moonsworth.lunar.client.util.ORICIOIIIIIORCHCICCRHRORRRCCHR;
import java.util.Optional;
import java.util.function.BooleanSupplier;
import lombok.Generated;
import recovered.nativegui.editor.HudMovementScreen;

public abstract class GuiComponent implements CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC {
   protected float x;
   protected float y;
   protected float width;
   protected float height;
   protected float OOCHCCIRIRCOOHOIIRIROIHHHCHOHC = 0.0F;
   protected float IOHHHCIOOHIRCRRRCOHRHIOOCHHHCI = 0.0F;
   private boolean RHIRROIHOHCHRCCOOCIOHCIHIOHIRH = false;
   protected final GuiComponent HIROIIHIICIHICRIOHHCROCROHCCRO;
   protected ORICIOIIIIIORCHCICCRHRORRRCCHR HCICHCRICCRICOOCOCOOIOOROCRORC;
   protected ORICIOIIIIIORCHCICCRHRORRRCCHR IOCRRCOOOOHCCIHRRHCICORRICIRRC;
   protected ORICIOIIIIIORCHCICCRHRORRRCCHR HIOCCHHRICHHORHCIOOHCOOIHORIRR;
   protected BooleanSupplier HHCCIOICCOHOHIIOCIHORRIRICOHOH = () -> true;
   protected ORICIOIIIIIORCHCICCRHRORRRCCHR HOHRCHCROCIHHCIHOICCCHCRCCIHHC = this::COCICIOHOOIIHHHIRCHORHIIHOHRIR;
   protected String ICRHRIIHHCCOCIOCHCHOIIRRCICRIR = null;
   protected Object[] HRRHICOIICIRIHIOOOICHCRRIIRORC = null;
   protected boolean IRHIOOCHHORIOROOCRCIOHHRHIORIH = true;
   protected boolean HCOCOHIRCRCRHHRHHCRHIHHRHOCROC = false;
   protected final ICOIIRIRRICCHHCCHRIHCHIROCOOHO IOOOIRHICHHRRRRIRORHHCRHHOHRHO = OCCCRIOCCCOCOHHROCOICRIIHCICIC.RRIRCRRRHHHIICOCHRICIICRRRIHII();
   protected final CIOOHHCHIIHOOIIRRIIHHRCOICOIOC OOOHIOOIHROOICRRRHORIOCHCCHHIC = CIOOHHCHIIHOOIIRRIIHHRCOICOIOC.COHOICHHCCOCRHIIRHOHOHOOHOCIIC();

   public GuiComponent(GuiComponent var1) {
      this.HIROIIHIICIHICRIOHHCROCROHCCRO = var1;
   }

   public boolean containsPointer(float var1, float var2) {
      float var3 = this.x + this.OOCHCCIRIRCOOHOIIRIROIHHHCHOHC;
      float var4 = this.y + this.IOHHHCIOOHIRCRRRCOHRHIOOCHHHCI;
      return this.RRIOHHIRCCHRIRCOCICOICHOOCHCIC() && var1 > var3 && var1 < var3 + this.width && var2 > var4 && var2 < var4 + this.height;
   }

   public void setBounds(float var1, float var2, float var3, float var4) {
      this.x = NativeScreenAndDraw.CCOICHHORHHIHOCCROHHOHORCOOCII(var1);
      this.y = NativeScreenAndDraw.CCOICHHORHHIHOCCROHHOHORCOOCII(var2);
      this.width = var3;
      this.height = var4;
      this.RHIRROIHOHCHRCCOOCIOHCIHIOHIRH = true;
   }

   public void setX(float var1) {
      this.x = NativeScreenAndDraw.CCOICHHORHHIHOCCROHHOHORCOOCII(var1);
   }

   public void setY(float var1) {
      this.y = NativeScreenAndDraw.CCOICHHORHHIHOCCROHHOHORCOOCII(var1);
   }

   public abstract void update();

   public abstract void renderComponent(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4);

   public abstract void onTypedKey(char var1, OOCOIOIHCHOOHHROIHHRIRHIOCCOHO var2);

   public boolean onMouseWheel(int var1) {
      return false;
   }

   public abstract void close();

   public boolean dispatchPrimaryInput(float var1, float var2, int var3) {
      return this.HCICHCRICCRICOOCOCOOIOOROCRORC != null
         && this.HHCCIOICCOHOHIIOCIHORRIRICOHOH.getAsBoolean()
         && this.HCICHCRICCRICOOCOCOOIOOROCRORC.accept(var1, var2, var3);
   }

   public boolean dispatchReleaseInput(float var1, float var2, int var3) {
      return this.HIOCCHHRICHHORHCIOOHCOOIHORIRR != null
         && this.HHCCIOICCOHOHIIOCIHORRIRICOHOH.getAsBoolean()
         && this.HIOCCHHRICHHORHCIOOHCOOIHORIRR.accept(var1, var2, var3);
   }

   public boolean dispatchSecondaryInput(float var1, float var2, int var3) {
      return this.IOCRRCOOOOHCCIHRRHCICORRICIRRC != null
         && this.HHCCIOICCOHOHIIOCIHORRIRICOHOH.getAsBoolean()
         && this.IOCRRCOOOOHCCIHRRHCICORRICIRRC.accept(var1, var2, var3);
   }

   public void HRRIHIOIRHRCOCIHRHIRIHRROCOOHI(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1) {
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this);
   }

   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, int var2) {
      NativeScreenAndDraw.CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(var1, this, var2);
   }

   public void ICHHCOROIIOIIHORHIRHCHRCCIIOOC() {
   }

   public Optional<GuiComponent> CCHOOIRHHHRCRROHCIOCICIIIIICOR() {
      return Optional.ofNullable(this.HIROIIHIICIHICRIOHHCROCROHCCRO);
   }

   public String getLanguagePath() {
      return "gui.components";
   }

   public boolean RRIOHHIRCCHRIRCOCICOICHOOCHCIC() {
      return this.HHCCIOICCOHOHIIOCIHORRIRICOHOH.getAsBoolean();
   }

   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, float var2, float var3, boolean var4) {
      var1.push();
      var1.translate(0.0, 0.0, 10.0);
      boolean var5 = NativeScreenAndDraw.CORIOIOROCIHCHICOCHRROIOCCRICC();
      int[] var6 = null;
      if (var5) {
         var6 = NativeScreenAndDraw.ORRHOCCIOCCOHRHRRCRHRCROROCIOI(var1);
      }

      if (this.ICRHRIIHHCCOCIOCHCHOIIRRCICRIR != null && this.containsPointer(var2, var3) && var4) {
         boolean var7 = this.HOHRCHCROCIHHCIHOICCCHCRCCIHHC.accept(var2, var3, 0);
         String var8 = this.ICOIIRIRRICCHHCCHRIHCHIROCOOHO(this.ICRHRIIHHCCOCIOCHCHOIIRRCICRIR, this.HRRHICOIICIRIHIOOOICHCRRIIRORC);
         if (this.HCOCOHIRCRCRHHRHHCRHIHHRHOCROC) {
            var8 = var8.toUpperCase();
         }

         float var9 = HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR().HRHCHCIOHHHHHOOHRCHIIOCCCIRIOR(var8) + 8.0F;
         float var10 = !var7 ? this.y + this.height + 8.0F : this.y - 8.0F - HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.CIHIHHOHCROCOOICIOIHRHIOIHRCHH().getHeight() * 2;
         float var11 = this.x + this.width / 2.0F - var9 / 2.0F;
         if (this.IRHIOOCHHORIOROOCRCIOHHRHIORIH) {
            var11 = var2 + 8.0F;
            var10 = var3 - 2.0F;
         }

         this.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(
            var1, var8, var11, var10, var9, HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.ICRHCRHHOCOICIHCOCOOCRIRROOHRI().getHeight() * 2 + 5
         );
      }

      if (var5) {
         NativeScreenAndDraw.CCIHRCIHIIRIRCCRORROORHRRRICCC(var6);
      }

      var1.pop();
   }

   protected void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(OCOCOCCRHCHOHCCHOROCHRHOIIIIRR var1, String var2, float var3, float var4, float var5, float var6) {
      NativeScreenAndDraw.RRHICHRIRRRCORIIIOICHIOIROCCRO(var1, var3, var4, var5, var6, 5.0F, Integer.MIN_VALUE);
      HCOOHOOCIIIHOICIOCHCOCCOIIIIIH.OIOCIIHCCRCCOIHICOORHCHCRCIRHR().ICOIIRIRRICCHHCCHRIHCHIROCOOHO(var1, var2, var3 + 4.0F, var4 + 2.0F, Integer.MAX_VALUE);
   }

   private boolean COCICIOHOOIIHHHIRCHORHIIHOHRIR(float var1, float var2, int var3) {
      com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.ICOIIRIRRICCHHCCHRIHCHIROCOOHO var4 = HudMovementScreen.COIRICIRIIORIRCORHOHICHOHHHRHO(
         var1, var2
      );
      return var4.getVertical() != com.moonsworth.lunar.client.OHICCRROROHOORIOHHOIHIHHIRCOHC.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.OOCOIOIHCHOOHHROIHHRIRHIOCCOHO.TOP;
   }

   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(String var1, Object... var2) {
      this.ICRHRIIHHCCOCIOCHCHOIIRRCICRIR = var1;
      this.HRRHICOIICIRIHIOOOICHCRRIIRORC = var2;
   }

   @Generated
   public float getX() {
      return this.x;
   }

   @Generated
   public float getY() {
      return this.y;
   }

   @Generated
   public void CHRCRHIHIIIHCRIHHOHHCCCHHHICOC(float var1) {
      this.width = var1;
   }

   @Generated
   public void IICICHCOORCHOCOHHHRIICIRCOOROC(float var1) {
      this.height = var1;
   }

   @Generated
   public float getWidth() {
      return this.width;
   }

   @Generated
   public float getHeight() {
      return this.height;
   }

   @Generated
   public void HCROIIRROOIHHCRIHOIOCRHRCHRORH(float var1) {
      this.OOCHCCIRIRCOOHOIIRIROIHHHCHOHC = var1;
   }

   @Generated
   public void RCRRCRHHHROHIICRIORCORRRHOIHOO(float var1) {
      this.IOHHHCIOOHIRCRRRCOHRHIOOCHHHCI = var1;
   }

   @Generated
   public float OOOOOCOOCCIRRIHHOCOCRCICHRCOCO() {
      return this.OOCHCCIRIRCOOHOIIRIROIHHHCHOHC;
   }

   @Generated
   public float RRHOOIIHHICRROCIHCIHRCICHIRROR() {
      return this.IOHHHCIOOHIRCRRRCOHRHIOOCHHHCI;
   }

   @Generated
   public boolean OHHOOCRCHIHIHICCCOOHOOHHRRHHOO() {
      return this.RHIRROIHOHCHRCCOOCIOHCIHIOHIRH;
   }

   @Generated
   public void CIOOHHCHIIHOOIIRRIIHHRCOICOIOC(ORICIOIIIIIORCHCICCRHRORRRCCHR var1) {
      this.HCICHCRICCRICOOCOCOOIOOROCRORC = var1;
   }

   @Generated
   public void OOCOIOIHCHOOHHROIHHRIRHIOCCOHO(ORICIOIIIIIORCHCICCRHRORRRCCHR var1) {
      this.IOCRRCOOOOHCCIHRRHCICORRICIRRC = var1;
   }

   @Generated
   public void CRRRHIIOROHIIOHRHHHRHOHIHCROHC(ORICIOIIIIIORCHCICCRHRORRRCCHR var1) {
      this.HIOCCHHRICHHORHCIOOHCOOIHORIRR = var1;
   }

   @Generated
   public BooleanSupplier CCICCHHCIRIOIHIRRCHIHRRICORCII() {
      return this.HHCCIOICCOHOHIIOCIHORRIRICOHOH;
   }

   @Generated
   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(BooleanSupplier var1) {
      this.HHCCIOICCOHOHIIOCIHORRIRICOHOH = var1;
   }

   @Generated
   public void CIOIIIIRCOOIHOIRHHHHIIIIIOIIHC(ORICIOIIIIIORCHCICCRHRORRRCCHR var1) {
      this.HOHRCHCROCIHHCIHOICCCHCRCCIHHC = var1;
   }

   @Generated
   public String IHIHICCIRHCIOORHHCRCHCRHICICRH() {
      return this.ICRHRIIHHCCOCIOCHCHOIIRRCICRIR;
   }

   @Generated
   public Object[] CCHCHCIIHRRIIIOIHORROORCOOCRHI() {
      return this.HRRHICOIICIRIHIOOOICHCRRIIRORC;
   }

   @Generated
   public boolean IRHRIICICIRRHICHRROOOIOCRRHCCI() {
      return this.IRHIOOCHHORIOROOCRCIOHHRHIORIH;
   }

   @Generated
   public void RIOOOCICOOICIOCHCRHIICOOIRHHHI(boolean var1) {
      this.IRHIOOCHHORIOROOCRCIOHHRHIORIH = var1;
   }

   @Generated
   public void RIHCCORIIOOHOIHHICCHRRHRCHHCIH(boolean var1) {
      this.HCOCOHIRCRCRHHRHHCRHIHHRHOCROC = var1;
   }
}
