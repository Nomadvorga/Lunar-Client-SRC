package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR extends CCCRIROROCORHRRIIOCIOHRCROIOHH {
   private static final long IICORRCOIIRHCCRCOIRRCOOIHIHRHO = 123L;
   protected RORCHCRHRCIRHCHROIRCOCCICRHOIR RORCRCOHOOROCRRRRCCHROROHICRIH;

   protected OOIOHIROHHHOCIRHHIIIRROOOCHOCR(String var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR var2, Throwable var3) {
      super(var1, var3);
      this.RORCRCOHOOROCRRRRCCHROROHICRIH = var2;
   }

   protected OOIOHIROHHHOCIRHHIIIRROOOCHOCR(String var1) {
      super(var1);
   }

   protected OOIOHIROHHHOCIRHHIIIRROOOCHOCR(String var1, RORCHCRHRCIRHCHROIRCOCCICRHOIR var2) {
      this(var1, var2, null);
   }

   protected OOIOHIROHHHOCIRHHIIIRROOOCHOCR(String var1, Throwable var2) {
      this(var1, null, var2);
   }

   protected OOIOHIROHHHOCIRHHIIIRROOOCHOCR(Throwable var1) {
      this(null, null, var1);
   }

   @Override
   public RORCHCRHRCIRHCHROIRCOCCICRHOIR OHRCHCROROOIOCHCHOOIROHIOCICOH() {
      return this.RORCRCOHOOROCRRRRCCHROROHICRIH;
   }

   public void CHOHRIRRIICCRIOHCIRHCHROICHORO() {
      this.RORCRCOHOOROCRRRRCCHROROHICRIH = null;
   }

   @Override
   public String getOriginalMessage() {
      return super.getMessage();
   }

   @Override
   public Object HIIIICHCRHRCORCOORIOOHIRIIROHO() {
      return null;
   }

   protected String IIHRIHCOCOCIOCOIOCRHRRROICRCRC() {
      return null;
   }

   @Override
   public String getMessage() {
      String var1 = super.getMessage();
      if (var1 == null) {
         var1 = "N/A";
      }

      RORCHCRHRCIRHCHROIRCOCCICRHOIR var2 = this.OHRCHCROROOIOCHCHOOIROHIOCICOH();
      String var3 = this.IIHRIHCOCOCIOCOIOCRHRRROICRCRC();
      if (var2 != null || var3 != null) {
         StringBuilder var4 = new StringBuilder(100);
         var4.append(var1);
         if (var3 != null) {
            var4.append(var3);
         }

         if (var2 != null) {
            var4.append('\n');
            var4.append(" at ");
            var4.append(var2.toString());
         }

         var1 = var4.toString();
      }

      return var1;
   }

   @Override
   public String toString() {
      return this.getClass().getName() + ": " + this.getMessage();
   }
}
