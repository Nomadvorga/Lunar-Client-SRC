package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RCIRIOHCCOHCHIHOHIORCIIRCCIIOH;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ResourceLoadStateTracker;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.client.multiplayer.chat.GuiMessageTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.packs.CompositePackResources;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.OverlayedPackResources;
import net.minecraft.server.packs.PackResources;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 8
)
@Mixin({ResourceLoadStateTracker.class})
public class IROORICIORORHHCIRCHOCRHIOOCHHR {
   @Unique
   private long lunar$startReloadTime;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"startReload"},
      at = {@At("HEAD")}
   )
   private void lunar$trackTime(CallbackInfo var1) {
      this.lunar$startReloadTime = System.currentTimeMillis();
      Minecraft var2 = Minecraft.getInstance();
      if ((
         OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36
            ? var2.getAtlasManager$v26_1().atlasById.values().stream().findFirst().map(var0 -> var0.atlas).orElse(null)
            : var2.getAtlasManager$v1_21_9().atlasById.values().stream().findFirst().map(var0 -> var0.atlas).orElse(null)
      ) instanceof RCIRIOHCCOHCHIHOHIORCIIRCCIIOH var4) {
         var4.lunar$clearGlobalUboOffset();
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"finishReload"},
      at = {@At("HEAD")}
   )
   private void lunar$clearIndexedZipResources(CallbackInfo var1) {
      Minecraft.getInstance().getResourceManager().listPacks().forEach(this::lunar$cleanupSortedZipAccessPacks);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Inject(
      method = {"finishReload"},
      at = {@At("HEAD")}
   )
   private void lunar$endTrackTime(CallbackInfo var1) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .RICOIIORHORHICOCCCRIOOORIIHHRR();
      if (var2.isValid() && (Boolean)var2.OOCRCRRCHCCHOOORROHHRRHCCCIIHO().get()) {
         long var3 = System.currentTimeMillis() - this.lunar$startReloadTime;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 39) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()
                  .gui
                  .hud$v26_2
                  .getChat())
               .bridge$addMessage$v26_1(
                  Component.literal$v1_19_pre("Resource Reload took " + (double)var3 / 1000.0 + "s"),
                  OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHCOOHIRCCOCHCCHRIIIOOIRROHCO(0),
                  GuiMessageSource.SYSTEM_CLIENT,
                  GuiMessageTag.system()
               );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI)Minecraft.getInstance()
                  .gui
                  .getChat$v1_16_1())
               .bridge$addMessage$v26_1(
                  Component.literal$v1_19_pre("Resource Reload took " + (double)var3 / 1000.0 + "s"),
                  OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHCOOHIRCCOCHCCHRIIIOOIRROHCO(0),
                  GuiMessageSource.SYSTEM_CLIENT,
                  GuiMessageTag.system()
               );
         } else {
            Minecraft.getInstance()
               .gui
               .getChat$v1_16_1()
               .addMessage$v1_16_1(Component.literal$v1_19_pre("Resource Reload took " + (double)var3 / 1000.0 + "s"));
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Unique
   private void lunar$cleanupSortedZipAccessPacks(PackResources var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 39 && var1 instanceof CompositePackResources var6) {
         var6.packResourcesStack.forEach(this::lunar$cleanupSortedZipAccessPacks);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 && var1 instanceof OverlayedPackResources var5) {
         var5.packResourcesStack.forEach(this::lunar$cleanupSortedZipAccessPacks);
      } else {
         if (var1 instanceof FilePackResources var2
            && var2.zipFileAccess$v1_20_2 instanceof com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var3
            )
          {
            var3.lunar$cleanIndexedEntries();
         }
      }
   }
}
