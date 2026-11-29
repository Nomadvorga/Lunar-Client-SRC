package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import java.io.File;
import lombok.Generated;
import net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_1.Entry;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import org.jetbrains.annotations.NotNull;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   max = 6
)
public class ORHIICHHOORORCHROCCICIIICCRHHI implements Entry {
   private CRRCORCHIOCRROCCCHRORCOORCCRCI OCCIHCCIHORCOIICCOIRRORRHCRHHO;
   private final File ICCICCOIHIRICCOHCOROROOHCOOIHR;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   public void bindIcon(TextureManager var1) {
      var1.bind$v1_16_1((Identifier)ICRCIICHCHRORCHIHHCRCCICRIIOII.IROCCCCCHOORCRIHHICHIIOCOOOIIO());
   }

   @NotNull
   public PackCompatibility getCompatibility() {
      return PackCompatibility.COMPATIBLE;
   }

   @NotNull
   public Component getTitle() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII(this.ICCICCOIHIRICCOHCOROROOHCOOIHR.getName());
   }

   @NotNull
   public Component getDescription() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII(
            this.OCCIHCCIHORCOIICCOIRRORRHCRHHO == null
               ? "Finding packs..."
               : "Folders: "
                  + this.OCCIHCCIHORCOIICCOIRRORRHCRHHO.IORRHCOCOCCOCOORCHIOIRCROHOORI()
                  + " / Packs: "
                  + this.OCCIHCCIHORCOIICCOIRRORRHCRHHO.CCHIHICCOCIHOHROHIIIRCOHHIRICR()
         );
   }

   @NotNull
   public PackSource getPackSource() {
      return PackSource.BUILT_IN;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 6
   )
   @NotNull
   public FormattedText getExtendedDescription() {
      return FormattedText.of(
         this.OCCIHCCIHORCOIICCOIRRORRHCRHHO == null
            ? "Finding packs..."
            : "Folders: "
               + this.OCCIHCCIHORCOIICCOIRRORRHCRHHO.IORRHCOCOCCOCOORCHIOIRCROHOORI()
               + " / Packs: "
               + this.OCCIHCCIHORCOIICCOIRRORRHCRHHO.CCHIHICCOCIHOHROHIIIRCOHHIRICR()
      );
   }

   public boolean isFixedPosition() {
      return true;
   }

   public boolean isRequired() {
      return false;
   }

   public void select() {
   }

   public void unselect() {
   }

   public void moveUp() {
   }

   public void moveDown() {
   }

   public boolean isSelected() {
      return false;
   }

   public boolean canSelect() {
      return true;
   }

   public boolean canUnselect() {
      return false;
   }

   public boolean canMoveUp() {
      return false;
   }

   public boolean canMoveDown() {
      return false;
   }

   @Generated
   public ORHIICHHOORORCHROCCICIIICCRHHI(File var1) {
      this.ICCICCOIHIRICCOHCOROROOHCOOIHR = var1;
   }

   @Generated
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      this.OCCIHCCIHORCOIICCOIRRORRHCRHHO = var1;
   }
}
