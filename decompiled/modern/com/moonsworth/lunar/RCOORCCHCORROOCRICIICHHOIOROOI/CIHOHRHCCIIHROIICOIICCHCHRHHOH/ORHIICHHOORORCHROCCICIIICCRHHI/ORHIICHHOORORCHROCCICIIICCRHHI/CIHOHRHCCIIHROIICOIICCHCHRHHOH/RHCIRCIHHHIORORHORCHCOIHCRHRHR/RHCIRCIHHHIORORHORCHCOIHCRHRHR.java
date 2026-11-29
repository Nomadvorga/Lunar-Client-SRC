package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OOIOHIROHHHOCIRHHIIIRROOOCHOCR.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.ContainerScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.client.input.MouseButtonInfo;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ChestMenu;
import net.minecraft.world.inventory.ContainerInput;
import net.minecraft.world.inventory.Slot;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;

@Mixin({AbstractContainerScreen.class})
public abstract class RHCIRCIHHHIORORHORCHCOIHCRHRHR<T extends AbstractContainerMenu>
   extends Screen
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   @Final
   @Shadow
   public T menu;
   @Shadow
   @Nullable
   public Slot hoveredSlot;
   @Shadow
   public int leftPos;
   @Shadow
   public int topPos;
   @Final
   @Shadow
   public Inventory inventory$v1_16_1;
   @Unique
   private EditBox multiver$textField;

   @Shadow
   public abstract Slot getHoveredSlot$v1_21_2(double var1, double var3);

   @Shadow
   public abstract Slot findSlot$v1_16_1(double var1, double var3);

   @Shadow
   public abstract void slotClicked(Slot var1, int var2, int var3, ContainerInput var4);

   public List<com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH> bridge$inventorySlots() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8 ? (List)this.menu.slots$v1_17_0 : this.menu.slots$v1_16_1;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR bridge$title() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)this.title;
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getSlotAtPosition(
      int var1, int var2
   ) {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26
         ? (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.getHoveredSlot$v1_21_2(
            (double)var1, (double)var2
         )
         : (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.findSlot$v1_16_1(
            (double)var1, (double)var2
         );
   }

   public com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH bridge$getHoveredSlot() {
      return (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH)this.hoveredSlot;
   }

   public int bridge$getGuiLeft() {
      return this.leftPos;
   }

   public int bridge$getGuiTop() {
      return this.topPos;
   }

   public void bridge$clickSlot(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      this.slotClicked((Slot)var1, var1.bridge$getIndex(), 0, ContainerInput.PICKUP);
   }

   public void bridge$clickSlot(
      int var1,
      int var2,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.ORHIICHHOORORCHROCCICIIICCRHHI var3
   ) {
      Slot var4 = null;
      List var5 = this.bridge$inventorySlots();
      if (var1 >= 0 && var1 <= var5.size()) {
         var4 = (Slot)var5.get(var1);
      }

      this.slotClicked(var4, var1, var2, (ContainerInput)var3.toVanilla(ContainerInput.values()));
   }

   public IROORICIORORHHCIRCHOCRHIOOCHHR bridge$getCursor() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
         ? (IROORICIORORHHCIRCHOCRHIOOCHHR)this.menu.getCarried$v1_17_0()
         : (IROORICIORORHHCIRCHOCRHIOOCHHR)this.inventory$v1_16_1.getCarried$v1_16_1();
   }

   public void bridge$setHoveredSlot(com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.IROORICIORORHHCIRCHOCRHIOOCHHR.CCCRIROROCORHRRIIOCIOHRCROIOHH var1) {
      this.hoveredSlot = (Slot)var1;
   }

   public void lunar$handleKeyEventOnState(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI var2
   ) {
      if (this.multiver$textField == null) {
         this.multiver$textField = new EditBox(this.font, 0, 0, 0, 0, Component.nullToEmpty(""));
      }

      this.multiver$textField.height = 10;
      this.multiver$textField.width = var1.width * 10 / var1.height;
      this.multiver$textField.value = var1.text;
      this.multiver$textField.maxLength = var1.CIHHIROOHHCCORIHHHRHRCHHCCIRHR;
      this.multiver$textField.displayPos = var1.OICROIOHIRCRRIICRIOHHRRCOCIHII;
      this.multiver$textField.highlightPos = var1.CROCRRIRHHORHCCOROCHORICIHCCII;
      this.multiver$textField.cursorPos = var1.RRORHCOROCRRRRHCOICOHCRICIRRCR;
      this.multiver$textField.setFocused(true);
      this.multiver$textField.setVisible(true);
      this.multiver$textField.setEditable(true);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         if (var2 instanceof RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var4) {
            this.multiver$textField.charTyped$v1_21_9(var4.HRCROHIIRCROIHOCCHOCCHIHCCOCHI());
         } else if (var2 instanceof RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI var5) {
            this.multiver$textField.keyPressed$v1_21_9(var5.IHHHCRIRCIOIHRCOCRHOHIOROIRHOH());
         } else {
            if (!(var2 instanceof RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI var3)) {
               throw new IllegalStateException("Unexpected value: " + var2);
            }

            this.multiver$textField.keyReleased$v1_21_9(var3.IHHHCRIRCIOIHRCOCRHOHIOROIRHOH());
         }
      } else if (var2 instanceof CCCRIROROCORHRRIIOCIOHRCROIOHH.RHCIRCIHHHIORORHORCHCOIHCRHRHR var7) {
         this.multiver$textField.charTyped$v1_16_1(var7.key(), var7.HIOROCIRRIRCRIIHORROHOORIHCOOO());
      } else if (var2 instanceof CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI var8) {
         this.multiver$textField.keyPressed$v1_16_1(var8.key(), var8.OCHOROOHRICIHCHCROIRORCHOCOORI(), var8.HIOROCIRRIRCRIIHORROHOORIHCOOO());
      } else {
         if (!(var2 instanceof CCCRIROROCORHRRIIOCIOHRCROIOHH.ORHIICHHOORORCHROCCICIIICCRHHI var6)) {
            throw new IllegalStateException("Unexpected value: " + var2);
         }

         this.multiver$textField.keyReleased$v1_16_1(var6.key(), var6.OCHOROOHRICIHCHCROIRORCHOCOORI(), var6.HIOROCIRRIRCRIIHORROHOORIHCOOO());
      }

      var1.text = this.multiver$textField.value;
      var1.OICROIOHIRCRRIICRIOHHRRCOCIHII = this.multiver$textField.displayPos;
      var1.CROCRRIRHHORHCCOROCHORICIHCCII = this.multiver$textField.highlightPos;
      var1.RRORHCOROCRRRRHCOICOHCRICIRRCR = this.multiver$textField.cursorPos;
   }

   public void lunar$handleMousePressOnState(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CIHOHRHCCIIHROIICOIICCHCHRHHOH var1,
      int var2,
      int var3,
      int var4
   ) {
      if (this.multiver$textField == null) {
         this.multiver$textField = new EditBox(this.font, 0, 0, 0, 0, Component.nullToEmpty(""));
      }

      this.multiver$textField.height = 10;
      this.multiver$textField.width = var1.width * 10 / var1.height;
      this.multiver$textField.value = var1.text;
      this.multiver$textField.maxLength = var1.CIHHIROOHHCCORIHHHRHRCHHCCIRHR;
      this.multiver$textField.displayPos = var1.OICROIOHIRCRRIICRIOHHRRCOCIHII;
      this.multiver$textField.highlightPos = var1.CROCRRIRHHORHCCOROCHORICIHCCII;
      this.multiver$textField.cursorPos = var1.RRORHCOROCRRRRHCOICOHCRICIRRCR;
      this.multiver$textField.setFocused(true);
      this.multiver$textField.setVisible(true);
      this.multiver$textField.setEditable(true);
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var2 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IHRIROIRHHCOIIOIHIRRCRROCOCHII(
            var2
         );
      }

      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33) {
         this.multiver$textField
            .mouseClicked$v1_21_9(MouseButtonEvent.newInstance((double)(var3 * 10 / var1.height), (double)var4, MouseButtonInfo.newInstance(var2, 0)), false);
      } else {
         this.multiver$textField.mouseClicked$v1_16_1((double)(var3 * 10 / var1.height), (double)var4, var2);
      }

      var1.text = this.multiver$textField.value;
      var1.OICROIOHIRCRRIICRIOHHRRCOCIHII = this.multiver$textField.displayPos;
      var1.CROCRRIRHHORHCCOROCHORICIHCCII = this.multiver$textField.highlightPos;
      var1.RRORHCOROCRRRRHCOICOHCRICIRRCR = this.multiver$textField.cursorPos;
   }

   public int bridge$getLowerChestSizeInventory() {
      return this instanceof ContainerScreen var1 ? ((ChestMenu)var1.getMenu()).getContainer().getContainerSize() : -1;
   }
}
