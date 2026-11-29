package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.time.Instant;
import java.util.UUID;
import lombok.Generated;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.util.Util;
import net.minecraft.util.Crypt.SaltSignaturePair;

public class OHOICORIHCIHIRCCHHCIRHIIICOOIH extends MessageSignature {
   private static final byte[] HRCIRHOCROCIHCORCCHIIRRHICRRIR = new byte[256];
   private final int HHHIOICICCCIOOCCHIIIIICHCOCRIH;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12,
      max = 13
   )
   public OHOICORIHCIHIRCCHHCIRHIIICOOIH(int var1, UUID var2, Instant var3, SaltSignaturePair var4) {
      super(var2, var3, var4);
      this.HHHIOICICCCIOOCCHIIIIICHCOCRIH = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 14
   )
   public OHOICORIHCIHIRCCHHCIRHIIICOOIH(int var1, byte[] var2) {
      super(var2);
      this.HHHIOICICCCIOOCCHIIIIICHCOCRIH = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 12
   )
   public static OHOICORIHCIHIRCCHHCIRHIIICOOIH CRHCOOHIRCCOCHCCHRIIIOOIRROHCO(int var0) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 13
         ? new OHOICORIHCIHIRCCHHCIRHIIICOOIH(var0, Util.NIL_UUID, Instant.now(), SaltSignaturePair.EMPTY)
         : new OHOICORIHCIHIRCCHHCIRHIIICOOIH(var0, HRCIRHOCROCIHCORCCHIIRRHICRRIR);
   }

   @Generated
   public int getId() {
      return this.HHHIOICICCCIOOCCHIIIIICHCOCRIH;
   }
}
