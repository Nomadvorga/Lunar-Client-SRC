package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH;

import java.io.IOException;
import java.io.Serializable;

public class OOIOHIROHHHOCIRHHIIIRROOOCHOCR implements Serializable {
   private static final long OROCOIHCRRRCIHCIOCHRHCIOHRCIRI = 1L;
   protected byte[] OOOOIRRRORRCOIHCCOHIIHIOOOCOII;
   protected CharSequence CHOOHIHIIOHHCCRIROOCRHHIRRHROI;
   protected String RIHHIIIHCHOORHRORRCCHICIIRIIRC;

   public OOIOHIROHHHOCIRHHIIIRROOOCHOCR(byte[] var1, String var2) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      } else {
         this.OOOOIRRRORRCOIHCCOHIIHIOOOCOII = var1;
         this.RIHHIIIHCHOORHRORRCCHICIIRIIRC = var2 != null && !var2.isEmpty() ? var2 : "UTF-8";
      }
   }

   public OOIOHIROHHHOCIRHHIIIRROOOCHOCR(CharSequence var1) {
      if (var1 == null) {
         throw new IllegalArgumentException();
      } else {
         this.CHOOHIHIIOHHCCRIROOCRHHIRRHROI = var1;
      }
   }

   public Object CRHOOOCRIIOIOHRHRORIOCCOHCCRRO() {
      return this.OOOOIRRRORRCOIHCCOHIIHIOOOCOII != null ? this.OOOOIRRRORRCOIHCCOHIIHIOOOCOII : this.CHOOHIHIIOHHCCRIROOCRHHIRRHROI;
   }

   @Override
   public String toString() {
      if (this.OOOOIRRRORRCOIHCCOHIIHIOOOCOII != null) {
         try {
            return new String(this.OOOOIRRRORRCOIHCCOHIIHIOOOCOII, this.RIHHIIIHCHOORHRORRCCHICIIRIIRC);
         } catch (IOException var2) {
            throw new RuntimeException(var2);
         }
      } else {
         return this.CHOOHIHIIOHHCCRIROOCRHHIRRHROI.toString();
      }
   }
}
