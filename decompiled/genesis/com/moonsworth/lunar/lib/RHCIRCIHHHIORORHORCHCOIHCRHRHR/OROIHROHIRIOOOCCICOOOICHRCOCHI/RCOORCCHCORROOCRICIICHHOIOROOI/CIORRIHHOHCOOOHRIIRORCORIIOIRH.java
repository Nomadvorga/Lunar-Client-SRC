package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.RCOORCCHCORROOCRICIICHHOIOROOI;

import com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIRRCOIICHHCIOHHOOIOHIHIHHCHCR;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.ByteBuffer;

public class CIORRIHHOHCOOOHRIIRORCORIIOIRH implements IIRRCOIICHHCIOHHOOIOHIHIHHCHCR, Serializable {
   private static final long HRRHOOIOROORIRRHHHHHRCICCHOHHH = 1L;
   private static final CRROROCORRCIRRHIIORHICIRIHICIH ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR = CRROROCORRCIRRHIIORHICIRIHICIH.CIHRHIIRHRCIHHORRCCHCRRCHCCHIC();
   protected final String RICRCOCRORRROHHIHROROIIIOCORHR;
   protected byte[] RIRIROOHCIIOIIOIICCCCCCORRIHRR;
   protected byte[] OHOHORORORICHHCIROCIORCHHIIRCO;
   protected char[] HRRRRIRIRIICROHHOOORROIHRRHCOR;
   protected transient String RCHCORHORIRIIOHHICIRCOCROICHRH;

   public CIORRIHHOHCOOOHRIIRORCORIIOIRH(String var1) {
      if (var1 == null) {
         throw new IllegalStateException("Null String illegal for SerializedString");
      } else {
         this.RICRCOCRORRROHHIHROROIIIOCORHR = var1;
      }
   }

   private void readObject(ObjectInputStream var1) {
      this.RCHCORHORIRIIOHHICIRCOCROICHRH = var1.readUTF();
   }

   private void writeObject(ObjectOutputStream var1) {
      var1.writeUTF(this.RICRCOCRORRROHHIHROROIIIOCORHR);
   }

   protected Object readResolve() {
      return new CIORRIHHOHCOOOHRIIRORCORIIOIRH(this.RCHCORHORIRIIOHHICIRCOCROICHRH);
   }

   @Override
   public final String getValue() {
      return this.RICRCOCRORRROHHIHROROIIIOCORHR;
   }

   @Override
   public final int OOOHOHCRHCRCCRIHIRHCRCHHRHOIOR() {
      return this.RICRCOCRORRROHHIHROROIIIOCORHR.length();
   }

