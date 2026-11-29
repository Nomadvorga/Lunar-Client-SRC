package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.io.File;
import lombok.Generated;
import net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import org.jetbrains.annotations.NotNull;
import org.spongepowered.asm.mixin.Unique;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 7
)
public class CIHOHRHCCIIHROIICOIICCHCHRHHOH implements Entry {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private CRRCORCHIOCRROCCCHRORCOORCCRCI CCCIOHCRRIIIRCIOHCCHICHCRHRRII;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private OCHHHRRCORHOOIICIROCOCIORICCOH HOIOOROICIHCIHCOICRHCOORCHRIIH;
   private final File CHCHHOOHORRIRHOHROIHIIHRCIORHR;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(CRRCORCHIOCRROCCCHRORCOORCCRCI var1) {
      this.CCCIOHCRRIIIRCIOHCCHICHCRHRRII = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OCHHHRRCORHOOIICIROCOCIORICCOH var1) {
      this.HOIOOROICIHCIHCOICRHCOORCHRIIH = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @NotNull
   public Identifier getIconTexture() {
      return (Identifier)ICRCIICHCHRORCHIHHCRCCICRIIOII.IROCCCCCHOORCRIHHICHIIOCOOOIIO();
   }

   @NotNull
   public PackCompatibility getCompatibility() {
      return PackCompatibility.COMPATIBLE;
   }

   @NotNull
   public Component getTitle() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII(this.CHCHHOOHORRIRHOHROIHIIHRCIORHR.getName());
   }

   @NotNull
   public Component getDescription() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 33
         ? com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .HOHCICRCRCCOIHRHIRCRROIORCCHII(
               this.HOIOOROICIHCIHCOICRHCOORCHRIIH == null
                  ? "Finding packs..."
                  : this.HIHRHICCIIOCRRHOCIICOIHHRRCIRR(
                     this.HOIOOROICIHCIHCOICRHCOORCHRIIH.IORRHCOCOCCOCOORCHIOIRCROHOORI(), this.HOIOOROICIHCIHCOICRHCOORCHRIIH.CCHIHICCOCIHOHROHIIIRCOHHIRICR()
                  )
            )
         : com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
            .HOHCICRCRCCOIHRHIRCRROIORCCHII(
               this.CCCIOHCRRIIIRCIOHCCHICHCRHRRII == null
                  ? "Finding packs..."
                  : this.HIHRHICCIIOCRRHOCIICOIHHRRCIRR(
                     this.CCCIOHCRRIIIRCIOHCCHICHCRHRRII.IORRHCOCOCCOCOORCHIOIRCROHOORI(), this.CCCIOHCRRIIIRCIOHCCHICHCRHRRII.CCHIHICCOCIHOHROHIIIRCOHHIRICR()
                  )
            );
   }

   @Unique
   @NotNull
   private String HIHRHICCIIOCRRHOCIICOIHHRRCIRR(int var1, int var2) {
      return "Folders: " + var1 + " / Packs: " + var2;
   }

   @NotNull
   public PackSource getPackSource() {
      return PackSource.BUILT_IN;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 7
   )
   @NotNull
   public Component getExtendedDescription() {
      return this.getDescription();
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

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   @NotNull
   public String getId$v1_19_4() {
      return "Folder";
   }

   @Generated
   public CIHOHRHCCIIHROIICOIICCHCHRHHOH(File var1) {
      this.CHCHHOOHORRIRHOHROIHIIHRCIORHR = var1;
   }
}
