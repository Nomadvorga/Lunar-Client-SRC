package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.io.OutputStream;
import java.util.LinkedList;

public final class ORHIICHHOORORCHROCCICIIICCRHHI extends OutputStream {
   public static final byte[] CICIOHCRRRIHOIIHIHHCHHOOIIRCIO = new byte[0];
   private static final int OICORHRROIHOOICORHIHCHCCCCICOH = 500;
   private static final int RCIRROOOORROCRRORIHCCICOCCHROH = 131072;
   static final int CIOORHRROOROIHORRIICIOROOCCIHC = 40;
   private final RHCIRCIHHHIORORHORCHCOIHCRHRHR COCIRRRHCCHHORIHOCRHROOHIHIROO;
   private final LinkedList<byte[]> OCCRHRCRHCRHHHOIIHHCRCRHCCRCOH = new LinkedList<>();
   private int OIOCHHIICIOIOHRRORROCOIHCOHIII;
   private byte[] OIHRRRCCCOICRCRCOOHOHHICRHCCHO;
   private int OHCOHIRCCICIHCRCOCRIRHHHOCCRHR;

   public ORHIICHHOORORCHROCCICIIICCRHHI() {
      this(null);
   }

   public ORHIICHHOORORCHROCCICIIICCRHHI(RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      this(var1, 500);
   }

   public ORHIICHHOORORCHROCCICIIICCRHHI(int var1) {
      this(null, var1);
   }

   public ORHIICHHOORORCHROCCICIIICCRHHI(RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, int var2) {
      this.COCIRRRHCCHHORIHOCRHROOHIHIROO = var1;
      if (var2 > 131072) {
         var2 = 131072;
      }

      this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO = var1 == null ? new byte[var2] : var1.IHOCOIIIIHIRIIHCOHOIRHIIOOHCCO(2);
   }

   private ORHIICHHOORORCHROCCICIIICCRHHI(RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, byte[] var2, int var3) {
      this.COCIRRRHCCHHORIHOCRHROOHIHIROO = null;
      this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO = var2;
      this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR = var3;
   }

   public static ORHIICHHOORORCHROCCICIIICCRHHI HRHRHOIHHCROROIOIRHOCRRIROCIRH(byte[] var0, int var1) {
      return new ORHIICHHOORORCHROCCICIIICCRHHI(null, var0, var1);
   }

   public void reset() {
      this.OIOCHHIICIOIOHRRORROCOIHCOHIII = 0;
      this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR = 0;
      if (!this.OCCRHRCRHCRHHHOIIHHCRCRHCCRCOH.isEmpty()) {
         this.OCCRHRCRHCRHHHOIIHHCRCRHCCRCOH.clear();
      }
   }

   public int size() {
      return this.OIOCHHIICIOIOHRRORROCOIHCOHIII + this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR;
   }

   public void release() {
      this.reset();
      if (this.COCIRRRHCCHHORIHOCRHROOHIHIROO != null && this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO != null) {
         this.COCIRRRHCCHHORIHOCRHROOHIHIROO.ORHIICHHOORORCHROCCICIIICCRHHI(2, this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO);
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO = null;
      }
   }

