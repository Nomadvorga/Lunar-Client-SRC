package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRRCORCHIOCRROCCCHRORCOORCCRCI;

public final class RCOORCCHCORROOCRICIICHHOIOROOI extends ORHIICHHOORORCHROCCICIIICCRHHI {
   private final int OOIROHHCROHOHOCCHOCHCIRCOOIHRH;
   private final int ICIRCRICHCHRCCHCRCIRCOOIHCCIIO;
   private final int IHCOOOOIOOHHOIHORORRRRIRCHHHRH;

   RCOORCCHCORROOCRICIICHHOIOROOI(String var1, int var2, int var3, int var4, int var5) {
      super(var1, var2);
      this.OOIROHHCROHOHOCCHOCHCIRCOOIHRH = var3;
      this.ICIRCRICHCHRCCHCRCIRCOOIHCCIIO = var4;
      this.IHCOOOOIOOHHOIHORORRRRIRCHHHRH = var5;
   }

   @Override
   public boolean OICICCHIRCCHOORRRIHRCICCIOHCRR(int var1) {
      return false;
   }

   @Override
   public boolean CHHIRRCHHRIOHOHCIHRCRHHOHHRHCR(int var1, int var2) {
      return false;
   }

   @Override
   public boolean CICIRIHIHICHRCICCCHORCIHCORROO(int var1, int var2, int var3) {
      return this.OOIROHHCROHOHOCCHOCHCIRCOOIHRH == var1 && this.ICIRCRICHCHRCCHCRCIRCOOIHCCIIO == var2 && this.IHCOOOOIOOHHOIHORORRRRIRCHHHRH == var3;
   }

   @Override
   public boolean RHHIHCHCOHORHOCHRHCIIHRCIRIOOR(int[] var1, int var2) {
      return var2 == 3
         && var1[0] == this.OOIROHHCROHOHOCCHOCHCIRCOOIHRH
         && var1[1] == this.ICIRCRICHCHRCCHCRCIRCOOIHCCIIO
         && var1[2] == this.IHCOOOOIOOHHOIHORORRRRIRCHHHRH;
   }
}
