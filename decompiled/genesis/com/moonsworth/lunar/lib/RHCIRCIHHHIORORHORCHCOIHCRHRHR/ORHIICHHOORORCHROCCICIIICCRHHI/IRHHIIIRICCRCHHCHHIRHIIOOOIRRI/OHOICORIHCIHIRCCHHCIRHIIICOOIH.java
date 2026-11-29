package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI;

import java.io.Externalizable;
import java.io.IOException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.Serializable;

class OHOICORIHCIHIRCCHHCIRHIIICOOIH implements Externalizable, Serializable {
   protected static final int ORHRHICHRHHICIROCIHOCCICORIIHH = 100000;
   private static final long OORIICIRHCHIRRHRIIICHIOHCORHHR = 1L;
   public byte[] ICOHOIOHORIHCOHHCOROOOHRICHRIR;

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH() {
   }

   public OHOICORIHCIHIRCCHHCIRHIIICOOIH(byte[] var1) {
      this.ICOHOIOHORIHCOHHCOROOOHRICHRIR = var1;
   }

   protected Object readResolve() {
      try {
         return RORCHCRHRCIRHCHROIRCOCCICRHOIR.CICIRIHIHICHRCICCCHORCIHCORROO(this.ICOHOIOHORIHCOHHCOROOOHRICHRIR);
      } catch (IOException var2) {
         throw new IllegalArgumentException("Failed to JDK deserialize `JsonNode` value: " + var2.getMessage(), var2);
      }
   }

   public static OHOICORIHCIHIRCCHHCIRHIIICOOIH ORIIIICCRRICIIRIHRCHOOIOHIIOIR(Object var0) {
      try {
         return new OHOICORIHCIHIRCCHHCIRHIIICOOIH(RORCHCRHRCIRHCHROIRCOCCICRHOIR.OORCCCCHCICHCHCOOROCCRCOHOCCIO(var0));
      } catch (IOException var2) {
         throw new IllegalArgumentException("Failed to JDK serialize `" + var0.getClass().getSimpleName() + "` value: " + var2.getMessage(), var2);
      }
   }

   @Override
   public void writeExternal(ObjectOutput var1) {
      var1.writeInt(this.ICOHOIOHORIHCOHHCOROOOHRICHRIR.length);
      var1.write(this.ICOHOIOHORIHCOHHCOROOOHRICHRIR);
   }

   @Override
   public void readExternal(ObjectInput var1) {
      int var2 = var1.readInt();
      this.ICOHOIOHORIHCOHHCOROOOHRICHRIR = this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var2);
   }

   private byte[] RHCIRCIHHHIORORHORCHCOIHCRHRHR(ObjectInput var1, int var2) {
      if (var2 <= 100000) {
         byte[] var19 = new byte[var2];
         var1.readFully(var19, 0, var2);
         return var19;
      } else {
         try (com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI var3 = new com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.ORHIICHHOORORCHROCCICIIICCRHHI(
               100000
            )) {
            byte[] var5 = var3.IROHIHHCCOIIRCOCHRIORCORORHRHR();
            int var6 = 0;

            while (true) {
               int var7 = Math.min(var5.length - var6, var2);
               var1.readFully(var5, 0, var7);
               var2 -= var7;
               var6 += var7;
               if (var2 == 0) {
                  return var3.HCIICOOHCRICCOHORRCCOICCICHCCC(var6);
               }

               if (var6 == var5.length) {
                  var5 = var3.CCOOROCCHOCHHCRIHIOOHOHCOCHOCH();
                  var6 = 0;
               }
            }
         }
      }
   }
}
