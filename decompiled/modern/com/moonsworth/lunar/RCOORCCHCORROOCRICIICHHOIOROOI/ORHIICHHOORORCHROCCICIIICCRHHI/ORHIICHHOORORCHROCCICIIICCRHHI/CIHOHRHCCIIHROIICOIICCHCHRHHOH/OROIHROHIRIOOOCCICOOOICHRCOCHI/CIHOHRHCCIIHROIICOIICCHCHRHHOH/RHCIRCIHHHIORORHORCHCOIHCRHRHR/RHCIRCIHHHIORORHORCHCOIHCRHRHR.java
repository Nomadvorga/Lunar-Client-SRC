package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.CIICOCHROOOORCCICIOIOHIOCCROHR.HCCOHCHROCCHIOOHCORCHCOORICRIO;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import net.minecraft.client.gui.components.ContainerObjectSelectionList;
import net.minecraft.client.gui.screens.options.controls.KeyBindsList;
import net.minecraft.client.gui.screens.options.controls.KeyBindsList.CategoryEntry;
import net.minecraft.client.gui.screens.options.controls.KeyBindsList.Entry;
import net.minecraft.client.gui.screens.options.controls.KeyBindsList.KeyEntry;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Mixin;

@Mixin({KeyBindsList.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR extends ContainerObjectSelectionList<Entry> {
   private List<String> cachedDisabledMods;
   private List<Entry> cachedListEntries;

   @NotNull
   public List<Entry> children() {
      return this.getCachedKeybindList();
   }

   private List<Entry> getCachedKeybindList() {
      List var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO().OOCCCHRIIRROIHIHHIHIIRCHRCIRII();
      if (!var1.equals(this.cachedDisabledMods)) {
         this.cachedDisabledMods = var1;
         Entry[] var2 = this.children.toArray(new Entry[0]);
         Collections.reverse(Arrays.asList(var2));
         AtomicBoolean var3 = new AtomicBoolean(false);
         this.cachedListEntries = Arrays.stream(var2)
            .filter(
               var2x -> {
                  if (var2x instanceof KeyEntry var3x) {
                     HCCOHCHROCCHIOOHCORCHCOORICRIO var4 = (HCCOHCHROCCHIOOHCORCHCOORICRIO)HCCOHCHROCCHIOOHCORCHCOORICRIO.HHOIHCHOHHCICRHCOIIRIRCIOOOOCO
                        .inverse()
                        .get(
                           (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI)var3x.key
                        );
                     if (var4 != null && var4.isHidden()) {
                        return false;
                     }

                     String var5 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? var3x.key.category$v1_21_9.id().getPath() : var3x.key.category$v1_16_1;
                     if (var1.contains(var5)) {
                        return false;
                     }

                     var3.set(true);
                  } else if (var2x instanceof CategoryEntry) {
                     if (!var3.get()) {
                        return false;
                     }

                     var3.set(false);
                  }

                  return true;
               }
            )
            .collect(Collectors.toList());
         Collections.reverse(this.cachedListEntries);
      }

      return this.cachedListEntries;
   }
}
