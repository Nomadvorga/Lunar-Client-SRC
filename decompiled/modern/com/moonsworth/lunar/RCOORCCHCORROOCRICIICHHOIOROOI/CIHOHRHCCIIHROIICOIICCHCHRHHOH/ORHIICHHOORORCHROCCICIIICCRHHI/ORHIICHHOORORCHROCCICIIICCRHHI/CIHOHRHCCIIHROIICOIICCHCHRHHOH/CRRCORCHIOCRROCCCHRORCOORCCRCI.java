package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CRORHCOICCROICICCIOHROHOCIROOR;
import com.moonsworth.lunar.client.HRHRHOIHHCROROIOIRHOCRRIROCIRH.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.components.Widget;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.layouts.LayoutElement;
import net.minecraft.client.gui.layouts.LinearLayout;
import net.minecraft.client.gui.layouts.GridLayout.RowHelper;
import net.minecraft.client.gui.narration.NarratableEntry;
import net.minecraft.client.gui.screens.ConnectScreen;
import net.minecraft.client.gui.screens.DisconnectedScreen;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.multiplayer.ServerData;
import net.minecraft.client.multiplayer.resolver.ServerAddress;
import net.minecraft.network.chat.Component;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin({DisconnectedScreen.class})
public abstract class CRRCORCHIOCRROCCCHRORCOORCCRCI
   extends Screen
   implements CRORHCOICCROICICCIOHROHOCIROOR,
   com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.IROORICIORORHHCIRCHOCRHIOOCHHR {
   @Final
   @Shadow
   public Screen parent;
   @Unique
   private static final int lunar$CANCEL_BUTTON_SIZE = 20;
   @Unique
   private static final int lunar$CANCEL_BUTTON_GAP = 4;
   @Unique
   private Button lunar$reconnectButton;
   @Unique
   private Button lunar$cancelButton;
   @Unique
   private boolean lunar$cancelButtonVisible;
   @Unique
   private boolean lunar$reconnectCancelled;
   @Unique
   private Button lunar$toMenuButton;

   public CRRCORCHIOCRROCCCHRORCOORCCRCI(Component var1) {
      super(var1);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 7
   )
   @ModifyArg(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/DisconnectedScreen;addButton$v1_16_1(Lnet/minecraft/client/gui/components/AbstractWidget;)Lnet/minecraft/client/gui/components/AbstractWidget;"
      )}
   )
   private AbstractWidget lunar$captureMenuButton(AbstractWidget var1) {
      this.lunar$toMenuButton = (Button)var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 8,
      max = 16
   )
   @ModifyArg(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/screens/DisconnectedScreen;addRenderableWidget$v1_17_0(Lnet/minecraft/client/gui/components/events/GuiEventListener;)Lnet/minecraft/client/gui/components/events/GuiEventListener;"
      )}
   )
   private GuiEventListener lunar$captureMenuButton(GuiEventListener var1) {
      this.lunar$toMenuButton = (Button)var1;
      return var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 16
   )
   @Inject(
      method = {"init()V"},
      at = {@At("RETURN")}
   )
   public void lunar$addReconnectButton(CallbackInfo var1) {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI();
      this.lunar$reconnectButton = var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         this.width / 2 - 100, this.lunar$toMenuButton.y + 24, 200, 20, this.lunar$reconnectLabel(), this::lunar$reconnect
      );
      this.lunar$addButton(this.lunar$reconnectButton);
      this.lunar$addCancelButton();
      this.lunar$placeButtonRow();
   }

   @Unique
   public void lunar$addButton(Button var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
         GuiEventListener var2 = (GuiEventListener)((NarratableEntry)((Renderable)var1));
         this.addRenderableWidget$v1_17_0(var2);
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         GuiEventListener var3 = (GuiEventListener)((NarratableEntry)((Widget)var1));
         this.renderables$v1_17_0.add((Widget)var3);
         this.addWidget(var3);
      } else {
         this.addButton$v1_16_1(var1);
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17,
      max = 18
   )
   @Redirect(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/layouts/GridLayout$RowHelper;addChild$v1_19_4(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;",
         ordinal = 2
      )}
   )
   private LayoutElement lunar$addReconnectButton(RowHelper var1, LayoutElement var2) {
      LayoutElement var3 = var1.addChild$v1_19_4(var2);
      this.lunar$reconnectButton = Button.builder$v1_19_3(this.lunar$reconnectLabel(), this::lunar$reconnect).build();
      var1.addChild$v1_19_4((LayoutElement)this.lunar$reconnectButton);
      this.lunar$addCancelButton();
      return var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 19
   )
   @Redirect(
      method = {"init()V"},
      at = {@At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/gui/layouts/LinearLayout;addChild(Lnet/minecraft/client/gui/layouts/LayoutElement;)Lnet/minecraft/client/gui/layouts/LayoutElement;",
         ordinal = 2
      )}
   )
   private LayoutElement lunar$addReconnectButton2(LinearLayout var1, LayoutElement var2) {
      LayoutElement var3 = var1.addChild(var2);
      this.lunar$reconnectButton = Button.builder$v1_19_3(this.lunar$reconnectLabel(), this::lunar$reconnect).build();
      var1.addChild((LayoutElement)this.lunar$reconnectButton);
      this.lunar$addCancelButton();
      return var3;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 17
   )
   @Inject(
      method = {"repositionElements$v1_20_0"},
      at = {@At("RETURN")}
   )
   private void lunar$placeButtonRow$v1_20_0(CallbackInfo var1) {
      this.lunar$placeButtonRow();
   }

   @Unique
   private void lunar$addCancelButton() {
      com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI();
      HHCOIIRRIHCRORHHOIOOCHHHCHCCRH var2 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OICHORHOCRIRIORIHIOOIICIHRCROC();
      CRROROCORRCIRRHIIORHICIRIHICIH var3 = new CRROROCORRCIRRHIIORHICIRIHICIH(
         this, var1.HOHCICRCRCCOIHRHIRCRROIORCCHII(var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.components", "cancelAutoReconnectTooltip", new Object[0]))
      );
      this.lunar$cancelButton = var1.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
         0,
         0,
         20,
         20,
         var1.HOHCICRCRCCOIHRHIRCRROIORCCHII(var2.RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.components", "cancelAutoReconnect", new Object[0])),
         var1x -> this.lunar$cancelReconnect(),
         var3
      );
      this.lunar$cancelButton.visible = this.lunar$cancelButtonVisible;
      this.lunar$addButton(this.lunar$cancelButton);
   }

   @Unique
   private void lunar$placeButtonRow() {
      if (this.lunar$cancelButton != null && this.lunar$reconnectButton != null) {
         int var1 = this.lunar$reconnectButton.width;
         if (this.lunar$cancelButtonVisible) {
            var1 += 24;
         }

         this.lunar$reconnectButton.x = (this.width - var1) / 2;
         this.lunar$cancelButton.x = this.lunar$reconnectButton.x + this.lunar$reconnectButton.width + 4;
         this.lunar$cancelButton.y = this.lunar$reconnectButton.y;
      }
   }

   @Unique
   private void lunar$cancelReconnect() {
      this.lunar$reconnectCancelled = true;
      this.bridge$setCancelButtonVisible(false);
   }

   @Unique
   private void lunar$reconnect(Button var1) {
      this.bridge$reconnect();
   }

   @Unique
   private ServerData lunar$getServerData() {
      ServerData var1 = Minecraft.getInstance().getCurrentServer();
      if (var1 == null) {
         var1 = (ServerData)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$lastServerData();
      }

      return var1;
   }

   @Unique
   private Component lunar$reconnectLabel() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII(
            OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
               .OICHORHOCRIRIORIHIOOIICIHRCROC()
               .RHCIRCIHHHIORORHORCHCOIHCRHRHR("gui.components", "reconnect", new Object[0])
         );
   }

   public boolean bridge$canReconnect() {
      return this.lunar$reconnectButton != null && this.lunar$getServerData() != null;
   }

   public void bridge$reconnect() {
      ServerData var1 = this.lunar$getServerData();
      if (var1 != null) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
            String var2 = var1.ip;
            int var3 = 25565;
            int var4 = var1.ip.indexOf(58);
            if (var4 > 0) {
               var2 = var1.ip.substring(0, var4);

               try {
                  var3 = Integer.parseInt(var1.ip.substring(var4 + 1));
               } catch (Exception var7) {
               }
            }

            ServerAddress var5 = new ServerAddress(var2, var3);
            boolean var6 = false;
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 22) {
               ConnectScreen.startConnecting$v1_20_5(
                  this.parent, (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO(), var5, var1, false, null
               );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 17) {
               ConnectScreen.startConnecting$v1_20_0(this.parent, (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO(), var5, var1, false);
            } else {
               ConnectScreen.startConnecting$v1_17_0(this.parent, (Minecraft)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO(), var5, var1);
            }
         } else {
            Minecraft.getInstance().setScreen$v1_16_1(new ConnectScreen(this.parent, Minecraft.getInstance(), var1));
         }
      }
   }

   public void bridge$setReconnectButtonText(String var1) {
      if (this.lunar$reconnectButton != null) {
         this.lunar$reconnectButton
            .setMessage(
               com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
                  .HOHCICRCRCCOIHRHIRCRROIORCCHII(var1)
            );
      }
   }

   public void bridge$setCancelButtonVisible(boolean var1) {
      this.lunar$cancelButtonVisible = var1;
      if (this.lunar$cancelButton != null) {
         this.lunar$cancelButton.visible = var1;
      }

      this.lunar$placeButtonRow();
   }

   public boolean bridge$isReconnectCancelled() {
      return this.lunar$reconnectCancelled;
   }
}
