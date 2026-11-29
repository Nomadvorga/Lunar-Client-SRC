package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.FallbackResourceManager;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.minecraft.server.packs.resources.ReloadableResourceManager_v1_18_2;
import net.minecraft.server.packs.resources.Resource_v1_16_1;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 10
)
@Mixin({ReloadableResourceManager_v1_18_2.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Final
   @Shadow
   public Map<String, FallbackResourceManager> namespacedPacks$v1_16_1;
   @Final
   @Shadow
   public Set<String> namespaces$v1_16_1;

   @Shadow
   public abstract Resource_v1_16_1 getResource$v1_16_1(Identifier var1);

   @Shadow
   public abstract ReloadInstance createFullReload$v1_16_1(Executor var1, Executor var2, CompletableFuture<Unit> var3, List<PackResources> var4);

   @Shadow
   public abstract List<Resource_v1_16_1> getResources$v1_16_1(Identifier var1);

   @Shadow
   public abstract void registerReloadListener(PreparableReloadListener var1);

   @Shadow
   public abstract ReloadInstance createReload$v1_17_0(Executor var1, Executor var2, CompletableFuture<Unit> var3, List<PackResources> var4);

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getResource(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1
   ) {
      try {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getResource$v1_16_1(
            (Identifier)var1
         );
      } catch (IOException var3) {
         return null;
      }
   }

   public void bridge$putDomainResourceManager(
      String var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2
   ) {
      this.namespacedPacks$v1_16_1.put(var1, (FallbackResourceManager)var2);
   }

   public void bridge$reloadResources(List var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 7) {
         this.createFullReload$v1_16_1(Util.backgroundExecutor$v1_16_1(), Minecraft.getInstance(), Minecraft.RESOURCE_RELOAD_INITIAL_TASK, var1);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 10) {
         this.createReload$v1_17_0(
            (Executor)(OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION == 10 ? Util.backgroundExecutor$v1_18_1() : Util.backgroundExecutor$v1_16_1()),
            Minecraft.getInstance(),
            Minecraft.RESOURCE_RELOAD_INITIAL_TASK,
            var1
         );
      }
   }

   public Set<String> bridge$getResourceDomains() {
      return this.namespaces$v1_16_1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getResource(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, boolean var2
   ) {
      try {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getResource$v1_16_1(
            (Identifier)var1
         );
      } catch (IOException var4) {
         return null;
      }
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getAllResources(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1
   ) {
      List var2 = this.getResources$v1_16_1((Identifier)var1);
      ArrayList var3 = new ArrayList(var2.size());

      for (Resource_v1_16_1 var5 : var2) {
         var3.add(
            (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)var5
         );
      }

      return var3;
   }

   public void bridge$registerReloadListener(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      this.registerReloadListener((PreparableReloadListener)var1);
   }
}