   public void ICRICIICOOIRCRCRCHIRRHIHROOHIR(int var1) {
      if (this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR >= this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO.length) {
         this.IRHRCRHIOCORRCHRRIIRORIRIIIOHH();
      }

      this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)var1;
   }

   public void RIOHOHIHHICIRROHRRHRHCRIIOCRIO(int var1) {
      if (this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR + 1 < this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO.length) {
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)(var1 >> 8);
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)var1;
      } else {
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1 >> 8);
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1);
      }
   }

   public void ICOIOHCOIOHCROHIICROOOIOROIOHR(int var1) {
      if (this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR + 2 < this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO.length) {
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)(var1 >> 16);
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)(var1 >> 8);
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)var1;
      } else {
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1 >> 16);
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1 >> 8);
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1);
      }
   }

   public void OOCOOOCOORRHIRHOROOCHIOIROCHOC(int var1) {
      if (this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR + 3 < this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO.length) {
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)(var1 >> 24);
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)(var1 >> 16);
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)(var1 >> 8);
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO[this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR++] = (byte)var1;
      } else {
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1 >> 24);
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1 >> 16);
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1 >> 8);
         this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1);
      }
   }

   public byte[] toByteArray() {
      int var1 = this.OIOCHHIICIOIOHRRORROCOIHCOHIII + this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR;
      if (var1 == 0) {
         return CICIOHCRRRIHOIIHIHHCHHOOIIRCIO;
      } else {
         byte[] var2 = new byte[var1];
         int var3 = 0;

         for (byte[] var5 : this.OCCRHRCRHCRHHHOIIHHCRCRHCCRCOH) {
            int var6 = var5.length;
            System.arraycopy(var5, 0, var2, var3, var6);
            var3 += var6;
         }

         System.arraycopy(this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO, 0, var2, var3, this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR);
         var3 += this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR;
         if (var3 != var1) {
            throw new RuntimeException("Internal error: total len assumed to be " + var1 + ", copied " + var3 + " bytes");
         } else {
            if (!this.OCCRHRCRHCRHHHOIIHHCRCRHCCRCOH.isEmpty()) {
               this.reset();
            }

            return var2;
         }
      }
   }

   public byte[] IROHIHHCCOIIRCOCHRIORCORORHRHR() {
      this.reset();
      return this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO;
   }

   public byte[] CCOOROCCHOCHHCRIHIOOHOHCOCHOCH() {
      this.IRHRCRHIOCORRCHRRIIRORIRIIIOHH();
      return this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO;
   }

   public byte[] HCIICOOHCRICCOHORRCCOICCICHCCC(int var1) {
      this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR = var1;
      return this.toByteArray();
   }

   public byte[] OICHOIORORORIHHOOHOORIHIHOIROI() {
      return this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO;
   }

   public void HCICOHCOHCHCOOIHCHHHRROIIIIIIH(int var1) {
      this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR = var1;
   }

   public int OIIICOCHRHRHCROIRCCRCIOHICOHRH() {
      return this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR;
   }

   @Override
   public void write(byte[] var1) {
      this.write(var1, 0, var1.length);
   }

   @Override
   public void write(byte[] var1, int var2, int var3) {
      while (true) {
         int var4 = this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO.length - this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR;
         int var5 = Math.min(var4, var3);
         if (var5 > 0) {
            System.arraycopy(var1, var2, this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO, this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR, var5);
            var2 += var5;
            this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR += var5;
            var3 -= var5;
         }

         if (var3 <= 0) {
            return;
         }

         this.IRHRCRHIOCORRCHRRIIRORIRIIIOHH();
      }
   }

   @Override
   public void write(int var1) {
      this.ICRICIICOOIRCRCRCHIRRHIHROOHIR(var1);
   }

   @Override
   public void close() {
   }

   @Override
   public void flush() {
   }

   private void IRHRCRHIOCORRCHRRIIRORIRIIIOHH() {
      int var1 = this.OIOCHHIICIOIOHRRORROCOIHCOHIII + this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO.length;
      if (var1 < 0) {
         throw new IllegalStateException("Maximum Java array size (2GB) exceeded by `ByteArrayBuilder`");
      } else {
         this.OIOCHHIICIOIOHRRORROCOIHCOHIII = var1;
         int var2 = Math.max(this.OIOCHHIICIOIOHRRORROCOIHCOHIII >> 1, 1000);
         if (var2 > 131072) {
            var2 = 131072;
         }

         this.OCCRHRCRHCRHHHOIIHHCRCRHCCRCOH.add(this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO);
         this.OIHRRRCCCOICRCRCOOHOHHICRHCCHO = new byte[var2];
         this.OHCOHIRCCICIHCRCOCRIRHHHOCCRHR = 0;
      }
   }
}
