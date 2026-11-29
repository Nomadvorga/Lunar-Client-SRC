package com.moonsworth.lunar.RCOORCCHCORROOCRICIICHHOIOROOI.ORHIICHHOORORCHROCCICIIICCRHHI.CIHOHRHCCIIHROIICOIICCHCHRHHOH;

import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.math.Vector3f;
import com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.RROHRHCCHOHRRRCIOHHIICIRHRICCC;
import com.moonsworth.lunar.client.util.IROORICIORORHHCIRCHOCRHIOOCHHR;
import com.moonsworth.lunar.client.util.OHOIRHHIIHOICOHCOCICHIOHICCCOH;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.texture.AbstractTexture;
import net.minecraft.client.renderer.texture.TextureManager;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Util;
import org.joml.Matrix4f;
import org.jspecify.annotations.Nullable;

public class CIHOHRHCCIIHROIICOIICCHCHRHHOH {
   public static final Identifier RROCIHIOCCHCOCHHCIHHCICCROHRRI = (Identifier)RROHRHCCHOHRRRCIOHHIICIRHRICCC.CRRCORCHIOCRROCCCHRORCOORCCRCI(
      "lunar", "legacy_enchanted_item_glint.png"
   );
   private static boolean ROCOOCCHRCIHROCROIOIHRIOHRORRI;

   private static boolean isEnabled() {
      return OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH().OIOCROCICCICIHRCCOOOIRICRHHCRO() != null
         && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
            .OIOCROCICCICIHRCCOOOIRICRHHCRO()
            .COOOCHIHRIIRRHRIRHHCOHCRIRORRR()
            .CCIHOCHIHRIICIOCORRCHCCCOCIRCI()
            .OOIIRRIRIHIHOCHOHIORCIRRRRHCII();
   }

