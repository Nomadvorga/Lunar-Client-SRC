package com.moonsworth.lunar.lib.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import java.util.HashMap;
import java.util.Map;

public class CHCRRRHICORRHCHROCHIOHRROIRCRR implements RORHIICOCCORRHOOCIHRHRCOCRHHOR {
   protected Map<OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR, Object> CCHOOHCRHOROCRRHHCHORIIRRICICO;

   @Override
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1, Object var2) {
      if (this.CCHOOHCRHOROCRRHHCHORIIRRICICO == null) {
         this.CCHOOHCRHOROCRRHHCHORIIRRICICO = new HashMap<>();
      } else {
         Object var3 = this.CCHOOHCRHOROCRRHHCHORIIRRICICO.get(var1);
         if (var3 != null) {
            if (var3 == var2) {
               return;
            }

            throw new IllegalStateException("Already had POJO for id (" + var1.CHRIRRHHHHCCCRHRIRCICCHRHORRRC.getClass().getName() + ") [" + var1 + "]");
         }
      }

      this.CCHOOHCRHOROCRRHHCHORIIRRICICO.put(var1, var2);
   }

   @Override
   public Object RHCIRCIHHHIORORHORCHCOIHCRHRHR(OORCIIICCRCICIIOORRCHCROCRHCII.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1) {
      return this.CCHOOHCRHOROCRRHHCHORIIRRICICO == null ? null : this.CCHOOHCRHOROCRRHHCHORIIRRICICO.get(var1);
   }

   @Override
   public boolean RHCIRCIHHHIORORHORCHCOIHCRHRHR(RORHIICOCCORRHOOCIHRHRCOCRHHOR var1) {
      return var1.getClass() == this.getClass();
   }

   @Override
   public RORHIICOCCORRHOOCIHRHRCOCRHHOR RIORCICRCICRRIORHICHHHROHOCOCO(Object var1) {
      return new CHCRRRHICORRHCHROCHIOHRROIRCRR();
   }
}
