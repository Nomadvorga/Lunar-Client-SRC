package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import java.io.Writer;

public final class OOIOHIROHHHOCIRHHIIIRROOOCHOCR extends Writer {
   private final com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI OOICCROCOOHCIRHCOCCIOIRROICHRI;

   public OOIOHIROHHHOCIRHHIIIRROOOCHOCR(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.CIHCCCICCIHOORHHIIORCHICRIROCI(
         var1
      );
   }

   @Override
   public Writer append(char var1) {
      this.write(var1);
      return this;
   }

   @Override
   public Writer append(CharSequence var1) {
      String var2 = var1.toString();
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI.CIHCCCICCIHOORHHIIORCHICRIROCI(var2, 0, var2.length());
      return this;
   }

   @Override
   public Writer append(CharSequence var1, int var2, int var3) {
      String var4 = var1.subSequence(var2, var3).toString();
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI.CIHCCCICCIHOORHHIIORCHICRIROCI(var4, 0, var4.length());
      return this;
   }

   @Override
   public void close() {
   }

   @Override
   public void flush() {
   }

   @Override
   public void write(char[] var1) {
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI.RROHRHCCHOHRRRCIOHHIICIRHRICCC(var1, 0, var1.length);
   }

   @Override
   public void write(char[] var1, int var2, int var3) {
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI.RROHRHCCHOHRRRCIOHHIICIRHRICCC(var1, var2, var3);
   }

   @Override
   public void write(int var1) {
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI.append((char)var1);
   }

   @Override
   public void write(String var1) {
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI.CIHCCCICCIHOORHHIIORCHICRIROCI(var1, 0, var1.length());
   }

   @Override
   public void write(String var1, int var2, int var3) {
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI.CIHCCCICCIHOORHHIIORCHICRIROCI(var1, var2, var3);
   }

   public String IIROHHCICCHOCRCOOICOHHCCHCIROH() {
      String var1 = this.OOICCROCOOHCIRHCOCCIOIRROICHRI.OHOCRRCHCIRORCCCIIHIICORIHROII();
      this.OOICCROCOOHCIRHCOCCIOIRROICHRI.RRCRIIOCORHHCROHHCHIOIRRHROHIH();
      return var1;
   }
}
