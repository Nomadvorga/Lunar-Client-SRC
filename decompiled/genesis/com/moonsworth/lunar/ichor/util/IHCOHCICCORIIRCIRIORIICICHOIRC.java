package com.moonsworth.lunar.ichor.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.function.Consumer;

public class IHCOHCICCORIIRCIRIORIICICHOIRC {
   private final ArrayList<Consumer<Throwable>> ORHOOICIOICCIHOOCRRCHHCHHRHCCH = new ArrayList<>();
   private final HashSet<String> IIOHHCHHOCCCOOROIORRIHRCOCIIRI = new HashSet<>();
   private final ArrayList<Throwable> COHOOHIICORHICIICOIHHIOHCHRHOH = new ArrayList<>();

   public synchronized void IHORCHICRROCRHOIHCOIRHCIHIHCII(Consumer<Throwable> var1) {
      this.ORHOOICIOICCIHOOCRRCHHCHHRHCCH.add(var1);
      this.COHOOHIICORHICIICOIHHIOHCHRHOH.forEach(var1);
   }

   public synchronized void HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(Throwable var1) {
      String var2 = var1.getClass().getName() + " " + var1.getMessage();
      if (this.IIOHHCHHOCCCOOROIORRIHRCOCIIRI.add(var2)) {
         this.COHOOHIICORHICIICOIHHIOHCHRHOH.add(var1);

         for (Consumer var4 : this.ORHOOICIOICCIHOOCRRCHHCHHRHCCH) {
            var4.accept(var1);
         }
      }
   }
}
