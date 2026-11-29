package com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.RORCHCRHRCIRHCHROIRCOCCICRHOIR.ORHIICHHOORORCHROCCICIIICCRHHI;
import com.moonsworth.lunar.ichor.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ichor.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ichor.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.FieldNode;
import org.objectweb.asm.tree.MethodNode;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR implements com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   public static final String CIHCCHOHCORIIRORICIHICCCOCHHHI = "net/fabricmc/loader/FabricLoader";
   public static final String IRIOCICRHIICOHOHRRRCOCCIHOOICR = "net/fabricmc/loader/impl/FabricLoaderImpl";
   public static final String OOORRRCRRCHHHCCCORCOHHOHRCIHIC = "net/fabricmc/loader/impl/discovery/ModCandidateImpl";
   public static final String IHOHRICOOIIHORICHROOROCHRHRCCC = "net/fabricmc/loader/impl/discovery/ModCandidateFinder";
   public static final String CICOROCHOHIIHRIRCCIRCCRCHIIIOH = "net/fabricmc/loader/impl/game/patch/GamePatch";

   @Override
   public boolean shouldApply(CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var1) {
      String var2 = var1.className();
      return var2.equals("net/fabricmc/loader/FabricLoader")
         || var2.equals("net/fabricmc/loader/impl/FabricLoaderImpl")
         || var2.equals("net/fabricmc/loader/impl/discovery/ModCandidateImpl")
         || var2.equals("net/fabricmc/loader/impl/discovery/ModCandidateFinder")
         || var2.equals("net/fabricmc/loader/impl/game/patch/GamePatch");
   }

   @Override
   public OCHHHRRCORHOOIICIROCOCIORICCOH[] stages() {
      return new OCHHHRRCORHOOIICIROCOCIORICCOH[]{ORHIICHHOORORCHROCCICIIICCRHHI.FABRIC_LOADER};
   }

   @CIHOHRHCCIIHROIICOIICCHCHRHHOH
   public void CIORRIHHOHCOOOHRIIRORCORIIOIRH(ClassNode var1, OROIHROHIRIOOOCCICOOOICHRCOCHI var2) {
      boolean var3 = var1.name.equals("net/fabricmc/loader/impl/game/patch/GamePatch");
      var1.access = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var1.access, true);

      for (MethodNode var5 : var1.methods) {
         if (var3 || var5.name.startsWith("<init>") || var5.name.startsWith("createBuiltin")) {
            var5.access = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var5.access, true);
         }
      }

      for (FieldNode var7 : var1.fields) {
         if (var7.name.equals("INSTANCE")) {
            var7.access = com.moonsworth.lunar.ichor.util.RHCIRCIHHHIORORHORCHCOIHCRHRHR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH(var7.access, true);
         }
      }
   }
}
