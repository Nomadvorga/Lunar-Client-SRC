package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR;

import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL32;

public class IRHHIIIRICCRCHHCHHIRHIIOOOIRRI
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CIHCCCICCIHOORHHIIORCHICRIROCI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public int CIHCCCICCIHOORHHIIORCHICRIROCI(int var1, int var2) {
      return GL30.glGetIntegeri(var1, var2);
   }

   public long OHOICORIHCIHIRCCHHCIRHIIICOOIH(int var1, int var2) {
      return GL32.glGetInteger64i(var1, var2);
   }

   public Object HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(int var1, int var2) {
      return GL32.glFenceSync(var1, var2);
   }

   public void IROORICIORORHHCIRCHOCRHIOOCHHR(Object var1) {
      GL32.glDeleteSync((Long)var1);
   }

   public int RHCIRCIHHHIORORHORCHCOIHCRHRHR(Object var1, int var2, long var3) {
      return GL32.glClientWaitSync((Long)var1, var2, var3);
   }
}