   @Override
   public final char[] CHICHIRRORIRRIIOIOOIRHRICHOOHC() {
      char[] var1 = this.HRRRRIRIRIICROHHOOORROIHRRHCOR;
      if (var1 == null) {
         this.HRRRRIRIRIICROHHOOORROIHRRHCOR = var1 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.OHRORHRIHIIHOCCOHHIOORIIRCOOCH(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      return var1;
   }

   @Override
   public final byte[] COCIIROCHIIROHHIRCIIIHRRCCHOII() {
      byte[] var1 = this.RIRIROOHCIIOIIOIICCCCCCORRIHRR;
      if (var1 == null) {
         this.RIRIROOHCIIOIIOIICCCCCCORRIHRR = var1 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.OICRHICCIICOCIIIOROORIOHHOHRIC(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      return var1;
   }

   @Override
   public final byte[] RCHRHOHCOHHOCIROHCRRCHCORRHCII() {
      byte[] var1 = this.OHOHORORORICHHCIROCIORCHHIIRCO;
      if (var1 == null) {
         this.OHOHORORORICHHCIROCIORCHHIIRCO = var1 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.RCOIORCOICOCICOHOIHIICCHHORCRC(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      return var1;
   }

   @Override
   public int OROIHROHIRIOOOCCICOOOICHRCOCHI(char[] var1, int var2) {
      char[] var3 = this.HRRRRIRIRIICROHHOOORROIHRRHCOR;
      if (var3 == null) {
         this.HRRRRIRIRIICROHHOOORROIHRRHCOR = var3 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.OHRORHRIHIIHOCCOHHIOORIIRCOOCH(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      int var4 = var3.length;
      if (var2 + var4 > var1.length) {
         return -1;
      } else {
         System.arraycopy(var3, 0, var1, var2, var4);
         return var4;
      }
   }

   @Override
   public int CIHCCCICCIHOORHHIIORCHICRIROCI(byte[] var1, int var2) {
      byte[] var3 = this.RIRIROOHCIIOIIOIICCCCCCORRIHRR;
      if (var3 == null) {
         this.RIRIROOHCIIOIIOIICCCCCCORRIHRR = var3 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.OICRHICCIICOCIIIOROORIOHHOHRIC(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      int var4 = var3.length;
      if (var2 + var4 > var1.length) {
         return -1;
      } else {
         System.arraycopy(var3, 0, var1, var2, var4);
         return var4;
      }
   }

   @Override
   public int ORHIICHHOORORCHROCCICIIICCRHHI(char[] var1, int var2) {
      String var3 = this.RICRCOCRORRROHHIHROROIIIOCORHR;
      int var4 = var3.length();
      if (var2 + var4 > var1.length) {
         return -1;
      } else {
         var3.getChars(0, var4, var1, var2);
         return var4;
      }
   }

   @Override
   public int OHOICORIHCIHIRCCHHCIRHIIICOOIH(byte[] var1, int var2) {
      byte[] var3 = this.OHOHORORORICHHCIROCIORCHHIIRCO;
      if (var3 == null) {
         this.OHOHORORORICHHCIROCIORCHHIIRCO = var3 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.RCOIORCOICOCICOHOIHIICCHHORCRC(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      int var4 = var3.length;
      if (var2 + var4 > var1.length) {
         return -1;
      } else {
         System.arraycopy(var3, 0, var1, var2, var4);
         return var4;
      }
   }

   @Override
   public int HORHHICRICRIRORRRICCCOOHOHHIHI(OutputStream var1) {
      byte[] var2 = this.RIRIROOHCIIOIIOIICCCCCCORRIHRR;
      if (var2 == null) {
         this.RIRIROOHCIIOIIOIICCCCCCORRIHRR = var2 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.OICRHICCIICOCIIIOROORIOHHOHRIC(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      int var3 = var2.length;
      var1.write(var2, 0, var3);
      return var3;
   }

   @Override
   public int RROHRHCCHOHRRRCIOHHIICIRHRICCC(OutputStream var1) {
      byte[] var2 = this.OHOHORORORICHHCIROCIORCHHIIRCO;
      if (var2 == null) {
         this.OHOHORORORICHHCIROCIORCHHIIRCO = var2 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.RCOIORCOICOCICOHOIHIICCHHORCRC(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      int var3 = var2.length;
      var1.write(var2, 0, var3);
      return var3;
   }

   @Override
   public int RCIRIOHCCOHCHIHOHIORCIIRCCIIOH(ByteBuffer var1) {
      byte[] var2 = this.RIRIROOHCIIOIIOIICCCCCCORRIHRR;
      if (var2 == null) {
         this.RIRIROOHCIIOIIOIICCCCCCORRIHRR = var2 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.OICRHICCIICOCIIIOROORIOHHOHRIC(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      int var3 = var2.length;
      if (var3 > var1.remaining()) {
         return -1;
      } else {
         var1.put(var2, 0, var3);
         return var3;
      }
   }

   @Override
   public int HRHRHOIHHCROROIOIRHOCRRIROCIRH(ByteBuffer var1) {
      byte[] var2 = this.OHOHORORORICHHCIROCIORCHHIIRCO;
      if (var2 == null) {
         this.OHOHORORORICHHCIROCIORCHHIIRCO = var2 = ROOCCRIIIRIHIRRHRCHRHIIOOIRIOR.RCOIORCOICOCICOHOIHIICCHHORCRC(this.RICRCOCRORRROHHIHROROIIIOCORHR);
      }

      int var3 = var2.length;
      if (var3 > var1.remaining()) {
         return -1;
      } else {
         var1.put(var2, 0, var3);
         return var3;
      }
   }

   @Override
   public final String toString() {
      return this.RICRCOCRORRROHHIHROROIIIOCORHR;
   }

   @Override
   public final int hashCode() {
      return this.RICRCOCRORRROHHIHROROIIIOCORHR.hashCode();
   }

   @Override
   public final boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (var1 != null && var1.getClass() == this.getClass()) {
         CIORRIHHOHCOOOHRIIRORCORIIOIRH var2 = (CIORRIHHOHCOOOHRIIRORCORIIOIRH)var1;
         return this.RICRCOCRORRROHHIHROROIIIOCORHR.equals(var2.RICRCOCRORRROHHIHROROIIIOCORHR);
      } else {
         return false;
      }
   }
}
