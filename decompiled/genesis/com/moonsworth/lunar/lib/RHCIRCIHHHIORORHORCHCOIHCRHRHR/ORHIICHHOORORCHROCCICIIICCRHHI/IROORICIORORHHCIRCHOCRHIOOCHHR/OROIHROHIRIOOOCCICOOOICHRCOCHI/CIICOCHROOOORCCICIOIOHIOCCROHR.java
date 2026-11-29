package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.BigInteger;

@com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI
public class CIICOCHROOOORCCICIOIOHIOCCROHR
   extends CHIOICCRIHCRHRHIOOCOHIOCCCHCRH<Number>
   implements com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CRROROCORRCIRRHIIORHICIRIHICIH {
   public static final CIICOCHROOOORCCICIOIOHIOCCROHR CCOIIRHRHHHIHORRHHIRCCOHHCHIOI = new CIICOCHROOOORCCICIOIOHIOCCROHR(Number.class);
   protected static final int RICIRIHROOOOHHCIHRHIROHICHIOHO = 9999;
   protected final boolean RCROHIORHHCCCRRHRRCICIOCICRCIO;

   public CIICOCHROOOORCCICIOIOHIOCCROHR(Class<? extends Number> var1) {
      super(var1, false);
      this.RCROHIORHHCCCRRHRRCICIOCICRCIO = var1 == BigInteger.class;
   }

   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> createContextual(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2
   ) {
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IROORICIORORHHCIRCHOCRHIOOCHHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var3 = this.findFormatOverrides(
         var1, var2, this.handledType()
      );
      if (var3 != null) {
         switch (var3.CCCIOHROCCIOCIROCHOHIRHIHCIORO()) {
            case STRING:
               if (this.handledType() == BigDecimal.class) {
                  return OHRRCHRRROCIHRRICOHHICHICRCIIR();
               }

               return IOHOIRHOROHCIHROHHIIOROHCOHCCO.RIRHOCOIOOIOIRIHHRRIHHHRCRHHRO;
         }
      }

      return this;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      Number var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
   ) {
      if (var1 instanceof BigDecimal) {
         var2.CIHCCCICCIHOORHHIIORCHICRIROCI((BigDecimal)var1);
      } else if (var1 instanceof BigInteger) {
         var2.ORHIICHHOORORCHROCCICIIICCRHHI((BigInteger)var1);
      } else if (var1 instanceof Long) {
         var2.RHRCOIOIHCOCRCIORROCCOCRIRHCIH(var1.longValue());
      } else if (var1 instanceof Double) {
         var2.RRHROOCROHIROIORRIROHOORHRIROI(var1.doubleValue());
      } else if (var1 instanceof Float) {
         var2.ROOOOIRORIROCOHRHROOCCICIORCCO(var1.floatValue());
      } else if (!(var1 instanceof Integer) && !(var1 instanceof Byte) && !(var1 instanceof Short)) {
         var2.RHHCHHRCRICCICHHRRRIIORCRICCIH(var1.toString());
      } else {
         var2.ICIIIOCRORRCCHICCICOIIOHHHIIHR(var1.intValue());
      }
   }

   @Deprecated
   @Override
   public com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH getSchema(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Type var2
   ) {
      return this.createSchemaNode(this.RCROHIORHHCCCRRHRRCICIOCICRCIO ? "integer" : "number", true);
   }

   @Override
   public void acceptJsonFormatVisitor(
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1,
      com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI var2
   ) {
      if (this.RCROHIORHHCCCRRHRRCICIOCICRCIO) {
         this.visitIntFormat(
            var1,
            var2,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.BIG_INTEGER
         );
      } else if (this.handledType() == BigDecimal.class) {
         this.visitFloatFormat(
            var1,
            var2,
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.BIG_DECIMAL
         );
      } else {
         var1.IOHOIRHOROHCIHROHHIIOROHCOHCCO(var2);
      }
   }

   public static com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OHOICORIHCIHIRCCHHCIRHIIICOOIH<?> OHRRCHRRROCIHRRICOHHICHICRCIIR() {
      return CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RORCIOOOICOHIOOHHRHRICHCICCOCO;
   }

   static final class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends CIRIOCHRORICRCHOICCHCOICRCHIIR {
      static final CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR RORCIOOOICOHIOOHHRHRICHCICCOCO = new CIICOCHROOOORCCICIOIOHIOCCROHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR();

      public RHCIRCIHHHIORORHORCHCOIHCRHRHR() {
         super(BigDecimal.class);
      }

      @Override
      public boolean isEmpty(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var1, Object var2
      ) {
         return false;
      }

      @Override
      public void serialize(
         Object var1,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var2,
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI.OOCOCHORHCRCROHCICCHIIRCHCOIIR var3
      ) {
         String var4;
         if (var2.ORHIICHHOORORCHROCCICIIICCRHHI(
            com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.WRITE_BIGDECIMAL_AS_PLAIN
         )) {
            BigDecimal var5 = (BigDecimal)var1;
            if (!this.RHCIRCIHHHIORORHORCHCOIHCRHRHR(var2, var5)) {
               String var6 = String.format(
                  "Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]",
                  var5.scale(),
                  9999,
                  9999
               );
               var3.OHOICORIHCIHIRCCHHCIRHIIICOOIH(var6);
            }

            var4 = var5.toPlainString();
         } else {
            var4 = var1.toString();
         }

         var2.writeString(var4);
      }

      @Override
      public String valueToString(Object var1) {
         throw new IllegalStateException();
      }

      protected boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRROROCORRCIRRHIIORHICIRIHICIH var1, BigDecimal var2
      ) {
         int var3 = var2.scale();
         return var3 >= -9999 && var3 <= 9999;
      }
   }
}
