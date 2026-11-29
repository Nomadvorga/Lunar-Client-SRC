package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHHIHCHCOHORHOCHRHCIIHRCIRIOOR.RHCIRCIHHHIORORHORCHCOIHCRHRHR;

import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.CRRCORCHIOCRROCCCHRORCOORCCRCI.CRROROCORRCIRRHIIORHICIRIHICIH.OROIHROHIRIOOOCCICOOOICHRCOCHI;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH.OROIHROHIRIOOOCCICOOOICHRCOCHI.CIORRIHHOHCOOOHRIIRORCORIIOIRH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR.CCCRIROROCORHRRIIOCIOHRCROIOHH;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.IHCOHCICCORIIRCIRIORIICICHOIRC.RCOORCCHCORROOCRICIICHHOIOROOI.RCOORCCHCORROOCRICIICHHOIOROOI;
import com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import com.moonsworth.lunar.lib.adventure.text.Component;
import java.util.Optional;
import lombok.Generated;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.BossHealthOverlay;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.world.BossEvent.BossBarColor;
import net.minecraft.world.BossEvent.BossBarOverlay;

public class RHCIRCIHHHIORORHORCHCOIHCRHRHR
   implements com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OCHHHRRCORHOOIICIROCOCIORICCOH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR {
   private final LerpingBossEvent COHIHCIICOORHORIHRORCHRCIRRHCH;

   public float IRRCHIHIHHICOCHHRRIHHIIHCCRRRH() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8
         ? this.COHIHCIICOORHORIHRORCHRCIRRHCH.getProgress$v1_17_0()
         : this.COHIHCIICOORHORIHRORCHRCIRRHCH.getPercent$v1_16_1();
   }

   public float CROIOCROORICCRHCIOCIICIRCRHIOI() {
      return this.COHIHCIICOORHORIHRORCHRCIRRHCH.targetPercent;
   }

   public void HRHRHOIHHCROROIOIRHOCRRIROCIRH(float var1) {
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 8) {
         this.COHIHCIICOORHORIHRORCHRCIRRHCH.setProgress$v1_17_0(var1);
      } else {
         this.COHIHCIICOORHORIHRORCHRCIRRHCH.setPercent$v1_16_1(var1);
      }
   }

   public Optional<Component> RCOIOOIRIRORHOORRHHRCRCHCOHORC() {
      if (this.COHIHCIICOORHORIHRORCHRCIRRHCH == null) {
         return Optional.empty();
      } else {
         net.minecraft.network.chat.Component var1 = this.COHIHCIICOORHORIHRORCHRCIRRHCH.getName();
         return Optional.ofNullable(
               (com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.HHCOIIRRIHCRORHHOIOOCHHHCHCCRH.RHCIRCIHHHIORORHORCHCOIHCRHRHR.RHCIRCIHHHIORORHORCHCOIHCRHRHR)var1
            )
            .map(CCCRIROROCORHRRIIOCIOHRCROIOHH::asAdventure);
      }
   }

   public void CIHOHRHCCIIHROIICOIICCHCHRHHOH(Component var1) {
      this.COHIHCIICOORHORIHRORCHRCIRRHCH.setName((net.minecraft.network.chat.Component)CCCRIROROCORHRRIIOCIOHRCROIOHH.asBridge(var1));
   }

   public int IHHROIIRHHRICHCCIHOOICOOICRORC() {
      return 1;
   }

   public void COCRRIIORICRHHIIIIORHRCHRIOCHR(int var1) {
   }

   public boolean OCOICICRCCOHIOIHCOHCRHORCICRCC() {
      return this.COHIHCIICOORHORIHRORCHRCIRRHCH.color != null;
   }

   public void RHCIRCIHHHIORORHORCHCOIHCRHRHR(OROIHROHIRIOOOCCICOOOICHRCOCHI var1, float var2, float var3, float var4, float var5, float var6) {
      int var7 = IROORICIORORHHCIRCHOCRHIOOCHHR.ORIRROORIIOOHHOHRIHCCRRHIORIOI(var4, var5, var6, 1.0F);
      Optional var8 = var1.OIHOHRIOIHCCHHHRCHCHICOROORROI();
      boolean var9 = (Boolean)OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .HOCOIRCCRIRCRCCIOOIIORIRROHHIC()
         .COIIIOCCIHIOOCORHHRHHORRIICOHR()
         .get();
      int var10 = var9 ? BossBarColor.WHITE.ordinal() : this.COHIHCIICOORHORIHRORCHRCIRRHCH.getColor().ordinal();
      int var11 = this.COHIHCIICOORHORIHRORCHRCIRRHCH.getOverlay().ordinal();
      int var12 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? 0 : var10 * 5 * 2;
      int var13 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? 0 : 80 + (var11 - 1) * 5 * 2;
      if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
         ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var8.orElseThrow())
            .bridge$blitGuiSprite$v1_21_2(
               (RROHRHCCHOHRRRCIOHHIICIRHRICCC)BossHealthOverlay.BAR_BACKGROUND_SPRITES$v1_20_2[var10],
               182,
               5,
               0,
               0,
               (int)var2,
               (int)var3,
               182,
               5,
               var4,
               var5,
               var6,
               1.0F
            );
      } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
         if (var9) {
            TextureAtlasSprite var14 = ((GuiGraphics)var8.orElseThrow()).sprites$v1_20_2.getSprite(BossHealthOverlay.BAR_BACKGROUND_SPRITES$v1_20_2[var10]);
            ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var8.orElseThrow())
               .bridge$innerBlit$v1_20_0(
                  var14.atlasLocation$v1_19_3(),
                  (int)var2,
                  (int)var2 + 182,
                  (int)var3,
                  (int)var3 + 5,
                  0,
                  var14.getU0(),
                  var14.getU1(),
                  var14.getV0(),
                  var14.getV1(),
                  var4,
                  var5,
                  var6,
                  1.0F
               );
         } else {
            ((GuiGraphics)var8.orElseThrow())
               .blitSprite$v1_20_2(BossHealthOverlay.BAR_BACKGROUND_SPRITES$v1_20_2[var10], 182, 5, 0, 0, (int)var2, (int)var3, 182, 5);
         }
      } else {
         RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
            var1, (RROHRHCCHOHRRRCIOHHIICIRHRICCC)BossHealthOverlay.GUI_BARS_LOCATION$v1_16_1, var2, var3, 0, var12, 182, 5, var7
         );
      }

      if (this.COHIHCIICOORHORIHRORCHRCIRRHCH.getOverlay() != BossBarOverlay.PROGRESS) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var8.orElseThrow())
               .bridge$blitGuiSprite$v1_21_2(
                  (RROHRHCCHOHRRRCIOHHIICIRHRICCC)BossHealthOverlay.OVERLAY_BACKGROUND_SPRITES$v1_20_2[var11 - 1],
                  182,
                  5,
                  0,
                  0,
                  (int)var2,
                  (int)var3,
                  182,
                  5,
                  var4,
                  var5,
                  var6,
                  1.0F
               );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            if (var9) {
               TextureAtlasSprite var17 = ((GuiGraphics)var8.orElseThrow())
                  .sprites$v1_20_2
                  .getSprite(BossHealthOverlay.OVERLAY_BACKGROUND_SPRITES$v1_20_2[var11 - 1]);
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var8.orElseThrow())
                  .bridge$innerBlit$v1_20_0(
                     var17.atlasLocation$v1_19_3(),
                     (int)var2,
                     (int)var2 + 182,
                     (int)var3,
                     (int)var3 + 5,
                     0,
                     var17.getU0(),
                     var17.getU1(),
                     var17.getV0(),
                     var17.getV1(),
                     var4,
                     var5,
                     var6,
                     1.0F
                  );
            } else {
               ((GuiGraphics)var8.orElseThrow())
                  .blitSprite$v1_20_2(BossHealthOverlay.OVERLAY_BACKGROUND_SPRITES$v1_20_2[var11 - 1], 182, 5, 0, 0, (int)var2, (int)var3, 182, 5);
            }
         } else {
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, (RROHRHCCHOHRRRCIOHHIICIRHRICCC)BossHealthOverlay.GUI_BARS_LOCATION$v1_16_1, var2, var3, 0, var13, 182, 5, var7
            );
         }
      }

      float var18 = this.IRRCHIHIHHICOCHHRRIHHIIHCCRRRH();
      int var15 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19 ? (int)Math.floor((double)(var18 * 181.0F)) + (var18 > 0.0F ? 1 : 0) : (int)(var18 * 183.0F);
      if (var15 > 0) {
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
            ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var8.orElseThrow())
               .bridge$blitGuiSprite$v1_21_2(
                  (RROHRHCCHOHRRRCIOHHIICIRHRICCC)BossHealthOverlay.BAR_PROGRESS_SPRITES$v1_20_2[var10],
                  182,
                  5,
                  0,
                  0,
                  (int)var2,
                  (int)var3,
                  var15,
                  5,
                  var4,
                  var5,
                  var6,
                  1.0F
               );
         } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
            if (var9) {
               TextureAtlasSprite var16 = ((GuiGraphics)var8.orElseThrow()).sprites$v1_20_2.getSprite(BossHealthOverlay.BAR_PROGRESS_SPRITES$v1_20_2[var10]);
               ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var8.orElseThrow())
                  .bridge$innerBlit$v1_20_0(
                     var16.atlasLocation$v1_19_3(),
                     (int)var2,
                     (int)(var2 + (float)var15),
                     (int)var3,
                     (int)var3 + 5,
                     0,
                     var16.getU0(),
                     var16.getU$v1_20_2((float)var15 / 182.0F),
                     var16.getV0(),
                     var16.getV1(),
                     var4,
                     var5,
                     var6,
                     1.0F
                  );
            } else {
               ((GuiGraphics)var8.orElseThrow())
                  .blitSprite$v1_20_2(BossHealthOverlay.BAR_PROGRESS_SPRITES$v1_20_2[var10], 182, 5, 0, 0, (int)var2, (int)var3, var15, 5);
            }
         } else {
            RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
               var1, (RROHRHCCHOHRRRCIOHHIICIRHRICCC)BossHealthOverlay.GUI_BARS_LOCATION$v1_16_1, var2, var3, 0, var12 + 5, var15, 5, var7
            );
         }

         if (this.COHIHCIICOORHORIHRORCHRCIRRHCH.getOverlay() != BossBarOverlay.PROGRESS) {
            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 26) {
               ((CIORRIHHOHCOOOHRIIRORCORIIOIRH)var8.orElseThrow())
                  .bridge$blitGuiSprite$v1_21_2(
                     (RROHRHCCHOHRRRCIOHHIICIRHRICCC)BossHealthOverlay.OVERLAY_PROGRESS_SPRITES$v1_20_2[var11 - 1],
                     182,
                     5,
                     0,
                     0,
                     (int)var2,
                     (int)var3,
                     var15,
                     5,
                     var4,
                     var5,
                     var6,
                     1.0F
                  );
            } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 19) {
               if (var9) {
                  TextureAtlasSprite var19 = ((GuiGraphics)var8.orElseThrow())
                     .sprites$v1_20_2
                     .getSprite(BossHealthOverlay.OVERLAY_PROGRESS_SPRITES$v1_20_2[var11 - 1]);
                  ((com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.CIHOHRHCCIIHROIICOIICCHCHRHHOH.ORHIICHHOORORCHROCCICIIICCRHHI.ORHIICHHOORORCHROCCICIIICCRHHI.CCCRIROROCORHRRIIOCIOHRCROIOHH)var8.orElseThrow())
                     .bridge$innerBlit$v1_20_0(
                        var19.atlasLocation$v1_19_3(),
                        (int)var2,
                        (int)(var2 + (float)var15),
                        (int)var3,
                        (int)var3 + 5,
                        0,
                        var19.getU0(),
                        var19.getU$v1_20_2((float)var15 / 182.0F),
                        var19.getV0(),
                        var19.getV1(),
                        var4,
                        var5,
                        var6,
                        1.0F
                     );
               } else {
                  ((GuiGraphics)var8.orElseThrow())
                     .blitSprite$v1_20_2(BossHealthOverlay.OVERLAY_PROGRESS_SPRITES$v1_20_2[var11 - 1], 182, 5, 0, 0, (int)var2, (int)var3, var15, 5);
               }
            } else {
               RCOORCCHCORROOCRICIICHHOIOROOI.RHCIRCIHHHIORORHORCHCOIHCRHRHR(
                  var1, (RROHRHCCHOHRRRCIOHHIICIRHRICCC)BossHealthOverlay.GUI_BARS_LOCATION$v1_16_1, var2, var3, 0, var13 + 5, var15, 5, var7
               );
            }
         }
      }
   }

   @Generated
   public RHCIRCIHHHIORORHORCHCOIHCRHRHR(LerpingBossEvent var1) {
      this.COHIHCIICOORHORIHRORCHRCIRRHCH = var1;
   }
}
