package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.OCHHHRRCORHOOIICIROCOCIORICCOH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executor;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.PackResources;
import net.minecraft.server.packs.resources.CloseableResourceManager;
import net.minecraft.server.packs.resources.FallbackResourceManager;
import net.minecraft.server.packs.resources.MultiPackResourceManager;
import net.minecraft.server.packs.resources.PreparableReloadListener;
import net.minecraft.server.packs.resources.ReloadInstance;
import net.minecraft.server.packs.resources.ReloadableResourceManager_v1_18_2;
import net.minecraft.server.packs.resources.Resource_v1_16_1;
import net.minecraft.server.packs.resources.Resource_v1_19_pre;
import net.minecraft.util.Unit;
import net.minecraft.util.Util;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 11
)
@Mixin({ReloadableResourceManager_v1_18_2.class})
public abstract class OROIHROHIRIOOOCCICOOOICHRCOCHI implements OCHHHRRCORHOOIICIROCOCIORICCOH {
   @Shadow
   public CloseableResourceManager resources$v1_18_2;

   @Shadow
   public abstract Resource_v1_16_1 getResource$v1_16_1(Identifier var1);

   @Shadow
   public abstract List<Resource_v1_16_1> getResources$v1_16_1(Identifier var1);

   @Shadow
   public abstract ReloadInstance createReload$v1_17_0(Executor var1, Executor var2, CompletableFuture<Unit> var3, List<PackResources> var4);

   @Shadow
   public abstract void registerReloadListener(PreparableReloadListener var1);

   @Shadow
   public abstract Optional<Resource_v1_16_1> getResource$v1_19_pre(Identifier var1);

   @Shadow
   public abstract List<Resource_v1_19_pre> getResourceStack$v1_19_pre(Identifier var1);

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getResource(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getResource$v1_19_pre(
               (Identifier)var1
            )
            .orElse(null);
      } else {
         try {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getResource$v1_16_1(
               (Identifier)var1
            );
         } catch (IOException var3) {
            return null;
         }
      }
   }

   public void bridge$putDomainResourceManager(
      String var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CCCRIROROCORHRRIIOCIOHRCROIOHH var2
   ) {
      if (this.resources$v1_18_2 instanceof MultiPackResourceManager var4) {
         var4.namespacedManagers.put(var1, (FallbackResourceManager)var2);
      } else {
         throw new IllegalStateException("ReloadableResourceManager.resources is not MultiPackResourceManager");
      }
   }

   public void bridge$reloadResources(List var1) {
      this.createReload$v1_17_0(
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26 ? Util.backgroundExecutor$v1_21_2().service : Util.backgroundExecutor$v1_18_1(),
         Minecraft.getInstance(),
         Minecraft.RESOURCE_RELOAD_INITIAL_TASK,
         var1
      );
   }

   public Set<String> bridge$getResourceDomains() {
      if (this.resources$v1_18_2 instanceof MultiPackResourceManager var2) {
         return var2.namespacedManagers.keySet();
      } else {
         throw new IllegalStateException("ReloadableResourceManager.resources is not MultiPackResourceManager");
      }
   }

   @Nullable
   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH bridge$getResource(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1, boolean var2
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 12) {
         return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getResource$v1_19_pre(
               (Identifier)var1
            )
            .orElse(null);
      } else {
         try {
            return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH)this.getResource$v1_16_1(
               (Identifier)var1
            );
         } catch (IOException var4) {
            return null;
         }
      }
   }

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OCHHHRRCORHOOIICIROCOCIORICCOH.CIHOHRHCCIIHROIICOIICCHCHRHHOH> bridge$getAllResources(
      RROHRHCCHOHRRRCIOHHIICIRHRICCC var1
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 11 ? this.getResources$v1_16_1((Identifier)var1) : this.getResourceStack$v1_19_pre((Identifier)var1);
   }

   public void bridge$registerReloadListener(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      this.registerReloadListener((PreparableReloadListener)var1);
   }
}
