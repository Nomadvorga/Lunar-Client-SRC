package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.HRHRHOIHHCROROIOIRHOCRRIROCIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORIRROORIIOOHHOHRIHCCRRHIORIOI;
import com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.OHOICORIHCIHIRCCHHCIRHIIICOOIH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Predicate;
import javax.annotation.Nullable;
import net.minecraft.client.GuiMessageTag;
import net.minecraft.client.GuiMessage_v1_16_1;
import net.minecraft.client.GuiMessage_v1_16_5;
import net.minecraft.client.GuiMessage_v1_19_2;
import net.minecraft.client.Minecraft;
import net.minecraft.client.GuiMessage_v1_19_2.Line;
import net.minecraft.client.gui.components.ChatComponent;
import net.minecraft.client.multiplayer.chat.GuiMessage;
import net.minecraft.client.multiplayer.chat.GuiMessageSource;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MessageSignature;
import net.minecraft.util.FormattedCharSequence;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({ChatComponent.class})
public abstract class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements ORIRROORIIOOHHOHRIHCCRRHIORIOI {
   @Final
   @Shadow
   public Minecraft minecraft;
   @Final
   @Shadow
   public List<GuiMessage_v1_19_2> allMessages$v1_19_2;
   @Final
   @Shadow
   public List<GuiMessage_v1_16_5<Component>> allMessages$v1_16_5;
   @Final
   @Shadow
   public List<GuiMessage_v1_16_1> allMessages$v1_16_1;
   @Final
   @Shadow
   public List<GuiMessage> allMessages$v26_1;
   @Final
   @Shadow
   public List<GuiMessage_v1_16_5<FormattedCharSequence>> trimmedMessages$v1_16_5;
   @Final
   @Shadow
   public List<GuiMessage_v1_16_1> trimmedMessages$v1_16_1;
   @Final
   @Shadow
   public List<Line> trimmedMessages$v1_19_2;
   @Final
   @Shadow
   public List<net.minecraft.client.multiplayer.chat.GuiMessage.Line> trimmedMessages$v26_1;
   @Unique
   private int lunar$messageId = -1;
   @Unique
   private boolean lunar$msgAddedByApollo = false;

   @Shadow
   public abstract void addMessage$v1_16_1(Component var1);

   @Shadow
   public abstract void addClientSystemMessage$v26_1(Component var1);

   @Shadow
   public abstract boolean isChatFocused();

   @Shadow
   public abstract int getWidth();

   @Shadow
   public abstract double getScale();

   @Shadow
   public abstract void addMessage$v1_19_2(Component var1, MessageSignature var2, GuiMessageTag var3);

   @Shadow
   public abstract void addMessage$v1_16_1(Component var1, int var2);

   @Shadow
   public abstract void addMessage$v26_1(Component var1, MessageSignature var2, GuiMessageSource var3, net.minecraft.client.multiplayer.chat.GuiMessageTag var4);

   @Shadow
   public abstract void clearMessages(boolean var1);

   @Shadow
   public abstract void rescaleChat();

   public void bridge$addMessage(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
         this.addMessage$v1_16_1((Component)var1);
      } else {
         this.addClientSystemMessage$v26_1((Component)var1);
      }
   }

   public void bridge$addMessageWithLunarId(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1,
      int var2,
      boolean var3
   ) {
      if (var1 != null) {
         this.lunar$messageId = var2;
         this.lunar$msgAddedByApollo = var3;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 13) {
            this.addMessage$v1_16_1((Component)var1, 0);
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION <= 35) {
            this.addMessage$v1_19_2((Component)var1, OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHCOOHIRCCOCHCCHRIIIOOIRROHCO(0), GuiMessageTag.system());
         } else {
            this.addMessage$v26_1(
               (Component)var1,
               OHOICORIHCIHIRCCHHCIRHIIICOOIH.CRHCOOHIRCCOCHCCHRIIIOOIRROHCO(0),
               GuiMessageSource.SYSTEM_CLIENT,
               net.minecraft.client.multiplayer.chat.GuiMessageTag.systemSinglePlayer()
            );
         }

         this.lunar$msgAddedByApollo = false;
         this.lunar$messageId = -1;
      }
   }

   public int bridge$addMessageWithLunarId(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1
   ) {
      int var2;
      do {
         var2 = ThreadLocalRandom.current().nextInt();
      } while (var2 == 0 || this.bridge$getMessageContentByLunarId(var2) != null);

      this.bridge$addMessageWithLunarId(var1, var2, false);
      return var2;
   }

   public void bridge$deleteMessageByLunarId(int var1, boolean var2) {
      Predicate var3 = var2x -> {
         HRHRHOIHHCROROIOIRHOCRRIROCIRH var3x = (HRHRHOIHHCROROIOIRHOCRRIROCIRH)var2x;
         return var3x.bridge$getLunarID() == var1 && var3x.bridge$isAddedByApollo() == var2;
      };
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         this.allMessages$v26_1.removeIf(var3);
         this.trimmedMessages$v26_1.removeIf(var3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
         this.allMessages$v1_19_2.removeIf(var3);
         this.trimmedMessages$v1_19_2.removeIf(var3);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         this.allMessages$v1_16_5.removeIf(var3);
         this.trimmedMessages$v1_16_5.removeIf(var3);
      } else {
         this.allMessages$v1_16_1.removeIf(var3);
         this.trimmedMessages$v1_16_1.removeIf(var3);
      }
   }

   @Nullable
   public com.moonsworth.lunar.lib.adventure.text.Component bridge$getMessageContentByLunarId(int var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 36) {
         for (GuiMessage var3 : this.allMessages$v26_1) {
            if (((HRHRHOIHHCROROIOIRHOCRRIROCIRH)var3).bridge$getLunarID() == var1) {
               return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var3.content
               );
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 14) {
         for (GuiMessage_v1_19_2 var7 : this.allMessages$v1_19_2) {
            if (((HRHRHOIHHCROROIOIRHOCRRIROCIRH)var7).bridge$getLunarID() == var1) {
               return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var7.content
               );
            }
         }
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 7) {
         for (GuiMessage_v1_16_5 var8 : this.allMessages$v1_16_5) {
            if (((HRHRHOIHHCROROIOIRHOCRRIROCIRH)var8).bridge$getLunarID() == var1) {
               return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var8.message
               );
            }
         }
      } else {
         for (GuiMessage_v1_16_1 var9 : this.allMessages$v1_16_1) {
            if (((HRHRHOIHHCROROIOIRHOCRRIROCIRH)var9).bridge$getLunarID() == var1) {
               return com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH.asAdventure(
                  (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var9.message
               );
            }
         }
      }

      return null;
   }

   public int bridge$getLunarId() {
      return this.lunar$messageId;
   }

   public boolean bridge$messageAddedByApollo() {
      return this.lunar$msgAddedByApollo;
   }

   public void bridge$clearChatMessages() {
      this.clearMessages(true);
   }

   public boolean bridge$getChatOpen() {
      return this.isChatFocused();
   }

   public void bridge$rescaleChat() {
      this.rescaleChat();
   }
}
