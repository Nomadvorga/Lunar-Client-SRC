package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.blaze3d.platform.InputConstants.Key;
import com.mojang.blaze3d.platform.InputConstants.Type;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIHCCCICCIHOORHHIIORCHICRIROCI;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.KeyMapping.Category;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({KeyMapping.class})
public abstract class RORCHCRHRCIRHCHROIRCOCCICRHOIR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI {
   private String siblingName = "";
   @Shadow
   public Key key;
   @Shadow
   @Final
   public String name;
   @Shadow
   @Final
   public String category$v1_16_1;
   @Shadow
   public boolean isDown;
   @Final
   @Shadow
   public Category category$v1_21_9;
   @Unique
   private Set<CIHCCCICCIHOORHHIIORCHICRIROCI> lunar$clashesWith = new HashSet<>();

   @Shadow
   public abstract void setKey(Key var1);

   @Shadow
   public abstract String getName();

   @Shadow
   public abstract Component getTranslatedKeyMessage();

   @Shadow
   public abstract boolean isDown();

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI bridge$getKey() {
      if (this.key.getType() == Type.MOUSE) {
         return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
            this.key.getValue() - 100
         );
      } else {
         Type var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40 ? Type.KEYBOARD$v26_3 : Type.KEYSYM$v1_16_1;
         return this.key.getType() == var1
            ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.IOOHOOORRHRHCCICICOCCCHCIRRCRR(
               this.key.getValue()
            )
            : com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.KEY_NONE;
      }
   }

   public boolean bridge$isKeyDown() {
      return this.isDown();
   }

   public String bridge$getKeyName() {
      return this.getTranslatedKeyMessage().getString();
   }

   public void bridge$setKey(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI var1) {
      if (var1 == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IRHHIIIRICCRCHHCHHIRHIIOOOIRRI.OROIHROHIRIOOOCCICOOOICHRCOCHI.KEY_NONE) {
         this.key = InputConstants.UNKNOWN;
      } else if (var1.isMouse()) {
         this.key = Type.MOUSE
            .getOrCreate(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                     var1
                  )
                  + 100
            );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.key = InputConstants.getKey$v1_21_9(
            KeyEvent.newInstance(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
                  var1
               ),
               0,
               0
            )
         );
      } else {
         this.key = InputConstants.getKey$v1_16_1(
            com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI(
               var1
            ),
            0
         );
      }
   }

   public void bridge$setKeyBindState(boolean var1) {
      KeyMapping.set(this.key, var1);
   }

   public void bridge$setKeyBindPressed(boolean var1) {
      this.isDown = var1;
   }

   public String bridge$getKeyDescription() {
      return I18n.get(this.name, new Object[0]);
   }

   public String bridge$getUntranslatedKeyDescription() {
      return this.name;
   }

   public Set<CIHCCCICCIHOORHHIIORCHICRIROCI> bridge$getClashesWith() {
      return this.lunar$clashesWith.size() <= 1 ? Collections.emptySet() : this.lunar$clashesWith;
   }

   public void bridge$setSiblingName(String var1) {
      this.siblingName = var1;
   }

   public void bridge$setClashesWith(Set<CIHCCCICCIHOORHHIIORCHICRIROCI> var1) {
      this.lunar$clashesWith = new HashSet<>(var1);
      this.lunar$clashesWith.removeIf(var1x -> var1x.id().equals(this.name) || var1x.id().equals(this.siblingName));
   }

   public String bridge$getCategory() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33 ? this.category$v1_21_9.id.getPath() : this.category$v1_16_1;
   }
}
