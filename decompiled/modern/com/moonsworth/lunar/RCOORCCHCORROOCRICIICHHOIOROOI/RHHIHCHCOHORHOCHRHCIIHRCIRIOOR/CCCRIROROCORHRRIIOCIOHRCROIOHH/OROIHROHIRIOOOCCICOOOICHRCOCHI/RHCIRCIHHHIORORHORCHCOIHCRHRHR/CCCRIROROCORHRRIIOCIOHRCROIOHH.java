package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IICORCHRCRCHRIRHCRRORIIRORCHCC;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import java.util.List;
import lombok.Generated;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.input.MouseButtonEvent;
import org.spongepowered.asm.mixin.Unique;

public class CCCRIROROCORHRRIIOCIOHRCROIOHH implements GuiEventListener {
   private final List<IICORCHRCRCHRIRHCRRORIIRORCHCC<?>> HHOOOIHRORCRROCIHCRIHIOORCIOIO;
   private final IICORCHRCRCHRIRHCRRORIIRORCHCC<?> OOROIRCICIROOCHRRRROHCRCIIIIRO;
   private final Runnable ORHHHCHIOCCROROIOCRRHIOHRCIIHC;
   private boolean HCRROOIOHHRCCOCIOHHIOHOCOHIOOO;

   public boolean isMouseOver(double var1, double var3) {
      for (IICORCHRCRCHRIRHCRRORIIRORCHCC var6 : this.HHOOOIHRORCRROCIHCRIHIOORCIOIO) {
         if (var6.OROIHROHIRIOOOCCICOOOICHRCOCHI(
            new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(var1, var3)
         )) {
            return true;
         }
      }

      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 32
   )
   public boolean mouseClicked$v1_16_1(double var1, double var3, int var5) {
      return this.lunar$mouseClicked(var1, var3, var5);
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 33
   )
   public boolean mouseClicked$v1_21_9(MouseButtonEvent var1, boolean var2) {
      int var3 = var1.button();
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 40) {
         var3 = com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.OROIHROHIRIOOOCCICOOOICHRCOCHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.HHICOHORCOHOOOHRIIHIOIHHHCOHRO(
            var3
         );
      }

      return this.lunar$mouseClicked(var1.x(), var1.y(), var3);
   }

   @Unique
   public boolean lunar$mouseClicked(double var1, double var3, int var5) {
      com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI var6 = new com.moonsworth.lunar.client.RORHIICOCCORRHOOCIHRHRCOCRHHOR.CIHOHRHCCIIHROIICOIICCHCHRHHOH.OROIHROHIRIOOOCCICOOOICHRCOCHI(
         var1, var3
      );

      for (IICORCHRCRCHRIRHCRRORIIRORCHCC var8 : this.HHOOOIHRORCRROCIHCRIHIOORCIOIO) {
         if (var8.OROIHROHIRIOOOCCICOOOICHRCOCHI(var6)) {
            if (var8.OHOICORIHCIHIRCCHHCIRHIIICOOIH(var6, var5) && var8 == this.OOROIRCICIROOCHRRRROHCRCIIIIRO) {
               this.ORHHHCHIOCCROROIOCRRHIOHRCIIHC.run();
            }

            return true;
         }
      }

      return false;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   public void setFocused$v1_19_4(boolean var1) {
      this.HCRROOIOHHRCCOCIOHHIOHOCOHIOOO = var1;
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 16
   )
   public boolean isFocused$v1_19_4() {
      return this.HCRROOIOHHRCCOCIOHHIOHOCOHIOOO;
   }

   @Generated
   public CCCRIROROCORHRRIIOCIOHRCROIOHH(List<IICORCHRCRCHRIRHCRRORIIRORCHCC<?>> var1, IICORCHRCRCHRIRHCRRORIIRORCHCC<?> var2, Runnable var3) {
      this.HHOOOIHRORCRROCIHCRIHIOORCIOIO = var1;
      this.OOROIRCICIROOCHRRRROHCRCIIIIRO = var2;
      this.ORHHHCHIOCCROROIOCRRHIOHRCIIHC = var3;
   }
}
