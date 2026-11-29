package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

public abstract class CIORRIHHOHCOOOHRIIRORCORIIOIRH {
   public static final int OCIRHRIHCIRCCHICHORHOICRHIROHI = 0;
   public static final int HIHCOIIIOIORORCOCCROHIHCCOHCOR = 1;
   public static final int COOCHCOHOIROICOCOROHROCOORIIHC = 2;
   protected int _type;
   protected int _index;
   protected int CORRCCIRRIHRCRHHOIIRCORRCCIIOC;

   protected CIORRIHHOHCOOOHRIIRORCORIIOIRH() {
   }

   protected CIORRIHHOHCOOOHRIIRORCORIIOIRH(CIORRIHHOHCOOOHRIIRORCORIIOIRH var1) {
      this._type = var1._type;
      this._index = var1._index;
   }

   protected CIORRIHHOHCOOOHRIIRORCORIIOIRH(int var1, int var2) {
      this._type = var1;
      this._index = var2;
   }

   public abstract CIORRIHHOHCOOOHRIIRORCORIIOIRH HCOORCHICCRCRCRCRCCOCCRHCOCCRI();

   public final boolean OOHOOORCHCRRCIHCOCHCCROROHIICH() {
      return this._type == 1;
   }

   public final boolean IIHHOROIRORHHRCHHOIOIIIHHCRIRI() {
      return this._type == 0;
   }

   public final boolean OIIHOHOICHCOCCRHIHHIHRRIRRHRRH() {
      return this._type == 2;
   }

   public final int IIORCHCIIIOHCHHHOOCIOIICIOOCRR() {
      return this.CORRCCIRRIHRCRHHOIIRCORRCCIIOC;
   }

   @Deprecated
   public final String OIORIRHHRHHHCCOOHRCCIRHRIIHOHO() {
      switch (this._type) {
         case 0:
            return "ROOT";
         case 1:
            return "ARRAY";
         case 2:
            return "OBJECT";
         default:
            return "?";
      }
   }

   public String ORCCHHRHIOOHICHCRHIIOCHIRIIHOO() {
      switch (this._type) {
         case 0:
            return "root";
         case 1:
            return "Array";
         case 2:
            return "Object";
         default:
            return "?";
      }
   }

   public final int RROOCIRICOOOCCRCRIHOOCICRHIHRO() {
      return this._index + 1;
   }

   public final int ORHCOOHHRRROIHORCCORRIHCHIICHR() {
      return this._index < 0 ? 0 : this._index;
   }

   public boolean ICHOOIRRHIOIOICOHIHICOROOIICCH() {
      return this._index >= 0;
   }

   public boolean OIIORHCIRORHIRIOCICOCRRRHRHCRO() {
      if (this._type == 2) {
         return this.HICROOHCIHRCCCCCIRIICHIIOHRCHC();
      } else {
         return this._type == 1 ? this.ICHOOIRRHIOIOICOHIHICOROOIICCH() : false;
      }
   }

   public abstract String RHROCHHCRIIOHCOIOICHICOIHOIHOO();

   public boolean HICROOHCIHRCCCCCIRIICHIIOHRCHC() {
      return this.RHROCHHCRIIOHCOIOICHICOIHOIHOO() != null;
   }

   public Object IHIIROOCRIICCHIICIOHHRCORCCIIH() {
      return null;
   }

   public void OOHIHCORCHOOIHOOHOOHICIHORIRRC(Object var1) {
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR IHROORRCOCRHOIIRHOIHICIHHHRIRO() {
      return IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, false);
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR HCHIHHOCIRHHOROOHOCOCCHRCHRHIR(boolean var1) {
      return IROORICIORORHHCIRCHOCRHIOOCHHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR(this, var1);
   }

   public RORCHCRHRCIRHCHROIRCOCCICRHOIR RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.CCCRIROROCORHRRIIOCIOHRCROIOHH var1
   ) {
      return RORCHCRHRCIRHCHROIRCOCCICRHOIR.HHCOOIIIRCCIOHHRHIRHHIRRIHOCIR;
   }

   @Deprecated
   public RORCHCRHRCIRHCHROIRCOCCICRHOIR HIIOICRCCICCIHHCHIOIOCROHIRRRO(Object var1) {
      return RORCHCRHRCIRHCHROIRCOCCICRHOIR.HHCOOIIIRCCIOHHRHIRHHIRRIHOCIR;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder(64);
      switch (this._type) {
         case 0:
            var1.append("/");
            break;
         case 1:
            var1.append('[');
            var1.append(this.ORHCOOHHRRROIHORCCORRIHCHIICHR());
            var1.append(']');
            break;
         case 2:
         default:
            var1.append('{');
            String var2 = this.RHROCHHCRIIOHCOIOICHICOIHOIHOO();
            if (var2 != null) {
               var1.append('"');
               com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI(
                  var1, var2
               );
               var1.append('"');
            } else {
               var1.append('?');
            }

            var1.append('}');
      }

      return var1.toString();
   }
}
