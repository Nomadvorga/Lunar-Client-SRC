package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.IROORICIORORHHCIRCHOCRHIOOCHHR;

import com.mojang.authlib.GameProfile;
import com.mojang.authlib.properties.PropertyMap;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.ichor.util.FatalIchorError;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.util.UUID;

public class RCOORCCHCORROOCRICIICHHOIOROOI {
   private static final MethodHandle OROICOOHRCROCIOICCOIRRCRORROIC;
   private static final MethodHandle OHRCIIHHRICORICIRORROHRHCCOHII;
   private static final MethodHandle ROIICCHIRCIIIRHORCIICRRCRCHCHH;

   public static UUID RHCIRCIHHHIORORHORCHCOIHCRHRHR(GameProfile var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return var0.id();
      } else {
         try {
            return (UUID)OROICOOHRCROCIOICCOIRRCRORROIC.invoke((GameProfile)var0);
         } catch (Throwable var2) {
            throw new FatalIchorError("Failed to call getId", var2);
         }
      }
   }

   public static String OROIHROHIRIOOOCCICOOOICHRCOCHI(GameProfile var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return var0.name();
      } else {
         try {
            return (String)OHRCIIHHRICORICIRORROHRHCCOHII.invoke((GameProfile)var0);
         } catch (Throwable var2) {
            throw new FatalIchorError("Failed to call getName", var2);
         }
      }
   }

   public static PropertyMap ORHIICHHOORORCHROCCICIIICCRHHI(GameProfile var0) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         return var0.properties();
      } else {
         try {
            return (PropertyMap)ROIICCHIRCIIIRHORCIICRRCRCHCHH.invoke((GameProfile)var0);
         } catch (Throwable var2) {
            throw new FatalIchorError("Failed to call getProperties", var2);
         }
      }
   }

   static {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         OROICOOHRCROCIOICCOIRRCRORROIC = null;
         OHRCIIHHRICORICIRORROHRHCCOHII = null;
         ROIICCHIRCIIIRHORCIICRRCRCHCHH = null;
      } else {
         Lookup var0 = MethodHandles.publicLookup();

         try {
            OROICOOHRCROCIOICCOIRRCRORROIC = var0.unreflect(GameProfile.class.getMethod("getId"));
            OHRCIIHHRICORICIRORROHRHCCOHII = var0.unreflect(GameProfile.class.getMethod("getName"));
            ROIICCHIRCIIIRHORCIICRRCRCHCHH = var0.unreflect(GameProfile.class.getMethod("getProperties"));
         } catch (NoSuchMethodException | IllegalAccessException var2) {
            throw new FatalIchorError("Failed to find", var2);
         }
      }
   }
}