   public static com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO() {
      if (!isEnabled()) {
         return null;
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var0;
         if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO() != null
            && OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getItemRenderer() != null
            && (var0 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CCCRIROIRCCCIRROHIHCRIOIRIRIHO().bridge$getItemRenderer().bridge$getCurrentTransform()) != null) {
            boolean var1 = var0
               == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.GUI;
            boolean var2 = var0
               == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.GROUND;
            boolean var3 = var0.firstPerson() || var0.thirdPerson();
            return !var1 && !var2 && !var3 ? null : var0;
         } else {
            return null;
         }
      }
   }

   public static int RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var0
   ) {
      com.moonsworth.lunar.client.CRROROCORRCIRRHIIORHICIRIHICIH.CCCRIROROCORHRRIIOCIOHRCROIOHH.HORHHICRICRIRORRRICCCOOHOHHIHI.RHCIRCIHHHIORORHORCHCOIHCRHRHR var1 = OHOIRHHIIHOICOHCOCICHIOHICCCOH.CHIIHROCHRCIHHHCIOCCOCRHOICORH()
         .OIOCROCICCICIHRCCOOOIRICRHHCRO()
         .CROCHHRRCCHHCICRCHCCHIRROHCRRI();
      if (!var1.isEnabled() || var0 != null && var1.IIOIRCCOIRIHCRRCRCRIOHOOHCIRCR().isDefault()) {
         return var0
               == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.GUI
            ? -2057473
            : -1;
      } else {
         return var1.IIOIRCCOIRIHCRRCRCRIOHOOHCIRCR().HHRIIHOHCOOCIHOCHOOIIOCICIHCRR(0.0F);
      }
   }

   public static boolean OROIHROHIRIOOOCCICOOOICHRCOCHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var0
   ) {
      return var0
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.GUI
         && !ROCOOCCHRCIHROCROIOIHRIOHRORRI;
   }

   public static void CRIOIIHCIOCHCOIOROHRCOCHHHRIIO(boolean var0) {
      ROCOOCCHRCIHROCROIOIHRIOHRORRI = var0;
   }

   public static void HHOCCIIIHRCOORRCRHCHIOIIHICIRC() {
      if (isEnabled()) {
         Minecraft.getInstance().getTextureManager().getTexture(RROCIHIOCCHCOCHHCIHHCICCROHRRI);
      }
   }

   @Nullable
   public static AbstractTexture RCIORHHCOOHHHHORCCRHCOHCOHORHI() {
      return (AbstractTexture)Minecraft.getInstance().getTextureManager().byPath.get(RROCIHIOCCHCOCHHCIHHCICCROHRRI);
   }

   private static float ORHIICHHOORORCHROCCICIIICCRHHI(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var0
   ) {
      return var0
            == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.GUI
         ? (float) (Math.PI * 5.0 / 3.0)
         : 3.83972F;
   }

   private static float CIHOHRHCCIIHROIICOIICCHCHRHHOH(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var0
   ) {
      return !var0.firstPerson() && !var0.thirdPerson() ? (float)(Util.getMillis() % 25000L) / 25000.0F : (float)(Util.getMillis() % 20000L) / 20000.0F;
   }

   private static float RHCIRCIHHHIORORHORCHCOIHCRHRHR(
      com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var0,
      float var1
   ) {
      return var1
         / (
            var0
                  == com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI.GUI
               ? 2.0F
               : 4.0F
         );
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      max = 34
   )
   public static boolean OOOCOHIOIIOORHCCOHCRCHICCIRCIO(float var0) {
      if (var0 < 1.0F) {
         return false;
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO();
         if (var1 == null) {
            return false;
         } else {
            boolean var2 = OROIHROHIRIOOOCCICOOOICHRCOCHI(var1);
            float var3 = ORHIICHHOORORCHROCCICIIICCRHHI(var1);
            float var4 = CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
            var0 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var0);
            int var5 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1);
            if (var5 != -1) {
               com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.OROIHROHIRIOOOCCICOOOICHRCOCHI.IIHRORROCCCIOOHICIHRRROIIIOIOC()
                  .OCHHHRRCORHOOIICIROCOCIORICCOH(
                     IROORICIORORHHCIRCHOCRHIOOCHHR.IOICRRHIHRRIRICCOROCRRRHIICIIO(var5),
                     IROORICIORORHHCIRCHOCRHIOOCHHR.CIICOCRCHIHICCCCOOIOOCRIRHCOIO(var5),
                     IROORICIORORHHCIRCHOCRHIOOCHHR.HOOCCCCCHCRIIRRIROORHRIRCCIHRI(var5),
                     IROORICIORORHHCIRCHOCRHIOOCHHR.HCOOIHRCCIHORICICOHOHCHRRICRII(var5)
                  );
            }

            if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION < 8) {
               if (var2) {
                  TextureManager var6 = Minecraft.getInstance().getTextureManager();
                  var6.bind$v1_16_1(RROCIHIOCCHCOCHHCIHHCICCROHRRI);
                  var6.getTexture(RROCIHIOCCHCOCHHCIHHCICCROHRRI).setFilter$v1_16_1(true, false);
               }

               RenderSystem.matrixMode$v1_16_1(5890);
               RenderSystem.pushMatrix$v1_16_1();
               RenderSystem.loadIdentity$v1_16_1();
               RenderSystem.scalef$v1_16_1(var0, var0, var0);
               RenderSystem.translatef$v1_16_1(var4, -var4 * 2.0F, 0.0F);
               RenderSystem.rotatef$v1_16_1(var3 * (float) (180.0 / Math.PI), 0.0F, 0.0F, 1.0F);
               RenderSystem.matrixMode$v1_16_1(5888);
            } else {
               if (var2) {
                  TextureManager var9 = Minecraft.getInstance().getTextureManager();
                  AbstractTexture var7 = var9.getTexture(RROCIHIOCCHCOCHHCIHHCICCROHRRI);
                  var7.setFilter$v1_16_1(true, false);
                  if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 30) {
                     RenderSystem.setShaderTexture$v1_21_6(0, var7.getTextureView$v1_21_6());
                  } else if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION > 28) {
                     RenderSystem.setShaderTexture$v1_21_5(0, var7.getTexture$v1_21_5());
                  } else {
                     RenderSystem.setShaderTexture$v1_17_0(0, RROCIHIOCCHCOCHHCIHHCICCROHRRI);
                  }
               }

               if (OHOIRHHIIHOICOHCOCICHIOHICCCOH.MC_VERSION >= 15) {
                  Matrix4f var10 = new Matrix4f().scale(var0, var0, var0);
                  var10.translate(var4, -var4 * 2.0F, 0.0F);
                  var10.rotateZ(var3);
                  RenderSystem.setTextureMatrix$v1_19_3(var10);
               } else {
                  com.mojang.math.Matrix4f var11 = new com.mojang.math.Matrix4f();
                  var11.setIdentity();
                  var11.multiply(com.mojang.math.Matrix4f.createScaleMatrix(var0, var0, var0));
                  var11.multiply(com.mojang.math.Matrix4f.createTranslateMatrix(var4, -var4 * 2.0F, 0.0F));
                  var11.multiply(Vector3f.ZP.rotation(var3));
                  RenderSystem.setTextureMatrix$v1_17_0(var11);
               }
            }

            return true;
         }
      }
   }

   @com.moonsworth.lunar.ichor.RHCIRCIHHHIORORHORCHCOIHCRHRHR.OROIHROHIRIOOOCCICOOOICHRCOCHI(
      min = 35
   )
   @Nullable
   public static Matrix4f ICIOHCIIOHROHIOHOHIHOOIRCHIHCO(float var0) {
      if (var0 < 1.0F) {
         return null;
      } else {
         com.moonsworth.lunar.ORHIICHHOORORCHROCCICIIICCRHHI.RROHRHCCHOHRRRCIOHHIICIRHRICCC.CIORRIHHOHCOOOHRIIRORCORIIOIRH.OROIHROHIRIOOOCCICOOOICHRCOCHI var1 = RHIRRHHRIHCOHRRIRHCCOCRHOIOHIO();
         if (var1 == null) {
            return null;
         } else {
            float var2 = ORHIICHHOORORCHROCCICIIICCRHHI(var1);
            float var3 = CIHOHRHCCIIHROIICOIICCHCHRHHOH(var1);
            var0 = RHCIRCIHHHIORORHORCHCOIHCRHRHR(var1, var0);
            Matrix4f var4 = new Matrix4f().identity();
            var4.scale(var0, var0, var0);
            var4.translate(var3, -var3 * 2.0F, 0.0F);
            var4.rotateZ(var2);
            return var4;
         }
      }
   }
}
