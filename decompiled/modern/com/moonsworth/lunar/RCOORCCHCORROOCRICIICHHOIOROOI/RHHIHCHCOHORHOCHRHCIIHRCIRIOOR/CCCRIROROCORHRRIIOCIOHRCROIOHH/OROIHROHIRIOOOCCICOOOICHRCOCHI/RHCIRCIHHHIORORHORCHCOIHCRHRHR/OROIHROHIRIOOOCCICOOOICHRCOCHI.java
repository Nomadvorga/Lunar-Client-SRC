package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.util.ICRCIICHCHRORCHIHHCRCCICRIIOII;
import lombok.Generated;
import net.minecraft.client.gui.screens.packs.PackSelectionModel_v1_16_5.Entry;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.server.packs.repository.PackCompatibility;
import net.minecraft.server.packs.repository.PackSource;
import org.jetbrains.annotations.NotNull;

@com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
   min = 7
)
public class OROIHROHIRIOOOCCICOOOICHRCOCHI implements Entry {
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   private RCOORCCHCORROOCRICIICHHOIOROOI OOHCIIIOOIRCCHRCHHCHRCRIRCCORO;
   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   private RHHIHCHCOHORHOCHRHCIIHRCIRIOOR HHIRCRRCRHCROHROHRIOHOCIIIIIOC;
   private final String RRCHCHIIHHOHHCRRRRHCIHIHHCOHCR;

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public void OROIHROHIRIOOOCCICOOOICHRCOCHI(RCOORCCHCORROOCRICIICHHOIOROOI var1) {
      this.OOHCIIIOOIRCCHRCHHCHRCRIRCCORO = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(RHHIHCHCOHORHOCHRHCIIHRCIRIOOR var1) {
      this.HHIRCRRCRHCROHROHRIOHOCIIIIIOC = var1;
   }

   @NotNull
   public Identifier getIconTexture() {
      return (Identifier)ICRCIICHCHRORCHIHHCRCCICRIIOII.ICCCOOHIHOCCCRIHHIIIICHCCHHRII();
   }

   @NotNull
   public PackCompatibility getCompatibility() {
      return PackCompatibility.COMPATIBLE;
   }

   @NotNull
   public Component getTitle() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII("..");
   }

   @NotNull
   public Component getDescription() {
      return com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.HIHCRCOOCCCCHHHOIHRICHRRIHCRHI()
         .HOHCICRCRCCOIHRHIRCRROIORCCHII("Back to " + this.RRCHCHIIHHOHHCRRRRHCIHIHHCOHCR);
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
      return "Back";
   }

   @Generated
   public OROIHROHIRIOOOCCICOOOICHRCOCHI(String var1) {
      this.RRCHCHIIHHOHHCRRRRHCIHIHHCOHCR = var1;
   }
}
